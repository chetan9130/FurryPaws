package com.example.furrypaws;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class vetholder extends RecyclerView.ViewHolder{
    TextView name,add,num;

    public vetholder(@NonNull View itemView) {
        super(itemView);
        name=itemView.findViewById(R.id.namevet);
        add=itemView.findViewById(R.id.add);
        num=itemView.findViewById(R.id.num);
    }



}
