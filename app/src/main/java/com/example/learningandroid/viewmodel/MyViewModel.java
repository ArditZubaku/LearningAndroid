package com.example.learningandroid.viewmodel;

import android.view.View;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MyViewModel extends ViewModel {
  //  private int counter = 0;
  private final MutableLiveData<Integer> counter = new MutableLiveData<>();

  public LiveData<Integer> getCounter() {
    return counter;
  }

  public void incrementCounter(View v) {
    int currentValue = counter.getValue() != null ? counter.getValue() : 0;
    counter.setValue(currentValue + 1);
  }
}
