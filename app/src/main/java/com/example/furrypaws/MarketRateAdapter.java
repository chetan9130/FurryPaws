package com.example.furrypaws;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MarketRateAdapter extends RecyclerView.Adapter<MarketRateAdapter.ViewHolder> {
    private List<String> breedPrices;

    public MarketRateAdapter(List<String> breedPrices) {
        this.breedPrices = breedPrices;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.marketcard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String[] parts = breedPrices.get(position).split(" - ");
        holder.breedTextView.setText(parts[0]);
        holder.priceTextView.setText("Rs." + parts[1]);
    }

    @Override
    public int getItemCount() {
        return breedPrices.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView breedTextView, priceTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            breedTextView = itemView.findViewById(R.id.breedM);
            priceTextView = itemView.findViewById(R.id.avgM);
        }
    }
}
