package com.example.learningandroid.workmanager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.Data;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class MyWorker extends Worker {

  public MyWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
    super(context, workerParams);
  }

  // doWork() runs asynchronously on a background
  // thread provided by WorkManager
  @NonNull
  @Override
  public Result doWork() {
    // Getting data from InputData
    Data data = getInputData();
    int maxLimit = data.getInt("maxLimit", 0);

    for (int i = 0; i < maxLimit; i++) {
      Log.i("TAGY", "Count is: " + i);
    }

    // Sending data and done notification
    Data dataToSend =
        new Data.Builder().putString("message", "Everything is done correctly!").build();

    return Result.success(dataToSend);
  }
}
