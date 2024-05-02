package com.example.learningandroid.contactsmanager;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

// If you need to use context inside ViewModel, you can use AndroidViewModel
public class ContactViewModel extends AndroidViewModel {
  private final ContactRepository repository;

  public ContactViewModel(@NonNull Application application) {
    super(application);
    this.repository = new ContactRepository(application);
  }

  public LiveData<List<Contact>> getAllContacts() {
    return repository.getAllContacts();
  }

  public void addContact(Contact contact) {
    repository.addContact(contact);
  }

  public void removeContact(Contact contact) {
    repository.removeContact(contact);
  }
}
