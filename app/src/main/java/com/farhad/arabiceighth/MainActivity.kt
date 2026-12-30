```kotlin
package com.farhad.arabiceighth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items as lazyItems
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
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
    var currentScreen by remember { mutableStateOf("home") }
    var selectedLesson by remember { mutableIntStateOf(1) }

    fun goBack() {
        currentScreen = when (currentScreen) {
            "lessons" -> "home"
            "lessonMenu" -> "lessons"
            "vocabulary" -> "lessonMenu"
            "flashcards" -> "lessonMenu"
            "quiz" -> "lessonMenu"
            "grammar" -> "home"
            else -> "home"
        }
    }

    BackHandler(enabled = currentScreen != "home") {
        goBack()
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Navy
    ) {
        when (currentScreen) {
            "home" -> HomeScreen(
                onVocabularyClick = {
                    currentScreen = "lessons"
                },
                onGrammarClick = {
                    currentScreen = "grammar"
                }
            )

            "lessons" -> LessonListScreen(
                onLessonSelected = { lesson ->
                    selectedLesson = lesson
                    currentScreen = "lessonMenu"
                },
                onBack = {
                    currentScreen = "home"
                }
            )

            "lessonMenu" -> LessonMenuScreen(
                lessonNumber = selectedLesson,
                onVocabulary = {
                    currentScreen = "vocabulary"
                },
                onFlashcards = {
                    currentScreen = "flashcards"
                },
                onQuiz = {
                    currentScreen = "quiz"
                },
                onBack = {
                    currentScreen = "lessons"
                }
            )

            "vocabulary" -> VocabularyScreen(
                lessonNumber = selectedLesson,
                onBack = {
                    currentScreen = "lessonMenu"
                }
            )

            "flashcards" -> FlashcardScreen(
                lessonNumber = selectedLesson,
                onBack = {
                    currentScreen = "lessonMenu"
                }
            )

            "quiz" -> VocabularyQuizScreen(
                lessonNumber = selectedLesson,
                onBack = {
                    currentScreen = "lessonMenu"
                }
            )

            "grammar" -> GrammarScreen(
                onBack = {
                    currentScreen = "home"
                }
            )
        }
    }
}

@Composable
private fun HomeScreen(
    onVocabularyClick: () -> Unit,
    onGrammarClick: () -> Unit
) {
    val menuItems = listOf(
        Triple("آموزش لغات", "واژگان ۱۰ درس کتاب", "📚"),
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
            gridItems(menuItems) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(142.dp)
                        .clickable {
                            when (item.first) {
                                "آموزش لغات" -> onVocabularyClick()
                                "قواعد عربی" -> onGrammarClick()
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
    onLessonSelected: (Int) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← بازگشت", color = Gold)
        }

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
            lazyItems(VocabularyData.lessons) { lesson ->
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
private fun LessonMenuScreen(
    lessonNumber: Int,
    onVocabulary: () -> Unit,
    onFlashcards: () -> Unit,
    onQuiz: () -> Unit,
    onBack: () -> Unit
) {
    val lesson = VocabularyData.getLesson(lessonNumber)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            TextButton(onClick = onBack) {
                Text("← بازگشت", color = Gold)
            }
        }

        Spacer(Modifier.height(25.dp))

        Text(
            text = lesson?.title ?: "درس $lessonNumber",
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = Gold
        )

        Spacer(Modifier.height(10.dp))

        Text(
            text = "${lesson?.words?.size ?: 0} واژه آموزشی",
            color = Light,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(30.dp))

        LessonOptionCard(
            emoji = "📖",
            title = "مشاهده واژگان",
            description = "مشاهده کلمات، معنی و تلفظ",
            onClick = onVocabulary
        )

        Spacer(Modifier.height(14.dp))

        LessonOptionCard(
            emoji = "🃏",
            title = "تمرین فلش‌کارت",
            description = "یادگیری معنی واژه‌ها با تمرین",
            onClick = onFlashcards
        )

        Spacer(Modifier.height(14.dp))

        LessonOptionCard(
            emoji = "🏆",
            title = "آزمون چهارگزینه‌ای",
            description = "سنجش یادگیری و دریافت نمره",
            onClick = onQuiz
        )
    }
}

@Composable
private fun LessonOptionCard(
    emoji: String,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBlue
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji, fontSize = 34.sp)

            Spacer(Modifier.width(16.dp))

            Column {
                Text(
                    text = title,
                    color = Gold,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    text = description,
                    color = Light,
                    fontSize = 13.sp
                )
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
        TextButton(onClick = onBack) {
            Text("← بازگشت", color = Gold)
        }

        Text(
            text = lesson?.title ?: "واژگان درس",
            color = Gold,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        if (lesson == null) {
            Text(
                text = "درس مورد نظر پیدا نشد.",
                color = Light
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                lazyItems(lesson.words) { word ->
                    VocabularyWordCard(word)
                }
            }
        }
    }
}

@Composable
private fun VocabularyWordCard(
    word: ArabicWord
) {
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
```
