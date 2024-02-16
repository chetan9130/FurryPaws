package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class marketrate extends AppCompatActivity {
    ListView lv1;
    String[] data = {"Labrador-Rs.10,000 ", "German-Rs.12,000", "Rottwieler-Rs.15,000"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_marketrate);

        lv1 = findViewById(R.id.lv1);




        // Create an ArrayAdapter to bind the data to the ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, data);


        lv1.setAdapter(adapter);
    }
}
