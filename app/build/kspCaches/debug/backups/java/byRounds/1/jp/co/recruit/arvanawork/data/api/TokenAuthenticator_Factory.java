package jp.co.recruit.arvanawork.data.api;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class TokenAuthenticator_Factory implements Factory<TokenAuthenticator> {
  private final Provider<Context> contextProvider;

  public TokenAuthenticator_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public TokenAuthenticator get() {
    return newInstance(contextProvider.get());
  }

  public static TokenAuthenticator_Factory create(Provider<Context> contextProvider) {
    return new TokenAuthenticator_Factory(contextProvider);
  }

  public static TokenAuthenticator newInstance(Context context) {
    return new TokenAuthenticator(context);
  }
}
