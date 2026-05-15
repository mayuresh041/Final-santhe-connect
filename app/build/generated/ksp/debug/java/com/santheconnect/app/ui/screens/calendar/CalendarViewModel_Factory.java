package com.santheconnect.app.ui.screens.calendar;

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
public final class CalendarViewModel_Factory implements Factory<CalendarViewModel> {
  private final Provider<LocationRepository> locationRepositoryProvider;

  public CalendarViewModel_Factory(Provider<LocationRepository> locationRepositoryProvider) {
    this.locationRepositoryProvider = locationRepositoryProvider;
  }

  @Override
  public CalendarViewModel get() {
    return newInstance(locationRepositoryProvider.get());
  }

  public static CalendarViewModel_Factory create(
      Provider<LocationRepository> locationRepositoryProvider) {
    return new CalendarViewModel_Factory(locationRepositoryProvider);
  }

  public static CalendarViewModel newInstance(LocationRepository locationRepository) {
    return new CalendarViewModel(locationRepository);
  }
}
