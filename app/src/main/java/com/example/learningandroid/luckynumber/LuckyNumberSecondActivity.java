package com.example.learningandroid.luckynumber;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;

import java.util.Random;

public class LuckyNumberSecondActivity extends AppCompatActivity {

  TextView welcomeText, luckyNumber;
  Button shareButton;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_lucky_number_second);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });
    welcomeText = findViewById(R.id.luckyNumberTextView1);
    luckyNumber = findViewById(R.id.luckyNumberTextView2);
    shareButton = findViewById(R.id.shareLuckyNumberButton);

    // Receiving data
    Intent intent = getIntent();
    String username = intent.getStringExtra("username");

    int randomNumber = generateRandomNumber();
    luckyNumber.setText(String.valueOf(randomNumber));

    shareButton.setOnClickListener(
        v -> {
          shareData(username, randomNumber);
        });
  }

  int generateRandomNumber() {
    Random random = new Random();
    int upperLimit = 1_000;
    return random.nextInt(upperLimit);
  }

  void shareData(String username, int randomNumber) {
    Intent intent = new Intent(Intent.ACTION_SEND);
    intent.setType("text/plain");
    intent.putExtra(Intent.EXTRA_SUBJECT, username + " got lucky today");
    intent.putExtra(Intent.EXTRA_TEXT, "Your lucky number is: " + randomNumber);

    startActivity(Intent.createChooser(intent, "Choose a platform"));
  }
}
