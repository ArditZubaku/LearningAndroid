package com.example.learningandroid.journal.model;

import com.google.firebase.Timestamp;

public class Journal {
  private String title;
  private String thoughts;
  private String imageUrl;
  private String username;

  // Always have an empty constructor
  public Journal() {}

  public Journal(
      String title, String thoughts, String imageUrl, String username, Timestamp timeAdded) {
    this.title = title;
    this.thoughts = thoughts;
    this.imageUrl = imageUrl;
    this.username = username;
    this.timeAdded = timeAdded;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getThoughts() {
    return thoughts;
  }

  public String getImageUrl() {
    return imageUrl;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public Timestamp getTimeAdded() {
    return timeAdded;
  }

  private Timestamp timeAdded;
}
