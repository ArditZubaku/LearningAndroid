package com.example.learningandroid.firestore;

public class Friend {
  private String name;
  private String email;

  public Friend() {
    // Required for Firestore
  }

  public Friend(String name, String email) {
    this.name = name;
    this.email = email;
  }

  public String getName() {
    return name;
  }

  public String getEmail() {
    return email;
  }
}
