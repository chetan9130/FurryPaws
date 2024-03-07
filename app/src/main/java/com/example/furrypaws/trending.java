package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class trending extends AppCompatActivity {
    RecyclerView rc1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trending);
        rc1=findViewById(R.id.rc1);
        List<trendinfo> items= new ArrayList<trendinfo>();
        items.add(new trendinfo("Dog","Labour"));
        items.add(new trendinfo("Dog","German"));
        items.add(new trendinfo("Cat","Doberman"));
        items.add(new trendinfo("Dog","Pug"));
        items.add(new trendinfo("Dog","Bulldog"));
        rc1.setLayoutManager(new LinearLayoutManager(this));


        rc1.setAdapter(new DataHolder(getApplicationContext(),items));

    }
}