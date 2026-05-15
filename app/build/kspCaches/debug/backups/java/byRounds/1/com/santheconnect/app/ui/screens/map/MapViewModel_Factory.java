package com.santheconnect.app.ui.screens.map;

import com.santheconnect.app.data.repository.LocationRepository;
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
public final class MapViewModel_Factory implements Factory<MapViewModel> {
  private final Provider<LocationRepository> locationRepositoryProvider;

  public MapViewModel_Factory(Provider<LocationRepository> locationRepositoryProvider) {
    this.locationRepositoryProvider = locationRepositoryProvider;
  }

  @Override
  public MapViewModel get() {
    return newInstance(locationRepositoryProvider.get());
  }

  public static MapViewModel_Factory create(
      Provider<LocationRepository> locationRepositoryProvider) {
    return new MapViewModel_Factory(locationRepositoryProvider);
  }

  public static MapViewModel newInstance(LocationRepository locationRepository) {
    return new MapViewModel(locationRepository);
  }
}
