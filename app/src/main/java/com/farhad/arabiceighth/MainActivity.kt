package com.farhad.arabiceighth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF102447)
private val Gold = Color(0xFFFFC857)
private val Light = Color(0xFFF4F6FA)
private val CardBlue = Color(0xFF1B355E)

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
private fun ArabicEighthApp() {
    var selectedLesson by remember { mutableStateOf<Int?>(null) }

    BackHandler(enabled = selectedLesson != null) {
        selectedLesson = null
    }

    if (selectedLesson == null) {
        ArabicEighthHome(
            onVocabularyClick = {
                selectedLesson = 0
            }
        )
    } else if (selectedLesson == 0) {
        LessonListScreen(
            onBack = { selectedLesson = null },
            onLessonClick = { lessonNumber ->
                selectedLesson = lessonNumber
            }
        )
    } else {
        VocabularyScreen(
            lessonNumber = selectedLesson!!,
            onBack = { selectedLesson = 0 }
        )
    }
}

private data class HomeItem(
    val title: String,
    val subtitle: String,
    val emoji: String
)

@Composable
private fun ArabicEighthHome(
    onVocabularyClick: () -> Unit
) {
    val homeItems = listOf(
        HomeItem("آموزش لغات", "واژه‌های ۱۰ درس کتاب", "📚"),
        HomeItem("قواعد عربی", "یادگیری و تمرین قواعد", "🧩"),
        HomeItem("آزمون تصویری", "یادگیری با تصویر", "🖼️"),
        HomeItem("آزمون جامع", "سنجش آموخته‌ها", "🏆"),
        HomeItem("ترجمه و مکالمه", "عربی و فارسی", "💬"),
        HomeItem("مرور لایتنر", "مرور هوشمند واژه‌ها", "🔁")
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Navy
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 22.dp),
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
                contentPadding = PaddingValues(bottom = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(homeItems) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(142.dp)
                            .clickable {
                                if (item.title == "آموزش لغات") {
                                    onVocabularyClick()
                                }
                            },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = CardBlue
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 3.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(item.emoji, fontSize = 30.sp)

                            Spacer(Modifier.height(8.dp))

                            Text(
                                text = item.title,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = Gold
                            )

                            Spacer(Modifier.height(4.dp))

                            Text(
                                text = item.subtitle,
                                fontSize = 11.sp,
                                color = Light
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonListScreen(
    onBack: () -> Unit,
    onLessonClick: (Int) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Navy
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onBack() }
                    .padding(vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("⬅", color = Gold, fontSize = 24.sp)
                Text(
                    text = "  بازگشت به صفحه اصلی",
                    color = Light,
                    fontSize = 15.sp
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "واژگان کتاب عربی هشتم",
                color = Gold,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "درس موردنظر را انتخاب کن.",
                color = Light,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(18.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(VocabularyData.lessons) { lesson ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onLessonClick(lesson.lesson)
                            },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = CardBlue
                        )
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

                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 14.dp)
                            ) {
                                Text(
                                    text = "درس ${lesson.lesson}",
                                    color = Gold,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = "${lesson.words.size} واژه",
                                    color = Light,
                                    fontSize = 13.sp
                                )
                            }

                            Text(
                                text = "مشاهده  ←",
                                color = Gold,
                                fontSize = 13.sp
                            )
                        }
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

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Navy
    ) {
        if (lesson == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "درس موردنظر پیدا نشد.",
                    color = Color.White
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onBack() }
                        .padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("⬅", color = Gold, fontSize = 24.sp)

                    Text(
                        text = "  بازگشت به فهرست درس‌ها",
                        color = Light,
                        fontSize = 14.sp
                    )
                }

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "واژگان درس $lessonNumber",
                    color = Gold,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "تعداد واژگان: ${lesson.words.size}",
                    color = Light,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(14.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    items(lesson.words) { word ->
                        VocabularyWordCard(word)
                    }
                }
            }
        }
    }
}

@Composable
private fun VocabularyWordCard(word: ArabicWord) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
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
                color = Gold,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(7.dp))

            Text(
                text = word.meaning,
                color = Color.White,
                fontSize = 17.sp
            )

            if (word.note.isNotBlank()) {
                Spacer(Modifier.height(7.dp))

                Text(
                    text = word.note,
                    color = Light,
                    fontSize = 13.sp
                )
            }
        }
    }
}
