package jp.co.recruit.arvanawork.ui.chat;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import jp.co.recruit.arvanawork.data.repository.ChatRepository;
import jp.co.recruit.arvanawork.data.socket.SocketManager;

@ScopeMetadata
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
public final class ChatViewModel_Factory implements Factory<ChatViewModel> {
  private final Provider<ChatRepository> chatRepositoryProvider;

  private final Provider<SocketManager> socketManagerProvider;

  private final Provider<Context> contextProvider;

  public ChatViewModel_Factory(Provider<ChatRepository> chatRepositoryProvider,
      Provider<SocketManager> socketManagerProvider, Provider<Context> contextProvider) {
    this.chatRepositoryProvider = chatRepositoryProvider;
    this.socketManagerProvider = socketManagerProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ChatViewModel get() {
    return newInstance(chatRepositoryProvider.get(), socketManagerProvider.get(), contextProvider.get());
  }

  public static ChatViewModel_Factory create(Provider<ChatRepository> chatRepositoryProvider,
      Provider<SocketManager> socketManagerProvider, Provider<Context> contextProvider) {
    return new ChatViewModel_Factory(chatRepositoryProvider, socketManagerProvider, contextProvider);
  }

  public static ChatViewModel newInstance(ChatRepository chatRepository,
      SocketManager socketManager, Context context) {
    return new ChatViewModel(chatRepository, socketManager, context);
  }
}
