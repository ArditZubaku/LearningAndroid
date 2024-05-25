package com.example.learningandroid.paging.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.paging.LoadState;
import androidx.paging.LoadStateAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.LoadStateItemBinding;

public class MoviesLoadStateAdapter
    extends LoadStateAdapter<MoviesLoadStateAdapter.LoadStateViewHolder> {

  private final View.OnClickListener retryCallback;

  public MoviesLoadStateAdapter(View.OnClickListener retryCallback) {
    this.retryCallback = retryCallback;
  }

  @Override
  public void onBindViewHolder(
      @NonNull LoadStateViewHolder loadStateViewHolder, @NonNull LoadState loadState) {
    loadStateViewHolder.bind(loadState);
  }

  @NonNull
  @Override
  public LoadStateViewHolder onCreateViewHolder(
      @NonNull ViewGroup parent, @NonNull LoadState loadState) {
    return new LoadStateViewHolder(parent, retryCallback);
  }

  public static class LoadStateViewHolder extends RecyclerView.ViewHolder {
    private final ProgressBar progressBar;
    private final TextView errorMessage;
    private final Button retryButton;

    public LoadStateViewHolder(
        @NonNull ViewGroup parent, @NonNull View.OnClickListener retryCallback) {
      super(
          LayoutInflater.from(parent.getContext())
              .inflate(R.layout.load_state_item, parent, false));
      LoadStateItemBinding binding = LoadStateItemBinding.bind(itemView);
      progressBar = binding.pagingAppProgressBar;
      errorMessage = binding.pagingAppErrorMessage;
      retryButton = binding.pagingAppRetryButton;
      retryButton.setOnClickListener(retryCallback);
    }

    public void bind(LoadState loadState) {
      if (loadState instanceof LoadState.Error) {
        errorMessage.setText(((LoadState.Error) loadState).getError().getLocalizedMessage());
      }
      progressBar.setVisibility(loadState instanceof LoadState.Loading ? View.VISIBLE : View.GONE);
      retryButton.setVisibility(loadState instanceof LoadState.Error ? View.VISIBLE : View.GONE);
      errorMessage.setVisibility(loadState instanceof LoadState.Error ? View.VISIBLE : View.GONE);
    }
  }
}
