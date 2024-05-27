package com.example.learningandroid.quiz;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.ActivityQuizResultsBinding;
import java.text.MessageFormat;

public class QuizResults extends AppCompatActivity {
  ActivityQuizResultsBinding binding;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_quiz_results);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    binding = ActivityQuizResultsBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    binding.resultTextView.setText(
        MessageFormat.format(
            "{0}/{1}", getString(R.string.your_score_is) + TheQuizApp.result, TheQuizApp.totalQuestions));

    binding.quizResultsGoBackButton.setOnClickListener(
        v -> startActivity(new Intent(QuizResults.this, TheQuizApp.class)));
  }
}
