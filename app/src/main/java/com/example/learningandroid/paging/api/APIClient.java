package com.example.learningandroid.paging.api;

import static com.example.learningandroid.paging.util.Utils.API_KEY;
import static com.example.learningandroid.paging.util.Utils.BASE_URL;

import androidx.annotation.NonNull;
import com.example.learningandroid.paging.model.MovieResponse;
import io.reactivex.rxjava3.core.Single;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Query;

public class APIClient {

  static APIInterface apiInterface;

  // Retrofit Instance
  public static APIInterface getAPIInterface() {
    if (apiInterface == null) {
      OkHttpClient.Builder httpClient = getBuilder();

      Retrofit retrofit =
          new Retrofit.Builder()
              .baseUrl(BASE_URL)
              .client(httpClient.build())
              .addConverterFactory(GsonConverterFactory.create())
              .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
              .build();

      apiInterface = retrofit.create(APIInterface.class);
    }

    return apiInterface;
  }

  @NonNull
  private static OkHttpClient.Builder getBuilder() {
    OkHttpClient.Builder httpClient = new OkHttpClient.Builder();

    httpClient.addInterceptor(
        chain -> {
          Request original = chain.request();
          HttpUrl originalHttpUrl = original.url();
          HttpUrl url = originalHttpUrl.newBuilder().addQueryParameter("api_key", API_KEY).build();

          Request.Builder requestBuilder = original.newBuilder().url(url);
          Request request = requestBuilder.build();

          return chain.proceed(request);
        });
    return httpClient;
  }

  public interface APIInterface {
    @GET("movie/popular")
    Single<MovieResponse> getMoviesByPage(@Query("page") int page);
  }
}
