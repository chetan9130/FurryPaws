package com.example.furrypaws;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TrendingAdapter extends RecyclerView.Adapter<TrendingAdapter.ViewHolder> {
    private List<String> type;
    private List<String> trendingBreeds;

    public TrendingAdapter(List<String> type, List<String> trendingBreeds) {
        this.type = type;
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
        String type1=type.get(position);
        holder.breedTextView.setText(breed);
        holder.typeW.setText(type1);
    }

    @Override
    public int getItemCount() {
        return trendingBreeds.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView breedTextView;
        TextView typeW;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            typeW=itemView.findViewById(R.id.typeW);
            breedTextView = itemView.findViewById(R.id.breedW);
        }
    }
}
