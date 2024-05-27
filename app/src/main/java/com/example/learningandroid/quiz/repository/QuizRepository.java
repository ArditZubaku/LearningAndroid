package com.example.learningandroid.quiz.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.learningandroid.quiz.model.QuestionList;
import com.example.learningandroid.quiz.retrofit.QuestionsAPI;
import com.example.learningandroid.quiz.retrofit.RetrofitInstance;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class QuizRepository {
  // Interacts with the API service interfaces
  // Handling data retrieval and storage

  private final QuestionsAPI questionsAPI;

  public QuizRepository() {
    this.questionsAPI = new RetrofitInstance().getRetrofitInstance().create(QuestionsAPI.class);
  }

  public LiveData<QuestionList> getQuestionsFromAPI() {
    MutableLiveData<QuestionList> data = new MutableLiveData<>();

    Call<QuestionList> response = questionsAPI.getQuestions();
    response.enqueue(
        new Callback<>() {
          @Override
          public void onResponse(
              @NonNull Call<QuestionList> call, @NonNull Response<QuestionList> response) {
            QuestionList list = response.body();
            System.out.println(list);
            data.setValue(list);
          }

          @Override
          public void onFailure(@NonNull Call<QuestionList> call, @NonNull Throwable throwable) {}
        });

    return data;
  }
}
