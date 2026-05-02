package com.example.onepieceensiklopedia.network

import com.example.onepieceensiklopedia.model.OnePiece
import retrofit2.http.GET

interface ApiService {
    @GET("https://gist.githubusercontent.com/herdiirawan2009/a3d9b18eba42c1a6b4b2969fb5e2b7a7/raw/6aeccf7c102dd6c157e188079e44116bdf84a41f/onepiece_data.json")
    suspend fun getOnePieceData(): List<OnePiece>
}