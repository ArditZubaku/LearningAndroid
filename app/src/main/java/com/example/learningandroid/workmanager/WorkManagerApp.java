package com.example.learningandroid.workmanager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.example.learningandroid.R;

public class WorkManagerApp extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_work_manager_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    Button button = findViewById(R.id.workManagerButton);

    // Data:
    Data data = new Data.Builder().putInt("maxLimit", 100_000).build();

    // Constraints:
    // So basically the task will only execute when the device is charging
    Constraints constraints = new Constraints.Builder().setRequiresCharging(true).build();

    // Making use of worker:
    WorkRequest workRequest =
        new OneTimeWorkRequest.Builder(MyWorker.class)
            .setConstraints(constraints)
            .setInputData(data)
            .build();

    // Enqueue the request with WorkManager
    button.setOnClickListener(
        v -> WorkManager.getInstance(getApplicationContext()).enqueue(workRequest));

    // Monitoring the status of work manager
    WorkManager.getInstance(getApplicationContext())
        .getWorkInfoByIdLiveData(workRequest.getId())
        .observe(
            this,
            workInfo -> {
              // Execute when the state of the work request changes
              if (workInfo != null) {
                Toast.makeText(
                        WorkManagerApp.this,
                        "Status: " + workInfo.getState().name(),
                        Toast.LENGTH_SHORT)
                    .show();

                if (workInfo.getState().isFinished()) {
                  Data messageData = workInfo.getOutputData();

                  Toast.makeText(
                          WorkManagerApp.this,
                          "Message: " + messageData.getString("message"),
                          Toast.LENGTH_SHORT)
                      .show();
                }
              }
            });
  }
}
