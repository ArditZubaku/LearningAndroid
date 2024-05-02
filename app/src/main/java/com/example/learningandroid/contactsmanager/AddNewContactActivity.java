package com.example.learningandroid.contactsmanager;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.ActivityAddNewContactBinding;

public class AddNewContactActivity extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_add_new_contact);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    Contact contact = new Contact();
    ContactViewModel viewModel = new ViewModelProvider(this).get(ContactViewModel.class);
    ContactClickHandlers clickHandlers = new ContactClickHandlers(this, contact, viewModel);

    ActivityAddNewContactBinding addNewContactBinding =
        DataBindingUtil.setContentView(this, R.layout.activity_add_new_contact);

    addNewContactBinding.setContact(contact);
    addNewContactBinding.setClickHandler(clickHandlers);
  }
}
