package com.example.onepieceensiklopedia.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.onepieceensiklopedia.data.model.OnePiece
import com.example.onepieceensiklopedia.ui.OnePieceViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DaftarOnePieceScreen(navController: NavController, viewModel: OnePieceViewModel) {
    val filteredData by viewModel.filteredData.collectAsState(initial = emptyList())
    val allData by viewModel.allData.collectAsState(initial = emptyList())
    val isLoading by viewModel.isLoading.collectAsState(initial = true)
    val isError by viewModel.isError.collectAsState(initial = false)
    val searchQuery by viewModel.searchQuery.collectAsState(initial = "")
    val selectedFaction by viewModel.selectedFaction.collectAsState(initial = "")
    val selectedCanon by viewModel.selectedCanon.collectAsState(initial = "")
    val selectedCategory by viewModel.selectedCategory.collectAsState(initial = "Beranda")

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(title = { Text(if (selectedCategory == "Beranda") "One Piece Encyclopedia" else "Ensiklopedia $selectedCategory") })

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.setSearchQuery(it) },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            placeholder = { Text("Cari informasi...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        LazyRow(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val factions = listOf("Straw Hat Pirates", "Marines", "Revolutionary Army", "Yonko")
            items(factions) { faction ->
                FilterChip(
                    selected = selectedFaction == faction,
                    onClick = { viewModel.selectFaction(if (selectedFaction == faction) "" else faction) },
                    label = { Text(faction) }
                )
            }
            val canonStatuses = listOf("Canon", "Non-Canon")
            items(canonStatuses) { status ->
                FilterChip(
                    selected = selectedCanon == status,
                    onClick = { viewModel.selectCanon(if (selectedCanon == status) "" else status) },
                    label = { Text(status) }
                )
            }
        }

        when {
            isLoading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            isError -> {
                Box(modifier = Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Gagal Memuat Data", color = Color.Red, style = MaterialTheme.typography.titleLarge)
                        Button(onClick = { viewModel.fetchData() }) { Text("Coba Lagi") }
                    }
                }
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    if (selectedCategory == "Beranda" && searchQuery.isEmpty()) {
                        item {
                            Text("Rekomendasi Populer", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(16.dp))
                            LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                items(allData.take(3)) { item -> CardRekomendasi(item, navController) }
                            }
                        }
                    }
                    items(filteredData) { item ->
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            CardDaftarLengkap(item, navController)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CardRekomendasi(item: OnePiece, navController: NavController) {
    Card(
        modifier = Modifier.width(200.dp).clickable { navController.navigate("detail/${item.title}") },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column {
            AsyncImage(model = item.imageUrl, contentDescription = item.title, modifier = Modifier.height(120.dp).fillMaxWidth(), contentScale = ContentScale.Crop)
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = item.title, style = MaterialTheme.typography.titleSmall, maxLines = 1)
            }
        }
    }
}

@Composable
fun CardDaftarLengkap(item: OnePiece, navController: NavController) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { navController.navigate("detail/${item.title}") },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            AsyncImage(model = item.imageUrl, contentDescription = item.title, modifier = Modifier.height(200.dp).fillMaxWidth(), contentScale = ContentScale.Crop)
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = item.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(text = item.faction, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelSmall)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = item.description, style = MaterialTheme.typography.bodyMedium, maxLines = 3)
            }
        }
    }
}