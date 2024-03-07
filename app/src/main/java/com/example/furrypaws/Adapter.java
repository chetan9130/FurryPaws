package com.example.furrypaws;

import android.content.Context;
import android.view.LayoutInflater;

import android.view.ViewGroup;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import java.util.ArrayList;
import java.util.List;

public class Adapter extends RecyclerView.Adapter<vetholder> {
    Context context;

    List<vetinfo> items;

    public Adapter(Context context,List<vetinfo> items) {
        this.items = items;
        this.context=context;
    }




//




    @NonNull
    @Override
    public vetholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        return new vetholder(LayoutInflater.from(context).inflate(R.layout.vetcard, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull vetholder holder, int position) {
        holder.name.setText(items.get(position).getName());
        holder.add.setText(items.get(position).getAddress());
        holder.num.setText( items.get(position).getNum());

    }

    @Override
    public int getItemCount() {
        return items.size();
    }




        }


