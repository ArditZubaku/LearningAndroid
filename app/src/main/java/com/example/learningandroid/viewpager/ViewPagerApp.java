package com.example.learningandroid.viewpager;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.example.learningandroid.R;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class ViewPagerApp extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_view_pager_app);
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    ViewPager2 viewPager2 = findViewById(R.id.viewPager2);
    MyViewPagerAdapter adapter =
        new MyViewPagerAdapter(getSupportFragmentManager(), getLifecycle());

    adapter.addFragment(new Fragment1());
    adapter.addFragment(new Fragment2());
    adapter.addFragment(new Fragment3());

    viewPager2.setAdapter(adapter);
    viewPager2.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);

    TabLayout tabLayout = findViewById(R.id.tabLayout);
    new TabLayoutMediator(tabLayout, viewPager2, (tab, position) -> tab.setText("Tab " + (position + 1)))
        .attach();
  }
}
