package com.santheconnect.app.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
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
public final class ReviewRepository_Factory implements Factory<ReviewRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  public ReviewRepository_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public ReviewRepository get() {
    return newInstance(firestoreProvider.get());
  }

  public static ReviewRepository_Factory create(Provider<FirebaseFirestore> firestoreProvider) {
    return new ReviewRepository_Factory(firestoreProvider);
  }

  public static ReviewRepository newInstance(FirebaseFirestore firestore) {
    return new ReviewRepository(firestore);
  }
}
