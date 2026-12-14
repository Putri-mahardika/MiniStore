package com.mobappdev.ministore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class SummaryAdapter extends RecyclerView.Adapter<SummaryAdapter.SummaryViewHolder> {

    private final Context context;
    private final List<OrderItem> orderItemList;

    public SummaryAdapter(Context context, List<OrderItem> orderItemList) {
        this.context = context;
        this.orderItemList = orderItemList;
    }

    @NonNull
    @Override
    public SummaryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_summary, parent, false);
        return new SummaryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SummaryViewHolder holder, int position) {
        OrderItem item = orderItemList.get(position);

        holder.tvItemName.setText(item.getProductName());
        holder.tvItemQtyPrice.setText(String.format(Locale.getDefault(), "%d x Rp %,d", item.getQuantity(), item.getUnitPrice()).replace(',', '.'));
        holder.tvSubtotal.setText(String.format(Locale.getDefault(), "Rp %,d", item.getSubtotal()).replace(',', '.'));
    }

    @Override
    public int getItemCount() {
        return orderItemList != null ? orderItemList.size() : 0;
    }

    public static class SummaryViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName, tvItemQtyPrice, tvSubtotal;

        public SummaryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            tvItemQtyPrice = itemView.findViewById(R.id.tvItemQtyPrice);
            tvSubtotal = itemView.findViewById(R.id.tvSubtotal);
        }
    }
}
