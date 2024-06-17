package com.example.learningandroid.phonebook.models;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;
import com.example.learningandroid.BR;

public class User extends BaseObservable {
  private String username;
  private String phoneNumber;
  private String userGroup;

  public User() {}

  public User(String username, String phoneNumber, String userGroup) {
    this.username = username;
    this.phoneNumber = phoneNumber;
    this.userGroup = userGroup;
  }

  @Bindable
  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
    notifyPropertyChanged(BR.username);
  }

  @Bindable
  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
    notifyPropertyChanged(BR.phoneNumber);
  }

  @Bindable
  public String getUserGroup() {
    return userGroup;
  }

  public void setUserGroup(String userGroup) {
    this.userGroup = userGroup;
    notifyPropertyChanged(BR.userGroup);
  }
}
