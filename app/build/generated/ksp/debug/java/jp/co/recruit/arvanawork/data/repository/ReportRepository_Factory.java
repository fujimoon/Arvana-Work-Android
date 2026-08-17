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
public final class ReportRepository_Factory implements Factory<ReportRepository> {
  private final Provider<ApiService> apiProvider;

  public ReportRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public ReportRepository get() {
    return newInstance(apiProvider.get());
  }

  public static ReportRepository_Factory create(Provider<ApiService> apiProvider) {
    return new ReportRepository_Factory(apiProvider);
  }

  public static ReportRepository newInstance(ApiService api) {
    return new ReportRepository(api);
  }
}
