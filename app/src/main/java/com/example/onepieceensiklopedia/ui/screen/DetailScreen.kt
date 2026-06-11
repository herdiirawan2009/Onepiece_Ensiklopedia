package com.example.onepieceensiklopedia.ui.screen

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.onepieceensiklopedia.R
import com.example.onepieceensiklopedia.data.model.OnePiece
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailOnePieceScreen(item: OnePiece?, navController: NavController) {
    if (item == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Data tidak ditemukan")
        }
        return
    }

    var isSimulatingLoading by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(item.title) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                item {
                    AsyncImage(
                        model = item.imageUrl,
                        contentDescription = item.title,
                        placeholder = painterResource(id = R.drawable.ic_launcher_background),
                        error = painterResource(id = R.drawable.ic_launcher_background),
                        modifier = Modifier.height(250.dp).fillMaxWidth().clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
                item {
                    Text(text = item.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                }
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AssistChip(onClick = {}, label = { Text(item.canonStatus) })
                        val statusColor = when (item.lifeStatus) {
                            "Deceased" -> Color.Red
                            "Alive" -> Color.Green
                            else -> Color.Gray
                        }
                        AssistChip(onClick = {}, label = { Text(item.lifeStatus, color = statusColor) })
                        AssistChip(onClick = {}, label = { Text(item.faction) })
                    }
                }
                item {
                    Text(text = item.description, style = MaterialTheme.typography.bodyLarge)
                }
                item {
                    Text(text = "Kemampuan Per Arc", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                    item.abilitiesByArc.forEach { (arc, ability) ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(text = arc, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelLarge)
                                Text(text = ability, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
                item {
                    Text(text = "Fakta Resmi", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                    item.confirmedFacts.forEachIndexed { index, fact ->
                        val citation = if (index % 2 == 0) " [Manga]" else " [SBS]"
                        val annotatedText = buildAnnotatedString {
                            append(fact)
                            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)) {
                                append(citation)
                            }
                        }
                        Text(text = "• $annotatedText", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
                item {
                    Text(text = "Teori Komunitas", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                    item.communityTheories.forEach { theory ->
                        Text(text = "• $theory", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
            }
            Button(
                onClick = {
                    coroutineScope.launch {
                        isSimulatingLoading = true
                        delay(2000)
                        snackbarHostState.showSnackbar("Data ${item.title} berhasil disimpan!")
                        isSimulatingLoading = false
                    }
                },
                modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp).fillMaxWidth(),
                enabled = !isSimulatingLoading,
                shape = MaterialTheme.shapes.medium
            ) {
                if (isSimulatingLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
                } else {
                    Text("Simpan ke Favorit")
                }
            }
        }
    }
}