package jp.co.recruit.arvanawork.data.socket;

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
public final class SocketManager_Factory implements Factory<SocketManager> {
  private final Provider<Context> contextProvider;

  public SocketManager_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SocketManager get() {
    return newInstance(contextProvider.get());
  }

  public static SocketManager_Factory create(Provider<Context> contextProvider) {
    return new SocketManager_Factory(contextProvider);
  }

  public static SocketManager newInstance(Context context) {
    return new SocketManager(context);
  }
}
