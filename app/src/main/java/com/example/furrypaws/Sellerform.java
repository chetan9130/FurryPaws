package com.example.furrypaws;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;

import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import android.widget.Toast;





import java.io.ByteArrayOutputStream;
import java.io.IOException;


public class Sellerform extends AppCompatActivity {

public final int Gallery_Req = 10000;
    EditText edit1, edit2, edit3,edit4,edit5,edit6;
    RadioGroup rbg1, rbg2, rbg3, rbg4, rbg5, rbg6;
    RadioButton type1, type2, type3, gender1, gender2, vc1, vc2, dw1, dw2, cr1, cr2, sell, adopt;
    Button btnp1,btnp2,upimg1;
    //SQLiteDatabase sqLiteDatabase;
    ByteArrayOutputStream byteArrayOutputStream;
    byte[] imageInByte;
    //int i=0;

    DBHelper db;
    public ImageView img1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sellerform);
        byteArrayOutputStream = new ByteArrayOutputStream();


        edit1 = findViewById(R.id.edit1);
        edit2 = findViewById(R.id.edit2);
        edit3 = findViewById(R.id.edit3);
        edit4 = findViewById(R.id.edit4);
        edit5 = findViewById(R.id.edit5);
        edit6 = findViewById(R.id.edit6);
        btnp1 = findViewById(R.id.btnp1);
        btnp2 = findViewById(R.id.btnp2);
        rbg1 = findViewById(R.id.rbg1);
        rbg2 = findViewById(R.id.rbg2);
        rbg3 = findViewById(R.id.rbg3);
        rbg4 = findViewById(R.id.rbg4);
        rbg5 = findViewById(R.id.rbg5);
        rbg6 = findViewById(R.id.rbg6);
       db = new DBHelper(this);
        type1 = findViewById(R.id.type1);
        type2 = findViewById(R.id.type2);
        type3 = findViewById(R.id.type3);
        gender1 = findViewById(R.id.gender1);
        gender2 = findViewById(R.id.gender2);
        vc1 = findViewById(R.id.vc1);
        vc2 = findViewById(R.id.vc2);
        dw1 = findViewById(R.id.dw1);
        dw2 = findViewById(R.id.dw2);
        cr1 = findViewById(R.id.cr1);
        cr2 = findViewById(R.id.cr2);
        sell = findViewById(R.id.sell);
        adopt = findViewById(R.id.adopt);
       upimg1=findViewById(R.id.upimg1);
        img1=findViewById(R.id.img1);
        upimg1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iGallery=new Intent(Intent.ACTION_PICK);
                iGallery.setType("image/*");
                iGallery.setData(MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                startActivityForResult(iGallery,Gallery_Req);

            }
        });

        btnp2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Sellerform.this,SellerHome.class);
                startActivity(i);
            }
        });


        btnp1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int ID1 = rbg1.getCheckedRadioButtonId();
                  int ID2 = rbg2.getCheckedRadioButtonId();
                  int ID3 = rbg3.getCheckedRadioButtonId();
                  int ID4 = rbg4.getCheckedRadioButtonId();
                 int ID5 = rbg5.getCheckedRadioButtonId();
                 int ID6 = rbg6.getCheckedRadioButtonId();



                byte[] imageinByte1=imageInByte;
                String Type1 = type1.getText().toString();
                String Type2 = type2.getText().toString();
                String Type3 = type3.getText().toString();
                String breed = edit1.getText().toString();
                String age = edit2.getText().toString();
                String color = edit3.getText().toString();
                String price = edit4.getText().toString();
                String owner = edit5.getText().toString();
                String mono = edit6.getText().toString();
                String male = gender1.getText().toString();
                String female = gender2.getText().toString();
                String vacc1 = vc1.getText().toString();
                String vacc2 = vc2.getText().toString();
                String dew1 = dw1.getText().toString();
                String dew2 = dw2.getText().toString();
                String cer1 = cr1.getText().toString();
                String cer2 = cr2.getText().toString();
                String sell1 = sell.getText().toString();
                String adopt1 = adopt.getText().toString();


                Boolean insert = db.insertData(imageInByte,Type1 ,breed, age, color,price,owner,mono, male, vacc1, dew1, cer1,sell1);
                 if (insert) {
                Toast.makeText(Sellerform.this, "Post Created", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Sellerform.this, SellerHome.class);
                startActivity(intent);

                 }
                 else{Toast.makeText(Sellerform.this, "Please Enter All Data", Toast.LENGTH_SHORT).show();

                 }

            }
        });


    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == Gallery_Req && resultCode == RESULT_OK) {
            Bitmap imageBitmap = null;
            try {
                imageBitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), data.getData());
                img1.setImageBitmap(imageBitmap);
                // Convert bitmap to byte array
                imageBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                imageInByte = byteArrayOutputStream.toByteArray();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void checkedButton(View v) {
        int ID1 = rbg1.getCheckedRadioButtonId();
        int ID2 = rbg2.getCheckedRadioButtonId();
        int ID3 = rbg3.getCheckedRadioButtonId();
        int ID4 = rbg4.getCheckedRadioButtonId();
        int ID5 = rbg5.getCheckedRadioButtonId();
        int ID6 = rbg6.getCheckedRadioButtonId();
        type1 = findViewById(ID1);
        type2 = findViewById(ID1);
        type3 = findViewById(ID1);
        gender1 = findViewById(ID2);
        gender2 = findViewById(ID2);
        vc1 = findViewById(ID3);
        vc2 = findViewById(ID3);
        dw1 = findViewById(ID4);
        dw2 = findViewById(ID4);
        cr1 = findViewById(ID5);
        cr2 = findViewById(ID5);
        sell = findViewById(ID6);
        adopt = findViewById(ID6);

        //String s = type1.getText().toString();

        //Toast.makeText(this,"Type1:"+s,Toast.LENGTH_LONG).show();*/


    }
}



