package com.santheconnect.app.ui.screens.addlocation;

import com.santheconnect.app.data.remote.GeminiService;
import com.santheconnect.app.data.remote.StorageService;
import com.santheconnect.app.data.repository.AuthRepository;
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
public final class AddLocationViewModel_Factory implements Factory<AddLocationViewModel> {
  private final Provider<LocationRepository> locationRepositoryProvider;

  private final Provider<StorageService> storageServiceProvider;

  private final Provider<GeminiService> geminiServiceProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public AddLocationViewModel_Factory(Provider<LocationRepository> locationRepositoryProvider,
      Provider<StorageService> storageServiceProvider,
      Provider<GeminiService> geminiServiceProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.locationRepositoryProvider = locationRepositoryProvider;
    this.storageServiceProvider = storageServiceProvider;
    this.geminiServiceProvider = geminiServiceProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public AddLocationViewModel get() {
    return newInstance(locationRepositoryProvider.get(), storageServiceProvider.get(), geminiServiceProvider.get(), authRepositoryProvider.get());
  }

  public static AddLocationViewModel_Factory create(
      Provider<LocationRepository> locationRepositoryProvider,
      Provider<StorageService> storageServiceProvider,
      Provider<GeminiService> geminiServiceProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new AddLocationViewModel_Factory(locationRepositoryProvider, storageServiceProvider, geminiServiceProvider, authRepositoryProvider);
  }

  public static AddLocationViewModel newInstance(LocationRepository locationRepository,
      StorageService storageService, GeminiService geminiService, AuthRepository authRepository) {
    return new AddLocationViewModel(locationRepository, storageService, geminiService, authRepository);
  }
}
