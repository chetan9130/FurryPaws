package com.example.furrypaws;

import android.content.Context;
import android.view.LayoutInflater;

import android.view.ViewGroup;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import java.util.List;

public class DataHolder extends RecyclerView.Adapter<vetholder> {
    Context context;

    List<trendinfo> items;

    public DataHolder(Context context, List<trendinfo> items) {
        this.items = items;
        this.context=context;
    }

    @NonNull
    @Override
    public vetholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull vetholder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }












}


