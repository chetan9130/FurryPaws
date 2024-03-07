package com.example.furrypaws;

import android.database.Cursor;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class trending extends AppCompatActivity {
    RecyclerView recyclerView;
    TrendingAdapter adapter;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trending);

        recyclerView = findViewById(R.id.rc1);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DBHelper(this);

        // Get trending breeds from DBHelper
        Cursor cursor = dbHelper.getTrendingBreeds();
        List<String> trendingBreeds = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                String breed = cursor.getString(cursor.getColumnIndex("Breed"));
                trendingBreeds.add(breed);
            } while (cursor.moveToNext());
        }

        // Display trending breeds using RecyclerView
        adapter = new TrendingAdapter(trendingBreeds);
        recyclerView.setAdapter(adapter);
    }
}
