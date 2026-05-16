package com.sahyadrisiri.app.ui.alerts;

import com.sahyadrisiri.app.data.repository.SahyadriRepository;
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
public final class AlertsViewModel_Factory implements Factory<AlertsViewModel> {
  private final Provider<SahyadriRepository> repoProvider;

  public AlertsViewModel_Factory(Provider<SahyadriRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public AlertsViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static AlertsViewModel_Factory create(Provider<SahyadriRepository> repoProvider) {
    return new AlertsViewModel_Factory(repoProvider);
  }

  public static AlertsViewModel newInstance(SahyadriRepository repo) {
    return new AlertsViewModel(repo);
  }
}
