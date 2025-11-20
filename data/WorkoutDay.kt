package com.example.calendar.data

data class WorkoutDay(
    val day: Int,
    val themeRes: Int,
    val focusRes: Int,
    val exercisesRes: Int,
    val imageRes: Int,
    val isRestDay: Boolean = false
)