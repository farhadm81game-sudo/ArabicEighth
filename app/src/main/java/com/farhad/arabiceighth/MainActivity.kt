package com.farhad.arabiceighth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF102747)
private val DarkBlue = Color(0xFF18395E)
private val Gold = Color(0xFFFFC857)
private val Cream = Color(0xFFFFF8E8)
private val White = Color.White
private val Green = Color(0xFF23865A)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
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

    BackHandler(
        enabled = currentScreen != "home"
    ) {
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
                onBack = { currentScreen = "home" },
                onLessonClick = { number ->
                    selectedLesson = number
                    currentScreen = "lessonMenu"
                }
            )

            "lessonMenu" -> LessonMenuScreen(
                lessonNumber = selectedLesson,
                onBack = { currentScreen = "lessons" },
                onVocabulary = {
                    currentScreen = "vocabulary"
                },
                onFlashcards = {
                    currentScreen = "flashcards"
                },
                onQuiz = {
                    currentScreen = "quiz"
                }
            )

            "vocabulary" -> VocabularyScreen(
                lessonNumber = selectedLesson,
                onBack = { currentScreen = "lessonMenu" }
            )

            "flashcards" -> FlashcardScreen(
                lessonNumber = selectedLesson,
                onBack = { currentScreen = "lessonMenu" }
            )

            "quiz" -> VocabularyQuizScreen(
                lessonNumber = selectedLesson,
                onBack = { currentScreen = "lessonMenu" }
            )

            "grammar" -> GrammarScreen(
                onBack = { currentScreen = "home" }
            )
        }
    }
}

@Composable
private fun HomeScreen(
    onVocabularyClick: () -> Unit,
    onGrammarClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Navy)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(Modifier.height(35.dp))

        Text(
            text = "عَرَبِيّ",
            color = Gold,
            fontSize = 42.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "آموزش هوشمند عربی هشتم",
            color = White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "یادگیری آسان، تمرین و پیشرفت",
            color = Cream,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(35.dp))

        HomeMenuCard(
            emoji = "📚",
            title = "آموزش لغات",
            description = "واژگان ده درس کتاب درسی",
            onClick = onVocabularyClick
        )

        Spacer(Modifier.height(16.dp))

        HomeMenuCard(
            emoji = "📝",
            title = "آموزش قواعد",
            description = "یادگیری قواعد و مثال‌های آموزشی",
            onClick = onGrammarClick
        )

        Spacer(Modifier.weight(1f))

        Text(
            text = "عربی هشتم | نسخه آموزشی",
            color = Gold,
            fontSize = 13.sp
        )

        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun HomeMenuCard(
    emoji: String,
    title: String,
    description: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Cream
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = emoji,
                fontSize = 36.sp
            )

            Spacer(Modifier.width(18.dp))

            Column {
                Text(
                    text = title,
                    color = Navy,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    text = description,
                    color = DarkBlue,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun LessonListScreen(
    onBack: () -> Unit,
    onLessonClick: (Int) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Navy)
            .padding(16.dp)
    ) {

        ScreenHeader(
            title = "انتخاب درس",
            onBack = onBack
        )

        Spacer(Modifier.height(15.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(VocabularyData.lessons) { lesson ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onLessonClick(lesson.lesson)
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = Cream
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = "📖",
                            fontSize = 27.sp
                        )

                        Spacer(Modifier.width(15.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = "درس ${lesson.lesson}",
                                color = Navy,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = lesson.title,
                                color = DarkBlue,
                                fontSize = 14.sp
                            )
                        }

                        Text(
                            text = "←",
                            color = Navy,
                            fontSize = 25.sp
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
    onBack: () -> Unit,
    onVocabulary: () -> Unit,
    onFlashcards: () -> Unit,
    onQuiz: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Navy)
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        ScreenHeader(
            title = "درس $lessonNumber",
            onBack = onBack
        )

        Spacer(Modifier.height(35.dp))

        Text(
            text = "بخش موردنظر را انتخاب کن",
            color = Gold,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(25.dp))

        HomeMenuCard(
            emoji = "📚",
            title = "فهرست واژگان",
            description = "مشاهده معنی و تلفظ لغات",
            onClick = onVocabulary
        )

        Spacer(Modifier.height(16.dp))

        HomeMenuCard(
            emoji = "🃏",
            title = "فلش کارت",
            description = "تمرین و یادگیری با کارت‌های آموزشی",
            onClick = onFlashcards
        )

        Spacer(Modifier.height(16.dp))

        HomeMenuCard(
            emoji = "🎯",
            title = "آزمون چهارگزینه‌ای",
            description = "سنجش یادگیری واژگان درس",
            onClick = onQuiz
        )
    }
}

@Composable
private fun VocabularyScreen(
    lessonNumber: Int,
    onBack: () -> Unit
) {

    val lesson = VocabularyData.getLesson(lessonNumber)

    var searchText by remember {
        mutableStateOf("")
    }

    val filteredWords = lesson?.words?.filter {
        it.arabic.contains(searchText.trim()) ||
                it.meaning.contains(searchText.trim())
    } ?: emptyList()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Navy)
            .padding(16.dp)
    ) {

        ScreenHeader(
            title = "واژگان درس $lessonNumber",
            onBack = onBack
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("جستجوی واژه یا معنی...")
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = White,
                unfocusedTextColor = White,
                focusedBorderColor = Gold,
                unfocusedBorderColor = Cream,
                focusedLabelColor = Gold,
                cursorColor = Gold
            )
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "تعداد واژگان: ${filteredWords.size}",
            color = Gold,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(10.dp))

        if (lesson == null) {

            Text(
                text = "درس موردنظر پیدا نشد.",
                color = White
            )

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                items(filteredWords) { word ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Cream
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Text(
                                    text = word.arabic,
                                    color = Navy,
                                    fontSize = 25.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )

                                ArabicPronunciationButton(
                                    word = word.arabic
                                )
                            }

                            Spacer(Modifier.height(8.dp))

                            HorizontalDivider(
                                color = Color.LightGray
                            )

                            Spacer(Modifier.height(8.dp))

                            Text(
                                text = word.meaning,
                                color = Green,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )

                            if (word.note.isNotBlank()) {

                                Spacer(Modifier.height(5.dp))

                                Text(
                                    text = word.note,
                                    color = DarkBlue,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ScreenHeader(
    title: String,
    onBack: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        TextButton(
            onClick = onBack
        ) {
            Text(
                text = "بازگشت",
                color = Gold,
                fontSize = 15.sp
            )
        }

        Spacer(Modifier.weight(1f))

        Text(
            text = title,
            color = White,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}
