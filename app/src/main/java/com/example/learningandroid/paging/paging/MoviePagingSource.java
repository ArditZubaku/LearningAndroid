package com.example.learningandroid.paging.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.PagingState;
import androidx.paging.rxjava3.RxPagingSource;
import com.example.learningandroid.paging.api.APIClient;
import com.example.learningandroid.paging.model.Movie;
import com.example.learningandroid.paging.model.MovieResponse;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.List;

public class MoviePagingSource extends RxPagingSource<Integer, Movie> {
  @Nullable
  @Override
  public Integer getRefreshKey(@NonNull PagingState<Integer, Movie> pagingState) {
    return null;
  }

  @NonNull
  @Override
  public Single<LoadResult<Integer, Movie>> loadSingle(@NonNull LoadParams<Integer> loadParams) {
    try {
      int page = loadParams.getKey() == null ? 1 : loadParams.getKey();
      return APIClient.getAPIInterface()
          .getMoviesByPage(page)
          .subscribeOn(Schedulers.io())
          .map(MovieResponse::getResults)
          .map(movies -> toLoadResult(movies, page))
          .onErrorReturn(LoadResult.Error::new);
    } catch (Exception e) {
      return Single.just(new LoadResult.Error<>(e));
    }
  }

  private LoadResult<Integer, Movie> toLoadResult(List<Movie> movies, int page) {
    return new LoadResult.Page<>(movies, page == 1 ? null : page - 1, page + 1);
  }
}
