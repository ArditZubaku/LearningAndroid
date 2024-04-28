package com.example.learningandroid.sports;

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

public class SportsApp extends AppCompatActivity implements ItemClickListener {

  ArrayList<Sport> sports = createSportsList();

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_sports_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    RecyclerView recyclerView = findViewById(R.id.sportsAppRecyclerView);
    SportsAdapter adapter = new SportsAdapter(sports);
    recyclerView.setAdapter(adapter);

    // Set the layout manager to position the items
    recyclerView.setLayoutManager(new LinearLayoutManager(this));

    adapter.setClickListener(this);
  }

  private ArrayList<Sport> createSportsList() {
    return new ArrayList<Sport>() {
      {
        add(new Sport("Soccer", R.drawable.football));
        add(new Sport("Basketball", R.drawable.basketball));
        add(new Sport("Tennis", R.drawable.tennis));
        add(new Sport("Volleyball", R.drawable.volley));
        add(new Sport("Ping Pong", R.drawable.ping));
      }
    };
  }

  @Override
  public void onClick(View view, int position) {
    Toast.makeText(
            getApplicationContext(), "Sport: " + sports.get(position).getName(), Toast.LENGTH_SHORT)
        .show();
  }
}
