package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

public class SellerHome extends AppCompatActivity {
    Button bn1,bn2,bn3,sreq,tr,mr,exp;
    ImageButton acc1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_home);
        bn1=findViewById(R.id.bn1);
        bn2=findViewById(R.id.bn2);
        bn3=findViewById(R.id.bn3);
        exp=findViewById(R.id.exp);
        acc1=findViewById(R.id.acc1);
        tr=findViewById(R.id.trend);
        mr=findViewById(R.id.market);
        sreq=findViewById(R.id.sreq);
        bn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(SellerHome.this, Sellerform.class);
                startActivity(i);
            }
        });
        bn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(SellerHome.this,SellerView.class);
                startActivity(i);

            }
        });
        exp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(SellerHome.this,ExpertAdvice.class);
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
tr.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent i=new Intent(SellerHome.this,trending.class);
        startActivity(i);
    }
});
        mr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(SellerHome.this,marketrate.class);
                startActivity(i);
            }
        });
sreq.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent i=new Intent(SellerHome.this,RequestShow.class);
        startActivity(i);
    }
});

    }
}