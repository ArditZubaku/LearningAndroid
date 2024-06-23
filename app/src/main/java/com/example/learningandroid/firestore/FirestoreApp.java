package com.example.learningandroid.firestore;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class FirestoreApp extends AppCompatActivity {

  private EditText enterName;
  private EditText enterEmail;
  private TextView textView;

  private CollectionReference usersRef;
  private DocumentReference friendRef;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_firestore_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    // Firebase Firestore
    FirebaseFirestore database = FirebaseFirestore.getInstance();
    usersRef = database.collection("Users");
    friendRef = database.collection("Users").document("Friends");

    Button saveButton = findViewById(R.id.firestoreAppSaveDataButton);
    Button updateButton = findViewById(R.id.firestoreAppUpdateDataButton);
    Button deleteButton = findViewById(R.id.firestoreAppDeleteDataButton);
    Button readButton = findViewById(R.id.firestoreAppReadDataButton);
    enterName = findViewById(R.id.firestoreAppEnterNameText);
    enterEmail = findViewById(R.id.firestoreAppEnterEmailText);
    textView = findViewById(R.id.firestoreAppTextView);

    saveButton.setOnClickListener(v -> saveDataToNewDocument());
    saveButton.setOnClickListener(v -> saveDataToFriendsDocument());
    readButton.setOnClickListener(v -> getAllDocumentsInCollection());
    updateButton.setOnClickListener(v -> updateSpecificDocument());
    deleteButton.setOnClickListener(v -> deleteFriendsDocument());

    //    AtomicReference<String> documentId = new AtomicReference<>();
    //    usersRef
    //        .get()
    //        .addOnSuccessListener(
    //            queryDocumentSnapshots -> {
    //              for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
    //                documentId.set(document.getId());
    //              }
    //            });
    //
    //    deleteButton.setOnClickListener(v -> deleteSpecificDocument(documentId.toString()));
  }

  private void saveDataToNewDocument() {
    String name = enterName.getText().toString();
    String email = enterEmail.getText().toString();

    Friend friend = new Friend(name, email);

    // Adding a new document to a collection
    usersRef
        .add(friend)
        .addOnSuccessListener(
            documentReference ->
                textView.setText(getString(R.string.document_added, documentReference.getId())))
        .addOnFailureListener(
            e -> textView.setText(getString(R.string.error_adding_document, e.getMessage())));
  }

  private void saveDataToFriendsDocument() {
    String name = enterName.getText().toString();
    String email = enterEmail.getText().toString();

    Friend friend = new Friend(name, email);

    // Adding a new document to a collection
    friendRef
        .set(friend)
        .addOnSuccessListener(
            documentReference ->
                textView.setText(getString(R.string.document_added, "Friends document")))
        .addOnFailureListener(
            e -> textView.setText(getString(R.string.error_adding_document, e.getMessage())));
  }

  private void getAllDocumentsInCollection() {
    usersRef
        .get()
        .addOnSuccessListener(
            queryDocumentSnapshots -> {
              // QueryDocumentSnapshot contains data read from a document in the Firestore database
              for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                // Transforms the document into a Friend object
                Friend friend = document.toObject(Friend.class);
                textView.append(
                    "\nName: " + friend.getName() + "\n" + "Email: " + friend.getEmail() + "\n\n");
              }
            })
        .addOnFailureListener(
            e -> textView.setText(getString(R.string.error_adding_document, e.getMessage())));
  }

  private void updateSpecificDocument() {
    String name = enterName.getText().toString();
    String email = enterEmail.getText().toString();

    // Update a specific document and a specific field
    friendRef
        .update("name", name)
        .addOnSuccessListener(aVoid -> textView.setText(getString(R.string.document_updated)))
        .addOnFailureListener(
            e -> textView.setText(getString(R.string.error_updating_document, e.getMessage())));

    friendRef
        .update("email", email)
        .addOnSuccessListener(aVoid -> textView.setText(getString(R.string.document_updated)))
        .addOnFailureListener(
            e -> textView.setText(getString(R.string.error_updating_document, e.getMessage())));
  }

  private void deleteFriendsDocument() {
    // Delete a specific document
    friendRef
        .delete()
        .addOnSuccessListener(aVoid -> textView.setText(getString(R.string.document_deleted)))
        .addOnFailureListener(
            e -> textView.setText(getString(R.string.error_deleting_document, e.getMessage())));
  }

  private void deleteSpecificDocument(String documentId) {
    // Delete a specific document
    usersRef
        .document(documentId)
        .delete()
        .addOnSuccessListener(aVoid -> textView.setText(getString(R.string.document_deleted)))
        .addOnFailureListener(
            e -> textView.setText(getString(R.string.error_deleting_document, e.getMessage())));
  }
}
