package com.example.learningandroid.phonebook;

import android.os.Bundle;
import android.util.Log;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.ActivityPhoneBookAppBinding;
import com.example.learningandroid.phonebook.adapter.PhoneBookAdapter;
import com.example.learningandroid.phonebook.models.User;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class PhoneBookApp extends AppCompatActivity {
  private final ArrayList<User> users = new ArrayList<>();
  private PhoneBookAdapter adapter;

  // FIREBASE
  DatabaseReference databaseReference;
  FirebaseDatabase firebaseDatabase;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_phone_book_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    firebaseDatabase = FirebaseDatabase.getInstance();
    databaseReference = firebaseDatabase.getReference("Users");

    ActivityPhoneBookAppBinding phoneBookAppBinding =
        DataBindingUtil.setContentView(this, R.layout.activity_phone_book_app);

    // Fetch the data from Firebase into RecyclerView
    databaseReference.addValueEventListener(
        new ValueEventListener() {
          @Override
          public void onDataChange(@NonNull DataSnapshot snapshot) {
            int initialSize = users.size();

            for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
              User user = dataSnapshot.getValue(User.class);
              users.add(user);
            }

            int finalSize = users.size();
            for (int i = initialSize; i < finalSize; i++) {
              adapter.notifyItemInserted(i);
            }
          }

          @Override
          public void onCancelled(@NonNull DatabaseError error) {
            Log.e("ERROR", "onCancelled: " + error.getDetails());
          }
        });

    adapter = new PhoneBookAdapter(users);

    // RecyclerView with DataBinding
    RecyclerView recyclerView = phoneBookAppBinding.phoneBookRecyclerView;

    recyclerView.setAdapter(adapter);
    recyclerView.setLayoutManager(new LinearLayoutManager(this));
  }
}
