package jp.co.recruit.arvanawork.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import jp.co.recruit.arvanawork.data.api.ApiService;
import jp.co.recruit.arvanawork.data.repository.MemoRepository;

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
public final class AppModule_ProvideMemoRepositoryFactory implements Factory<MemoRepository> {
  private final Provider<ApiService> apiServiceProvider;

  public AppModule_ProvideMemoRepositoryFactory(Provider<ApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public MemoRepository get() {
    return provideMemoRepository(apiServiceProvider.get());
  }

  public static AppModule_ProvideMemoRepositoryFactory create(
      Provider<ApiService> apiServiceProvider) {
    return new AppModule_ProvideMemoRepositoryFactory(apiServiceProvider);
  }

  public static MemoRepository provideMemoRepository(ApiService apiService) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideMemoRepository(apiService));
  }
}
