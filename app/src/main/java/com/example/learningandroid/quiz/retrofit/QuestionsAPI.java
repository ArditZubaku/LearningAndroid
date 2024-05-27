package com.example.learningandroid.quiz.retrofit;

import com.example.learningandroid.quiz.model.QuestionList;
import retrofit2.Call;
import retrofit2.http.GET;

public interface QuestionsAPI {
  // Used to define the structure and behavior of
  // network requests to a RESTFul API.
  // Acts as a bridge between android app and the web

  @GET("questions")
  Call<QuestionList> getQuestions();
}
