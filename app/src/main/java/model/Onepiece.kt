package com.example.onepieceensiklopedia.model

import com.google.gson.annotations.SerializedName

data class OnePiece(
    @SerializedName("title")
    val title: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("image_url")
    val imageUrl: String
)