package com.example.akshara_deepatutor.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.akshara_deepatutor.ui.components.AppButton
import com.example.akshara_deepatutor.ui.theme.RoyalBlue
import com.example.akshara_deepatutor.ui.theme.SuccessGreen
import com.example.akshara_deepatutor.ui.theme.TextGray
import com.example.akshara_deepatutor.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    quizId: String,
    viewModel: MainViewModel,
    onQuizComplete: (Int, Int) -> Unit,
    onBackClick: () -> Unit,
) {
    val quiz = viewModel.getQuizForSubject(quizId)
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var showResults by remember { mutableStateOf(false) }

    val currentQuestion = quiz.questions[currentQuestionIndex]
    var timeLeft by remember { mutableIntStateOf(60) }

    LaunchedEffect(key1 = timeLeft) {
        if (timeLeft > 0 && !showResults) {
            kotlinx.coroutines.delay(1000L)
            timeLeft--
        } else if (timeLeft == 0) {
            onQuizComplete(score, quiz.questions.size)
            showResults = true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quiz: ${quiz.title}") },
                actions = {
                    Box(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (timeLeft < 10) Color.Red.copy(alpha = 0.1f) else RoyalBlue.copy(alpha = 0.1f))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "00:${timeLeft.toString().padStart(2, '0')}",
                            color = if (timeLeft < 10) Color.Red else RoyalBlue,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }
            )
        }
    ) { padding ->
        if (showResults) {
            QuizResults(score = score, total = quiz.questions.size, onBackClick = onBackClick)
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(24.dp)
            ) {
                // Progress
                LinearProgressIndicator(
                    progress = { (currentQuestionIndex + 1).toFloat() / quiz.questions.size },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = RoyalBlue
                )
                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "Question ${currentQuestionIndex + 1} of ${quiz.questions.size}",
                    color = TextGray,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = currentQuestion.text,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 32.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                currentQuestion.options.forEachIndexed { index, option ->
                    OptionItem(
                        text = option,
                        isSelected = selectedOptionIndex == index,
                        onClick = { selectedOptionIndex = index }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Spacer(modifier = Modifier.weight(1f))

                AppButton(
                    text = if (currentQuestionIndex == quiz.questions.size - 1) "Finish" else "Next",
                    onClick = {
                        if (selectedOptionIndex == currentQuestion.correctAnswerIndex) {
                            score++
                        }
                        if (currentQuestionIndex < quiz.questions.size - 1) {
                            currentQuestionIndex++
                            selectedOptionIndex = -1
                        } else {
                            onQuizComplete(score, quiz.questions.size)
                            showResults = true
                        }
                    },
                    enabled = selectedOptionIndex != -1
                )
            }
        }
    }
}

@Composable
fun OptionItem(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(if (isSelected) RoyalBlue.copy(alpha = 0.1f) else Color.Transparent)
            .border(
                width = 2.dp,
                color = if (isSelected) RoyalBlue else TextGray.copy(alpha = 0.2f),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(20.dp)
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) RoyalBlue else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun QuizResults(score: Int, total: Int, onBackClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Quiz Completed!", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = RoyalBlue)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Your Score", fontSize = 18.sp, color = TextGray)
        Text(
            text = "$score / $total",
            fontSize = 64.sp,
            fontWeight = FontWeight.Black,
            color = SuccessGreen
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = if (score == total) "Perfect Score! Keep it up!" else "Good job! Review the weak areas and try again.",
            textAlign = TextAlign.Center,
            color = TextGray
        )
        Spacer(modifier = Modifier.height(48.dp))
        AppButton(text = "Go Back to Syllabus", onClick = onBackClick)
    }
}
