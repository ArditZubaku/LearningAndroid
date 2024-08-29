package com.example.learningandroid.journal.adapter;

import android.content.Context;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.learningandroid.R;
import com.example.learningandroid.journal.model.Journal;
import java.util.List;

public class JournalAppAdapter extends RecyclerView.Adapter<JournalAppAdapter.JournalViewHolder> {
  private final Context context;
  private final List<Journal> journalList;

  public JournalAppAdapter(Context context, List<Journal> journalList) {
    this.context = context;
    this.journalList = journalList;
  }

  @NonNull
  @Override
  public JournalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(context).inflate(R.layout.journal_row, parent, false);
    return new JournalViewHolder(view);
  }

  @Override
  public void onBindViewHolder(@NonNull JournalViewHolder holder, int position) {
    Journal currentJournal = journalList.get(position);
    holder.title.setText(currentJournal.getTitle());
    holder.thoughts.setText(currentJournal.getThoughts());
    holder.name.setText(currentJournal.getUsername());

    String timeAgo =
        (String)
            DateUtils.getRelativeTimeSpanString(currentJournal.getTimeAdded().getSeconds() * 1000);
    holder.dateAdded.setText(timeAgo);

    String imageUrl = currentJournal.getImageUrl();
    Glide.with(context).load(imageUrl).fitCenter().into(holder.image);
  }

  @Override
  public int getItemCount() {
    return journalList.size();
  }

  public static class JournalViewHolder extends RecyclerView.ViewHolder {
    public TextView title, thoughts, dateAdded, name;
    public ImageView image, shareButton;
    public String username;

    public JournalViewHolder(@NonNull View itemView) {
      super(itemView);
      title = itemView.findViewById(R.id.journalAppListTitle);
      thoughts = itemView.findViewById(R.id.journalAppThoughtsList);
      dateAdded = itemView.findViewById(R.id.journalAppListTimestamp);
      name = itemView.findViewById(R.id.journalAppRowUsername);
      image = itemView.findViewById(R.id.journalAppListImage);
      shareButton = itemView.findViewById(R.id.journalAppRowShareButton);
    }
  }
}
