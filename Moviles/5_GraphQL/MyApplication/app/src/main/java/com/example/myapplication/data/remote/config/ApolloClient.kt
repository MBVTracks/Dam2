package com.example.myapplication.data.remote.config

import com.apollographql.apollo.ApolloClient
import com.example.myapplication.BuildConfig

object ApolloClient {
    val apolloClient = ApolloClient.Builder()
        .serverUrl(BuildConfig.API_URL)
        .build()
}