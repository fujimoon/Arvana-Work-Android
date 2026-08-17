package jp.co.recruit.arvanawork.ui.jobs;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import jp.co.recruit.arvanawork.data.repository.JobRepository;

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
public final class JobsViewModel_Factory implements Factory<JobsViewModel> {
  private final Provider<JobRepository> jobRepositoryProvider;

  public JobsViewModel_Factory(Provider<JobRepository> jobRepositoryProvider) {
    this.jobRepositoryProvider = jobRepositoryProvider;
  }

  @Override
  public JobsViewModel get() {
    return newInstance(jobRepositoryProvider.get());
  }

  public static JobsViewModel_Factory create(Provider<JobRepository> jobRepositoryProvider) {
    return new JobsViewModel_Factory(jobRepositoryProvider);
  }

  public static JobsViewModel newInstance(JobRepository jobRepository) {
    return new JobsViewModel(jobRepository);
  }
}
