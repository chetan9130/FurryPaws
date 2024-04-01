//package com.example.furrypaws;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.EditText;
//import android.widget.Toast;
//import androidx.appcompat.app.AppCompatActivity;
//
//public class EditPost extends AppCompatActivity {
//    EditText editPrice, editMono, editVacc1, editDew1, editSell1;
//    int id;
//    DBHelper dbHelper;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_edit_post);
//
//        editPrice = findViewById(R.id.editPrice);
//        editMono = findViewById(R.id.editMono);
//        editVacc1 = findViewById(R.id.editVaccination);
//        editDew1 = findViewById(R.id.editDeworming);
//        editSell1 = findViewById(R.id.editList);
//
//        Intent intent = getIntent();
//        id = intent.getIntExtra("id", -1);
//        if (id == -1) {
//            Toast.makeText(this, "ID is not provided", Toast.LENGTH_SHORT).show();
//            finish();
//        }
//
//        dbHelper = new DBHelper(this);
//        // Retrieve data based on the id from the database and populate the EditText fields
//    }
//
//    public void updateData(View view) {
//        String updatedPrice = editPrice.getText().toString();
//        String updatedMono = editMono.getText().toString();
//        String updatedVacc1 = editVacc1.getText().toString();
//        String updatedDew1 = editDew1.getText().toString();
//        String updatedSell1 = editSell1.getText().toString();
//
//        boolean isSuccess = dbHelper.updatePost(id, updatedPrice, updatedMono, updatedVacc1, updatedDew1, null, updatedSell1);
//        if (isSuccess) {
//            Toast.makeText(this, "Data updated successfully", Toast.LENGTH_SHORT).show();
//            setResult(RESULT_OK);
//            finish();
//        } else {
//            Toast.makeText(this, "Failed to update data", Toast.LENGTH_SHORT).show();
//        }
//    }
//}
