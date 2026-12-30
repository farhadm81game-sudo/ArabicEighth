
package com.farhad.arabiceighth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF102447)
private val Gold = Color(0xFFFFC857)
private val CardBlue = Color(0xFF1B355E)
private val Light = Color(0xFFF4F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Gold,
                    background = Navy,
                    surface = CardBlue,
                    onPrimary = Navy,
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            ) {
                ArabicEighthApp()
            }
        }
    }
}

@Composable
fun ArabicEighthApp() {
    var selectedLesson by remember { mutableStateOf<Int?>(null) }

    BackHandler(enabled = selectedLesson != null) {
        selectedLesson = null
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Navy
    ) {
        if (selectedLesson == null) {
            HomeScreen(
                onVocabularyClick = {
                    selectedLesson = -1
                }
            )
        } else if (selectedLesson == -1) {
            LessonListScreen(
                onLessonSelected = { selectedLesson = it }
            )
        } else {
            VocabularyScreen(
                lessonNumber = selectedLesson!!,
                onBack = { selectedLesson = -1 }
            )
        }
    }
}

@Composable
private fun HomeScreen(onVocabularyClick: () -> Unit) {
    val items = listOf(
        Triple("آموزش لغات", "واژه‌های ۱۰ درس کتاب", "📚"),
        Triple("قواعد عربی", "یادگیری و تمرین قواعد", "🧩"),
        Triple("آزمون تصویری", "یادگیری با تصویر", "🖼️"),
        Triple("آزمون جامع", "سنجش آموخته‌ها", "🏆"),
        Triple("ترجمه و مکالمه", "عربی و فارسی", "💬"),
        Triple("مرور لایتنر", "مرور هوشمند واژه‌ها", "🔁")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "عربی هشتم",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Gold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "قدم‌به‌قدم تا تسلط بر عربی",
            color = Light,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(22.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(142.dp)
                        .clickable {
                            if (item.first == "آموزش لغات") {
                                onVocabularyClick()
                            }
                        },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = CardBlue
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(item.third, fontSize = 30.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            item.first,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Gold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            item.second,
                            fontSize = 11.sp,
                            color = Light
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonListScreen(
    onLessonSelected: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp)
    ) {
        Text(
            text = "📚 واژگان کتاب عربی هشتم",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = Gold
        )

        Spacer(Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(VocabularyData.lessons) { lesson ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onLessonSelected(lesson.lesson)
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = CardBlue
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = lesson.title,
                            color = Gold,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "${lesson.words.size} واژه",
                            color = Light,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VocabularyScreen(
    lessonNumber: Int,
    onBack: () -> Unit
) {
    val lesson = VocabularyData.getLesson(lessonNumber)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "← بازگشت",
                color = Gold,
                modifier = Modifier.clickable { onBack() },
                fontSize = 16.sp
            )

            Spacer(Modifier.width(18.dp))

            Text(
                text = lesson?.title ?: "واژگان درس",
                color = Gold,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(16.dp))

        if (lesson == null) {
            Text("درس مورد نظر پیدا نشد.", color = Light)
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(lesson.words) { word ->
                    VocabularyWordCard(word)
                }
            }
        }
    }
}

@Composable
private fun VocabularyWordCard(word: ArabicWord) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBlue
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = word.arabic,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Gold
            )

            Spacer(Modifier.height(8.dp))

            ArabicPronunciationButton(word = word.arabic)

            Spacer(Modifier.height(10.dp))

            Text(
                text = word.meaning,
                fontSize = 18.sp,
                color = Color.White
            )

            if (word.note.isNotBlank()) {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = word.note,
                    fontSize = 13.sp,
                    color = Light
                )
            }
        }
    }
}
