package com.example.furrypaws;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RequestForm extends AppCompatActivity {

    EditText edit1, edit2;
    RadioGroup rbg1;
    RadioButton type1, type2, type3;
    Button btnp1;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_form);

        edit1 = findViewById(R.id.edit1);
        edit2 = findViewById(R.id.edit2);
        btnp1 = findViewById(R.id.btnp1);
        rbg1 = findViewById(R.id.rbg1);

        db = new DBHelper(this);
        type1 = findViewById(R.id.type1);
        type2 = findViewById(R.id.type2);
        type3 = findViewById(R.id.type3);

        btnp1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int ID1 = rbg1.getCheckedRadioButtonId();

                String Type1 = type1.getText().toString();
                String Type2 = type2.getText().toString();
                String Type3 = type3.getText().toString();

                String breed = edit1.getText().toString();
                String con = edit2.getText().toString();

                if (!breed.isEmpty() && !con.isEmpty()) {
                    boolean insert = db.insertrData(Type1, breed, con);
                    if (insert) {
                        Toast.makeText(RequestForm.this, "Request Sent", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(RequestForm.this, Third.class);
                        startActivity(intent);
                    } else {
                        Toast.makeText(RequestForm.this, "Failed to send request", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(RequestForm.this, "Please Enter All Data", Toast.LENGTH_SHORT).show();
                }
            }

        });
    }
    public void checkedButton(View v) {
        int ID1 = rbg1.getCheckedRadioButtonId();

        type1 = findViewById(ID1);
        type2 = findViewById(ID1);
        type3 = findViewById(ID1);



        //String s = type1.getText().toString();

        //Toast.makeText(this,"Type1:"+s,Toast.LENGTH_LONG).show();*/


    }
}
