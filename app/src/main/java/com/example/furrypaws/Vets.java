package com.example.furrypaws;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class Vets extends AppCompatActivity {
    RecyclerView recyclerView;
   // Adapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vets);
        recyclerView=findViewById(R.id.rc1);
       //adapter=new Adapter(vetinfo);

        List<vetinfo> items=new ArrayList<vetinfo>();
        items.add(new vetinfo("Dr.Rushikesh","Dhule,Maharastra","9130731260"));
        items.add(new vetinfo("Dr.Chetan","Dhule,Maharastra","9874561230"));
       items.add(new vetinfo("Dr.Ghansham","Dhule,Maharastra","7894561230"));
        items.add(new vetinfo("Dr.Sarthak","Dhule,Maharastra","7418529630"));
      items.add(new vetinfo("Dr.Kunal","Dhule,Maharastra","9875612300"));
       items.add(new vetinfo("Dr.Jayesh","Dhule,Maharastra","8527419630"));
       items.add(new vetinfo("Dr.Pratik","Dhule,Maharastra","9638527410"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        recyclerView.setAdapter(new Adapter(getApplicationContext(),items));
    }


}