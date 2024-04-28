package com.example.learningandroid.grocery;

public class Item {
  private final String title;
  private final String description;
  private final int image;

  public Item(String title, String description, int image) {
    this.title = title;
    this.description = description;
    this.image = image;
  }

  public String getTitle() {
    return title;
  }

  public int getImage() {
    return image;
  }

  public String getDescription() {
    return description;
  }
}
