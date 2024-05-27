package com.example.learningandroid.quiz.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.example.learningandroid.quiz.model.QuestionList;
import com.example.learningandroid.quiz.repository.QuizRepository;

public class QuizViewModel extends ViewModel {
  QuizRepository repository = new QuizRepository();
  LiveData<QuestionList> questionListLiveData;

  public QuizViewModel() {
    this.questionListLiveData = repository.getQuestionsFromAPI();
  }

  public LiveData<QuestionList> getQuestionListLiveData() {
    return questionListLiveData;
  }
}
