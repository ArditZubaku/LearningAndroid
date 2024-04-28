package com.example.learningandroid.volumecalculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;

import java.util.ArrayList;

public class VolumeCalculatorApp extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_volume_calculator_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    GridView gridView = findViewById(R.id.volumeCalculatorGridView);

    ArrayList<Shape> shapes = createShapeList();

    VolumeCalculatorAdapter adapter = new VolumeCalculatorAdapter(shapes, this);

    gridView.setAdapter(adapter);
    gridView.setNumColumns(2);

    gridView.setOnItemClickListener(
        (parent, view, position, id) -> startActivity(new Intent(this, Sphere.class)));
  }

  private ArrayList<Shape> createShapeList() {
    ArrayList<Shape> shapes = new ArrayList<>();
    shapes.add(new Shape("Cube", R.drawable.cube));
    shapes.add(new Shape("Cylinder", R.drawable.cylinder));
    shapes.add(new Shape("Sphere", R.drawable.sphere));
    shapes.add(new Shape("Prism", R.drawable.prism));
    return shapes;
  }
}
