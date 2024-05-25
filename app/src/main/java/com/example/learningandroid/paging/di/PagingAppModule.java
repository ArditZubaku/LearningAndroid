package com.example.learningandroid.paging.di;

import android.content.Context;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.RequestOptions;
import com.example.learningandroid.R;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@Module
@InstallIn(SingletonComponent.class)
public class PagingAppModule {
  @Provides
  @Singleton
  public RequestManager getGlide(@ApplicationContext Context context) {
    return Glide.with(context)
        .applyDefaultRequestOptions(
            new RequestOptions().error(R.drawable.ic_image).placeholder(R.drawable.ic_image));
  }
}
