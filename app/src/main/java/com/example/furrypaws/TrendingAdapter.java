package com.example.furrypaws;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TrendingAdapter extends RecyclerView.Adapter<TrendingAdapter.ViewHolder> {
    private List<String> type,trendingBreeds;

    public TrendingAdapter(List<String> trendingBreeds) {
        this.type=type;
        this.trendingBreeds = trendingBreeds;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.trendcard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String breed = trendingBreeds.get(position);
        holder.breedTextView.setText(breed);
    }

    @Override
    public int getItemCount() {
        return trendingBreeds.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView breedTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            breedTextView = itemView.findViewById(R.id.breedW);
        }
    }
}
