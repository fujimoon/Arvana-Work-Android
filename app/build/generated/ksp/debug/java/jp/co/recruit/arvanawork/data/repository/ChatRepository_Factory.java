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
public final class ChatRepository_Factory implements Factory<ChatRepository> {
  private final Provider<ApiService> apiProvider;

  public ChatRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public ChatRepository get() {
    return newInstance(apiProvider.get());
  }

  public static ChatRepository_Factory create(Provider<ApiService> apiProvider) {
    return new ChatRepository_Factory(apiProvider);
  }

  public static ChatRepository newInstance(ApiService api) {
    return new ChatRepository(api);
  }
}
