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

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {

    private final Context context;
    private final List<Transaction> transactionList;

    public HistoryAdapter(Context context, List<Transaction> transactionList) {
        this.context = context;
        this.transactionList = transactionList;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_history, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        Transaction trx = transactionList.get(position);

        holder.tvTrxCode.setText(trx.getTrxId());
        holder.tvTrxDate.setText(trx.getDate());
        holder.tvTrxItemsSummary.setText(trx.getItemsSummary());
        holder.tvTrxPaymentMethod.setText(String.format("Payment: %s", trx.getPaymentMethod()));
        holder.tvTrxTotal.setText(String.format(Locale.US, "Rp %,d", trx.getTotalPrice()).replace(',', '.'));
    }

    @Override
    public int getItemCount() {
        return transactionList != null ? transactionList.size() : 0;
    }

    public static class HistoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvTrxCode, tvTrxDate, tvTrxItemsSummary, tvTrxPaymentMethod, tvTrxTotal;

        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTrxCode = itemView.findViewById(R.id.tvTrxCode);
            tvTrxDate = itemView.findViewById(R.id.tvTrxDate);
            tvTrxItemsSummary = itemView.findViewById(R.id.tvTrxItemsSummary);
            tvTrxPaymentMethod = itemView.findViewById(R.id.tvTrxPaymentMethod);
            tvTrxTotal = itemView.findViewById(R.id.tvTrxTotal);
        }
    }
}
