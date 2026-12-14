package com.mobappdev.ministore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    public interface OnQuantityChangeListener {
        void onQuantityChanged();
    }

    private final Context context;
    private final List<Product> productList;
    private final OnQuantityChangeListener quantityChangeListener;

    public ProductAdapter(Context context, List<Product> productList, OnQuantityChangeListener listener) {
        this.context = context;
        this.productList = productList;
        this.quantityChangeListener = listener;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);

        holder.tvProductName.setText(product.getName());
        holder.tvProductStock.setText(String.format(Locale.US, "Stock: %d", product.getQuantity()));
        holder.tvProductPrice.setText(String.format(Locale.US, "Rp %,d", product.getPrice()).replace(',', '.'));
        holder.tvSelectedQty.setText(String.valueOf(product.getSelectedQuantity()));

        holder.btnPlus.setOnClickListener(v -> {
            int currentSelected = product.getSelectedQuantity();
            int maxStock = product.getQuantity();

            if (currentSelected >= maxStock) {
                Toast.makeText(context, "Insufficient stock! Maximum available: " + maxStock, Toast.LENGTH_SHORT).show();
            } else {
                product.setSelectedQuantity(currentSelected + 1);
                notifyItemChanged(position);
                if (quantityChangeListener != null) {
                    quantityChangeListener.onQuantityChanged();
                }
            }
        });

        holder.btnMinus.setOnClickListener(v -> {
            int currentSelected = product.getSelectedQuantity();
            if (currentSelected > 0) {
                product.setSelectedQuantity(currentSelected - 1);
                notifyItemChanged(position);
                if (quantityChangeListener != null) {
                    quantityChangeListener.onQuantityChanged();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList != null ? productList.size() : 0;
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName, tvProductPrice, tvProductStock, tvSelectedQty;
        MaterialButton btnMinus, btnPlus;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            tvProductStock = itemView.findViewById(R.id.tvProductStock);
            tvSelectedQty = itemView.findViewById(R.id.tvSelectedQty);
            btnMinus = itemView.findViewById(R.id.btnMinus);
            btnPlus = itemView.findViewById(R.id.btnPlus);
        }
    }
}
