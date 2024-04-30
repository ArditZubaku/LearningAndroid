package com.example.learningandroid.databinding;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

public class MyClickHandler {
  private final Context context;

  public MyClickHandler(Context context) {
    this.context = context;
  }

  public void onButton1Clicked(View view) {
    Toast.makeText(context, "Button 1 clicked", Toast.LENGTH_SHORT).show();
  }
}
