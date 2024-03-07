package com.example.furrypaws;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SellerView extends AppCompatActivity {
    RecyclerView recyclerView;
    ArrayList<byte[]> images;
    ArrayList<String> type1, breed, age, color1, price, owner, mono, gender1, vac2, dew1, cer1, sell;
    DBHelper dbHelper;
    PetsAdapter adapter;
    SearchView searchView;
  TextView not1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_view);
        dbHelper = new DBHelper(this);

        // Initialize arrays
        initializeArrays();

        recyclerView = findViewById(R.id.recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PetsAdapter(this, images, type1, breed, age, color1, price, owner, mono, gender1, vac2, dew1, cer1, sell);
        recyclerView.setAdapter(adapter);
       not1=findViewById(R.id.not1);
        searchView = findViewById(R.id.searchview);

        // Set up search functionality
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

        // Load data from the database
        displayData();
    }

    private void initializeArrays() {
        images = new ArrayList<>();
        type1 = new ArrayList<>();
        breed = new ArrayList<>();
        age = new ArrayList<>();
        color1 = new ArrayList<>();
        price = new ArrayList<>();
        owner = new ArrayList<>();
        mono = new ArrayList<>();
        gender1 = new ArrayList<>();
        vac2 = new ArrayList<>();
        dew1 = new ArrayList<>();
        cer1 = new ArrayList<>();
        sell = new ArrayList<>();
    }

    private void filterData(String query) {
        ArrayList<byte[]> filteredImages = new ArrayList<>();
        ArrayList<String> filteredType = new ArrayList<>();
        ArrayList<String> filteredBreed = new ArrayList<>();
        ArrayList<String> filteredAge = new ArrayList<>();
        ArrayList<String> filteredColor = new ArrayList<>();
        ArrayList<String> filteredPrice = new ArrayList<>();
        ArrayList<String> filteredOwner = new ArrayList<>();
        ArrayList<String> filteredMono = new ArrayList<>();
        ArrayList<String> filteredGender = new ArrayList<>();
        ArrayList<String> filteredVac = new ArrayList<>();
        ArrayList<String> filteredDew = new ArrayList<>();
        ArrayList<String> filteredCer = new ArrayList<>();
        ArrayList<String> filteredSell = new ArrayList<>();

        for (int i = 0; i < type1.size(); i++) {
            if (type1.get(i).toLowerCase().contains(query.toLowerCase()) ||
                    breed.get(i).toLowerCase().contains(query.toLowerCase()) ||
                    age.get(i).toLowerCase().contains(query.toLowerCase()) ||
                    color1.get(i).toLowerCase().contains(query.toLowerCase())) {
                filteredImages.add(images.get(i));
                filteredType.add(type1.get(i));
                filteredBreed.add(breed.get(i));
                filteredAge.add(age.get(i));
                filteredColor.add(color1.get(i));
                filteredPrice.add(price.get(i));
                filteredOwner.add(owner.get(i));
                filteredMono.add(mono.get(i));
                filteredGender.add(gender1.get(i));
                filteredVac.add(vac2.get(i));
                filteredDew.add(dew1.get(i));
                filteredCer.add(cer1.get(i));
                filteredSell.add(sell.get(i));
           }else{
               not1.setText("Not Found");
                Toast.makeText(this, "Not Found", Toast.LENGTH_SHORT).show();
            }

        }

        adapter = new PetsAdapter(this, filteredImages, filteredType, filteredBreed, filteredAge,
                filteredColor, filteredPrice, filteredOwner, filteredMono, filteredGender,
                filteredVac, filteredDew, filteredCer, filteredSell);
        recyclerView.setAdapter(adapter);
        adapter.notifyDataSetChanged();
    }

    private void displayData() {
        Cursor cursor = dbHelper.getalldata();

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No Data to show", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                byte[] imageData = cursor.getBlob(cursor.getColumnIndexOrThrow("Image"));
               // Bitmap bitmap = BitmapFactory.decodeByteArray(imageData, 0, imageData.length);

                images.add(imageData);
                type1.add(cursor.getString(1));
                breed.add(cursor.getString(2));
                age.add(cursor.getString(3));
                color1.add(cursor.getString(4));
                price.add(cursor.getString(5));
                owner.add(cursor.getString(6));
                mono.add(cursor.getString(7));
                gender1.add(cursor.getString(8));
                vac2.add(cursor.getString(9));
                dew1.add(cursor.getString(10));
                cer1.add(cursor.getString(11));
                sell.add(cursor.getString(12));
            }
            adapter.notifyDataSetChanged();
        }
    }
}
