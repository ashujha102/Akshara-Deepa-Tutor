package com.example.akshara_deepatutor.viewmodel

import androidx.lifecycle.ViewModel
import com.example.akshara_deepatutor.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MainViewModel : ViewModel() {

    private val _subjects = MutableStateFlow<List<Subject>>(emptyList())
    val subjects: StateFlow<List<Subject>> = _subjects

    private val _profile = MutableStateFlow<StudentProfile?>(null)
    val profile: StateFlow<StudentProfile?> = _profile

    init {
        loadSampleData()
    }

    private fun loadSampleData() {
        val mathChapters = listOf(
            Chapter("1", "Arithmetic Progressions", "Learn about AP series"),
            Chapter("2", "Triangles", "Properties of triangles"),
            Chapter("3", "Circles", "Geometry of circles")
        )

        val scienceChapters = listOf(
            Chapter("4", "Chemical Reactions", "Basics of chemistry"),
            Chapter("5", "Life Processes", "Biology concepts"),
            Chapter("6", "Light", "Refraction and reflection")
        )

        _subjects.value = listOf(
            Subject("s1", "Mathematics", 0, mathChapters, 0xFF246EE9),
            Subject("s2", "Science", 0, scienceChapters, 0xFF673AB7),
            Subject("s3", "English", 0, emptyList(), 0xFF3F51B5)
        )

        _profile.value = StudentProfile(
            name = "Ashutosh Jha",
            grade = "10th Grade",
            streak = 5,
            overallProgress = 0.65f,
            badges = listOf("Fast Learner", "Quiz Master")
        )
    }

    fun toggleChapterCompletion(subjectId: String, chapterId: String) {
        val updatedSubjects = _subjects.value.map { subject ->
            if (subject.id == subjectId) {
                val updatedChapters = subject.chapters.map { chapter ->
                    if (chapter.id == chapterId) {
                        chapter.copy(isCompleted = !chapter.isCompleted)
                    } else chapter
                }
                subject.copy(chapters = updatedChapters)
            } else subject
        }
        _subjects.value = updatedSubjects
    }

    fun getQuizForSubject(subjectId: String): Quiz {
        return Quiz(
            id = "q1",
            subjectId = subjectId,
            title = "Weekly Review Quiz",
            questions = listOf(
                Question("1", "What is 2+2?", listOf("3", "4", "5", "6"), 1),
                Question("2", "Symbol for Water?", listOf("H2O", "CO2", "O2", "NaCl"), 0),
                Question("3", "Who is known as Father of Geometry?", listOf("Euclid", "Pythagoras", "Archimedes", "Newton"), 0)
            )
        )
    }
}
