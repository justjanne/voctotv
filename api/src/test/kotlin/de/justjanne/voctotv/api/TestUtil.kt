/*
 * Copyright (c) 2026. Janne Mareike Koschinski
 *
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0.
 * If a copy of the MPL was not distributed with this file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

package de.justjanne.voctotv.api

import java.io.InputStream

object TestUtil {
    fun load(filename: String): InputStream =
        requireNotNull(javaClass.classLoader.getResourceAsStream(filename)) {
            "Could not load test resource: $filename"
        }
}
