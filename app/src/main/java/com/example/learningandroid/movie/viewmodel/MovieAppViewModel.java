package com.example.learningandroid.movie.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.learningandroid.movie.model.Movie;
import com.example.learningandroid.movie.repository.MovieRepository;
import java.util.List;

public class MovieAppViewModel extends AndroidViewModel {
  private final MovieRepository movieRepository;

  public MovieAppViewModel(@NonNull Application application) {
    super(application);
    this.movieRepository = new MovieRepository(application);
  }

  // Live Data:
  public LiveData<List<Movie>> getPopularMovies() {
    return movieRepository.getMutableLiveData();
  }
}
