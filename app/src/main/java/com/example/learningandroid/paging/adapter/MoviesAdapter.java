package com.example.learningandroid.paging.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.RequestManager;
import com.example.learningandroid.databinding.SingleMovieItemBinding;
import com.example.learningandroid.paging.model.Movie;

public class MoviesAdapter extends PagingDataAdapter<Movie, MoviesAdapter.MovieViewHolder> {
  public static final int LOADING_ITEM = 0;
  public static final int MOVIE_ITEM = 1;

  private final RequestManager glide;

  public MoviesAdapter(@NonNull DiffUtil.ItemCallback<Movie> diffCallback, RequestManager glide) {
    super(diffCallback);
    this.glide = glide;
  }

  @NonNull
  @Override
  public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    return new MovieViewHolder(
        SingleMovieItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
  }

  @Override
  public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
    Movie currentMovie = getItem(position);
    if (currentMovie != null) {
      glide
          .load("https://image.tmdb.org/t/p/w500" + currentMovie.getPosterPath())
          .into(holder.binding.imageViewMovie);

      holder.binding.textViewRating.setText(String.valueOf(currentMovie.getVoteAverage()));
    }
  }

  @Override
  public int getItemViewType(int position) {
    return position == getItemCount() ? MOVIE_ITEM : LOADING_ITEM;
  }

  public static class MovieViewHolder extends RecyclerView.ViewHolder {
    SingleMovieItemBinding binding;

    public MovieViewHolder(@NonNull SingleMovieItemBinding binding) {
      super(binding.getRoot());
      this.binding = binding;
    }
  }
}
