package com.example.learningandroid.paging.activity;

import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import com.bumptech.glide.RequestManager;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.ActivityPagingAppBinding;
import com.example.learningandroid.paging.adapter.MoviesAdapter;
import com.example.learningandroid.paging.adapter.MoviesLoadStateAdapter;
import com.example.learningandroid.paging.util.GridSpace;
import com.example.learningandroid.paging.util.MovieComparator;
import com.example.learningandroid.paging.util.Utils;
import com.example.learningandroid.paging.viewmodel.MovieViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import io.reactivex.rxjava3.disposables.Disposable;
import javax.inject.Inject;

@AndroidEntryPoint
public class PagingAppMainActivity extends AppCompatActivity {

  private Disposable movieSubscription;
  MovieViewModel mainActivityViewModel;
  ActivityPagingAppBinding binding;
  MoviesAdapter moviesAdapter;

  @Inject RequestManager glide;

  @SuppressWarnings("ConstantConditions")
  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);

    binding = ActivityPagingAppBinding.inflate(getLayoutInflater());

    setContentView(binding.getRoot());
    ViewCompat.setOnApplyWindowInsetsListener(
        findViewById(R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
          v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
          return insets;
        });

    if (Utils.API_KEY == null || Utils.API_KEY.isEmpty()) {
      Toast.makeText(this, "Please add your API key in Utils.java", Toast.LENGTH_LONG).show();
    } else {
      mainActivityViewModel = new ViewModelProvider(this).get(MovieViewModel.class);
      moviesAdapter = new MoviesAdapter(new MovieComparator(), glide);

      initRecyclerViewAndAdapter();

      // Store the Disposable
      movieSubscription =
          mainActivityViewModel.moviePagingDataFlowable.subscribe(
              moviePagingData -> moviesAdapter.submitData(getLifecycle(), moviePagingData));
    }
  }

  private void initRecyclerViewAndAdapter() {
    GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
    binding.pagingAppRecyclerView.setLayoutManager(gridLayoutManager);

    binding.pagingAppRecyclerView.addItemDecoration(new GridSpace(2, 20, true));

    binding.pagingAppRecyclerView.setAdapter(
        moviesAdapter.withLoadStateFooter(new MoviesLoadStateAdapter(v -> moviesAdapter.retry())));

    gridLayoutManager.setSpanSizeLookup(
        new GridLayoutManager.SpanSizeLookup() {
          @Override
          public int getSpanSize(int position) {
            return moviesAdapter.getItemViewType(position) == MoviesAdapter.LOADING_ITEM ? 1 : 2;
          }
        });
  }

  @Override
  protected void onDestroy() {
    super.onDestroy();

    // Dispose the subscription when the activity is destroyed
    if (movieSubscription != null && !movieSubscription.isDisposed()) {
      movieSubscription.dispose();
    }
  }
}
