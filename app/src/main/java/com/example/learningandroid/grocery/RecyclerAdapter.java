package com.example.learningandroid.grocery;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.learningandroid.R;

import java.util.List;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {

  private final List<Item> items;
  private static ItemClickListener clickListener;

  public void setClickListener(ItemClickListener itemClickListener) {
    clickListener = itemClickListener;
  }

  RecyclerAdapter(List<Item> items) {
    this.items = items;
  }

  @NonNull
  @Override
  public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    // Responsible for creating new view holders for the items
    View item =
        LayoutInflater.from(parent.getContext())
            .inflate(R.layout.recycler_item_layout, parent, false);

    return new ViewHolder(item);
  }

  @Override
  public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
    // Responsible for updating the view holder with the data from the model
    Item item = items.get(position);
    holder.imageView.setImageResource(item.getImage());
    holder.title.setText(item.getTitle());
    holder.description.setText(item.getDescription());
  }

  @Override
  public int getItemCount() {
    return items.size();
  }

  public static class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    ImageView imageView;
    TextView title;
    TextView description;

    ViewHolder(View view) {
      super(view);
      imageView = view.findViewById(R.id.recyclerItemImageView);
      title = view.findViewById(R.id.recyclerItemTitle);
      description = view.findViewById(R.id.recyclerItemDescription);
      itemView.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
      if (clickListener != null) clickListener.onClick(v, getAdapterPosition());
    }
  }
}
