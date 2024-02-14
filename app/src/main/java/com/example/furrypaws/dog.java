package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.SearchView;
import android.widget.Toast;


import java.util.ArrayList;

public class dog extends AppCompatActivity {
    RecyclerView recyclerView;
    ArrayList<String> type1, breed, age, color1, gender1, vac2, dew1, cer1, sell;
    DBHelper dbHelper;
    PetsAdatper adapter;
    SearchView searchView;
   // Bitmap img;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dog);
        searchView = findViewById(R.id.searchview);
        searchView.clearFocus();
        dbHelper = new DBHelper(this);
        type1 = new ArrayList<>();
        breed = new ArrayList<>();
        age = new ArrayList<>();
        color1 = new ArrayList<>();
        gender1 = new ArrayList<>();
        vac2 = new ArrayList<>();
        dew1 = new ArrayList<>();
        cer1 = new ArrayList<>();
        sell = new ArrayList<>();
        recyclerView = findViewById(R.id.recyclerview);
        adapter = new PetsAdatper(this,type1, breed, age, color1, gender1, vac2, dew1, cer1, sell);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        displaydata();
//        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
//            @Override
//            public boolean onQueryTextSubmit(String query) {
//                return false;
//            }
//
//            @Override
//            public boolean onQueryTextChange(String newText) {
//
//                return true;
//            }
//        });
    }






    public void displaydata() {


            Cursor cursor = dbHelper.getdata();

            if (cursor.getCount() == 0) {
                Toast.makeText(this, "No Data to show", Toast.LENGTH_SHORT).show();
            } else {

                while (cursor.moveToNext()) {

                    type1.add(cursor.getString(1));
                    breed.add(cursor.getString(2));
                    age.add(cursor.getString(3));
                    color1.add(cursor.getString(4));
                    gender1.add(cursor.getString(5));
                    vac2.add(cursor.getString(6));
                    dew1.add(cursor.getString(7));
                    cer1.add(cursor.getString(8));
                    sell.add(cursor.getString(9));
//                    byte[] imageData = cursor.getBlob(cursor.getColumnIndexOrThrow("Image"));
//                    // Convert byte array to Bitmap
//                    Bitmap bitmap = BitmapFactory.decodeByteArray(imageData, 0, imageData.length);
//                    // Set the Bitmap to your PetsAdapter
//                    img = bitmap;

                }

                // Notify the adapter that data set has changed
                // adapter.notifyDataSetChanged();
            }
        }
    }




