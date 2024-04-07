package com.example.learningandroid.checkbox;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;

public class CheckBox extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_check_box);

    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }

    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    android.widget.CheckBox checkBox = findViewById(R.id.checkbox);

    checkBox.setOnCheckedChangeListener(
        (buttonView, isChecked) -> {
          if (isChecked) {
            Toast.makeText(getApplicationContext(), "The CheckBox is checked", Toast.LENGTH_SHORT)
                .show();
          } else {
            Toast.makeText(
                    getApplicationContext(), "The CheckBox is NOT checked", Toast.LENGTH_SHORT)
                .show();
          }
        });
  }
}
