package com.example.learningandroid.journal.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;
import com.google.firebase.auth.FirebaseAuth;

public class JournalAppSignUpActivity extends AppCompatActivity {
  TextView signUpText;
  EditText signUpUsername;
  AutoCompleteTextView signUpEmail;
  EditText signUpPassword;
  Button signUpButton;

  // Firebase Auth
  private FirebaseAuth auth;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }
    setContentView(R.layout.activity_journal_app_sign_up);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    signUpText = findViewById(R.id.journalAppSignUpText);
    signUpUsername = findViewById(R.id.journalAppSignUpUsername);
    signUpEmail = findViewById(R.id.journalAppSignUpEmail);
    signUpPassword = findViewById(R.id.journalAppSignUpPassword);
    signUpButton = findViewById(R.id.journalAppSignUpButton);

    auth = FirebaseAuth.getInstance();

    // Listen for changes in the authentication state
    // and respond to them accordingly when the state changes
    // Check if the user is logged in
    // User is already logged in
    // No user is logged in
    //    FirebaseAuth.AuthStateListener authStateListener =
    //        firebaseAuth -> {
    //          currentUser = firebaseAuth.getCurrentUser();
    //
    //          // Check if the user is logged in
    //          if (currentUser != null) {
    //            // User is already logged in
    //          } else {
    //            // No user is logged in
    //          }
    //        };

    signUpButton.setOnClickListener(
        v -> {
          if (!TextUtils.isEmpty(signUpUsername.getText().toString())
              && !TextUtils.isEmpty(signUpEmail.getText().toString())
              && !TextUtils.isEmpty(signUpPassword.getText().toString())) {
            String username = signUpUsername.getText().toString().trim();
            String email = signUpEmail.getText().toString().trim();
            String password = signUpPassword.getText().toString().trim();

            createUserAccount(username, email, password);
          } else {
            Toast.makeText(
                    getApplicationContext(), "Please fill out all fields", Toast.LENGTH_SHORT)
                .show();
          }
        });
  }

  private void createUserAccount(String username, String email, String password) {
    if (!TextUtils.isEmpty(username) && !TextUtils.isEmpty(email) && !TextUtils.isEmpty(password)) {
      // Create a new user with the email and password
      auth.createUserWithEmailAndPassword(email, password)
          .addOnCompleteListener(
              task -> {
                if (task.isSuccessful()) {
                  Toast.makeText(
                          getApplicationContext(), "User Created Successfully", Toast.LENGTH_SHORT)
                      .show();

                  clearFields();
                } else {
                  Toast.makeText(
                          getApplicationContext(), "User Creation Failed", Toast.LENGTH_SHORT)
                      .show();
                }
              });
    }
  }

  private void clearFields() {
    signUpUsername.setText(null);
    signUpEmail.setText(null);
    signUpPassword.setText(null);
  }
}
