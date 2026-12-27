package com.example.affirmations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.ViewHolder> {
    private final List<Affirmation> affirmations;

    public AffirmationAdapter(List<Affirmation> affirmations) {
        this.affirmations = affirmations;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView imageView;
        final TextView textView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.item_image);
            textView = itemView.findViewById(R.id.item_text);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Affirmation affirmation = affirmations.get(position);
        holder.imageView.setImageResource(affirmation.getImageResourceId());
        holder.textView.setText(affirmation.getStringResourceId());
        holder.imageView.setContentDescription(
                holder.itemView.getContext().getString(affirmation.getStringResourceId()));
    }

    @Override
    public int getItemCount() {
        return affirmations.size();
    }
}
