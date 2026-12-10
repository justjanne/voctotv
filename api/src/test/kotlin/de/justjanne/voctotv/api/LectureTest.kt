/*
 * Copyright (c) 2026. Janne Mareike Koschinski
 *
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0.
 * If a copy of the MPL was not distributed with this file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package de.justjanne.voctotv.api

import de.justjanne.voctotv.voctoweb.api.VoctowebApi
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.ExperimentalSerializationApi
import org.junit.jupiter.api.assertThrows
import retrofit2.HttpException
import kotlin.test.Ignore
import kotlin.test.Test

class LectureTest {
    private val api: VoctowebApi = TestApi

    @Test
    fun loadLecture() =
        runTest {
            println(api.lecture.get("341961a3-599d-52b9-8262-34c1757c9698"))
        }

    @Test
    fun loadLectureList() =
        runTest {
            println(api.lecture.list())
        }

    @Test
    fun loadLectureRecent() =
        runTest {
            println(api.lecture.listRecent())
        }

    @Test
    fun loadLecturePopular() =
        runTest {
            println(api.lecture.listPopular(2026))
        }

    @Test
    fun loadLectureMissing() =
        runTest {
            assertThrows<HttpException> { api.lecture.get("00000000-0000-0000-0000-000000000000") }
        }

    @Test
    fun searchLecture() =
        runTest {
            println(api.lecture.search("gpn"))
        }
}
