package jp.co.recruit.arvanawork.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import jp.co.recruit.arvanawork.data.api.ApiService;
import jp.co.recruit.arvanawork.data.repository.ReportRepository;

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
public final class AppModule_ProvideReportRepositoryFactory implements Factory<ReportRepository> {
  private final Provider<ApiService> apiServiceProvider;

  public AppModule_ProvideReportRepositoryFactory(Provider<ApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public ReportRepository get() {
    return provideReportRepository(apiServiceProvider.get());
  }

  public static AppModule_ProvideReportRepositoryFactory create(
      Provider<ApiService> apiServiceProvider) {
    return new AppModule_ProvideReportRepositoryFactory(apiServiceProvider);
  }

  public static ReportRepository provideReportRepository(ApiService apiService) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideReportRepository(apiService));
  }
}
