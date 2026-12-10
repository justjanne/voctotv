/*
 * Copyright (c) 2026. Janne Mareike Koschinski
 *
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0.
 * If a copy of the MPL was not distributed with this file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package de.justjanne.voctotv.api

import de.justjanne.voctotv.voctoweb.api.VoctowebApi
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.assertThrows
import retrofit2.HttpException
import kotlin.test.Ignore
import kotlin.test.Test

class ConferenceTest {
    private val api: VoctowebApi = TestApi

    @Test
    fun loadConference() =
        runTest {
            println(api.conference.get("39c3"))
        }

    @Test
    fun loadConferenceList() =
        runTest {
            println(api.conference.list())
        }

    @Test
    fun loadConferenceMissing() =
        runTest {
            assertThrows<HttpException> { api.conference.get("01c3") }
        }
}
