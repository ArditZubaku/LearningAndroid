package com.example.learningandroid.quadraticequation;

import android.annotation.SuppressLint;
import android.view.View;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.example.learningandroid.databinding.ActivityQuadraticEquationAppBinding;

public class MyEquation extends BaseObservable {
  private String a;
  private String b;
  private String c;
  ActivityQuadraticEquationAppBinding binding;

  public MyEquation(ActivityQuadraticEquationAppBinding binding) {
    this.binding = binding;
  }

  @Bindable
  public String getA() {
    return a;
  }

  public void setA(String a) {
    this.a = a;
  }

  @Bindable
  public String getB() {
    return b;
  }

  public void setB(String b) {
    this.b = b;
  }

  @Bindable
  public String getC() {
    return c;
  }

  public void setC(String c) {
    this.c = c;
  }

  @SuppressLint("SetTextI18n")
  public void calculate(View view) {
    double a = Double.parseDouble(getA());
    double b = Double.parseDouble(getB());
    double c = Double.parseDouble(getC());

    double d = b * b - 4 * a * c;
    if (d > 0) {
      double x1 = (-b + Math.sqrt(d)) / (2 * a);
      double x2 = (-b - Math.sqrt(d)) / (2 * a);

      binding.quadraticEqResult.setText("x1 = " + x1 + ", x2 = " + x2);
    } else if (d == 0) {
      double x = -b / (2 * a);
      binding.quadraticEqResult.setText("x = " + x);
    } else {
      binding.quadraticEqResult.setText("No real roots");
    }
  }
}
