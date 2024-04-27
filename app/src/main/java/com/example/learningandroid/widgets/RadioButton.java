package com.example.learningandroid.widgets;

import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;

public class RadioButton extends AppCompatActivity {
  RadioGroup radioGroup;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_radio_button);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    radioGroup = findViewById(R.id.radioGroup);
    radioGroup.setOnCheckedChangeListener(
        (group, checkedId) -> {
          android.widget.RadioButton radioButton = findViewById(checkedId);
          Toast.makeText(
                  getApplicationContext(),
                  "You selected " + radioButton.getText().toString(),
                  Toast.LENGTH_SHORT)
              .show();
        });
  }
}
