package com.example.learningandroid.contactsmanager;

import android.os.Bundle;
import android.util.Log;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.ActivityContactsManagerAppBinding;
import java.util.ArrayList;
import java.util.Collections;

public class ContactsManagerApp extends AppCompatActivity {
  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }
    setContentView(R.layout.activity_contacts_manager_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    // Binding:
    ActivityContactsManagerAppBinding mainBinding =
        DataBindingUtil.setContentView(this, R.layout.activity_contacts_manager_app);
    ContactClickHandlers clickHandlers = new ContactClickHandlers(this);

    mainBinding.setClickHandler(clickHandlers);

    // RecyclerView:
    RecyclerView recyclerView = mainBinding.contactAppRecyclerView;
    recyclerView.setLayoutManager(new LinearLayoutManager(this));
    recyclerView.setHasFixedSize(true);

    // Database:
    // Data Source:
    //    ContactDatabase contactDatabase = ContactDatabase.getInstance(this);

    // ViewModel:
    ContactViewModel contactViewModel = new ViewModelProvider(this).get(ContactViewModel.class);

    // Inserting a new contact for testing:
    //    Contact contact = new Contact("John Doe", "john@gmail.com");
    //    contactViewModel.addContact(contact);

    // Adapter:
    ContactAdapter contactAdapter = new ContactAdapter(new ArrayList<>());
    recyclerView.setAdapter(contactAdapter);

    contactViewModel
        .getAllContacts()
        .observe(
            this,
            contacts -> {
              Log.v("ContactsManagerApp", "Contacts: " + contacts.toString());
              Log.v("ContactsManagerApp", "Contacts size: " + contacts.size());
              Log.v("ContactsManagerApp", "Inserted " + contacts.get(contacts.size() - 1));
              Collections.reverse(contacts);
              contactAdapter.setContacts(contacts);
            });

    // Swipe to delete:
    new ItemTouchHelper(
            new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
              @Override
              public boolean onMove(
                  @NonNull RecyclerView recyclerView,
                  @NonNull RecyclerView.ViewHolder viewHolder,
                  @NonNull RecyclerView.ViewHolder target) {
                return false;
              }

              @Override
              public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                Contact contact = contactAdapter.getContacts().get(position);
                contactViewModel.removeContact(contact);
              }
            })
        .attachToRecyclerView(recyclerView);
  }
}
