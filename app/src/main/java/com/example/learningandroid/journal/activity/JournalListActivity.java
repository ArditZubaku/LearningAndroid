package com.example.learningandroid.journal.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.learningandroid.R;
import com.example.learningandroid.journal.JournalApp;
import com.example.learningandroid.journal.adapter.JournalAppAdapter;
import com.example.learningandroid.journal.model.Journal;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.List;

public class JournalListActivity extends AppCompatActivity {
  private FirebaseAuth auth;
  private FirebaseUser currentUser;

  // Firebase Firestore
  private final FirebaseFirestore db = FirebaseFirestore.getInstance();
  private final CollectionReference collectionReference = db.collection("Journal");

  // List of Journals
  private List<Journal> journalList;

  // RecyclerView
  private RecyclerView recyclerView;

  // Adapter
  private JournalAppAdapter journalAppAdapter;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }
    setContentView(R.layout.activity_journal_list);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    auth = FirebaseAuth.getInstance();
    currentUser = auth.getCurrentUser();

    // Widgets
    recyclerView = findViewById(R.id.journalAppRecyclerView);
    recyclerView.setHasFixedSize(true);
    recyclerView.setLayoutManager(new LinearLayoutManager(this));

    // Journals List
    journalList = new ArrayList<>();

    // FAB
    FloatingActionButton fab = findViewById(R.id.journalListFAB);
    fab.setOnClickListener(
        v -> {
          if (currentUser != null && auth != null) {
            Log.d("JournalListActivity", currentUser.toString());
            // Go to the add journal activity
            Intent intent = new Intent(JournalListActivity.this, AddJournalActivity.class);
            startActivity(intent);
          }
        });
  }

  // Add a menu

  @Override
  public boolean onCreateOptionsMenu(Menu menu) {
    getMenuInflater().inflate(R.menu.journal_app_menu, menu);
    return super.onCreateOptionsMenu(menu);
  }

  @Override
  public boolean onOptionsItemSelected(@NonNull MenuItem item) {
    int itemId = item.getItemId();

    if (itemId == R.id.journalAppActionAdd) {
      if (currentUser != null && auth != null) {
        // Go to the add journal activity
        Intent intent = new Intent(JournalListActivity.this, AddJournalActivity.class);
        startActivity(intent);
      }
    } else if (itemId == R.id.journalAppActionSignOut) {
      if (currentUser != null && auth != null) {
        auth.signOut();
        Intent intent = new Intent(JournalListActivity.this, JournalApp.class);
        startActivity(intent);
        finish();
      }
    }

    return super.onOptionsItemSelected(item);
  }

  @SuppressLint("NotifyDataSetChanged")
  @Override
  protected void onStart() {
    super.onStart();
    collectionReference
        .get()
        .addOnSuccessListener(
            queryDocumentSnapshots -> {
              // QueryDocumentSnapshots is an object that represents the result of a query
              for (QueryDocumentSnapshot journalSnapshot : queryDocumentSnapshots) {
                Journal journal = journalSnapshot.toObject(Journal.class);
                journalList.add(journal);
              }

              // Set the adapter
              journalAppAdapter = new JournalAppAdapter(JournalListActivity.this, journalList);

              // Set the adapter to the recycler view
              recyclerView.setAdapter(journalAppAdapter);

              // Notify the adapter of the changes
              journalAppAdapter.notifyDataSetChanged();
            })
        .addOnFailureListener(
            e ->
                Toast.makeText(
                        JournalListActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT)
                    .show());
  }
}
