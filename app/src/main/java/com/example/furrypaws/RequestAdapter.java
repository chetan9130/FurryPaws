package com.example.furrypaws;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.ViewHolder> {
    private List<String> requests;

    public RequestAdapter(List<String> requests) {
        this.requests = requests;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.reqcard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String request = requests.get(position);
        // Split the request string to get its components
        String[] parts = request.split(", ");
        String type = parts[0].substring(parts[0].indexOf(": ") + 2);
        String breed = parts[1].substring(parts[1].indexOf(": ") + 2);
        String contact = parts[2].substring(parts[2].indexOf(": ") + 2);

        // Set text to TextViews
        holder.typeTextView.setText("Type: " + type);
        holder.breedTextView.setText("Breed: " + breed);
        holder.contactTextView.setText("Contact: " + contact);
    }

    @Override
    public int getItemCount() {
        return requests.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView typeTextView, breedTextView, contactTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            typeTextView = itemView.findViewById(R.id.typeR);
            breedTextView = itemView.findViewById(R.id.breedR);
            contactTextView = itemView.findViewById(R.id.contactR);
        }
    }
}
