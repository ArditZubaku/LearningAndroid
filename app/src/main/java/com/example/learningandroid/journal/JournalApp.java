package com.example.learningandroid.journal;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;
import com.example.learningandroid.journal.activity.JournalAppSignUpActivity;
import com.example.learningandroid.journal.activity.JournalListActivity;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class JournalApp extends AppCompatActivity {

  // Widgets
  Button loginButton;
  Button createAccountButton;
  EditText email;
  EditText password;

  private FirebaseAuth auth;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }

    setContentView(R.layout.activity_journal_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    loginButton = findViewById(R.id.journalAppLoginButton);
    createAccountButton = findViewById(R.id.journalAppCreateAccountButton);
    email = findViewById(R.id.journalAppEmail);
    password = findViewById(R.id.journalAppPassword);

    createAccountButton.setOnClickListener(
        v -> {
          Intent intent = new Intent(JournalApp.this, JournalAppSignUpActivity.class);
          startActivity(intent);
        });

    auth = FirebaseAuth.getInstance();
    loginButton.setOnClickListener(
        v -> {
          String emailText = email.getText().toString().trim();
          String passwordText = password.getText().toString().trim();

          loginUser(emailText, passwordText);
        });
  }

  private void loginUser(String email, String password) {
    if (!email.isEmpty() && !password.isEmpty()) {
      auth.signInWithEmailAndPassword(email, password)
          //          .addOnCompleteListener(this::onComplete)
          .addOnSuccessListener(this::onSuccess)
          .addOnFailureListener(this::onFailure);
    } else {
      Toast.makeText(JournalApp.this, "Please fill out all fields", Toast.LENGTH_SHORT).show();
    }
  }

  private void onSuccess(AuthResult authResult) {
    FirebaseUser currentUser = auth.getCurrentUser();
    if (currentUser != null) {
      Log.i("JournalApp", currentUser.toString());
      Intent intent = new Intent(JournalApp.this, JournalListActivity.class);
      startActivity(intent);
    }
  }

  private void onFailure(Exception e) {
    Toast.makeText(JournalApp.this, "Login failed", Toast.LENGTH_SHORT).show();
  }

  //  private void onComplete(Task<AuthResult> task) {
  //    if (task.isSuccessful()) {
  //      FirebaseUser user = auth.getCurrentUser();
  //      if (user != null) {
  //        Intent intent = new Intent(JournalApp.this, JournalListActivity.class);
  //        startActivity(intent);
  //      }
  //    } else {
  //      Toast.makeText(JournalApp.this, "Login failed", Toast.LENGTH_SHORT).show();
  //    }
  //  }
}
