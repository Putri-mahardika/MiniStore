package com.mobappdev.ministore;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Locale;

public class ReceiptActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receipt);

        TextView tvReceiptTrxId = findViewById(R.id.tvReceiptTrxId);
        TextView tvReceiptDate = findViewById(R.id.tvReceiptDate);
        TextView tvReceiptPaymentMethod = findViewById(R.id.tvReceiptPaymentMethod);
        TextView tvReceiptGrandTotal = findViewById(R.id.tvReceiptGrandTotal);
        RecyclerView rvReceiptItems = findViewById(R.id.rvReceiptItems);
        Button btnBackToStore = findViewById(R.id.btnBackToStore);
        Button btnViewHistory = findViewById(R.id.btnViewHistory);

        rvReceiptItems.setLayoutManager(new LinearLayoutManager(this));

        Intent intent = getIntent();
        ArrayList<OrderItem> orderItems = null;
        int grandTotal = 0;
        String paymentMethod = "E-Wallet";
        String trxId = "TRX-000000";
        String trxDate = "";

        if (intent != null) {
            if (intent.hasExtra("ORDER_ITEMS")) {
                //noinspection unchecked
                orderItems = (ArrayList<OrderItem>) intent.getSerializableExtra("ORDER_ITEMS");
            }
            grandTotal = intent.getIntExtra("GRAND_TOTAL", 0);
            if (intent.hasExtra("PAYMENT_METHOD")) {
                paymentMethod = intent.getStringExtra("PAYMENT_METHOD");
            }
            if (intent.hasExtra("TRANSACTION_ID")) {
                trxId = intent.getStringExtra("TRANSACTION_ID");
            }
            if (intent.hasExtra("TRANSACTION_DATE")) {
                trxDate = intent.getStringExtra("TRANSACTION_DATE");
            }
        }

        tvReceiptTrxId.setText(String.format("Transaction ID: %s", trxId));
        tvReceiptDate.setText(String.format("Date: %s", trxDate));
        tvReceiptPaymentMethod.setText(String.format("Payment Method: %s", paymentMethod));
        tvReceiptGrandTotal.setText(String.format(Locale.US, "Rp %,d", grandTotal).replace(',', '.'));

        SummaryAdapter adapter = new SummaryAdapter(this, orderItems);
        rvReceiptItems.setAdapter(adapter);

        btnViewHistory.setOnClickListener(v -> {
            Intent historyIntent = new Intent(ReceiptActivity.this, HistoryActivity.class);
            startActivity(historyIntent);
        });

        btnBackToStore.setOnClickListener(v -> {
            Intent backIntent = new Intent(ReceiptActivity.this, MainActivity.class);
            backIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(backIntent);
            finish();
        });
    }
}
