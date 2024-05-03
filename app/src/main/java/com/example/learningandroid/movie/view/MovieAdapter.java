package com.example.learningandroid.movie.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.MovieListItemLayoutBinding;
import com.example.learningandroid.movie.model.Movie;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {
  private final List<Movie> movies;

  public MovieAdapter(List<Movie> movies) {
    this.movies = movies;
  }

  @NonNull
  @Override
  public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    MovieListItemLayoutBinding movieItemBinding =
        DataBindingUtil.inflate(
            LayoutInflater.from(parent.getContext()),
            R.layout.movie_list_item_layout,
            parent,
            false);
    return new MovieViewHolder(movieItemBinding);
  }

  @Override
  public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
    Movie movie = movies.get(position);
    holder.movieItemBinding.setMovie(movie);
  }

  @Override
  public int getItemCount() {
    return movies.size();
  }

  public static class MovieViewHolder extends RecyclerView.ViewHolder {
    private MovieListItemLayoutBinding movieItemBinding;

    public MovieViewHolder(MovieListItemLayoutBinding movieItemBinding) {
      super(movieItemBinding.getRoot());
      this.movieItemBinding = movieItemBinding;

      movieItemBinding.getRoot().setOnClickListener(v -> {});
    }
  }
}
