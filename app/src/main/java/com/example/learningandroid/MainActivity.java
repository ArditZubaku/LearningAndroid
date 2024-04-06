package com.example.learningandroid;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.learningandroid.luckynumber.LuckyNumber;

public class MainActivity extends AppCompatActivity {

    int counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button button2 = findViewById(R.id.openWebsite);
        button2.setOnClickListener(v -> openWebPage());

        Button goToLuckyNumber = findViewById(R.id.goToLuckyNumber);
        goToLuckyNumber.setOnClickListener(v -> goToLuckyNumber());
    }

    void openWebPage() {
        final String googleDotCom = "https://www.google.com";

        Uri webPage = Uri.parse(googleDotCom);
        Intent intent = new Intent(Intent.ACTION_VIEW, webPage);

        startActivity(intent);
        //    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com")));
    }

    void goToLuckyNumber() {
        startActivity(new Intent(this, LuckyNumber.class));
    }
}
