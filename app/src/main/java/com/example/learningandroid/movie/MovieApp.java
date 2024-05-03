package com.example.learningandroid.movie;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.ActivityMovieAppBinding;
import com.example.learningandroid.movie.model.Movie;
import com.example.learningandroid.movie.view.MovieAdapter;
import com.example.learningandroid.movie.viewmodel.MovieAppViewModel;
import java.util.ArrayList;

public class MovieApp extends AppCompatActivity {
  private ArrayList<Movie> movies;
  private ActivityMovieAppBinding binding;
  private MovieAppViewModel movieViewModel;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_movie_app);
    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.movieAppSwipeRefreshLayout),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    binding = DataBindingUtil.setContentView(this, R.layout.activity_movie_app);
    movieViewModel = new ViewModelProvider(this).get(MovieAppViewModel.class);

    movies = new ArrayList<>();
    getPopularMovies();

    SwipeRefreshLayout swipeRefreshLayout = binding.movieAppSwipeRefreshLayout;
    swipeRefreshLayout.setColorSchemeColors(ContextCompat.getColor(this, R.color.black));
    swipeRefreshLayout.setOnRefreshListener(this::getPopularMovies);
  }

  /*
  * private void getPopularMovies() {
      // Record the start time
      final long startTime = System.currentTimeMillis();

      movieViewModel.getPopularMovies().observe(this, moviesFromLiveData -> {
          // Clear the movies ArrayList and add all elements from moviesFromLiveData
          movies.clear();
          movies.addAll(moviesFromLiveData);

          // Calculate how long the data fetching took
          long fetchingTime = System.currentTimeMillis() - startTime;

          // If fetching took less than 2 seconds, delay the hiding of the refresh indicator
          if (fetchingTime < 2000) {
              new Handler().postDelayed(() -> binding.movieAppSwipeRefreshLayout.setRefreshing(false), 2000 - fetchingTime);
          } else {
              // Otherwise, hide the refresh indicator immediately
              binding.movieAppSwipeRefreshLayout.setRefreshing(false);
          }

          // Notify the adapter that the data has changed
          RecyclerView recyclerView = binding.movieAppRecyclerView;
          MovieAdapter movieAdapter = (MovieAdapter) recyclerView.getAdapter();
          if (movieAdapter != null) {
              movieAdapter.notifyDataSetChanged();
          }
      });
  }
  */

  private void getPopularMovies() {
    movieViewModel
        .getPopularMovies()
        .observe(
            this,
            moviesFromLiveData -> {
              int oldSize = movies.size();
              movies = (ArrayList<Movie>) moviesFromLiveData;
              int newSize = movies.size();
              displayMoviesInRecyclerView(oldSize, newSize - oldSize);

              // Stop the loading indicator
              binding.movieAppSwipeRefreshLayout.setRefreshing(false);
            });
  }

  private void displayMoviesInRecyclerView(int oldSize, int insertedSize) {
    RecyclerView recyclerView = binding.movieAppRecyclerView;
    MovieAdapter movieAdapter = new MovieAdapter(movies);
    recyclerView.setItemAnimator(new DefaultItemAnimator());
    recyclerView.setAdapter(movieAdapter);
    recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

    movieAdapter.notifyItemRangeChanged(oldSize, insertedSize);
  }
}
