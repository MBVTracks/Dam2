package com.example.myapplication.data.remote.di

import com.example.myapplication.data.remote.config.ApolloClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApolloModule {
    @Provides
    @Singleton
    fun provideApolloClient(): com.apollographql.apollo.ApolloClient {
        return ApolloClient.apolloClient
    }
}