package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class Account extends AppCompatActivity {
    Button bn1,logout;
    TextView email;






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);
        bn1=findViewById(R.id.bn1);
        logout=findViewById(R.id.logout);

        email=findViewById(R.id.email);
        Intent intent = getIntent();
        if (intent != null) {
            String e = intent.getStringExtra("KEY_USERNAME");
            if (e != null) {
                email.setText(e);
            }
        }

       bn1.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {


               Intent i=new Intent(Account.this, SellerHome.class);
               String username=email.getText().toString();
               Bundle bundle = new Bundle();
               bundle.putString("KEY_USERNAME", username);
               intent.putExtras(bundle);
               startActivity(i);
           }
       });
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Account.this, Second.class);
                startActivity(i);
            }
        });







    }
}