package com.example.onepieceensiklopedia.data.repository

import android.util.Log
import com.example.onepieceensiklopedia.data.model.Lore
import com.example.onepieceensiklopedia.data.model.OnePiece
import com.example.onepieceensiklopedia.data.model.Organisasi
import com.example.onepieceensiklopedia.data.network.RetrofitClient

class OnePieceRepository {

    suspend fun getOnePieceData(): List<OnePiece> {
        return try {
            RetrofitClient.instance.getOnePieceData()
        } catch (e: Exception) {
            Log.e("REPO_DEBUG", "Error getOnePieceData: ${e.message}")
            emptyList()
        }
    }

    suspend fun getOrganisasiData(): List<Organisasi> {
        return try {
            // Panggil langsung dari RetrofitClient
            val response = RetrofitClient.instance.getOrganisasiData()
            Log.d("DEBUG_FINAL", "Berhasil! Jumlah data: ${response.size}")
            response
        } catch (e: Exception) {
            // Tangkap pesan error mendalam
            Log.e("DEBUG_FINAL", "Gagal total: ", e)
            emptyList()
        }
    }

    suspend fun getAllLore(): List<Lore> {
        val lore1 = try { RetrofitClient.instance.getLoreData() } catch (e: Exception) {
            Log.e("REPO_DEBUG", "Error Lore1: ${e.message}"); emptyList()
        }

        val lore2 = try { RetrofitClient.instance.getLoreGeografiData() } catch (e: Exception) {
            Log.e("REPO_DEBUG", "Error Lore2: ${e.message}"); emptyList()
        }

        return lore1 + lore2
    }
}