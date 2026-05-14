package com.example.nammakathenationalpride.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nammakathenationalpride.ui.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val isEnglish = viewModel.currentLanguage == "en"
    val badges = viewModel.getBadges()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEnglish) "My Heritage Badges" else "ನನ್ನ ಹೆರಿಟೇಜ್ ಬ್ಯಾಡ್ಜ್‌ಗಳು") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (isEnglish) "Collected Badges" else "ಸಂಗ್ರಹಿಸಿದ ಬ್ಯಾಡ್ಜ್‌ಗಳು",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            if (badges.isEmpty()) {
                Text(
                    text = if (isEnglish) 
                        "No badges earned yet. Start reading stories to earn them!" 
                    else 
                        "ಇನ್ನೂ ಯಾವುದೇ ಬ್ಯಾಡ್ಜ್‌ಗಳನ್ನು ಗಳಿಸಿಲ್ಲ. ಅವುಗಳನ್ನು ಗಳಿಸಲು ಕಥೆಗಳನ್ನು ಓದಲು ಪ್ರಾರಂಭಿಸಿ!",
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(badges.toList()) { heroId ->
                        val hero = viewModel.getHero(heroId)
                        if (hero != null) {
                            BadgeItem(hero.name.en, hero.name.kn, isEnglish)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BadgeItem(nameEn: String, nameKn: String, isEnglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("🎖️", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = if (isEnglish) nameEn else nameKn,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}