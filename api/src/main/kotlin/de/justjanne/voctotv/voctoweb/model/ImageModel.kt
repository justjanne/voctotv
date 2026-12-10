package de.justjanne.voctotv.voctoweb.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ImageModel(
    @SerialName("type") val type: String,
    @SerialName("url") val url: String,
    @SerialName("mime_type") val mimeType: String,
)
