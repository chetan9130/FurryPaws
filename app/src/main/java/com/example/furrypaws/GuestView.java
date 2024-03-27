package com.example.furrypaws;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class GuestView extends AppCompatActivity {
    RecyclerView recyclerView;
    ArrayList<byte[]> images;
    ArrayList<String> type, breed, age, color, price; // Adjusted lists for necessary fields
    DBHelper dbHelper;
    GuestHolder adapter;
    Button req;
    SearchView searchView;
    TextView not1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guest_view);

        dbHelper = new DBHelper(this);
        req = findViewById(R.id.req);

        type = new ArrayList<>();
        breed = new ArrayList<>();
        age = new ArrayList<>();
        color = new ArrayList<>();
        price = new ArrayList<>();
        images = new ArrayList<>();

        recyclerView = findViewById(R.id.recyclerview);
        adapter = new GuestHolder(this, images, type, breed, age, color, price); // Adjusted adapter
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        searchView = findViewById(R.id.searchview);
        not1 = findViewById(R.id.not1);

        displaydata();
        req.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(GuestView.this, First.class);
                startActivity(i);
            }
        });
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterData(newText);
                return true;
            }
        });
    }

    private void filterData(String query) {
        ArrayList<byte[]> filteredImages = new ArrayList<>();
        ArrayList<String> filteredType = new ArrayList<>();
        ArrayList<String> filteredBreed = new ArrayList<>();
        ArrayList<String> filteredAge = new ArrayList<>();
        ArrayList<String> filteredColor = new ArrayList<>();
        ArrayList<String> filteredPrice = new ArrayList<>();


        for (int i = 0; i < type.size(); i++) {
            if (type.get(i).toLowerCase().contains(query.toLowerCase()) ||
                    breed.get(i).toLowerCase().contains(query.toLowerCase()) ||
                    age.get(i).toLowerCase().contains(query.toLowerCase()) ||
                    color.get(i).toLowerCase().contains(query.toLowerCase())) {
                filteredImages.add(images.get(i));
                filteredType.add(type.get(i));
                filteredBreed.add(breed.get(i));
                filteredAge.add(age.get(i));
                filteredColor.add(color.get(i));
                filteredPrice.add(price.get(i));

            }else{
                Toast.makeText(this, "Not Found", Toast.LENGTH_SHORT).show();
            }
        }
    }

        private void displaydata() {
            Cursor cursor = dbHelper.getguestdata();

            if (cursor.getCount() == 0) {
                Toast.makeText(this, "No Data to show", Toast.LENGTH_SHORT).show();
            } else {
                while (cursor.moveToNext()) {
                    byte[] imageData = cursor.getBlob(cursor.getColumnIndexOrThrow("Image"));
                    images.add(imageData);
                    type.add(cursor.getString(2));
                    breed.add(cursor.getString(3));
                    age.add(cursor.getString(4));
                    color.add(cursor.getString(5));
                    price.add(cursor.getString(6));
                }
                adapter.notifyDataSetChanged();
            }
        }
    }
