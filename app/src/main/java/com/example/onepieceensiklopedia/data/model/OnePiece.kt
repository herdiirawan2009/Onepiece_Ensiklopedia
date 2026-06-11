package com.example.onepieceensiklopedia.data.model

import com.google.gson.annotations.SerializedName

data class OnePiece(
    @SerializedName("title")
    val title: String = "Tidak Diketahui",

    @SerializedName("description")
    val description: String = "Deskripsi tidak tersedia.",

    @SerializedName("image_url")
    val imageUrl: String = "",

    @SerializedName("canon_status")
    val canonStatus: String = "-",

    @SerializedName("life_status")
    val lifeStatus: String = "-",

    @SerializedName("faction")
    val faction: String = "-",

    @SerializedName("category")
    val category: String = "",

    @SerializedName("abilities_by_arc")
    val abilitiesByArc: Map<String, String> = emptyMap(),

    @SerializedName("confirmed_facts")
    val confirmedFacts: List<String> = emptyList(),

    @SerializedName("community_theories")
    val communityTheories: List<String> = emptyList()
)