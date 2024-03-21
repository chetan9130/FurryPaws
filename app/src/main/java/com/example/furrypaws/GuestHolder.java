package com.example.furrypaws;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class GuestHolder extends RecyclerView.Adapter<GuestHolder.PetsViewHolder> {
    Context context;
    ArrayList<byte[]> images;
    ArrayList<String> type, breed, age, color, price;

    public GuestHolder(Context context, ArrayList<byte[]> images, ArrayList<String> type, ArrayList<String> breed, ArrayList<String> age, ArrayList<String> color, ArrayList<String> price) {
        this.context = context;
        this.images = images;
        this.type = type;
        this.breed = breed;
        this.age = age;
        this.color = color;
        this.price = price;
    }

    @NonNull
    @Override
    public PetsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.guestdata, parent, false);
        return new PetsViewHolder(view);
    }



    @Override
    public void onBindViewHolder(@NonNull PetsViewHolder holder, int position) {
        holder.typeText.setText(type.get(position));
        holder.breedText.setText(breed.get(position));
        holder.ageText.setText(age.get(position));
        holder.colorText.setText(color.get(position));
        holder.priceText.setText(price.get(position));

        byte[] img = images.get(position);
        Bitmap bitmap = BitmapFactory.decodeByteArray(img, 0, img.length);
        holder.petImage.setImageBitmap(bitmap);
    }

    @Override
    public int getItemCount() {
        return type.size();
    }

    public static class PetsViewHolder extends RecyclerView.ViewHolder {
        ImageView petImage;
        TextView typeText, breedText, ageText, colorText, priceText;

        public PetsViewHolder(@NonNull View itemView) {
            super(itemView);
            petImage = itemView.findViewById(R.id.imgA);
            typeText = itemView.findViewById(R.id.typeA);
            breedText = itemView.findViewById(R.id.breedA);
            ageText = itemView.findViewById(R.id.ageA);
            colorText = itemView.findViewById(R.id.colorA);
            priceText = itemView.findViewById(R.id.priceA);
        }
    }
}
