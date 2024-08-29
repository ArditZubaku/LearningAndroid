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
import com.example.learningandroid.adapters.Adapters;
import com.example.learningandroid.broadcast.BroadcastApp;
import com.example.learningandroid.contactsmanager.ContactsManagerApp;
import com.example.learningandroid.databinding.DataBindingApp;
import com.example.learningandroid.firebase.FirebaseApp;
import com.example.learningandroid.firestore.FirestoreApp;
import com.example.learningandroid.fragments.FragmentsApp;
import com.example.learningandroid.frenchteacher.FrenchTeacherApp;
import com.example.learningandroid.grocery.GroceryApp;
import com.example.learningandroid.journal.JournalApp;
import com.example.learningandroid.luckynumber.LuckyNumber;
import com.example.learningandroid.movie.MovieApp;
import com.example.learningandroid.navigation.NavigationApp;
import com.example.learningandroid.paging.activity.PagingAppMainActivity;
import com.example.learningandroid.phonebook.PhoneBookApp;
import com.example.learningandroid.planets.PlanetsApp;
import com.example.learningandroid.quadraticequation.QuadraticEquationApp;
import com.example.learningandroid.quiz.TheQuizApp;
import com.example.learningandroid.services.ServicesApp;
import com.example.learningandroid.sports.SportsApp;
import com.example.learningandroid.viewmodel.ViewModelApp;
import com.example.learningandroid.viewpager.ViewPagerApp;
import com.example.learningandroid.volumecalculator.VolumeCalculatorApp;
import com.example.learningandroid.widgets.CheckBox;
import com.example.learningandroid.widgets.DatePicker;
import com.example.learningandroid.widgets.ProgressBar;
import com.example.learningandroid.widgets.RadioButton;
import com.example.learningandroid.widgets.SpinnerDropdown;
import com.example.learningandroid.widgets.TimePicker;
import com.example.learningandroid.workmanager.WorkManagerApp;

public class MainActivity extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }

    Button button2 = findViewById(R.id.openWebsite);
    button2.setOnClickListener(v -> openWebPage());

    Button goToLuckyNumber = findViewById(R.id.goToLuckyNumber);
    goToLuckyNumber.setOnClickListener(v -> startActivity(new Intent(this, LuckyNumber.class)));

    Button goToCheckBox = findViewById(R.id.goToCheckBox);
    goToCheckBox.setOnClickListener(v -> startActivity(new Intent(this, CheckBox.class)));

    Button goToRadioButton = findViewById(R.id.goToRadioButton);
    goToRadioButton.setOnClickListener(v -> startActivity(new Intent(this, RadioButton.class)));

    Button goToSpinnerDropdown = findViewById(R.id.goToSpinnerDropDown);
    goToSpinnerDropdown.setOnClickListener(
        v -> startActivity(new Intent(this, SpinnerDropdown.class)));

    Button goToTimePicker = findViewById(R.id.goToTimePicker);
    goToTimePicker.setOnClickListener(v -> startActivity(new Intent(this, TimePicker.class)));

    Button goToDatePicker = findViewById(R.id.goToDatePicker);
    goToDatePicker.setOnClickListener(v -> startActivity(new Intent(this, DatePicker.class)));

    Button goToProgressBar = findViewById(R.id.goToProgressBar);
    goToProgressBar.setOnClickListener(v -> startActivity(new Intent(this, ProgressBar.class)));

    Button goToFrenchTeacherApp = findViewById(R.id.goToFrenchTeacherApp);
    goToFrenchTeacherApp.setOnClickListener(
        v -> startActivity(new Intent(this, FrenchTeacherApp.class)));

    Button goToAdapters = findViewById(R.id.goToAdapters);
    goToAdapters.setOnClickListener(v -> startActivity(new Intent(this, Adapters.class)));

    Button goToPlanetsApp = findViewById(R.id.goToPlanetsApp);
    goToPlanetsApp.setOnClickListener(v -> startActivity(new Intent(this, PlanetsApp.class)));

    Button goToVolumeCalculatorApp = findViewById(R.id.goToVolumeCalculatorApp);
    goToVolumeCalculatorApp.setOnClickListener(
        v -> startActivity(new Intent(this, VolumeCalculatorApp.class)));

    Button goToGroceryApp = findViewById(R.id.goToGroceryApp);
    goToGroceryApp.setOnClickListener(v -> startActivity(new Intent(this, GroceryApp.class)));

    Button goToSportsApp = findViewById(R.id.goToSportsApp);
    goToSportsApp.setOnClickListener(v -> startActivity(new Intent(this, SportsApp.class)));

    Button goToServicesApp = findViewById(R.id.goToServicesApp);
    goToServicesApp.setOnClickListener(v -> startActivity(new Intent(this, ServicesApp.class)));

    Button goToBroadcastApp = findViewById(R.id.goToBroadcastApp);
    goToBroadcastApp.setOnClickListener(v -> startActivity(new Intent(this, BroadcastApp.class)));

    Button goToFragmentsApp = findViewById(R.id.goToFragmentsApp);
    goToFragmentsApp.setOnClickListener(v -> startActivity(new Intent(this, FragmentsApp.class)));

    Button goToViewPagerApp = findViewById(R.id.goToViewPagerApp);
    goToViewPagerApp.setOnClickListener(v -> startActivity(new Intent(this, ViewPagerApp.class)));

    Button goToDataBindingApp = findViewById(R.id.goToDataBindingApp);
    goToDataBindingApp.setOnClickListener(
        v -> startActivity(new Intent(this, DataBindingApp.class)));

    Button goToQuadraticEquationApp = findViewById(R.id.goToQuadraticEquationApp);
    goToQuadraticEquationApp.setOnClickListener(
        v -> startActivity(new Intent(this, QuadraticEquationApp.class)));

    Button goToViewModelApp = findViewById(R.id.goToViewModelApp);
    goToViewModelApp.setOnClickListener(v -> startActivity(new Intent(this, ViewModelApp.class)));

    Button goToContactsManagerApp = findViewById(R.id.goToContactsManagerApp);
    goToContactsManagerApp.setOnClickListener(
        v -> startActivity(new Intent(this, ContactsManagerApp.class)));

    Button goToMovieApp = findViewById(R.id.goToMovieApp);
    goToMovieApp.setOnClickListener(v -> startActivity(new Intent(this, MovieApp.class)));

    Button goToPagingApp = findViewById(R.id.goToPagingApp);
    goToPagingApp.setOnClickListener(
        v -> startActivity(new Intent(this, PagingAppMainActivity.class)));

    Button goToQuizApp = findViewById(R.id.goToQuizApp);
    goToQuizApp.setOnClickListener(v -> startActivity(new Intent(this, TheQuizApp.class)));

    Button goToWorkManagerApp = findViewById(R.id.goToWorkManagerApp);
    goToWorkManagerApp.setOnClickListener(
        v -> startActivity(new Intent(this, WorkManagerApp.class)));

    Button goToNavigationApp = findViewById(R.id.goToNavigationApp);
    goToNavigationApp.setOnClickListener(v -> startActivity(new Intent(this, NavigationApp.class)));

    Button goToFirebaseApp = findViewById(R.id.goToFirebaseApp);
    goToFirebaseApp.setOnClickListener(v -> startActivity(new Intent(this, FirebaseApp.class)));

    Button goToPhoneBookApp = findViewById(R.id.goToPhoneBookApp);
    goToPhoneBookApp.setOnClickListener(v -> startActivity(new Intent(this, PhoneBookApp.class)));

    Button goToFirestoreApp = findViewById(R.id.goToFirestoreApp);
    goToFirestoreApp.setOnClickListener(v -> startActivity(new Intent(this, FirestoreApp.class)));

    Button goToJournalApp = findViewById(R.id.goToJournalApp);
    goToJournalApp.setOnClickListener(v -> startActivity(new Intent(this, JournalApp.class)));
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
}
