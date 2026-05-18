package com.example.akshara_deepatutor.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.akshara_deepatutor.model.Chapter
import com.example.akshara_deepatutor.ui.components.AppCard
import com.example.akshara_deepatutor.ui.theme.RoyalBlue
import com.example.akshara_deepatutor.ui.theme.SuccessGreen
import com.example.akshara_deepatutor.ui.theme.TextGray
import com.example.akshara_deepatutor.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SyllabusScreen(
    subjectId: String,
    viewModel: MainViewModel,
    onBackClick: () -> Unit,
    onTakeQuiz: (String) -> Unit,
) {
    val subjects by viewModel.subjects.collectAsState()
    val subject = subjects.find { it.id == subjectId } ?: return

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = subject.name, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 8.dp
            ) {
                Button(
                    onClick = { onTakeQuiz(subjectId) },
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                ) {
                    Text("Take Subject Quiz", fontSize = 18.sp)
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                val completedCount = subject.chapters.count { it.isCompleted }
                val progress = if (subject.chapters.isEmpty()) 0f else completedCount.toFloat() / subject.chapters.size

                AppCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Course Progress",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp),
                            color = RoyalBlue,
                            trackColor = RoyalBlue.copy(alpha = 0.1f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "$completedCount of ${subject.chapters.size} chapters completed",
                            fontSize = 14.sp,
                            color = TextGray
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Chapters",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            items(subject.chapters) { chapter ->
                ChapterItem(
                    chapter = chapter,
                ) { viewModel.toggleChapterCompletion(subjectId, chapter.id) }
            }
        }
    }
}

@Composable
fun ChapterItem(chapter: Chapter, onToggle: () -> Unit) {
    AppCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = chapter.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (chapter.isCompleted) SuccessGreen else MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = chapter.description,
                    fontSize = 14.sp,
                    color = TextGray
                )
            }
            Checkbox(
                checked = chapter.isCompleted,
                onCheckedChange = { onToggle() },
                colors = CheckboxDefaults.colors(checkedColor = SuccessGreen)
            )
        }
    }
}
