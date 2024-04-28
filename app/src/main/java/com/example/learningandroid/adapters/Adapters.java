package com.example.learningandroid.adapters;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;

public class Adapters extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_adapters);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    // AdapterView
    ListView listView = findViewById(R.id.listView);

    // Data source
    String[] data = new String[] {"One", "Two", "Three", "Four", "Five"};

    // Adapter - acts as a bridge between an AdapterView and the underlying data for that view
    // ArrayAdapter is a type of adapter that works with arrays or lists
    // SimpleListItem1 is a built-in layout provided by Android - basically how each item in the
    // list should look
    ArrayAdapter<String> adapter =
        new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, data);

    MyCustomAdapter customAdapter = new MyCustomAdapter(this, data);

    listView.setAdapter(adapter);
    listView.setAdapter(customAdapter);
  }
}
