package com.example.learningandroid.sports;

public class Sport {
  private final String name;
  private final int image;

  public Sport(String name, int image) {
    this.name = name;
    this.image = image;
  }

  public String getName() {
    return name;
  }

  public int getImage() {
    return image;
  }
}
