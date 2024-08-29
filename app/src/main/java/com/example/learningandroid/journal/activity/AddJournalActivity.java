package com.example.learningandroid.journal.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;
import com.example.learningandroid.journal.JournalApp;
import com.example.learningandroid.journal.model.Journal;
import com.google.firebase.Timestamp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import java.util.Date;

public class AddJournalActivity extends AppCompatActivity {
  private ProgressBar progressBar;
  private EditText titleEditText;
  private EditText thoughtsEditText;
  private ImageView imageView;

  // Firebase (FireStore)
  private final FirebaseFirestore db = FirebaseFirestore.getInstance();
  private final CollectionReference collectionReference = db.collection("Journal");

  // Firebase (Storage)
  private StorageReference storageReference;

  // Firebase Auth : UserId and UserName
  private String currentUserId;
  private String currentUserName;
  private FirebaseAuth firebaseAuth;

  // Using Activity Result Launcher
  ActivityResultLauncher<String> mTakePhoto;
  Uri imageUri;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_add_journal);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });
    progressBar = findViewById(R.id.post_progressBar);
    titleEditText = findViewById(R.id.post_title_et);
    thoughtsEditText = findViewById(R.id.post_description_et);
    imageView = findViewById(R.id.post_imageView);
    // Widgets
    Button saveButton = findViewById(R.id.post_save_journal_button);
    ImageView addPhotoBtn = findViewById(R.id.postCameraButton);

    progressBar.setVisibility(View.INVISIBLE);

    // Firebase Storage Reference
    storageReference = FirebaseStorage.getInstance().getReference();

    // Auth
    firebaseAuth = FirebaseAuth.getInstance();

    saveButton.setOnClickListener(v -> saveJournal());

    mTakePhoto =
        registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            result -> {
              // Showing the image
              imageView.setImageURI(result);

              // Get the image URI
              imageUri = result;
            });

    addPhotoBtn.setOnClickListener(v -> mTakePhoto.launch("image/*"));
  }

  private void saveJournal() {
    String title = titleEditText.getText().toString().trim();
    String thoughts = thoughtsEditText.getText().toString().trim();

    progressBar.setVisibility(View.VISIBLE);

    if (!TextUtils.isEmpty(title) && !TextUtils.isEmpty(thoughts) && imageUri != null) {
      // the saving path of the images in Firebase Storage:
      // ........./journalImages/myImage_202310071430.png
      final StorageReference filePath =
          storageReference.child("journalImages").child("myImage_" + Timestamp.now().getSeconds());

      // Uploading the image
      filePath
          .putFile(imageUri)
          .addOnSuccessListener(
              taskSnapshot ->
                  filePath
                      .getDownloadUrl()
                      .addOnSuccessListener(
                          uri -> {
                            String imageUrl = uri.toString();

                            // Creating a Journal Object
                            Journal journal =
                                new Journal(
                                    title,
                                    thoughts,
                                    imageUrl,
                                    currentUserName,
                                    new Timestamp(new Date()));

                            collectionReference
                                .add(journal)
                                .addOnSuccessListener(
                                    documentReference -> {
                                      progressBar.setVisibility(View.INVISIBLE);

                                      Intent i =
                                          new Intent(
                                              AddJournalActivity.this, JournalListActivity.class);

                                      startActivity(i);
                                      finish();
                                    })
                                .addOnFailureListener(
                                    e ->
                                        Toast.makeText(
                                                AddJournalActivity.this,
                                                "Failed : " + e.getMessage(),
                                                Toast.LENGTH_SHORT)
                                            .show());
                          }))
          .addOnFailureListener(
              e -> {
                progressBar.setVisibility(View.INVISIBLE);
                Toast.makeText(AddJournalActivity.this, "Failed !!!!", Toast.LENGTH_SHORT).show();
              });

    } else {
      progressBar.setVisibility(View.INVISIBLE);
    }
  }

  @Override
  protected void onStart() {
    super.onStart();
    FirebaseUser currentUser = firebaseAuth.getCurrentUser();
    if (currentUser == null) {
      Intent intent = new Intent(AddJournalActivity.this, JournalApp.class);
      startActivity(intent);
      finish();
    } else {
      currentUserId = currentUser.getUid();
      currentUserName = currentUser.getDisplayName();
      if (currentUserName == null) {
        currentUserName = "Anonymous";
      }
    }
  }
}
