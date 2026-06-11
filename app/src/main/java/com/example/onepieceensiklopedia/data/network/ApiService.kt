package com.example.onepieceensiklopedia.data.network

import com.example.onepieceensiklopedia.data.model.Lore
import com.example.onepieceensiklopedia.data.model.OnePiece
import com.example.onepieceensiklopedia.data.model.Organisasi
import retrofit2.http.GET

interface ApiService {
    @GET("https://gist.githubusercontent.com/herdiirawan2009/a3d9b18eba42c1a6b4b2969fb5e2b7a7/raw/cc920beb8548c6e176a2c6746cbb6406d3ea8316/onepiece_data.json")
    suspend fun getOnePieceData(): List<OnePiece>

    @GET("https://gist.githubusercontent.com/herdiirawan2009/663538e8cd35473352d3f2f57d658974/raw/b06f790cd395c2a12aa1015e7198128d799f4bcb/organisasi_data.json")
    suspend fun getOrganisasiData(): List<Organisasi>

    @GET("https://gist.githubusercontent.com/herdiirawan2009/e91a7e6891a5bf3bd21d1602d51b239e/raw/bc1f84cbd3738864bd20e58438a8e6d13e5b2f1e/lore_data.json")
    suspend fun getLoreData(): List<Lore>

    @GET("https://gist.githubusercontent.com/herdiirawan2009/a4da410977e69319848d0e3cd14e8acc/raw/8907bc768dacce7ebb74c4a0463b1f52ab3c97a1/lore_geografi_dan_kekuasaan")
    suspend fun getLoreGeografiData(): List<Lore>
}