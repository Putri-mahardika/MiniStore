package com.mobappdev.ministore;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class SummaryActivity extends AppCompatActivity {

    private RecyclerView rvOrderItems;
    private RadioGroup rgPaymentMethods;
    private TextView tvGrandTotal;
    private Button btnPayNow;
    private DatabaseHelper dbHelper;
    private ArrayList<OrderItem> orderItems;
    private int grandTotal = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        dbHelper = new DatabaseHelper(this);

        rvOrderItems = findViewById(R.id.rvOrderItems);
        rgPaymentMethods = findViewById(R.id.rgPaymentMethods);
        tvGrandTotal = findViewById(R.id.tvGrandTotal);
        btnPayNow = findViewById(R.id.btnPayNow);

        rvOrderItems.setLayoutManager(new LinearLayoutManager(this));

        if (getIntent() != null && getIntent().hasExtra("ORDER_ITEMS")) {
            //noinspection unchecked
            orderItems = (ArrayList<OrderItem>) getIntent().getSerializableExtra("ORDER_ITEMS");
        }

        grandTotal = 0;
        if (orderItems != null) {
            for (OrderItem item : orderItems) {
                grandTotal += item.getSubtotal();
            }
        }

        tvGrandTotal.setText(String.format(Locale.US, "Rp %,d", grandTotal).replace(',', '.'));

        SummaryAdapter adapter = new SummaryAdapter(this, orderItems);
        rvOrderItems.setAdapter(adapter);

        btnPayNow.setOnClickListener(v -> processPayment());
    }

    private void processPayment() {
        if (orderItems == null || orderItems.isEmpty()) {
            Toast.makeText(this, "No items to purchase!", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = rgPaymentMethods.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Please select a payment method!", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedRb = findViewById(selectedId);
        String paymentMethod = selectedRb.getText().toString();

        List<Product> allProducts = dbHelper.getAllProducts();
        StringBuilder itemsSummaryBuilder = new StringBuilder();

        for (int i = 0; i < orderItems.size(); i++) {
            OrderItem item = orderItems.get(i);
            for (Product product : allProducts) {
                if (product.getId() == item.getProductId()) {
                    int updatedStock = Math.max(0, product.getQuantity() - item.getQuantity());
                    dbHelper.updateProductQuantity(product.getId(), updatedStock);
                    break;
                }
            }

            itemsSummaryBuilder.append(item.getProductName()).append(" (x").append(item.getQuantity()).append(")");
            if (i < orderItems.size() - 1) {
                itemsSummaryBuilder.append(", ");
            }
        }

        String transactionId = "TRX-" + (System.currentTimeMillis() % 1000000);
        String transactionDate = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.US).format(new Date());
        String itemsSummary = itemsSummaryBuilder.toString();

        dbHelper.addTransaction(transactionId, "Customer", transactionDate, paymentMethod, grandTotal, itemsSummary);

        Toast.makeText(this, "Payment Successful!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(SummaryActivity.this, ReceiptActivity.class);
        intent.putExtra("ORDER_ITEMS", orderItems);
        intent.putExtra("GRAND_TOTAL", grandTotal);
        intent.putExtra("PAYMENT_METHOD", paymentMethod);
        intent.putExtra("TRANSACTION_ID", transactionId);
        intent.putExtra("TRANSACTION_DATE", transactionDate);

        startActivity(intent);
        finish();
    }
}
