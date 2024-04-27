package com.example.learningandroid.widgets;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;

public class DatePicker extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_date_picker);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    android.widget.DatePicker datePicker = findViewById(R.id.datePicker);
    Button selectedDate = findViewById(R.id.selectedDate);
    //    datePicker.init(
    //        2021,
    //        0,
    //        1,
    //        (view, year, monthOfYear, dayOfMonth) -> {
    //          String date = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year;
    //          Toast.makeText(getApplicationContext(), date, Toast.LENGTH_SHORT).show();
    //        });

    selectedDate.setOnClickListener(
        v -> {
          int day = datePicker.getDayOfMonth();
          int month = datePicker.getMonth();
          int year = datePicker.getYear();
          String date = day + "/" + (month + 1) + "/" + year;
          selectedDate.setText(date);
        });
  }
}
