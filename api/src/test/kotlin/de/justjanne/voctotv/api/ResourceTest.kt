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

class ResourceTest {
    private val api: VoctowebApi = TestApi

    @Test
    fun loadResource() =
        runTest {
            println(api.resource.get("94736"))
        }

    @Test
    fun loadResourceList() =
        runTest {
            println(api.resource.list())
        }

    @Test
    fun loadResourceMissing() =
        runTest {
            assertThrows<HttpException> { api.lecture.get("0") }
        }
}
