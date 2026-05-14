package com.example.nammakathenationalpride.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nammakathenationalpride.model.Hero
import com.example.nammakathenationalpride.ui.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeroListScreen(
    viewModel: MainViewModel,
    district: String,
    onHeroClick: (String) -> Unit,
    onBack: () -> Unit
) {
    val heroes = viewModel.getHeroesByDistrict(district)
    val isEnglish = viewModel.currentLanguage == "en"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(district) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(heroes) { hero ->
                HeroCard(hero, isEnglish, onClick = { onHeroClick(hero.id) })
            }
        }
    }
}

@Composable
fun HeroCard(hero: Hero, isEnglish: Boolean, onClick: () -> Unit) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isEnglish) hero.name.en else hero.name.kn,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                
                IconButton(onClick = {
                    val gmmIntentUri = Uri.parse("geo:${hero.latitude},${hero.longitude}?q=${Uri.encode(hero.name.en + " Memorial")}")
                    val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                    mapIntent.setPackage("com.google.android.apps.maps")
                    context.startActivity(mapIntent)
                }) {
                    Icon(Icons.Default.Place, contentDescription = "Find Statue", tint = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (isEnglish) hero.description.en else hero.description.kn,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isEnglish) "Tap to read story →" else "ಕಥೆ ಓದಲು ಟ್ಯಾಪ್ ಮಾಡಿ →",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}