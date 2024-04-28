package com.example.learningandroid.volumecalculator;

public class Shape {
  private final String name;
  private final int image;

  public Shape(String name, int image) {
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
