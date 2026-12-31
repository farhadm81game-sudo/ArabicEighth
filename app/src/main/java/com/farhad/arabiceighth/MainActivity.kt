
package com.farhad.arabiceighth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val MainNavy = Color(0xFF102447)
private val MainBlue = Color(0xFF1B355E)
private val MainGold = Color(0xFFFFC857)
private val MainCream = Color(0xFFF4F6FA)

private const val PROFILE_PREFS = "arabic_eighth_profile"
private const val KEY_STUDENT_NAME = "student_name"
private const val KEY_OWNER_MESSAGE_HIDDEN = "owner_message_hidden"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = MainGold,
                    onPrimary = Color.White,
                    secondary = Color.White,
                    background = MainNavy,
                    onBackground = Color.White,
                    surface = MainBlue,
                    onSurface = Color.White
                )
            ) {
                ArabicEighthApp()
            }
        }
    }
}

private data class MainMenuItem(
    val title: String,
    val subtitle: String,
    val emoji: String,
    val screen: String
)

@Composable
private fun ArabicEighthApp() {

    val context = LocalContext.current
    val preferences = remember {
        context.getSharedPreferences(
            PROFILE_PREFS,
            android.content.Context.MODE_PRIVATE
        )
    }

    var studentName by remember {
        mutableStateOf(
            preferences.getString(KEY_STUDENT_NAME, "") ?: ""
        )
    }

    var ownerDialog by remember {
        mutableStateOf(
            !preferences.getBoolean(KEY_OWNER_MESSAGE_HIDDEN, false)
        )
    }

    var nameDialog by remember {
        mutableStateOf(false)
    }

    var nameInput by remember {
        mutableStateOf(studentName)
    }

    var currentScreen by remember {
        mutableStateOf("home")
    }

    val screenHistory = remember {
        mutableStateListOf<String>()
    }

    var selectedLesson by remember {
        mutableIntStateOf(1)
    }

    fun navigate(screen: String) {
        screenHistory.add(currentScreen)
        currentScreen = screen
    }

    fun goBack() {
        if (screenHistory.isNotEmpty()) {
            currentScreen = screenHistory.removeAt(
                screenHistory.lastIndex
            )
        } else {
            currentScreen = "home"
        }
    }

    BackHandler(enabled = currentScreen != "home") {
        goBack()
    }

    LaunchedEffect(ownerDialog, studentName) {
        if (!ownerDialog && studentName.isBlank()) {
            nameDialog = true
        }
    }

    if (ownerDialog) {

        var doNotShowAgain by remember {
            mutableStateOf(false)
        }

        AlertDialog(
            onDismissRequest = {
                ownerDialog = false
            },
            containerColor = MainCream,
            title = {
                Text(
                    "اطلاعیه مالکیت نرم‌افزار",
                    color = MainNavy,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            },
            text = {
                Column {
                    Text(
                        "این نرم افزار کار گروهی انجمن اولیای دبیرستان هدایت میباشد و هر گونه فروش یا سو استفاده از نرم افزار پیگرد قانونی و انحصاری مدرسه هدایت (شریعتی) میباشد پاییز 1405",
                        color = MainNavy,
                        fontSize = 15.sp,
                        lineHeight = 25.sp,
                        textAlign = TextAlign.Justify
                    )

                    Spacer(Modifier.height(16.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = doNotShowAgain,
                            onCheckedChange = {
                                doNotShowAgain = it
                            },
                            colors = CheckboxDefaults.colors(
                                checkedColor = MainNavy
                            )
                        )

                        Text(
                            "دیگر این پیام نمایش داده نشود",
                            color = MainNavy,
                            fontSize = 13.sp
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (doNotShowAgain) {
                            preferences.edit()
                                .putBoolean(
                                    KEY_OWNER_MESSAGE_HIDDEN,
                                    true
                                )
                                .apply()
                        }

                        ownerDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MainNavy
                    )
                ) {
                    Text("متوجه شدم")
                }
            }
        )
    }

    if (nameDialog && !ownerDialog) {

        AlertDialog(
            onDismissRequest = {},
            containerColor = MainCream,
            title = {
                Text(
                    "به عربی هشتم خوش آمدی!",
                    color = MainNavy,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        "برای شروع، نام و نام خانوادگی خودت را وارد کن.",
                        color = MainNavy
                    )

                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = {
                            nameInput = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        label = {
                            Text("نام و نام خانوادگی")
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = MainNavy,
                            unfocusedTextColor = MainNavy,
                            focusedLabelColor = MainNavy,
                            unfocusedLabelColor = MainNavy,
                            focusedBorderColor = MainNavy,
                            unfocusedBorderColor = MainBlue
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val cleanedName = nameInput.trim()

                        if (cleanedName.isNotBlank()) {
                            studentName = cleanedName

                            preferences.edit()
                                .putString(
                                    KEY_STUDENT_NAME,
                                    cleanedName
                                )
                                .apply()

                            nameDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MainNavy
                    )
                ) {
                    Text("شروع یادگیری")
                }
            }
        )
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MainNavy
    ) {

        when (currentScreen) {

            "home" -> {
                MainHomeScreen(
                    studentName = studentName,
                    onNavigate = { navigate(it) }
                )
            }

            "lessons" -> {
                LessonSelectionScreen(
                    onBack = { goBack() },
                    onSelectLesson = {
                        selectedLesson = it
                        navigate("lessonMenu")
                    }
                )
            }

            "lessonMenu" -> {
                LessonMenuScreen(
                    lessonNumber = selectedLesson,
                    onBack = { goBack() },
                    onVocabulary = {
                        navigate("vocabulary")
                    },
                    onFlashcards = {
                        navigate("flashcards")
                    },
                    onQuiz = {
                        navigate("quiz")
                    }
                )
            }

            "vocabulary" -> {
                VocabularyListScreen(
                    lessonNumber = selectedLesson,
                    onBack = { goBack() }
                )
            }

            "flashcards" -> {
                FlashcardScreen(
                    lessonNumber = selectedLesson,
                    onBack = { goBack() }
                )
            }

            "quiz" -> {
                VocabularyQuizScreen(
                    lessonNumber = selectedLesson,
                    onBack = { goBack() }
                )
            }

            "grammar" -> {
                GrammarScreen(
                    onBack = { goBack() }
                )
            }

            "grammarPractice" -> {
                GrammarPracticeScreen(
                    onBack = { goBack() }
                )
            }

            "leitner" -> {
                LeitnerScreen(
                    onBack = { goBack() }
                )
            }

            "pictureQuiz" -> {
                PictureQuizScreen(
                    onBack = { goBack() }
                )
            }

            "translation" -> {
                TranslationScreen(
                    onBack = { goBack() }
                )
            }

            "conversation" -> {
                ConversationScreen(
                    onBack = { goBack() }
                )
            }

            "bookExercises" -> {
                BookExercisesScreen(
                    onBack = { goBack() }
                )
            }

            "progress" -> {
                ProgressScreen(
                    onBack = { goBack() }
                )
            }

            else -> {
                MainHomeScreen(
                    studentName = studentName,
                    onNavigate = { navigate(it) }
                )
            }
        }
    }
}

@Composable
private fun MainHomeScreen(
    studentName: String,
    onNavigate: (String) -> Unit
) {

    val menuItems = listOf(
        MainMenuItem(
            "آموزش لغات",
            "واژه‌های هر ۱۰ درس",
            "📚",
            "lessons"
        ),
        MainMenuItem(
            "قواعد عربی",
            "آموزش قواعد درس‌ها",
            "🧩",
            "grammar"
        ),
        MainMenuItem(
            "تمرین قواعد",
            "صرف و تشخیص فعل",
            "✍️",
            "grammarPractice"
        ),
        MainMenuItem(
            "تمرین‌های کتاب",
            "سؤال‌های آموزشی کتاب",
            "📖",
            "bookExercises"
        ),
        MainMenuItem(
            "آزمون تصویری",
            "یادگیری با تصویر",
            "🖼️",
            "pictureQuiz"
        ),
        MainMenuItem(
            "ترجمه",
            "تمرین ترجمه عربی و فارسی",
            "🌐",
            "translation"
        ),
        MainMenuItem(
            "مکالمه",
            "پرسش و پاسخ عربی",
            "💬",
            "conversation"
        ),
        MainMenuItem(
            "مرور لایتنر",
            "مرور هوشمند واژه‌ها",
            "🔁",
            "leitner"
        ),
        MainMenuItem(
            "کارنامه من",
            "مشاهده پیشرفت آموزشی",
            "🏆",
            "progress"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            "عربی هشتم",
            fontSize = 31.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MainGold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            if (studentName.isNotBlank())
                "سلام، $studentName عزیز 🌷"
            else
                "به دنیای یادگیری عربی خوش آمدی",
            color = Color.White,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(8.dp))

        Text(
            "قدم‌به‌قدم تا تسلط بر عربی",
            color = MainCream,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(24.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth()
                .height(590.dp),
            contentPadding = PaddingValues(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            userScrollEnabled = true
        ) {

            items(menuItems) { item ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(145.dp)
                        .clickable {
                            onNavigate(item.screen)
                        },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MainBlue
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        Text(
                            item.emoji,
                            fontSize = 31.sp
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            item.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MainGold,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(5.dp))

                        Text(
                            item.subtitle,
                            fontSize = 11.sp,
                            color = MainCream,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "نرم‌افزار آموزشی عربی پایه هشتم",
            color = MainCream,
            fontSize = 12.sp
        )
    }
}

@Composable
private fun LessonSelectionScreen(
    onBack: () -> Unit,
    onSelectLesson: (Int) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp)
    ) {

        ScreenHeader(
            title = "انتخاب درس",
            onBack = onBack
        )

        Spacer(Modifier.height(18.dp))

        Text(
            "یکی از درس‌های کتاب را انتخاب کن.",
            color = MainCream,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(15.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {

            VocabularyData.lessons.forEach { lesson ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable {
                            onSelectLesson(lesson.lesson)
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = MainBlue
                    ),
                    shape = RoundedCornerShape(15.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            "درس ${lesson.lesson}",
                            color = MainGold,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.weight(1f))

                        Text(
                            "${lesson.words.size} واژه",
                            color = Color.White,
                            fontSize = 14.sp
                        )

                        Spacer(Modifier.width(10.dp))

                        Text(
                            "←",
                            color = MainGold,
                            fontSize = 22.sp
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

    val lesson = VocabularyData.getLesson(lessonNumber)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        ScreenHeader(
            title = "درس $lessonNumber",
            onBack = onBack
        )

        Spacer(Modifier.height(25.dp))

        Text(
            lesson?.title ?: "درس $lessonNumber",
            color = MainGold,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Text(
            "تعداد واژه‌ها: ${lesson?.words?.size ?: 0}",
            color = MainCream,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(30.dp))

        MenuActionButton(
            title = "فهرست واژگان درس",
            emoji = "📖",
            onClick = onVocabulary
        )

        MenuActionButton(
            title = "فلش‌کارت آموزشی",
            emoji = "🃏",
            onClick = onFlashcards
        )

        MenuActionButton(
            title = "آزمون واژگان",
            emoji = "📝",
            onClick = onQuiz
        )
    }
}

@Composable
private fun VocabularyListScreen(
    lessonNumber: Int,
    onBack: () -> Unit
) {

    val lesson = VocabularyData.getLesson(lessonNumber)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        ScreenHeader(
            title = "واژگان درس $lessonNumber",
            onBack = onBack
        )

        if (lesson == null) {

            Text(
                "واژگان این درس پیدا نشد.",
                color = Color.White
            )

        } else {

            Text(
                "${lesson.words.size} واژه",
                color = MainGold,
                fontSize = 15.sp,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {

                lesson.words.forEachIndexed { index, word ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MainBlue
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp)
                        ) {

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Text(
                                    "${index + 1}. ${word.arabic}",
                                    color = MainGold,
                                    fontSize = 21.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )

                                ArabicPronunciationButton(
                                    word = word.arabic
                                )
                            }

                            Spacer(Modifier.height(8.dp))

                            Text(
                                word.meaning,
                                color = Color.White,
                                fontSize = 17.sp
                            )

                            if (word.note.isNotBlank()) {

                                Spacer(Modifier.height(5.dp))

                                Text(
                                    word.note,
                                    color = MainCream,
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
            .padding(bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        TextButton(onClick = onBack) {
            Text(
                "بازگشت",
                color = MainGold
            )
        }

        Spacer(Modifier.weight(1f))

        Text(
            title,
            color = MainGold,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun MenuActionButton(
    title: String,
    emoji: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable {
                onClick()
            },
        colors = CardDefaults.cardColors(
            containerColor = MainBlue
        ),
        shape = RoundedCornerShape(16.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                emoji,
                fontSize = 27.sp
            )

            Spacer(Modifier.width(15.dp))

            Text(
                title,
                color = Color.White,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.weight(1f))

            Text(
                "←",
                color = MainGold,
                fontSize = 23.sp
            )
        }
    }
}
