package com.wordcards.app.di

import android.content.Context
import com.wordcards.app.data.api.AuthApi
import com.wordcards.app.data.api.WordsApi
import com.wordcards.app.data.repository.AuthRepositoryImpl
import com.wordcards.app.data.repository.WordsRepositoryImpl
import com.wordcards.app.domain.repository.AuthRepository
import com.wordcards.app.domain.repository.WordsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import com.wordcards.app.data.local.SessionManager
import com.wordcards.app.data.local.ThemePreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    private const val BASE_URL = "http://10.0.2.2:8080/api/"

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    @Singleton
    fun provideWordsApi(retrofit: Retrofit): WordsApi = retrofit.create(WordsApi::class.java)

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi = retrofit.create(AuthApi::class.java)

    @Provides
    @Singleton
    fun provideTokenProvider(session: SessionManager): () -> String? = { session.getToken() }

    @Provides
    @Singleton
    fun provideSessionManager(@ApplicationContext context: Context): SessionManager =
        SessionManager(context)

    @Provides
    @Singleton
    fun provideThemePreferences(@ApplicationContext context: Context): ThemePreferences =
        ThemePreferences(context)

    @Provides
    @Singleton
    fun provideWordsRepository(
        api: WordsApi,
        tokenProvider: () -> String?
    ): WordsRepository = WordsRepositoryImpl(api, tokenProvider)

    @Provides
    @Singleton
    fun provideAuthRepository(api: AuthApi): AuthRepository = AuthRepositoryImpl(api)
}
