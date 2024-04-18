package com.example.furrypaws;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class PetsAdapter extends RecyclerView.Adapter<PetsAdapter.NewViewHolder> {
    private Context context;
    private ArrayList<byte[]> images;
    private ArrayList<String> type1, breed, age, color1, price, owner, mono, gender1, vac2, dew1, cer1, sell;
    private OnContactClickListener contactClickListener;

    public interface OnContactClickListener {
        void onContactClick(String phoneNumber, String extraData);
    }

    public void setOnContactClickListener(OnContactClickListener listener) {
        this.contactClickListener = listener;
    }

    public PetsAdapter(Context context, ArrayList<byte[]> images, ArrayList<String> type1, ArrayList<String> breed, ArrayList<String> age, ArrayList<String> color1, ArrayList<String> price, ArrayList<String> owner, ArrayList<String> mono, ArrayList<String> gender1, ArrayList<String> vac2, ArrayList<String> dew1, ArrayList<String> cer1, ArrayList<String> sell) {
        this.context = context;
        this.images = images;
        this.type1 = type1;
        this.breed = breed;
        this.age = age;
        this.color1 = color1;
        this.price = price;
        this.owner = owner;
        this.mono = mono;
        this.gender1 = gender1;
        this.vac2 = vac2;
        this.dew1 = dew1;
        this.cer1 = cer1;
        this.sell = sell;
    }

    @NonNull
    @Override
    public NewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.dogdata, parent, false);
        return new NewViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull NewViewHolder holder, int position) {
        holder.type1.setText(type1.get(position));
        holder.breed.setText(breed.get(position));
        holder.age.setText(age.get(position));
        holder.color1.setText(color1.get(position));
        holder.price.setText(price.get(position));
        holder.owner.setText(owner.get(position));
        holder.mono.setText(mono.get(position)); // Set phone number
        holder.gender1.setText(gender1.get(position));
        holder.vac2.setText(vac2.get(position));
        holder.dew1.setText(dew1.get(position));
        holder.cer1.setText(cer1.get(position));
        holder.sell.setText(sell.get(position));

        if (images != null && position < images.size()) {
            byte[] imageData = images.get(position);
            if (imageData != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(imageData, 0, imageData.length);
                holder.imageView.setImageBitmap(bitmap);
            } else {
                holder.imageView.setImageResource(R.drawable.ic_launcher_background);
            }
        } else {
            holder.imageView.setImageResource(R.drawable.ic_launcher_background);
        }
    }

    @Override
    public int getItemCount() {
        return type1.size();
    }

    public class NewViewHolder extends RecyclerView.ViewHolder {
        TextView type1, breed, age, color1, price, owner, mono, gender1, vac2, dew1, cer1, sell;
        ImageView imageView;
        Button contactButton;

        public NewViewHolder(@NonNull View itemView) {
            super(itemView);
            type1 = itemView.findViewById(R.id.typeA);
            breed = itemView.findViewById(R.id.breedA);
            age = itemView.findViewById(R.id.ageA);
            color1 = itemView.findViewById(R.id.colorA);
            price = itemView.findViewById(R.id.priceA);
            owner = itemView.findViewById(R.id.ownerA);
            mono = itemView.findViewById(R.id.monoA); // Reference to the TextView displaying phone number
            gender1 = itemView.findViewById(R.id.genderA);
            vac2 = itemView.findViewById(R.id.vacciA);
            dew1 = itemView.findViewById(R.id.dewA);
            cer1 = itemView.findViewById(R.id.cerA);
            sell = itemView.findViewById(R.id.listA);
            imageView = itemView.findViewById(R.id.imgA);
            contactButton = itemView.findViewById(R.id.conbtn);

            contactButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION && contactClickListener != null) {
                        String phoneNumber = mono.getText().toString();
                        String extraData = "PhoneKey";
                        contactClickListener.onContactClick(phoneNumber, extraData);
                    }
                }
            });
        }
    }
}
