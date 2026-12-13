package com.example.myapplication1miguelbarruz.data.remote

import com.example.myapplication1miguelbarruz.BuildConfig
import com.example.myapplication1miguelbarruz.data.TokenManager
import com.example.myapplication1miguelbarruz.data.remote.apiServices.AlbumRestInt
import com.example.myapplication1miguelbarruz.data.remote.apiServices.AuthRestInt
import com.example.myapplication1miguelbarruz.data.remote.apiServices.UserRestInt
import com.example.myapplication1miguelbarruz.utils.Authenticator
import com.example.myapplication1miguelbarruz.utils.Interceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    fun provideHTTPLoggingInterceptor() : HttpLoggingInterceptor{
        val interceptor = HttpLoggingInterceptor()
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY)
        return interceptor
    }
    @Provides
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
        authInterceptor: Interceptor
    ): OkHttpClient{
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .addInterceptor(authInterceptor)
            .build()
    }
    @Provides
    fun providesRetrofit(okHttpClient: OkHttpClient) : Retrofit{
        return Retrofit.Builder()
            .baseUrl(BuildConfig.API_URL)
            .addConverterFactory(ScalarsConverterFactory.create())
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
    }
    @Provides
    fun providesUserService(retrofit: Retrofit): UserRestInt {
        return retrofit.create(UserRestInt::class.java)
    }
    @Provides
    fun providesAlbumService(retrofit: Retrofit): AlbumRestInt {
        return retrofit.create(AlbumRestInt::class.java)
    }
    @Singleton
    @Provides
    fun provideAuthInterceptor(tokenManager: TokenManager): Interceptor =
        Interceptor(tokenManager)
    @Singleton
    @Provides
    fun provideAuthAuthenticator(tokenManager: TokenManager, authApiService: Lazy<AuthRestInt>): Authenticator =
        Authenticator(tokenManager,authApiService)
}