package com.santheconnect.app.ui.screens.detail;

import com.santheconnect.app.data.repository.LocationRepository;
import com.santheconnect.app.data.repository.ReviewRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class DetailViewModel_Factory implements Factory<DetailViewModel> {
  private final Provider<LocationRepository> locationRepositoryProvider;

  private final Provider<ReviewRepository> reviewRepositoryProvider;

  public DetailViewModel_Factory(Provider<LocationRepository> locationRepositoryProvider,
      Provider<ReviewRepository> reviewRepositoryProvider) {
    this.locationRepositoryProvider = locationRepositoryProvider;
    this.reviewRepositoryProvider = reviewRepositoryProvider;
  }

  @Override
  public DetailViewModel get() {
    return newInstance(locationRepositoryProvider.get(), reviewRepositoryProvider.get());
  }

  public static DetailViewModel_Factory create(
      Provider<LocationRepository> locationRepositoryProvider,
      Provider<ReviewRepository> reviewRepositoryProvider) {
    return new DetailViewModel_Factory(locationRepositoryProvider, reviewRepositoryProvider);
  }

  public static DetailViewModel newInstance(LocationRepository locationRepository,
      ReviewRepository reviewRepository) {
    return new DetailViewModel(locationRepository, reviewRepository);
  }
}
