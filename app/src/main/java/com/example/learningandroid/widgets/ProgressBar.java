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

public class ProgressBar extends AppCompatActivity {
  int progress = 0;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_progress_bar);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    android.widget.ProgressBar progressBar = findViewById(R.id.progressBar);
    Button testButton = findViewById(R.id.progressBarButton);

    testButton.setOnClickListener(
        v -> {
          progress += 10;
          progressBar.setProgress(progress);

          if (progress == 100) {
            progress = 0;
            progressBar.setProgress(progress);
            Toast.makeText(this, "Progress Completed", Toast.LENGTH_SHORT).show();
          }
        });
  }
}
