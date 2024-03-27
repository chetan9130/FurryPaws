package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

public class Third extends AppCompatActivity {
    ImageButton imageButton,imageButton2,imageButton3,acc1;
    Button vets,bn1,bn2,bn3;
    //TextView tv1;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);
        imageButton=findViewById(R.id.imageButton);
        imageButton2=findViewById(R.id.imageButton2);
        imageButton3=findViewById(R.id.imageButton3);
        //imageButton4=findViewById(R.id.imageButton4);
        bn1=findViewById(R.id.bn1);
        bn2=findViewById(R.id.bn2);
        bn3=findViewById(R.id.bn3);
        vets=findViewById(R.id.vets);
        acc1=findViewById(R.id.acc1);
        dbHelper=new DBHelper(this);






        imageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Third.this, dog.class);

                startActivity(i);

            }
        });
        imageButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Third.this, cat.class);
                startActivity(i);
            }
        });
        imageButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Third.this, birds.class);
                startActivity(i);
            }
        });
        vets.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(Third.this,Vets.class);
                startActivity(i);
            }
        });

        bn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Third.this, trending.class);
                startActivity(i);
            }
        });
        bn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Third.this, marketrate.class);
                startActivity(i);
            }
        });
        bn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Third.this, ExpertAdvice.class);
                startActivity(i);
            }
        });

        acc1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i=new Intent(Third.this, Account.class);
                String username = getIntent().getStringExtra("KEY_USERNAME");
                i.putExtra("KEY_USERNAME", username);
                startActivity(i);
                //String str=getIntent().getStringExtra("username");


            }
        });

    }
}