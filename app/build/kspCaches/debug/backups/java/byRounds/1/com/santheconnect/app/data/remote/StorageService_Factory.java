package com.santheconnect.app.data.remote;

import com.google.firebase.storage.FirebaseStorage;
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
public final class StorageService_Factory implements Factory<StorageService> {
  private final Provider<FirebaseStorage> storageProvider;

  public StorageService_Factory(Provider<FirebaseStorage> storageProvider) {
    this.storageProvider = storageProvider;
  }

  @Override
  public StorageService get() {
    return newInstance(storageProvider.get());
  }

  public static StorageService_Factory create(Provider<FirebaseStorage> storageProvider) {
    return new StorageService_Factory(storageProvider);
  }

  public static StorageService newInstance(FirebaseStorage storage) {
    return new StorageService(storage);
  }
}
