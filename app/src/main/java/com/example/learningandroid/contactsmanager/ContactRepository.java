package com.example.learningandroid.contactsmanager;

import android.app.Application;
import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ContactRepository {
  private final IContactDAO contactDAO;
  private final ExecutorService executor;

  public ContactRepository(Application application) {
    ContactDatabase database = ContactDatabase.getInstance(application);
    this.contactDAO = database.getContactDAO();

    // Doing job in background thread
    this.executor = Executors.newSingleThreadExecutor();
    // Doing job in main thread -> UI thread -> updating UI
    //    Handler handler = new Handler(Looper.getMainLooper());
  }

  // Methods in DAO being executed from repository
  public void addContact(Contact contact) {
    this.executor.execute(() -> contactDAO.insert(contact));
  }

  public void removeContact(Contact contact) {
    this.executor.execute(() -> contactDAO.delete(contact));
  }

  public LiveData<List<Contact>> getAllContacts() {
    return contactDAO.getAllContacts();
  }
}
