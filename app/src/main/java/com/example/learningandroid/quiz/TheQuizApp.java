package com.example.learningandroid.quiz;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.ActivityTheQuizAppBinding;
import com.example.learningandroid.quiz.model.Question;
import com.example.learningandroid.quiz.viewmodel.QuizViewModel;
import java.text.MessageFormat;
import java.util.List;

public class TheQuizApp extends AppCompatActivity {
  ActivityTheQuizAppBinding binding;
  QuizViewModel viewModel;
  List<Question> questionList;

  static int result = 0;
  static int totalQuestions = 0;
  int i = 0;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }
    setContentView(R.layout.activity_the_quiz_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    binding = DataBindingUtil.setContentView(this, R.layout.activity_the_quiz_app);
    binding.quizResultTextView.setText(null);

    result = 0;
    totalQuestions = 0;

    viewModel = new ViewModelProvider(this).get(QuizViewModel.class);

    // Displaying the first question
    displayFirstQuestion();

    binding.quizNextButton.setOnClickListener(v -> displayNextQuestion());
  }

  private void displayNextQuestion() {
    // Direct the user the next activity
    if (binding.quizNextButton.getText().toString().equals(getString(R.string.finish))) {
      startActivity(new Intent(TheQuizApp.this, QuizResults.class));
      finish();
    }
    // Display the question
    int selectedOption = binding.quizRadioGroup.getCheckedRadioButtonId();
    if (selectedOption != -1) {
      RadioButton radioButton = (RadioButton) findViewById(selectedOption);
      if ((questionList.size() - i) > 0) {
        totalQuestions = questionList.size();
        if (radioButton.getText().equals(questionList.get(i).getCorrectOption())) {
          result++;
          binding.quizResultTextView.setText(
              MessageFormat.format("{0} {1}", getString(R.string.correct_answers), result));
        }
        i++;
        if (i < questionList.size()) {
          // Displaying the next questions
          binding.quizQuestionTextView.setText(
              MessageFormat.format("Question {0}: {1}", i + 1, questionList.get(i).getQuestion()));

          binding.quizRadioButton1.setText(questionList.get(i).getOption1());
          binding.quizRadioButton2.setText(questionList.get(i).getOption2());
          binding.quizRadioButton3.setText(questionList.get(i).getOption3());
          binding.quizRadioButton4.setText(questionList.get(i).getOption4());

          // Check if it is the last question
          if (i == questionList.size() - 1) {
            binding.quizNextButton.setText(R.string.finish);
          }

          binding.quizRadioGroup.clearCheck();
        }
      } else {
        if (radioButton.getText().toString().equals(questionList.get(i - 1).getCorrectOption())) {
          result++;
          binding.quizResultTextView.setText(
              MessageFormat.format("{0} {1}", getString(R.string.correct_answers), result));
        }
      }
    } else {
      Toast.makeText(getApplicationContext(), "Select an option please", Toast.LENGTH_SHORT).show();
    }
  }

  @SuppressLint("SetTextI18n")
  private void displayFirstQuestion() {
    // Observing LiveData from a ViewModel
    viewModel
        .getQuestionListLiveData()
        .observe(
            this,
            questions -> {
              // Called when the data inside LiveData changes
              questionList = questions;

              binding.quizQuestionTextView.setText(
                  "Question 1: \n" + questions.get(0).getQuestion());
              binding.quizRadioButton1.setText(questions.get(0).getOption1());
              binding.quizRadioButton2.setText(questions.get(0).getOption2());
              binding.quizRadioButton3.setText(questions.get(0).getOption3());
              binding.quizRadioButton4.setText(questions.get(0).getOption4());
            });
  }
}
