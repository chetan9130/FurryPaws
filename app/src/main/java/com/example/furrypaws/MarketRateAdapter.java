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
        String type = parts[0];
        String breed = parts[1];
        String price = parts[2];
        holder.typeTextView.setText(type);
        holder.breedTextView.setText(breed);
        holder.priceTextView.setText("Rs." + price);
    }

    @Override
    public int getItemCount() {
        return breedPrices.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView typeTextView, breedTextView, priceTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            typeTextView = itemView.findViewById(R.id.typeM);
            breedTextView = itemView.findViewById(R.id.breedM);
            priceTextView = itemView.findViewById(R.id.avgM);
        }
    }
}
