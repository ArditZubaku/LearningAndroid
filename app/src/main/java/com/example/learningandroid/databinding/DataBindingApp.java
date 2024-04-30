package com.example.learningandroid.databinding;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;

import com.example.learningandroid.R;

public class DataBindingApp extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_data_binding_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    ActivityDataBindingAppBinding binding =
        DataBindingUtil.setContentView(this, R.layout.activity_data_binding_app);
    Person person = new Person("John Doe", "john@gmail.com");

    binding.setPerson(person);

    MyClickHandler handler = new MyClickHandler(this);
    binding.setClickHandler(handler);
  }
}
