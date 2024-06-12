package com.example.learningandroid.firebase;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class FirebaseApp extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_firebase_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    // Write data to the realtime database
    FirebaseDatabase database = FirebaseDatabase.getInstance();

    // Get a reference to a specific node in the database
    DatabaseReference reference = database.getReference("messages");
    DatabaseReference userReference = database.getReference("user");

    // Write data to the specified location
    String message = "Hello from my local machine";
    reference.setValue(message);

    // Write custom object to database
    User testUser = new User("TestUser", "testuser@gmail.com");
    //    reference.setValue(testUser);
    userReference.setValue(testUser);

    // Get a reference to the TextView
    TextView firebaseTextView = findViewById(R.id.firebaseTextView);

    // Set the text of the TextView
    firebaseTextView.setText(message);

    // Retrieve data from the database

    reference.addValueEventListener(
        new ValueEventListener() {
          @Override
          public void onDataChange(@NonNull DataSnapshot snapshot) {
            // Get the data as an Object
            Object data = snapshot.getValue();

            if (data instanceof User user) {
              // The data is a User object
              firebaseTextView.setText(user.toString());
            } else if (data instanceof String value) {
              // The data is a String
              firebaseTextView.setText(value);
            } else {
              // The data is of an unknown type
              Log.i("DATABASE_ERROR", "Unknown data type: " + data);
            }
          }

          @Override
          public void onCancelled(@NonNull DatabaseError error) {
            Log.i("DATABASE_ERROR", "onCancelled: " + error.getMessage());
          }
        });
  }
}
