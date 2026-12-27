package com.example.jamal1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ArtworkDetailsActivity extends RecyclerView.Adapter<ArtworkDetailsActivity.ArtworkViewHolder> {

    private final List<Artwork> artworks;

    public ArtworkDetailsActivity(List<Artwork> artworks) {
        this.artworks = artworks;
    }

    public static class ArtworkViewHolder extends RecyclerView.ViewHolder {
        ImageView ivArtworkItem;
        TextView tvArtworkTitle;
        TextView tvArtworkDesc;

        public ArtworkViewHolder(@NonNull View itemView) {
            super(itemView);
            ivArtworkItem = itemView.findViewById(R.id.ivArtworkItem);
            tvArtworkTitle = itemView.findViewById(R.id.tvArtworkTitle);
            tvArtworkDesc = itemView.findViewById(R.id.tvArtworkDesc);
        }
    }

    @NonNull
    @Override
    public ArtworkViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_artwork_details, parent, false);
        return new ArtworkViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ArtworkViewHolder holder, int position) {
        Artwork item = artworks.get(position);
        holder.ivArtworkItem.setImageResource(item.getImageResId());
        holder.tvArtworkTitle.setText(item.getTitle());
        holder.tvArtworkDesc.setText(item.getDescription());
    }

    @Override
    public int getItemCount() {
        return artworks.size();
    }
}