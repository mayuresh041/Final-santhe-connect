package com.santheconnect.app.di;

import com.santheconnect.app.data.local.LocationDao;
import com.santheconnect.app.data.local.SantheDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideLocationDaoFactory implements Factory<LocationDao> {
  private final Provider<SantheDatabase> databaseProvider;

  public DatabaseModule_ProvideLocationDaoFactory(Provider<SantheDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public LocationDao get() {
    return provideLocationDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideLocationDaoFactory create(
      Provider<SantheDatabase> databaseProvider) {
    return new DatabaseModule_ProvideLocationDaoFactory(databaseProvider);
  }

  public static LocationDao provideLocationDao(SantheDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideLocationDao(database));
  }
}
