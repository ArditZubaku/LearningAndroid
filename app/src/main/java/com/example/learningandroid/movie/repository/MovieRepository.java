package com.example.learningandroid.movie.repository;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.example.learningandroid.R;
import com.example.learningandroid.movie.api.MovieAPI;
import com.example.learningandroid.movie.api.RetrofitInstance;
import com.example.learningandroid.movie.model.Movie;
import com.example.learningandroid.movie.model.Result;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieRepository {
  private ArrayList<Movie> movies = new ArrayList<>();
  private final MutableLiveData<List<Movie>> mutableLiveData = new MutableLiveData<>();
  private final Application application;

  public MovieRepository(Application application) {
    this.application = application;
  }

  public MutableLiveData<List<Movie>> getMutableLiveData() {
    MovieAPI movieAPIService = RetrofitInstance.getMovieAPI();

    Call<Result> call =
        movieAPIService.getPopularMovies(
            application.getApplicationContext().getString(R.string.api_key));

    // Perform the network request on a background thread
    // Handle the response on the main thread
    call.enqueue(
        new Callback<>() {
          @Override
          public void onResponse(@NonNull Call<Result> call, @NonNull Response<Result> response) {
            // Successful response
            Result result = response.body();

            if (result != null && result.getResults() != null) {
              movies = (ArrayList<Movie>) result.getResults();
              mutableLiveData.setValue(movies);
            }
          }

          @Override
          public void onFailure(@NonNull Call<Result> call, @NonNull Throwable throwable) {
            // Failed response
            movies = new ArrayList<>();
            mutableLiveData.setValue(movies);
          }
        });

    return mutableLiveData;
  }
}
