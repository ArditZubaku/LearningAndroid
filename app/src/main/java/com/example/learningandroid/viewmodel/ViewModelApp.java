package com.example.learningandroid.viewmodel;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;

import com.example.learningandroid.R;
import com.example.learningandroid.databinding.ActivityViewModelAppBinding;

public class ViewModelApp extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_view_model_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    ActivityViewModelAppBinding binding =
        DataBindingUtil.setContentView(this, R.layout.activity_view_model_app);
    MyViewModel viewModel = new ViewModelProvider(this).get(MyViewModel.class);

    //    binding.viewModelButton.setOnClickListener(v -> viewModel.incrementCounter());
    // Instead do this:
    binding.setMyViewModel(viewModel);

    viewModel
        .getCounter()
        .observe(
            this, counter -> binding.viewModelCounterTextView.setText(String.valueOf(counter)));
  }
}
