package com.example.learningandroid.contactsmanager;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface IContactDAO {
  @Insert
  void insert(Contact contact);

  @Delete
  void delete(Contact contact);

  @Query("SELECT * FROM contact")
  LiveData<List<Contact>> getAllContacts();
}
