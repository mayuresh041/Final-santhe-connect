package com.santheconnect.app.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import com.santheconnect.app.data.local.LocationDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class LocationRepository_Factory implements Factory<LocationRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<LocationDao> locationDaoProvider;

  public LocationRepository_Factory(Provider<FirebaseFirestore> firestoreProvider,
      Provider<LocationDao> locationDaoProvider) {
    this.firestoreProvider = firestoreProvider;
    this.locationDaoProvider = locationDaoProvider;
  }

  @Override
  public LocationRepository get() {
    return newInstance(firestoreProvider.get(), locationDaoProvider.get());
  }

  public static LocationRepository_Factory create(Provider<FirebaseFirestore> firestoreProvider,
      Provider<LocationDao> locationDaoProvider) {
    return new LocationRepository_Factory(firestoreProvider, locationDaoProvider);
  }

  public static LocationRepository newInstance(FirebaseFirestore firestore,
      LocationDao locationDao) {
    return new LocationRepository(firestore, locationDao);
  }
}
