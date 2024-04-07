package com.example.learningandroid.luckynumber;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.learningandroid.R;

public class LuckyNumber extends AppCompatActivity {
  TextView textView;
  EditText editText;
  Button wishMeLuckButton;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_lucky_number);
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

    textView = findViewById(R.id.luckyNumberTextView3);
    editText = findViewById(R.id.luckyNumberEditText);
    wishMeLuckButton = findViewById(R.id.wishMeLuckButton);

    wishMeLuckButton.setOnClickListener(
        v -> {
          String username = editText.getText().toString();
          Intent intent = new Intent(getApplicationContext(), LuckyNumberSecondActivity.class);

          // Passing data to the second activity
          intent.putExtra("username", username);

          startActivity(intent);
        });
  }
}
