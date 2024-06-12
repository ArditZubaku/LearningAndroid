package com.example.learningandroid.firebase;

import androidx.annotation.NonNull;

public class User {
  private String name;
  private String email;

  public User() {}

  public User(String name, String email) {
    this.name = name;
    this.email = email;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getEmail() {
    return email;
  }

  @NonNull
  @Override
  public String toString() {
    return "User{" + "name='" + getName() + '\'' + ", email='" + getEmail() + '\'' + '}';
  }
}
