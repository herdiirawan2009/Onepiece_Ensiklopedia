package com.example.onepieceensiklopedia.data.model

import com.google.gson.annotations.SerializedName

data class Lore(
    @SerializedName("id")
    val id: Int,
    @SerializedName("term")
    val term: String,
    @SerializedName("category")
    val category: String,
    @SerializedName("explanation")
    val explanation: String,
    @SerializedName("image_url")
    val imageUrl: String
)