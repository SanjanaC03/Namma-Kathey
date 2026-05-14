package com.example.nammakathenationalpride.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.nammakathenationalpride.ui.MainViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryScreen(
    viewModel: MainViewModel,
    heroId: String,
    onStartQuiz: () -> Unit,
    onBack: () -> Unit
) {
    val hero = viewModel.getHero(heroId) ?: return
    val isEnglish = viewModel.currentLanguage == "en"
    val pagerState = rememberPagerState(pageCount = { hero.story.size })
    val context = LocalContext.current
    
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    
    DisposableEffect(Unit) {
        val ttsInstance = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                // Initialize TTS
            }
        }
        tts = ttsInstance
        onDispose {
            ttsInstance.stop()
            ttsInstance.shutdown()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEnglish) hero.name.en else hero.name.kn) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val textToSpeak = if (isEnglish) 
                            hero.story[pagerState.currentPage].text.en 
                        else 
                            hero.story[pagerState.currentPage].text.kn
                        
                        tts?.language = if (isEnglish) Locale.US else Locale("kn", "IN")
                        tts?.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, null)
                    }) {
                        Icon(Icons.Default.VolumeUp, contentDescription = "Read Aloud")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                val storyPage = hero.story[page]
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Image Placeholder
                    Surface(
                        modifier = Modifier
                            .size(280.dp)
                            .padding(bottom = 24.dp),
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("🖼️ ${storyPage.image}", style = MaterialTheme.typography.titleMedium)
                        }
                    }
                    
                    Text(
                        text = if (isEnglish) storyPage.text.en else storyPage.text.kn,
                        style = MaterialTheme.typography.bodyLarge,
                        lineHeight = androidx.compose.ui.unit.TextUnit.Unspecified, // Default but safe
                        textAlign = TextAlign.Justify,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Navigation and Progress
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${pagerState.currentPage + 1} / ${hero.story.size}",
                    style = MaterialTheme.typography.labelLarge
                )

                if (pagerState.currentPage == hero.story.size - 1) {
                    Button(onClick = onStartQuiz) {
                        Text(if (isEnglish) "Take the Hero Quiz" else "ಕ್ವಿಜ್ ಪ್ರಾರಂಭಿಸಿ")
                    }
                }
            }
        }
    }
}