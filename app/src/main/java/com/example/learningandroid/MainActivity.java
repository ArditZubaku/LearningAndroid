package com.example.learningandroid;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.learningandroid.frenchteacher.FrenchTeacherApp;
import com.example.learningandroid.widgets.CheckBox;
import com.example.learningandroid.luckynumber.LuckyNumber;
import com.example.learningandroid.widgets.DatePicker;
import com.example.learningandroid.widgets.ProgressBar;
import com.example.learningandroid.widgets.RadioButton;
import com.example.learningandroid.widgets.SpinnerDropdown;
import com.example.learningandroid.widgets.TimePicker;

public class MainActivity extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    Button button2 = findViewById(R.id.openWebsite);
    button2.setOnClickListener(v -> openWebPage());

    Button goToLuckyNumber = findViewById(R.id.goToLuckyNumber);
    goToLuckyNumber.setOnClickListener(v -> goToLuckyNumber());

    Button goToCheckBox = findViewById(R.id.goToCheckBox);
    goToCheckBox.setOnClickListener(v -> goToCheckBox());

    Button goToRadioButton = findViewById(R.id.goToRadioButton);
    goToRadioButton.setOnClickListener(v -> goToRadioButton());

    Button goToSpinnerDropdown = findViewById(R.id.goToSpinnerDropDown);
    goToSpinnerDropdown.setOnClickListener(v -> goToSpinnerDropdown());

    Button goToTimePicker = findViewById(R.id.goToTimePicker);
    goToTimePicker.setOnClickListener(v -> goToTimePicker());

    Button goToDatePicker = findViewById(R.id.goToDatePicker);
    goToDatePicker.setOnClickListener(v -> goToDatePicker());

    Button goToProgressBar = findViewById(R.id.goToProgressBar);
    goToProgressBar.setOnClickListener(v -> goToProgressBar());

    Button goToFrenchTeacherApp = findViewById(R.id.goToFrenchTeacherApp);
    goToFrenchTeacherApp.setOnClickListener(v -> goToFrenchTeacherApp());
  }

  @Override
  public boolean onCreateOptionsMenu(Menu menu) {
    // Inflate converts a xml file into a view object
    getMenuInflater().inflate(R.menu.my_menu, menu);
    return true;
  }

  // Adding functionality to the menu items
  @Override
  public boolean onOptionsItemSelected(@NonNull MenuItem item) {
    int itemId = item.getItemId();

    if (itemId == R.id.action_home) {
      Toast.makeText(getApplicationContext(), "You selected action home", Toast.LENGTH_SHORT)
          .show();
    } else if (itemId == R.id.action_search) {
      Toast.makeText(getApplicationContext(), "You selected action search", Toast.LENGTH_SHORT)
          .show();
    }
    return true;
  }

  void openWebPage() {
    final String googleDotCom = "https://www.google.com";

    Uri webPage = Uri.parse(googleDotCom);
    Intent intent = new Intent(Intent.ACTION_VIEW, webPage);

    startActivity(intent);
    //    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com")));
  }

  void goToLuckyNumber() {
    startActivity(new Intent(this, LuckyNumber.class));
  }

  void goToCheckBox() {
    startActivity(new Intent(this, CheckBox.class));
  }

  private void goToRadioButton() {
    startActivity(new Intent(this, RadioButton.class));
  }

  private void goToSpinnerDropdown() {
    startActivity(new Intent(this, SpinnerDropdown.class));
  }

  private void goToTimePicker() {
    startActivity(new Intent(this, TimePicker.class));
  }

  private void goToDatePicker() {
    startActivity(new Intent(this, DatePicker.class));
  }

  private void goToProgressBar() {
    startActivity(new Intent(this, ProgressBar.class));
  }

  private void goToFrenchTeacherApp() {
    startActivity(new Intent(this, FrenchTeacherApp.class));
  }
}
