package com.mobappdev.ministore;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity implements ProductAdapter.OnQuantityChangeListener {

    private RecyclerView rvProducts;
    private TextView tvCartItemCount, tvCartTotalPrice;
    private DatabaseHelper dbHelper;
    private List<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        rvProducts = findViewById(R.id.rvProducts);
        tvCartItemCount = findViewById(R.id.tvCartItemCount);
        tvCartTotalPrice = findViewById(R.id.tvCartTotalPrice);
        Button btnCheckout = findViewById(R.id.btnCheckout);
        Button btnHistory = findViewById(R.id.btnHistory);

        rvProducts.setLayoutManager(new LinearLayoutManager(this));

        btnCheckout.setOnClickListener(v -> handleCheckout());
        btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts();
    }

    private void loadProducts() {
        productList = dbHelper.getAllProducts();
        ProductAdapter productAdapter = new ProductAdapter(this, productList, this);
        rvProducts.setAdapter(productAdapter);
        updateBottomCartBar();
    }

    @Override
    public void onQuantityChanged() {
        updateBottomCartBar();
    }

    private void updateBottomCartBar() {
        int totalItems = 0;
        int totalPrice = 0;

        if (productList != null) {
            for (Product product : productList) {
                int qty = product.getSelectedQuantity();
                if (qty > 0) {
                    totalItems += qty;
                    totalPrice += (qty * product.getPrice());
                }
            }
        }

        String itemLabel = totalItems == 1 ? "1 item selected" : totalItems + " items selected";
        tvCartItemCount.setText(itemLabel);
        tvCartTotalPrice.setText(String.format(Locale.US, "Rp %,d", totalPrice).replace(',', '.'));
    }

    private void handleCheckout() {
        if (productList == null) return;

        ArrayList<OrderItem> selectedItems = new ArrayList<>();

        for (Product product : productList) {
            int selectedQty = product.getSelectedQuantity();
            if (selectedQty > 0) {
                selectedItems.add(new OrderItem(
                        product.getId(),
                        product.getName(),
                        product.getPrice(),
                        selectedQty
                ));
            }
        }

        if (selectedItems.isEmpty()) {
            Toast.makeText(this, "Please select at least 1 item to proceed to checkout!", Toast.LENGTH_SHORT).show();
        } else {
            Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
            intent.putExtra("ORDER_ITEMS", selectedItems);
            startActivity(intent);
        }
    }
}
