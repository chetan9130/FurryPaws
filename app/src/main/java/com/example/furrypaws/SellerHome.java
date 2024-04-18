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

public class SellerHome extends AppCompatActivity {
    Button bn1,bn2,sreq,tr,mr,exp,aboutus;
    ImageButton acc1,call,email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_home);
        bn1=findViewById(R.id.bn1);
        bn2=findViewById(R.id.bn2);
        exp=findViewById(R.id.exp);
        acc1=findViewById(R.id.acc1);
        tr=findViewById(R.id.trend);
        mr=findViewById(R.id.market);
        sreq=findViewById(R.id.sreq);
        aboutus=findViewById(R.id.aboutus);
        email=findViewById(R.id.email);
        call=findViewById(R.id.call);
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
                String username = getIntent().getStringExtra("KEY_USERNAME");
                i.putExtra("KEY_USERNAME", username);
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