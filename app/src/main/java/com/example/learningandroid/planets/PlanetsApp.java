package com.example.learningandroid.planets;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;

import java.util.ArrayList;

public class PlanetsApp extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_planets_app);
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

    ListView listView = findViewById(R.id.planetsListView);

    ArrayList<PlanetModel> planets = createPlanetList();

    PlanetAdapter planetAdapter = new PlanetAdapter(planets, this);

    listView.setAdapter(planetAdapter);

    // Handle click events
    listView.setOnItemClickListener(
        (parent, view, position, id) -> {
          PlanetModel planet = planets.get(position);
          Toast.makeText(getApplicationContext(), "Planet: " + planet.getName(), Toast.LENGTH_SHORT)
              .show();
        });
  }

  @NonNull
  private ArrayList<PlanetModel> createPlanetList() {
    ArrayList<PlanetModel> planets = new ArrayList<>();
    planets.add(
        new PlanetModel(
            "Mercury",
            "Mercury is the smallest planet in the Solar System and the closest to the Sun.",
            R.drawable.mercury));

    planets.add(
        new PlanetModel(
            "Venus",
            "Venus is the second planet from the Sun. It is named after the Roman goddess of love and beauty.",
            R.drawable.venus));

    planets.add(
        new PlanetModel(
            "Earth",
            "Earth is the third planet from the Sun and the only astronomical object known to harbor life.",
            R.drawable.earth));

    planets.add(
        new PlanetModel(
            "Mars",
            "Mars is the fourth planet from the Sun and the second-smallest planet in the Solar System.",
            R.drawable.mars));

    planets.add(
        new PlanetModel(
            "Jupiter",
            "Jupiter is the fifth planet from the Sun and the largest in the Solar System.",
            R.drawable.jupiter));

    planets.add(
        new PlanetModel(
            "Saturn",
            "Saturn is the sixth planet from the Sun and the second-largest in the Solar System.",
            R.drawable.saturn));

    planets.add(
        new PlanetModel(
            "Uranus",
            "Uranus is the seventh planet from the Sun. It has the third-largest planetary radius and fourth-largest planetary mass in the Solar System.",
            R.drawable.uranus));

    planets.add(
        new PlanetModel(
            "Neptune",
            "Neptune is the eighth and farthest known Solar planet from the Sun.",
            R.drawable.neptune));

    return planets;
  }
}
