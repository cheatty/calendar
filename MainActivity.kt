package com.example.calendar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WorkoutApp()
                }
            }
        }
    }
}

@Composable
fun MyAppTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        content = content
    )
}

data class WorkoutDay(
    val day: Int,
    val theme: String,
    val focus: String,
    val exercises: List<String>,
    val imageRes: Int,
    val isRestDay: Boolean = false
)

object WorkoutRepository {
    fun getWorkoutPlan(): List<WorkoutDay> {
        return listOf(
            WorkoutDay(1, "Грудь", "Сила и объем", listOf("Жим штанги лежа", "Разводки гантелей", "Отжимания на брусьях"), R.drawable.fit2),
            WorkoutDay(2, "Спина", "Ширина и толщина", listOf("Становая тяга", "Тяга штанги в наклоне", "Тяга верхнего блока"), R.drawable.fit41),
            WorkoutDay(3, "Ноги", "Комплексное развитие", listOf("Приседания со штангой", "Выпады", "Сгибания ног лежа"), R.drawable.fit3),
            WorkoutDay(4, "Отдых", "Восстановление", listOf("Активное восстановление (прогулка, растяжка) или полный отдых"), R.drawable.engineering, true),
            WorkoutDay(5, "Грудь", "Верх грудных", listOf("Жим гантелей на наклонной скамье", "Сведение в кроссовере", "Отжимания"), R.drawable.fit2),
            WorkoutDay(30, "Завершение", "Анализ", listOf("Оцени прогресс", "Запланируй следующий месяц"), R.drawable.engineering, true)
        )
    }
}

@Composable
fun WorkoutApp() {
    var workoutPlan by remember { mutableStateOf(emptyList<WorkoutDay>()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        workoutPlan = WorkoutRepository.getWorkoutPlan()
        isLoading = false
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        if (isLoading) {
            LoadingIndicator()
        } else {
            WorkoutList(workoutPlan = workoutPlan)
        }
    }
}

@Composable
fun WorkoutList(workoutPlan: List<WorkoutDay>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
    ) {
        items(workoutPlan) { day ->
            WorkoutDayCard(day = day)
        }
    }
}

@Composable
fun LoadingIndicator() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Загрузка программы...",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun WorkoutDayCard(day: WorkoutDay) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "День ${day.day}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Image(
                painter = painterResource(id = day.imageRes),
                contentDescription = day.theme,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = day.theme,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Фокус: ${day.focus}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (day.isRestDay) {
                RestDayContent(activities = day.exercises)
            } else {
                ExercisesContent(exercises = day.exercises)
            }
        }
    }
}

@Composable
private fun ExercisesContent(exercises: List<String>) {
    Column {
        Text(
            text = "Ключевые упражнения:",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(4.dp))

        exercises.forEach { exercise ->
            Text(
                text = "• $exercise",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 2.dp)
            )
        }
    }
}

@Composable
private fun RestDayContent(activities: List<String>) {
    Column {
        Text(
            text = "💤 День восстановления",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.fillMaxWidth(),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        activities.forEach { activity ->
            Text(
                text = activity,
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MyAppTheme {
        WorkoutApp()
    }
}