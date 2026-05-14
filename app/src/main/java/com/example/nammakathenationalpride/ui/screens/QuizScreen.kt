package com.example.nammakathenationalpride.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.nammakathenationalpride.ui.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    viewModel: MainViewModel,
    heroId: String,
    onQuizComplete: () -> Unit,
    onBack: () -> Unit
) {
    val hero = viewModel.getHero(heroId) ?: return
    val isEnglish = viewModel.currentLanguage == "en"
    val questions = hero.quiz
    
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var quizFinished by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEnglish) "Hero Quiz" else "ವೀರರ ರಸಪ್ರಶ್ನೆ") },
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
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (!quizFinished) {
                val question = questions[currentQuestionIndex]
                
                Text(
                    text = "Question ${currentQuestionIndex + 1} / ${questions.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = if (isEnglish) question.question.en else question.question.kn,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                val options = if (isEnglish) question.options.en else question.options.kn
                options.forEachIndexed { index, option ->
                    Button(
                        onClick = {
                            if (index == question.answerIndex) {
                                score++
                            }
                            if (currentQuestionIndex < questions.size - 1) {
                                currentQuestionIndex++
                            } else {
                                quizFinished = true
                                if (score == questions.size) {
                                    viewModel.addBadge(heroId)
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        Text(text = option)
                    }
                }
            } else {
                Text(
                    text = if (isEnglish) "Quiz Completed!" else "ರಸಪ್ರಶ್ನೆ ಪೂರ್ಣಗೊಂಡಿದೆ!",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                val passed = score == questions.size
                Text(
                    text = if (isEnglish) 
                        "Your Score: $score / ${questions.size}" 
                    else 
                        "ನಿಮ್ಮ ಅಂಕಗಳು: $score / ${questions.size}",
                    style = MaterialTheme.typography.titleLarge
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                if (passed) {
                    Text(
                        text = "🎖️",
                        style = MaterialTheme.typography.displayLarge
                    )
                    Text(
                        text = if (isEnglish) 
                            "Congratulations! You earned a Heritage Badge!" 
                        else 
                            "ಅಭಿನಂದನೆಗಳು! ನೀವು ಹೆರಿಟೇಜ್ ಬ್ಯಾಡ್ಜ್ ಗಳಿಸಿದ್ದೀರಿ!",
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge
                    )
                } else {
                    Text(
                        text = if (isEnglish) 
                            "Try again to earn the badge!" 
                        else 
                            "ಬ್ಯಾಡ್ಜ್ ಪಡೆಯಲು ಮತ್ತೆ ಪ್ರಯತ್ನಿಸಿ!",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                Button(onClick = onQuizComplete) {
                    Text(if (isEnglish) "Continue" else "ಮುಂದುವರಿಸಿ")
                }
            }
        }
    }
}