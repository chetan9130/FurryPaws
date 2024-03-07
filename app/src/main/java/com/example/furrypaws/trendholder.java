package com.example.furrypaws;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

public class trendholder {
    TextView type, breed,no;

    public void trendholder(@NonNull View itemView) {
        // Assuming typeW and breedW are TextView IDs defined in the corresponding XML layout file
        type = itemView.findViewById(R.id.typeW);
        breed = itemView.findViewById(R.id.breedW);


        // Adding null checks for safety
        if (type == null) {
            throw new IllegalArgumentException("Type TextView not found in the provided itemView");
        }
        if (breed == null) {
            throw new IllegalArgumentException("Breed TextView not found in the provided itemView");
        }
    }
}
