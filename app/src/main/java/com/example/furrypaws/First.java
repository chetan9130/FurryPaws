package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class First extends AppCompatActivity {
    public Button b1,b2,b3;
    public EditText edit1,edit2,edit3;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);
        b1=findViewById(R.id.b1);
        b2=findViewById(R.id.b2);
        b3=findViewById(R.id.b3);
        edit1=findViewById(R.id.edit1);
        edit2=findViewById(R.id.edit2);
        edit3=findViewById(R.id.edit3);
        db=new DBHelper(this);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String username = edit1.getText().toString();
                String email = edit2.getText().toString();
                String password = edit3.getText().toString();
                if (username.length() <=0 || email.length() <=0 ||password.length() <=0 ){
                    Toast.makeText(First.this, "Enter all data", Toast.LENGTH_SHORT).show();

               }else {
                    Boolean checkemail=db.checkemail(email);
                        if(checkemail==false){
                            Boolean insert =db.insertData(username,email,password);
                            if(insert==true){
                                Toast.makeText(First.this, "Registration Successfully", Toast.LENGTH_SHORT).show();
                                Intent intent=new Intent(First.this, Second.class);
                                startActivity(intent);
                                finish();

                            }
                            else {
                                Toast.makeText(First.this, "Registration Failed", Toast.LENGTH_SHORT).show();
                            }
                        }
                        else{
                            Toast.makeText(First.this, "User Already Exists", Toast.LENGTH_SHORT).show();
                        }

                }


            }
        });
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(First.this, Second.class);
                startActivity(intent);

            }
        });
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(First.this, GuestView.class);
                startActivity(intent);
                finish();
            }
        });
    }
}