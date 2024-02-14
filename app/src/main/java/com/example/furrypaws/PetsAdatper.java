package com.example.furrypaws;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import java.util.ArrayList;



public class PetsAdatper extends RecyclerView.Adapter<PetsAdatper.newViewHolder>  {
    Context context;
     public ArrayList type1, breed, age, color1, gender1, vac2, dew1, cer1, sell;


    public PetsAdatper(Context context ,ArrayList type1, ArrayList breed, ArrayList age, ArrayList color1, ArrayList gender1, ArrayList vac2, ArrayList dew1, ArrayList cer1, ArrayList sell) {
        this.context = context;

        this.type1 = type1;
        this.breed = breed;
        this.age = age;
        this.color1 = color1;
        this.gender1 = gender1;
        this.vac2 = vac2;
        this.dew1 = dew1;
        this.cer1 = cer1;
        this.sell = sell;
    }

    @NonNull
    @Override
    public newViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.dogdata, parent, false);
         return new newViewHolder(v);

    }

    @Override
    public void onBindViewHolder(@NonNull newViewHolder holder, int position) {


        holder.type1.setText(String.valueOf(type1.get(position)));
        holder.breed.setText(String.valueOf(breed.get(position)));
        holder.age.setText(String.valueOf(age.get(position)));
        holder.color1.setText(String.valueOf(color1.get(position)));
        holder.gender1.setText(String.valueOf(gender1.get(position)));
        holder.vac2.setText(String.valueOf(vac2.get(position)));
        holder.dew1.setText(String.valueOf(dew1.get(position)));
        holder.cer1.setText(String.valueOf(cer1.get(position)));
        holder.sell.setText(String.valueOf(sell.get(position)));

    }

    @Override
    public int getItemCount() {
        return type1.size();
    }





//    @Override
//        public Filter getFilter() {
//            return new Filter() {
//                @Override
//                protected FilterResults performFiltering(CharSequence constraint) {
//                    FilterResults results = new FilterResults();
//                    List<String> filteredList = new ArrayList<>();
//                    if (constraint == null || constraint.length() == 0) {
//                        // No constraint, return the original list
//                        filteredList.addAll(type1);
//                    } else {
//                        String filterPattern = constraint.toString().toLowerCase().trim();
//                        // Perform filtering logic here
//                        for (String item : type1) {
//                            if (item.toLowerCase().contains(filterPattern)) {
//                                filteredList.add(item);
//                            }
//                        }
//                    }
//                    results.values = filteredList;
//                    return results;
//                }
//
//                @Override
//                protected void publishResults(CharSequence constraint, FilterResults results) {
//                    // Publish the filtered results to the UI thread
//                    type1.clear();
//                    type1.addAll((List<String>) results.values);
//                    notifyDataSetChanged(); // Notify RecyclerView that data set has changed
//                }
//            };




    public class newViewHolder extends RecyclerView.ViewHolder {
        //ImageView img;
        TextView type1, breed, age, color1, gender1, vac2, dew1, cer1, sell;
        public newViewHolder(@NonNull View itemView) {
            super(itemView);
            type1 = itemView.findViewById(R.id.typeA);
            breed = itemView.findViewById(R.id.breedA);
            age = itemView.findViewById(R.id.ageA);
            color1 = itemView.findViewById(R.id.colorA);
            gender1 = itemView.findViewById(R.id.genderA);
            vac2 = itemView.findViewById(R.id.vacciA);
            dew1 = itemView.findViewById(R.id.dewA);
            cer1 = itemView.findViewById(R.id.cerA);
            sell = itemView.findViewById(R.id.listA);
        }

    }

}

