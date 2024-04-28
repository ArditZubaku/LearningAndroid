package com.example.learningandroid.services;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.learningandroid.R;

public class ServicesApp extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_services_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    Button startService = findViewById(R.id.servicesStartButton);
    Button stopService = findViewById(R.id.servicesStopButton);

    startService.setOnClickListener(
        v -> {
          Intent intent = new Intent(this, MyCustomService.class);
          startService(intent);
        });

    stopService.setOnClickListener(
        v -> {
          Intent intent = new Intent(this, MyCustomService.class);
          stopService(intent);
        });
    // EXPLANATION: In order for these services to work, you need to mention them in the
    // AndroidManifest.xml file.
  }
}
