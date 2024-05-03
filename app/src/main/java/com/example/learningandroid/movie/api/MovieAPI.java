package com.example.learningandroid.movie.api;

import com.example.learningandroid.movie.model.Result;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface MovieAPI {
  @GET("movie/popular")
  Call<Result> getPopularMovies(@Query("api_key") String apiKey);
}
