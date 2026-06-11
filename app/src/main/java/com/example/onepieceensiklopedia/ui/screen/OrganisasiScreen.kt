package com.example.onepieceensiklopedia.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.onepieceensiklopedia.data.model.Organisasi
import com.example.onepieceensiklopedia.ui.OnePieceViewModel

@Composable
fun OrganisasiScreen(viewModel: OnePieceViewModel, navController: NavController) {
    val listOrganisasi by viewModel.listOrganisasi.collectAsState(initial = emptyList())
    val isLoading by viewModel.isLoading.collectAsState(initial = true)

    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else if (listOrganisasi.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Data organisasi tidak tersedia.")
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(listOrganisasi) { organisasi ->
                CardOrganisasi(organisasi, navController)
            }
        }
    }
}

@Composable
fun CardOrganisasi(organisasi: Organisasi, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navController.navigate("organisasi_detail/${organisasi.name ?: "unknown"}") },
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            if (!organisasi.imageUrl.isNullOrEmpty()) {
                AsyncImage(
                    model = organisasi.imageUrl,
                    contentDescription = organisasi.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
            }
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = organisasi.name ?: "Tanpa Nama", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Pemimpin: ${organisasi.leader ?: "-"}", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Kapal: ${organisasi.ship ?: "-"}", style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = organisasi.description ?: "Deskripsi tidak tersedia.", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}