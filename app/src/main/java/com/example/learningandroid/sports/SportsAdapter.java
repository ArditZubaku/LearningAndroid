package com.example.learningandroid.sports;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.learningandroid.R;

import java.util.List;

public class SportsAdapter extends RecyclerView.Adapter<SportsAdapter.ViewHolder> {

  private final List<Sport> sports;
  private static ItemClickListener clickListener;

  public void setClickListener(ItemClickListener itemClickListener) {
    clickListener = itemClickListener;
  }

  public SportsAdapter(List<Sport> sports) {
    this.sports = sports;
  }

  @NonNull
  @Override
  public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View itemView =
        LayoutInflater.from(parent.getContext()).inflate(R.layout.card_item_layout, parent, false);

    return new ViewHolder(itemView);
  }

  @Override
  public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
    Sport sport = sports.get(position);
    holder.sportName.setText(sport.getName());
    holder.sportImage.setImageResource(sport.getImage());
  }

  @Override
  public int getItemCount() {
    return sports.size();
  }

  public static class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    TextView sportName;
    ImageView sportImage;

    public ViewHolder(@NonNull View itemView) {
      super(itemView);
      sportName = itemView.findViewById(R.id.cardItemTitle);
      sportImage = itemView.findViewById(R.id.cardItemImageView);
      itemView.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
      if (SportsAdapter.clickListener != null) clickListener.onClick(v, getAdapterPosition());
    }
  }
}
