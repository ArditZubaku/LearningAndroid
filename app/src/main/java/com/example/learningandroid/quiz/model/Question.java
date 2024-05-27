package com.example.learningandroid.quiz.model;
;
import androidx.annotation.NonNull;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Question {

  @SerializedName("id")
  @Expose
  private Integer id;

  @SerializedName("question")
  @Expose
  private String question;

  @SerializedName("option1")
  @Expose
  private String option1;

  @SerializedName("option2")
  @Expose
  private String option2;

  @SerializedName("option3")
  @Expose
  private String option3;

  @SerializedName("option4")
  @Expose
  private String option4;

  @SerializedName("correctOption")
  @Expose
  private String correctOption;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getQuestion() {
    return question;
  }

  public String getOption1() {
    return option1;
  }

  public String getOption2() {
    return option2;
  }

  public String getOption3() {
    return option3;
  }

  public String getOption4() {
    return option4;
  }

  public String getCorrectOption() {
    return correctOption;
  }

  @NonNull
  @Override
  public String toString() {
    return "Question{"
        + "id="
        + id
        + ", question='"
        + question
        + '\''
        + ", option1='"
        + option1
        + '\''
        + ", option2='"
        + option2
        + '\''
        + ", option3='"
        + option3
        + '\''
        + ", option4='"
        + option4
        + '\''
        + ", correctOption='"
        + correctOption
        + '\''
        + '}';
  }
}
