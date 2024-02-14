package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

public class SellerHome extends AppCompatActivity {
    Button bn1;
    ImageButton acc1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_home);
        bn1=findViewById(R.id.bn1);
        acc1=findViewById(R.id.acc1);
        bn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(SellerHome.this, Sellerform.class);
                startActivity(i);
            }
        });
        acc1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i=new Intent(SellerHome.this, SellerAccount.class);
                startActivity(i);
                //String str=getIntent().getStringExtra("username");


            }
        });



    }
}