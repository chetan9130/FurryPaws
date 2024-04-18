package com.example.furrypaws;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

public class Third extends AppCompatActivity {
    ImageButton imageButton,imageButton2,imageButton3,acc1;
    Button vets,bn1,bn2,bn3,aboutus;
    //TextView tv1;
    ImageButton call,email;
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
        aboutus=findViewById(R.id.aboutus);
        call=findViewById(R.id.call);
        email=findViewById(R.id.email);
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
        aboutus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create and show a dialog box with application information
                showAboutUsDialog();
            }
        });
        call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Intent.ACTION_DIAL);
                i.setData(Uri.parse("tel: +91 9767380225"));
                startActivity(i);
            }
        });
        email.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Intent.ACTION_SEND);
                i.setType("message/rfc822");
                i.putExtra(Intent.EXTRA_EMAIL, new String[]{"furry.paws.app@gmail.com"});
                startActivity(i);
            }
        });


    }
    private void showAboutUsDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("About Furry Paws")
                .setMessage("Furry Paws is a pet care application that provides various services for pet owners. It allows users to access information on dogs, cats, birds, find veterinarians, get expert advice, and more.")
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        // OK button clicked, dismiss the dialog
                        dialog.dismiss();
                    }
                })
                .setIcon(android.R.drawable.ic_dialog_email)
                .show();
    }
}