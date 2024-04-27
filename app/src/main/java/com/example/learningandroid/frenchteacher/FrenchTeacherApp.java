package com.example.learningandroid.frenchteacher;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;

public class FrenchTeacherApp extends AppCompatActivity implements View.OnClickListener {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_french_teacher_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });
    Button black = findViewById(R.id.frenchBlack);
    Button red = findViewById(R.id.frenchRed);
    Button purple = findViewById(R.id.frenchPurple);
    Button green = findViewById(R.id.frenchGreen);
    Button yellow = findViewById(R.id.frenchYellow);
    black.setOnClickListener(this);
    red.setOnClickListener(this);
    purple.setOnClickListener(this);
    green.setOnClickListener(this);
    yellow.setOnClickListener(this);
  }

  @Override
  public void onClick(View v) {
    int id = v.getId();
    if (id == R.id.frenchBlack) {
      playSound(R.raw.black);
    } else if (id == R.id.frenchRed) {
      playSound(R.raw.red);
    } else if (id == R.id.frenchPurple) {
      playSound(R.raw.purple);
    } else if (id == R.id.frenchGreen) {
      playSound(R.raw.green);
    } else if (id == R.id.frenchYellow) {
      playSound(R.raw.yellow);
    }
  }

  private MediaPlayer mediaPlayer = null;

  private void playSound(int id) {
    if (mediaPlayer != null && mediaPlayer.isPlaying()) {
      mediaPlayer.stop();
      mediaPlayer.release();
    }
    mediaPlayer = MediaPlayer.create(this, id);
    mediaPlayer.start();
  }
}
