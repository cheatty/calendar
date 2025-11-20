package com.example.calendar.data

import com.example.calendar.R

object WorkoutRepository {
    fun getWorkoutPlan(): List<WorkoutDay> {
        return listOf(
            WorkoutDay(1, R.string.chest_day, R.string.focus_strength_volume, R.array.day1_exercises, R.drawable.fit2),
            WorkoutDay(2, R.string.back_day, R.string.focus_width_thickness, R.array.day2_exercises, R.drawable.fit41),
            WorkoutDay(3, R.string.legs_day, R.string.focus_complex_development, R.array.day3_exercises, R.drawable.fit3),
            WorkoutDay(4, R.string.rest_day_theme, R.string.focus_recovery, R.array.day4_activities, R.drawable.engineering, true),
            WorkoutDay(5, R.string.chest_day, R.string.focus_upper_chest, R.array.day5_exercises, R.drawable.fit2),
            WorkoutDay(6, R.string.back_day, R.string.focus_detailing, R.array.day6_exercises, R.drawable.fit41),
            WorkoutDay(7, R.string.legs_day, R.string.focus_posterior, R.array.day7_exercises, R.drawable.fit3),
            WorkoutDay(8, R.string.rest_day_theme, R.string.focus_recovery, R.array.day8_activities, R.drawable.engineering, true),
            WorkoutDay(9, R.string.chest_day, R.string.focus_progression, R.array.day9_exercises, R.drawable.fit2),
            WorkoutDay(10, R.string.back_day, R.string.focus_technique, R.array.day10_exercises, R.drawable.fit41),
            WorkoutDay(11, R.string.legs_day, R.string.focus_depth, R.array.day11_exercises, R.drawable.fit3),
            WorkoutDay(12, R.string.rest_day_theme, R.string.focus_recovery, R.array.day12_activities, R.drawable.engineering, true),
            WorkoutDay(13, R.string.chest_day, R.string.focus_intensity, R.array.day13_exercises, R.drawable.fit2),
            WorkoutDay(14, R.string.back_day, R.string.focus_back_muscles, R.array.day14_exercises, R.drawable.fit41),
            WorkoutDay(15, R.string.legs_day, R.string.focus_glutes, R.array.day15_exercises, R.drawable.fit3),
            WorkoutDay(16, R.string.rest_day_theme, R.string.focus_recovery, R.array.day16_activities, R.drawable.engineering, true),
            WorkoutDay(17, R.string.chest_day, R.string.focus_new_stimuli, R.array.day17_exercises, R.drawable.fit2),
            WorkoutDay(18, R.string.back_day, R.string.focus_variety, R.array.day18_exercises, R.drawable.fit41),
            WorkoutDay(19, R.string.legs_day, R.string.focus_stability, R.array.day19_exercises, R.drawable.fit3),
            WorkoutDay(20, R.string.rest_day_theme, R.string.focus_recovery, R.array.day20_activities, R.drawable.engineering, true),
            WorkoutDay(21, R.string.chest_day, R.string.focus_pumping, R.array.day21_exercises, R.drawable.fit2),
            WorkoutDay(22, R.string.back_day, R.string.focus_combination, R.array.day22_exercises, R.drawable.fit41),
            WorkoutDay(23, R.string.legs_day, R.string.focus_volume, R.array.day23_exercises, R.drawable.fit3),
            WorkoutDay(24, R.string.rest_day_theme, R.string.focus_recovery, R.array.day24_activities, R.drawable.engineering, true),
            WorkoutDay(25, R.string.chest_day, R.string.focus_power, R.array.day25_exercises, R.drawable.fit2),
            WorkoutDay(26, R.string.back_day, R.string.focus_power, R.array.day26_exercises, R.drawable.fit41),
            WorkoutDay(27, R.string.legs_day, R.string.focus_power, R.array.day27_exercises, R.drawable.fit3),
            WorkoutDay(28, R.string.rest_day_theme, R.string.focus_recovery, R.array.day28_activities, R.drawable.engineering, true),
            WorkoutDay(29, R.string.full_body_day, R.string.focus_endurance, R.array.day29_exercises, R.drawable.fit2),
            WorkoutDay(30, R.string.completion_day, R.string.focus_analysis, R.array.day30_activities, R.drawable.engineering, true)
        )
    }
}