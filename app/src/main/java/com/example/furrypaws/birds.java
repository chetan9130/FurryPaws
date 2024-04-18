package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class birds extends AppCompatActivity {
    RecyclerView recyclerView;
    ArrayList<byte[]> images; // Store images as byte arrays
    ArrayList<String> type1, breed, age, color1, price, owner, mono, gender1, vac2, dew1, cer1, sell;
    DBHelper dbHelper;
    PetsAdapter adapter;
    Button req;
    SearchView searchView;
    TextView not1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_birds);

        dbHelper = new DBHelper(this);
        req=findViewById(R.id.req);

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
        images = new ArrayList<>(); // Initialize the images list

        recyclerView = findViewById(R.id.recyclerview);
        adapter = new PetsAdapter(this, images,type1, breed, age, color1, price, owner, mono, gender1, vac2, dew1, cer1, sell); // Pass images list to the adapter
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        searchView = findViewById(R.id.searchview);
        not1=findViewById(R.id.not1);

        displaydata();
        req.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(birds.this,RequestForm.class);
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
            }else {
                not1.setText("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tNot Found\nYou Can Request Your Breed");
                Toast.makeText(this, "No Data Found", Toast.LENGTH_SHORT).show();
            }
        }

        adapter = new PetsAdapter(this, filteredImages, filteredType, filteredBreed, filteredAge,
                filteredColor, filteredPrice, filteredOwner, filteredMono, filteredGender,
                filteredVac, filteredDew, filteredCer, filteredSell);
        recyclerView.setAdapter(adapter);
        adapter.notifyDataSetChanged();
    }

    private void displaydata() {
        Cursor cursor = dbHelper.getbirddata();

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No Data to show", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                byte[] imageData = cursor.getBlob(cursor.getColumnIndexOrThrow("Image"));
                images.add(imageData); // Add image data to the list
               // images.add(cursor.getBlob(0));
                type1.add(cursor.getString(2));
                breed.add(cursor.getString(3));
                age.add(cursor.getString(4));
                color1.add(cursor.getString(5));
                price.add(cursor.getString(6));
                owner.add(cursor.getString(7));
                mono.add(cursor.getString(8));
                gender1.add(cursor.getString(9));
                vac2.add(cursor.getString(10));
                dew1.add(cursor.getString(11));
                cer1.add(cursor.getString(12));
                sell.add(cursor.getString(13));
            }
            adapter.notifyDataSetChanged();
        }
    }
}
