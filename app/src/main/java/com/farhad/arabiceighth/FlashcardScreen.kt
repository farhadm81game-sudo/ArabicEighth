
package com.farhad.arabiceighth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val FlashNavy = Color(0xFF102447)
private val FlashGold = Color(0xFFFFC857)
private val FlashBlue = Color(0xFF1B355E)

@Composable
fun FlashcardScreen(
    lessonNumber: Int,
    onBack: () -> Unit
) {
    val lesson = VocabularyData.getLesson(lessonNumber)

    if (lesson == null || lesson.words.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("واژه‌ای برای تمرین وجود ندارد.", color = Color.White)
            TextButton(onClick = onBack) {
                Text("بازگشت")
            }
        }
        return
    }

    val shuffledWords = remember(lessonNumber) {
        lesson.words.shuffled()
    }

    var currentIndex by remember(lessonNumber) {
        mutableIntStateOf(0)
    }

    var showMeaning by remember(lessonNumber) {
        mutableStateOf(false)
    }

    val word = shuffledWords[currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("← بازگشت", color = FlashGold)
            }

            Text(
                text = "فلش‌کارت واژگان",
                color = FlashGold,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(20.dp))

        Text(
            text = "کارت ${currentIndex + 1} از ${shuffledWords.size}",
            color = Color.White,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(12.dp))

        LinearProgressIndicator(
            progress = {
                (currentIndex + 1).toFloat() / shuffledWords.size
            },
            modifier = Modifier.fillMaxWidth(),
            color = FlashGold,
            trackColor = FlashBlue
        )

        Spacer(Modifier.height(32.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clickable {
                    showMeaning = !showMeaning
                },
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = FlashBlue
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = word.arabic,
                    color = FlashGold,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(Modifier.height(24.dp))

                ArabicPronunciationButton(word.arabic)

                Spacer(Modifier.height(28.dp))

                if (showMeaning) {
                    HorizontalDivider(color = FlashGold)

                    Spacer(Modifier.height(24.dp))

                    Text(
                        text = word.meaning,
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )

                    if (word.note.isNotBlank()) {
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = word.note,
                            color = Color.LightGray,
                            fontSize = 15.sp
                        )
                    }
                } else {
                    Text(
                        text = "برای دیدن معنی لمس کن",
                        color = Color.LightGray,
                        fontSize = 16.sp
                    )
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                showMeaning = !showMeaning
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = FlashGold,
                contentColor = FlashNavy
            )
        ) {
            Text(
                text = if (showMeaning) "پنهان کردن معنی"
                else "نمایش معنی",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(10.dp))

        Button(
            onClick = {
                currentIndex =
                    (currentIndex + 1) % shuffledWords.size
                showMeaning = false
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = FlashBlue,
                contentColor = Color.White
            )
        ) {
            Text("واژه بعدی  ←", fontSize = 17.sp)
        }
    }
}
