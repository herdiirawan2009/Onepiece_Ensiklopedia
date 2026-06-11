package com.example.onepieceensiklopedia.data.model

import com.google.gson.annotations.SerializedName

data class Organisasi(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String? = "Tanpa Nama",
    @SerializedName("leader") val leader: String? = "Tidak Diketahui",
    @SerializedName("ship") val ship: String? = "Tidak Ada Kapal",
    @SerializedName("description") val description: String? = "Deskripsi tidak tersedia.",
    @SerializedName("image_url") val imageUrl: String? = null,
    @SerializedName("affiliation") val affiliation: String? = "-",
    @SerializedName("bounty") val bounty: String? = "0",
    @SerializedName("is_active") val isActive: Boolean = false,
    @SerializedName("headquarters") val headquarters: String? = "Tidak Diketahui"
)