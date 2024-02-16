package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
public class Login extends AppCompatActivity {
     public Button bn1;
     EditText edit2,edit3;
     DBHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        bn1=findViewById(R.id.bn1);
        edit2=findViewById(R.id.edit2);
        edit3=findViewById(R.id.edit3);
        db=new DBHelper(this);
        bn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edit2.getText().toString();
                String password = edit3.getText().toString();

                if (username.length() <=0 ||password.length() <=0 )
                {
                    Toast.makeText(Login.this, "Enter all data", Toast.LENGTH_SHORT).show();

                }
                else {
                    Boolean checkemailpass=db.checkemailpassword(username,password);
                    if(checkemailpass==true) {
                        Toast.makeText(Login.this, "Login Sucessfully", Toast.LENGTH_SHORT).show();
                        Intent intent=new Intent(Login.this, Third.class);
//                       // Bundle bundle = new Bundle();
//                        bundle.putString("KEY_USERNAME", username);
//                        intent.putExtras(bundle);
                        startActivity(intent);
                        finish();

                    }
                        else{
                            Toast.makeText(Login.this, "Invalid Username or Password", Toast.LENGTH_SHORT).show();


                        }
                }



            }
        });
    }

}
