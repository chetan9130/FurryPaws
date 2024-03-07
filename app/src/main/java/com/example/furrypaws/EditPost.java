package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class EditPost extends AppCompatActivity {
    EditText editType, editBreed, editAge, editColor, editPrice, editOwner, editPhoneNo;
    Button btnUpdate;
    DBHelper dbHelper;
    String postId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_post);

        // Initialize views
        editType = findViewById(R.id.type1);
        editBreed = findViewById(R.id.edit1);
        editAge = findViewById(R.id.edit2);
        editColor = findViewById(R.id.edit3);
        editPrice = findViewById(R.id.edit4);
        editOwner = findViewById(R.id.edit5);
        editPhoneNo = findViewById(R.id.edit6);
        btnUpdate = findViewById(R.id.up1);

        // Initialize DBHelper
        dbHelper = new DBHelper(this);

        // Retrieve post ID from Intent
        postId = getIntent().getStringExtra("POST_ID");

        // Fetch post details from the database
        fetchPostDetails();

        // Update button click listener
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get updated post details
                String type = editType.getText().toString();
                String breed = editBreed.getText().toString();
                String age = editAge.getText().toString();
                String color = editColor.getText().toString();
                String price = editPrice.getText().toString();
                String owner = editOwner.getText().toString();
                String phoneNo = editPhoneNo.getText().toString();

                // Update post in the database
                boolean isUpdated = dbHelper.updatePost(type, breed, age, color, price, owner, phoneNo);
                if (isUpdated) {
                    Toast.makeText(EditPost.this, "Post updated successfully", Toast.LENGTH_SHORT).show();
                    // Redirect to the previous activity or wherever you want
                    finish();
                } else {
                    Toast.makeText(EditPost.this, "Failed to update post", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void fetchPostDetails() {
        // Fetch post details from the database based on postId
        // You need to implement this method in your DBHelper class
        // It should retrieve the post details corresponding to the given postId
        // and populate the EditText fields with the retrieved details
    }
}
