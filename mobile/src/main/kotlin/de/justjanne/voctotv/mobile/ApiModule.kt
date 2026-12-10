/*
 * Copyright (c) 2026. Janne Mareike Koschinski
 *
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0.
 * If a copy of the MPL was not distributed with this file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package de.justjanne.voctotv.mobile

import android.content.Context
import com.apollographql.apollo.ApolloClient
import dagger.Module
import dagger.Provides
import dagger.Reusable
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import de.justjanne.voctotv.common.util.UserAgentInterceptor
import de.justjanne.voctotv.voctoweb.api.VoctowebApi
import kotlinx.serialization.json.Json
import okhttp3.Cache
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.io.File
import javax.inject.Named

@Module
@InstallIn(SingletonComponent::class)
internal object ApiModule {
    @Provides
    @Named("endpointVod")
    fun provideVodEndpoint(
        @ApplicationContext context: Context,
    ): String = context.resources.getString(R.string.api_url_vod)

    @Provides
    @Named("endpointGraphQL")
    fun provideGraphQLEndpoint(
        @ApplicationContext context: Context,
    ): String = context.resources.getString(R.string.api_url_graphql)

    @Provides
    @Named("endpointLive")
    fun provideLiveEndpoint(
        @ApplicationContext context: Context,
    ): String = context.resources.getString(R.string.api_url_live)

    @Provides
    @Reusable
    fun provideApi(
        client: OkHttpClient,
        @Named("endpointVod") endpointVod: String,
        @Named("endpointLive") endpointLive: String,
    ): VoctowebApi {
        val contentType = "application/json".toMediaType()
        val json =
            Json {
                ignoreUnknownKeys = true
            }
        val vod =
            Retrofit
                .Builder()
                .baseUrl(endpointVod)
                .addConverterFactory(json.asConverterFactory(contentType))
                .client(client)
                .build()
        val live =
            Retrofit
                .Builder()
                .baseUrl(endpointLive)
                .addConverterFactory(json.asConverterFactory(contentType))
                .client(client)
                .build()
        return VoctowebApi.build(vod, live)
    }

    @Provides
    @Reusable
    fun provideGraphQLClient(
        @Named("endpointGraphQL") endpointGraphQL: String,
    ): ApolloClient =
        ApolloClient
            .Builder()
            .serverUrl(endpointGraphQL)
            .build()

    @Provides
    @Reusable
    fun provideClient(
        @ApplicationContext context: Context,
    ): OkHttpClient =
        OkHttpClient
            .Builder()
            .addNetworkInterceptor(
                UserAgentInterceptor("${BuildConfig.APPLICATION_ID}/${BuildConfig.VERSION_NAME}"),
            ).cache(
                Cache(
                    directory = File(context.cacheDir, "http_cache"),
                    maxSize = 50L * 1024L * 1024L,
                ),
            ).build()
}
