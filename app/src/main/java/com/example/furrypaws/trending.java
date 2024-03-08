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
        List<String> type = new ArrayList<>(); // Add this line to initialize the type list
        List<String> trendingBreeds = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                String type1 = cursor.getString(cursor.getColumnIndex("Type"));
                String breed = cursor.getString(cursor.getColumnIndex("Breed"));
                type.add(type1);
                trendingBreeds.add(breed);
                // Add this line to add the type to the list
            } while (cursor.moveToNext());
        }

        // Display trending breeds using RecyclerView
        adapter = new TrendingAdapter(type, trendingBreeds); // Pass both type and trendingBreeds lists
        recyclerView.setAdapter(adapter);
    }
}
