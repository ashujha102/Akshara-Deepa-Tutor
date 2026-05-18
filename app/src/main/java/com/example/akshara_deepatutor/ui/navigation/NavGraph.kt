package com.example.akshara_deepatutor.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Dashboard : Screen("dashboard")
    object Syllabus : Screen("syllabus/{subjectId}") {
        fun createRoute(subjectId: String) = "syllabus/$subjectId"
    }
    object Quiz : Screen("quiz/{quizId}") {
        fun createRoute(quizId: String) = "quiz/$quizId"
    }
    object Analytics : Screen("analytics")
    object Profile : Screen("profile")
}
