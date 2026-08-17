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
public final class MemoRepository_Factory implements Factory<MemoRepository> {
  private final Provider<ApiService> apiProvider;

  public MemoRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public MemoRepository get() {
    return newInstance(apiProvider.get());
  }

  public static MemoRepository_Factory create(Provider<ApiService> apiProvider) {
    return new MemoRepository_Factory(apiProvider);
  }

  public static MemoRepository newInstance(ApiService api) {
    return new MemoRepository(api);
  }
}
