package com.example.furrypaws;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SellerAdapter extends RecyclerView.Adapter<SellerAdapter.NewViewHolder> {
    private Context context;
    private ArrayList<byte[]> images;
    private ArrayList<String> type1, breed, age, color1, price, owner, mono, gender1, vac2, dew1, cer1, sell;
    private DBHelper dbHelper;

    public SellerAdapter(Context context, ArrayList<byte[]> images, ArrayList<String> type1, ArrayList<String> breed, ArrayList<String> age, ArrayList<String> color1, ArrayList<String> price, ArrayList<String> owner, ArrayList<String> mono, ArrayList<String> gender1, ArrayList<String> vac2, ArrayList<String> dew1, ArrayList<String> cer1, ArrayList<String> sell, DBHelper dbHelper) {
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
        this.dbHelper = dbHelper;
    }

    @NonNull
    @Override
    public NewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.sellerdata, parent, false);
        return new NewViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull NewViewHolder holder, int position) {
        // Log position for debugging
        Log.d("SellerAdapter", "onBindViewHolder: position = " + position);

        holder.type1.setText(type1.get(position));
        holder.breed.setText(breed.get(position));
        holder.age.setText(age.get(position));
        holder.color1.setText(color1.get(position));
        holder.price.setText(price.get(position));
        holder.owner.setText(owner.get(position));
        holder.mono.setText(mono.get(position));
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

        holder.editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openEditDialog(position);
            }
        });
        holder.delButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDeleteDialog(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return type1.size();
    }

    public interface OnEditClickListener {
        void onEditClick(int position);
    }

    public static class NewViewHolder extends RecyclerView.ViewHolder {
        TextView type1, breed, age, color1, price, owner, mono, gender1, vac2, dew1, cer1, sell;
        ImageView imageView;
        Button editButton, delButton;

        public NewViewHolder(@NonNull View itemView) {
            super(itemView);
            type1 = itemView.findViewById(R.id.typeA);
            breed = itemView.findViewById(R.id.breedA);
            age = itemView.findViewById(R.id.ageA);
            color1 = itemView.findViewById(R.id.colorA);
            price = itemView.findViewById(R.id.priceA);
            owner = itemView.findViewById(R.id.ownerA);
            mono = itemView.findViewById(R.id.monoA);
            gender1 = itemView.findViewById(R.id.genderA);
            vac2 = itemView.findViewById(R.id.vacciA);
            dew1 = itemView.findViewById(R.id.dewA);
            cer1 = itemView.findViewById(R.id.cerA);
            sell = itemView.findViewById(R.id.listA);
            imageView = itemView.findViewById(R.id.imgA);
            editButton = itemView.findViewById(R.id.editButton);
            delButton = itemView.findViewById(R.id.delButton);

        }
    }

    private void openEditDialog(int position) {

        Log.d("SellerAdapter", "openEditDialog: position = " + position);

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater inflater = LayoutInflater.from(context);
        View dialogView = inflater.inflate(R.layout.activity_edit_post, null);
        builder.setView(dialogView);

        EditText priceEditText = dialogView.findViewById(R.id.editPrice);
        EditText monoEditText = dialogView.findViewById(R.id.editMono);
        EditText vaccEditText = dialogView.findViewById(R.id.editVaccination);
        EditText dewEditText = dialogView.findViewById(R.id.editDeworming);
        EditText cerEditText = dialogView.findViewById(R.id.editCertificate);
        EditText sellEditText = dialogView.findViewById(R.id.editList);
        Button updateButton = dialogView.findViewById(R.id.buttonUpdate);
        Button cancelButton = dialogView.findViewById(R.id.cancelUpdate);

        String currentPrice = price.get(position);
        String currentMono = mono.get(position);
        String currentVacc = vac2.get(position);
        String currentDew = dew1.get(position);
        String currentCer = cer1.get(position);
        String currentSell = sell.get(position);

        priceEditText.setText(currentPrice);
        monoEditText.setText(currentMono);
        vaccEditText.setText(currentVacc);
        dewEditText.setText(currentDew);
        cerEditText.setText(currentCer);
        sellEditText.setText(currentSell);

        AlertDialog dialog = builder.create();
        dialog.show();

        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Log the position when update button is clicked
                Log.d("SellerAdapter", "Update button clicked for position: " + position);

                int adapterPosition = position;
                if (adapterPosition == RecyclerView.NO_POSITION) {
                    return;
                }

                boolean isUpdated = dbHelper.updatePost(adapterPosition,
                        priceEditText.getText().toString(),
                        monoEditText.getText().toString(),
                        vaccEditText.getText().toString(),
                        dewEditText.getText().toString(),
                        cerEditText.getText().toString(),
                        sellEditText.getText().toString());

                if (isUpdated) {
                    Toast.makeText(context, "Pet details updated successfully", Toast.LENGTH_SHORT).show();
                    // Update the data at the correct position in the lists
                    price.set(adapterPosition, priceEditText.getText().toString());
                    mono.set(adapterPosition, monoEditText.getText().toString());
                    vac2.set(adapterPosition, vaccEditText.getText().toString());
                    dew1.set(adapterPosition, dewEditText.getText().toString());
                    cer1.set(adapterPosition, cerEditText.getText().toString());
                    sell.set(adapterPosition, sellEditText.getText().toString());
                    boolean atUpdated = dbHelper.updatePost(adapterPosition,
                            priceEditText.getText().toString(),
                            monoEditText.getText().toString(),
                            vaccEditText.getText().toString(),
                            dewEditText.getText().toString(),
                            cerEditText.getText().toString(),
                            sellEditText.getText().toString());
                    notifyDataSetChanged();
                    dialog.dismiss();
                } else {
                    Toast.makeText(context, "Failed to update pet details", Toast.LENGTH_SHORT).show();
                }
            }
        });

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }

    private void openDeleteDialog(int position) {
        // Log the position when opening the delete dialog
        Log.d("SellerAdapter", "openDeleteDialog: position = " + position);

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Confirm Deletion");
        builder.setMessage("Are you sure you want to delete this pet?");
        builder.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                boolean isDeleted = dbHelper.deletePost(position +1);
                if (isDeleted) {
                    Toast.makeText(context, "Pet deleted successfully", Toast.LENGTH_SHORT).show();
                    // Remove the item from all lists
                    type1.remove(position);
                    breed.remove(position);
                    age.remove(position);
                    color1.remove(position);
                    price.remove(position);
                    owner.remove(position);
                    mono.remove(position);
                    gender1.remove(position);
                    vac2.remove(position);
                    dew1.remove(position);
                    cer1.remove(position);
                    sell.remove(position);
                    // Remove the corresponding image
                    if (images != null && position < images.size()) {
                        images.remove(position);
                    }
                    notifyDataSetChanged();
                } else {
                    Toast.makeText(context, "Failed to delete pet", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Cancel", null);
        AlertDialog dialog = builder.create();
        dialog.show();
    }
}
