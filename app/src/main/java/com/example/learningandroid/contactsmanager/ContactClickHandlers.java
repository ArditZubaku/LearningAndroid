package com.example.learningandroid.contactsmanager;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

public class ContactClickHandlers {
  private final Context context;
  private Contact contact;
  private ContactViewModel viewModel;

  public ContactClickHandlers(Context context) {
    this.context = context;
  }

  public ContactClickHandlers(Context context, Contact contact, ContactViewModel viewModel) {
    this.context = context;
    this.contact = contact;
    this.viewModel = viewModel;
  }

  public void onFABClicked(View v) {
    Intent intent = new Intent(v.getContext(), AddNewContactActivity.class);
    context.startActivity(intent);
  }

  public void onSaveButtonClicked(View v) {
    Log.v("ContactClickHandlers", "Save button clicked");
    Log.v("ContactClickHandlers", "Method1: " + contact.getName());
    Log.v("ContactClickHandlers", "Method1: " + contact.getEmail());
    if (contact.getName() == null || contact.getEmail() == null) {
      Toast.makeText(context, "Please fill all the fields", Toast.LENGTH_SHORT).show();
    } else {
      Intent intent = new Intent(v.getContext(), ContactsManagerApp.class);
      viewModel.addContact(contact);
      context.startActivity(intent);
    }
  }
}
