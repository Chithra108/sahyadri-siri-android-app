package com.sahyadrisiri.app.ui.report;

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
public final class ReportViewModel_Factory implements Factory<ReportViewModel> {
  private final Provider<SahyadriRepository> repoProvider;

  public ReportViewModel_Factory(Provider<SahyadriRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public ReportViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static ReportViewModel_Factory create(Provider<SahyadriRepository> repoProvider) {
    return new ReportViewModel_Factory(repoProvider);
  }

  public static ReportViewModel newInstance(SahyadriRepository repo) {
    return new ReportViewModel(repo);
  }
}
