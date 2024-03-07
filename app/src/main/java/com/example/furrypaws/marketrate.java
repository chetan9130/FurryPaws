package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class marketrate extends AppCompatActivity {
    ListView lv1;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_marketrate);

        lv1 = findViewById(R.id.lv1);
        dbHelper = new DBHelper(this);

        // Fetch average prices from the database
        ArrayList<String> breedPrices = getAveragePrices();

        // Create an ArrayAdapter to bind the data to the ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, breedPrices);

        lv1.setAdapter(adapter);
    }

    private ArrayList<String> getAveragePrices() {
        ArrayList<String> breedPrices = new ArrayList<>();
        Cursor cursor = dbHelper.AvgPrice();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String breed = cursor.getString(cursor.getColumnIndex("Breed"));
                double avgPrice = cursor.getDouble(cursor.getColumnIndex("AvgPrice"));
                breedPrices.add(breed + " - Rs." + avgPrice);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return breedPrices;
    }
}
