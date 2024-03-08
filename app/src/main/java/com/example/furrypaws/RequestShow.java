package com.example.furrypaws;

import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RequestShow extends AppCompatActivity {
    RecyclerView rc1;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_show);

        rc1 = findViewById(R.id.rc1);
        rc1.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DBHelper(this);

        // Fetch request data from the database
        Cursor cursor = dbHelper.getRequestData();
        List<String> requestList = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                String type = cursor.getString(cursor.getColumnIndex("Type"));
                String breed = cursor.getString(cursor.getColumnIndex("Breed"));
                String contact = cursor.getString(cursor.getColumnIndex("Contact"));
                // Add request details to the list
                requestList.add("Type: " + type + ", Breed: " + breed + ", Contact: " + contact);
            } while (cursor.moveToNext());
        }

        // Set up RecyclerView adapter
        RequestAdapter adapter = new RequestAdapter(requestList);
        rc1.setAdapter(adapter);
    }
}
