package jp.co.recruit.arvanawork.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import jp.co.recruit.arvanawork.data.api.ApiService;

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
public final class JobRepository_Factory implements Factory<JobRepository> {
  private final Provider<ApiService> apiProvider;

  public JobRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public JobRepository get() {
    return newInstance(apiProvider.get());
  }

  public static JobRepository_Factory create(Provider<ApiService> apiProvider) {
    return new JobRepository_Factory(apiProvider);
  }

  public static JobRepository newInstance(ApiService api) {
    return new JobRepository(api);
  }
}
