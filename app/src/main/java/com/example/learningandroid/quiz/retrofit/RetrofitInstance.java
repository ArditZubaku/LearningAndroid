package com.example.learningandroid.quiz.retrofit;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitInstance {
  final String BASE_URL = "http://10.0.2.2:3000/";

  public Retrofit getRetrofitInstance() {
    return new Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build();
  }
}
