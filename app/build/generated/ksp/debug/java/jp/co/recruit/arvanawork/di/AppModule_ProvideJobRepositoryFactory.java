package jp.co.recruit.arvanawork.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import jp.co.recruit.arvanawork.data.api.ApiService;
import jp.co.recruit.arvanawork.data.repository.JobRepository;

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
public final class AppModule_ProvideJobRepositoryFactory implements Factory<JobRepository> {
  private final Provider<ApiService> apiServiceProvider;

  public AppModule_ProvideJobRepositoryFactory(Provider<ApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public JobRepository get() {
    return provideJobRepository(apiServiceProvider.get());
  }

  public static AppModule_ProvideJobRepositoryFactory create(
      Provider<ApiService> apiServiceProvider) {
    return new AppModule_ProvideJobRepositoryFactory(apiServiceProvider);
  }

  public static JobRepository provideJobRepository(ApiService apiService) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideJobRepository(apiService));
  }
}
