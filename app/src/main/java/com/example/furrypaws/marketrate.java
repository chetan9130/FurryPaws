package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class marketrate extends AppCompatActivity {
    RecyclerView recyclerView;
    MarketRateAdapter adapter;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_marketrate);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        dbHelper = new DBHelper(this);

        // Fetch average prices from the database
        List<String> breedPrices = getAveragePrices();

        // Set up RecyclerView adapter
        adapter = new MarketRateAdapter(breedPrices);
        recyclerView.setAdapter(adapter);
    }

    private List<String> getAveragePrices() {
        List<String> breedPrices = new ArrayList<>();
        Cursor cursor = dbHelper.AvgPrice();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String type = cursor.getString(cursor.getColumnIndex("Type"));
                String breed = cursor.getString(cursor.getColumnIndex("Breed"));
                double avgPrice = cursor.getDouble(cursor.getColumnIndex("AvgPrice"));
                breedPrices.add(type + " - " + breed + " - " + avgPrice);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return breedPrices;
    }
}
