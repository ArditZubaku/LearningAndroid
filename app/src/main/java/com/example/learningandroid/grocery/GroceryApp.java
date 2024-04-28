package com.example.learningandroid.grocery;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.learningandroid.R;

import java.util.ArrayList;

public class GroceryApp extends AppCompatActivity implements ItemClickListener {
  ArrayList<Item> items = createItems();

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_grocery_app);
    // Hide the toolbar
    if (getSupportActionBar() != null) {
      getSupportActionBar().hide();
    }
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    RecyclerView recyclerView = findViewById(R.id.recyclerView);
    RecyclerAdapter adapter = new RecyclerAdapter(items);
    recyclerView.setAdapter(adapter);
    LinearLayoutManager layoutManager = new LinearLayoutManager(this);
    recyclerView.setLayoutManager(layoutManager);

    adapter.setClickListener(this);
  }

  private ArrayList<Item> createItems() {
    ArrayList<Item> items = new ArrayList<>();
    items.add(new Item("Vegetables", "Fresh and organic", R.drawable.vegetables));
    items.add(new Item("Fruit", "Sweet and juicy", R.drawable.fruit));
    items.add(new Item("Bread", "Freshly baked", R.drawable.bread));
    items.add(new Item("Milk", "Fresh and creamy", R.drawable.milk));
    items.add(new Item("Beverage", "Refreshing drinks", R.drawable.beverage));
    items.add(new Item("Popcorn", "Crunchy and salty", R.drawable.popcorn));
    return items;
  }

  @Override
  public void onClick(View v, int position) {
    Toast.makeText(
            getApplicationContext(),
            "You chose: " + items.get(position).getTitle(),
            Toast.LENGTH_SHORT)
        .show();
  }
}
