/*
 * Copyright (c) 2026. Janne Mareike Koschinski
 *
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0.
 * If a copy of the MPL was not distributed with this file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package de.justjanne.voctotv.api

import de.justjanne.voctotv.voctoweb.api.ConferenceApi
import de.justjanne.voctotv.voctoweb.api.LectureApi
import de.justjanne.voctotv.voctoweb.api.ResourceApi
import de.justjanne.voctotv.voctoweb.api.StreamingApi
import de.justjanne.voctotv.voctoweb.api.VoctowebApi
import de.justjanne.voctotv.voctoweb.model.ConferenceModel
import de.justjanne.voctotv.voctoweb.model.LectureModel
import de.justjanne.voctotv.voctoweb.model.LiveConferenceModel
import de.justjanne.voctotv.voctoweb.model.ResourceModel
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromStream
import okhttp3.ResponseBody
import retrofit2.HttpException
import retrofit2.Response

@OptIn(ExperimentalSerializationApi::class)
object TestApi : VoctowebApi {
    override val conference = TestConferenceApi
    override val lecture = TestLectureApi
    override val resource = TestResourceApi
    override val streaming = TestStreamingApi

    inline fun <reified T> load(filename: String): T =
        Json.decodeFromStream<T>(
            TestApi.javaClass.classLoader.getResourceAsStream(filename)
                ?: throw HttpException(Response.error<T>(404, ResponseBody.EMPTY))
        )

    object TestConferenceApi : ConferenceApi {
        override suspend fun list(): ConferenceApi.ConferenceResult =
            load("conferences/index.json")

        override suspend fun get(id: String): ConferenceModel? =
            load("conferences/${id}.json")
    }

    object TestLectureApi : LectureApi {
        override suspend fun list(): LectureApi.LectureResult =
            load("events/index.json")

        override suspend fun listRecent(): LectureApi.LectureResult =
            load("events/recent.json")

        override suspend fun listPopular(year: Int): LectureApi.LectureResult =
            load("events/popular.json")

        override suspend fun listPromoted(): LectureApi.LectureResult =
            load("events/promoted.json")

        override suspend fun get(id: String): LectureModel? =
            load("events/${id}.json")

        override suspend fun search(query: String, page: Int): LectureApi.LectureResult =
            load("events/search/${query}.json")
    }

    object TestResourceApi : ResourceApi {
        override suspend fun list(): ResourceApi.ResourceResult =
            load("recordings/index.json")

        override suspend fun get(id: String): ResourceModel? =
            load("recordings/${id}.json")
    }

    object TestStreamingApi : StreamingApi {
        override suspend fun streams(): List<LiveConferenceModel> =
            load("streaming.json")
    }
}
