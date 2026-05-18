package com.example.akshara_deepatutor.model

data class Subject(
    val id: String,
    val name: String,
    val icon: Int, // Resource ID
    val chapters: List<Chapter>,
    val color: Long // Hex color for the card
)

data class Chapter(
    val id: String,
    val title: String,
    val description: String,
    var isCompleted: Boolean = false
)

data class Quiz(
    val id: String,
    val subjectId: String,
    val title: String,
    val questions: List<Question>
)

data class Question(
    val id: String,
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

data class StudentProfile(
    val name: String,
    val grade: String,
    val streak: Int,
    val overallProgress: Float,
    val badges: List<String>
)
