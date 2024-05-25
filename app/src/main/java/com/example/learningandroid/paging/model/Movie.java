package com.example.learningandroid.paging.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Movie {
  @SerializedName("id")
  @Expose
  private int id;

  @SerializedName("poster_path")
  @Expose
  private String posterPath;

  @SerializedName("vote_average")
  @Expose
  private double voteAverage;

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getPosterPath() {
    return posterPath;
  }


  public double getVoteAverage() {
    return voteAverage;
  }

  @Override
  public boolean equals(Object o) {
    if (o == null) return false;
    return o == this;
  }
}
