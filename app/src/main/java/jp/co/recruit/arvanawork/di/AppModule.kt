package jp.co.recruit.arvanawork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jp.co.recruit.arvanawork.data.api.ApiService
import jp.co.recruit.arvanawork.data.repository.*
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAuthRepository(apiService: ApiService): AuthRepository = AuthRepository(apiService)

    @Provides
    @Singleton
    fun provideJobRepository(apiService: ApiService): JobRepository = JobRepository(apiService)

    @Provides
    @Singleton
    fun provideChatRepository(apiService: ApiService): ChatRepository = ChatRepository(apiService)

    @Provides
    @Singleton
    fun provideMemoRepository(apiService: ApiService): MemoRepository = MemoRepository(apiService)

    @Provides
    @Singleton
    fun provideReportRepository(apiService: ApiService): ReportRepository = ReportRepository(apiService)
}
