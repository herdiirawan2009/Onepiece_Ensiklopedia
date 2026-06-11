package com.example.onepieceensiklopedia.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.onepieceensiklopedia.data.model.Lore
import com.example.onepieceensiklopedia.ui.OnePieceViewModel

@Composable
fun LoreScreen(viewModel: OnePieceViewModel) {
    val listLore by viewModel.listLore.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else if (listLore.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Data belum tersedia")
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(listLore) { lore ->
                CardLore(lore)
            }
        }
    }
}

@Composable
fun CardLore(lore: Lore) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = lore.term ?: "Tanpa Nama",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(end = 100.dp)
                )
                AssistChip(
                    onClick = { },
                    label = { Text(lore.category ?: "Umum") },
                    modifier = Modifier.align(Alignment.TopEnd)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Perbaikan: Pengecekan URL gambar
            if (!lore.imageUrl.isNullOrEmpty()) {
                AsyncImage(
                    model = lore.imageUrl,
                    contentDescription = lore.term,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Text(text = lore.explanation ?: "Tidak ada penjelasan.", style = MaterialTheme.typography.bodyMedium)
        }
    }
}