package jp.co.recruit.arvanawork.ui.memo;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import jp.co.recruit.arvanawork.data.repository.MemoRepository;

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
public final class MemoViewModel_Factory implements Factory<MemoViewModel> {
  private final Provider<MemoRepository> memoRepositoryProvider;

  public MemoViewModel_Factory(Provider<MemoRepository> memoRepositoryProvider) {
    this.memoRepositoryProvider = memoRepositoryProvider;
  }

  @Override
  public MemoViewModel get() {
    return newInstance(memoRepositoryProvider.get());
  }

  public static MemoViewModel_Factory create(Provider<MemoRepository> memoRepositoryProvider) {
    return new MemoViewModel_Factory(memoRepositoryProvider);
  }

  public static MemoViewModel newInstance(MemoRepository memoRepository) {
    return new MemoViewModel(memoRepository);
  }
}
