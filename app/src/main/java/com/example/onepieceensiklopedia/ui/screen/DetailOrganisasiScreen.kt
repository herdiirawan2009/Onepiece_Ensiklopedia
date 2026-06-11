package com.example.onepieceensiklopedia.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.onepieceensiklopedia.data.model.Organisasi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailOrganisasiScreen(organisasi: Organisasi, navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(organisasi.name ?: "Detail Organisasi") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                if (!organisasi.imageUrl.isNullOrEmpty()) {
                    AsyncImage(
                        model = organisasi.imageUrl,
                        contentDescription = organisasi.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp),
                        contentScale = ContentScale.Crop
                    )
                }
            }
            item {
                Text(
                    text = organisasi.name ?: "Tanpa Nama",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            item {
                Text(
                    text = "Pemimpin: ${organisasi.leader ?: "-"}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            item {
                Text(
                    text = "Kapal: ${organisasi.ship ?: "-"}",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            item {
                Text(
                    text = organisasi.description ?: "Tidak ada deskripsi tersedia.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}