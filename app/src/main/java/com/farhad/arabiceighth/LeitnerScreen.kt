package com.farhad.arabiceighth

import android.content.Context
import org.json.JSONObject
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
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
import java.util.Calendar

private val LeitnerNavy = Color(0xFF102747)
private val LeitnerGold = Color(0xFFFFC857)
private val LeitnerCream = Color(0xFFFFF8E8)
private val LeitnerGreen = Color(0xFF23865A)
private val LeitnerRed = Color(0xFFB84040)

private val reviewIntervals = listOf(1, 2, 4, 8, 15, 30)

private data class ReviewCard(
    val word: ArabicWord,
    val stage: Int,
    val dueAt: Long
)

private fun reviewDay(days: Int = 0): Long {
    val calendar = Calendar.getInstance()
    calendar.set(Calendar.HOUR_OF_DAY, 0)
    calendar.set(Calendar.MINUTE, 0)
    calendar.set(Calendar.SECOND, 0)
    calendar.set(Calendar.MILLISECOND, 0)
    calendar.add(Calendar.DAY_OF_YEAR, days)
    return calendar.timeInMillis
}

private fun loadReviewCards(context: Context): List<ReviewCard> {
    val prefs = context.getSharedPreferences(
        "arabic_eighth_review",
        Context.MODE_PRIVATE
    )

    val saved = try {
        JSONObject(prefs.getString("cards", "{}") ?: "{}")
    } catch (e: Exception) {
        JSONObject()
    }

    return VocabularyData.getAllWords().map { word ->
        val item = saved.optJSONObject(word.arabic)

        ReviewCard(
            word = word,
            stage = (item?.optInt("stage", 0) ?: 0).coerceIn(0, 5),
            dueAt = item?.optLong("dueAt", reviewDay())
                ?: reviewDay()
        )
    }
}

private fun saveReviewCards(
    context: Context,
    cards: List<ReviewCard>
) {
    val json = JSONObject()

    cards.forEach { card ->
        json.put(
            card.word.arabic,
            JSONObject().apply {
                put("stage", card.stage)
                put("dueAt", card.dueAt)
            }
        )
    }

    context.getSharedPreferences(
        "arabic_eighth_review",
        Context.MODE_PRIVATE
    ).edit()
        .putString("cards", json.toString())
        .apply()
}

@Composable
fun LeitnerScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current

    val cards = remember {
        mutableStateListOf<ReviewCard>()
    }

    var initialized by remember {
        mutableStateOf(false)
    }

    var showMeaning by remember {
        mutableStateOf(false)
    }

    var completedToday by remember {
        mutableIntStateOf(0)
    }

    LaunchedEffect(Unit) {
        cards.clear()
        cards.addAll(loadReviewCards(context))
        initialized = true
    }

    val today = reviewDay()

    val dueCards = cards.filter {
        it.dueAt <= today
    }

    val currentCard = dueCards.firstOrNull()

    fun answerCard(
        card: ReviewCard,
        remembered: Boolean
    ) {
        val index = cards.indexOfFirst {
            it.word.arabic == card.word.arabic
        }

        if (index < 0) return

        val newStage = if (remembered) {
            (card.stage + 1).coerceAtMost(5)
        } else {
            0
        }

        val interval = if (remembered) {
            reviewIntervals[card.stage]
        } else {
            1
        }

        cards[index] = card.copy(
            stage = newStage,
            dueAt = reviewDay(interval)
        )

        saveReviewCards(context, cards.toList())

        completedToday++
        showMeaning = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LeitnerNavy)
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("بازگشت", color = LeitnerGold)
            }

            Spacer(Modifier.weight(1f))

            Text(
                "مرور هوشمند",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(15.dp))

        Text(
            "سیستم مرور لایتنر",
            modifier = Modifier.fillMaxWidth(),
            color = LeitnerGold,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1B3B60)
            ),
            shape = RoundedCornerShape(18.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ReviewStat("کل لغات", cards.size)
                ReviewStat("موعد امروز", dueCards.size)
                ReviewStat("مرور شده", completedToday)
            }
        }

        Spacer(Modifier.height(22.dp))

        if (!initialized) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = LeitnerGold)
            }
        } else if (currentCard == null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = LeitnerCream
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(25.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("🎉", fontSize = 50.sp)

                        Text(
                            "آفرین!",
                            color = LeitnerGreen,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            "تمام واژگان موعد امروز را مرور کردی.",
                            color = LeitnerNavy,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false),
                colors = CardDefaults.cardColors(
                    containerColor = LeitnerCream
                ),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "جعبه ${currentCard.stage + 1} از ۶",
                        color = LeitnerGreen,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(24.dp))

                    Text(
                        currentCard.word.arabic,
                        color = LeitnerNavy,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(20.dp))

                    if (showMeaning) {
                        HorizontalDivider()

                        Spacer(Modifier.height(18.dp))

                        Text(
                            currentCard.word.meaning,
                            color = LeitnerGreen,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )

                        if (currentCard.word.note.isNotBlank()) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                currentCard.word.note,
                                color = LeitnerNavy,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        Text(
                            "معنی این واژه را به خاطر بیاور.",
                            color = LeitnerNavy
                        )
                    }

                    Spacer(Modifier.height(24.dp))

                    if (!showMeaning) {
                        Button(
                            onClick = {
                                showMeaning = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LeitnerNavy
                            )
                        ) {
                            Text("نمایش معنی")
                        }
                    } else {
                        Button(
                            onClick = {
                                answerCard(currentCard, true)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LeitnerGreen
                            )
                        ) {
                            Text("بلدم ✓")
                        }

                        Spacer(Modifier.height(10.dp))

                        Button(
                            onClick = {
                                answerCard(currentCard, false)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LeitnerRed
                            )
                        ) {
                            Text("فراموش کرده بودم ✗")
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(22.dp))

        Text(
            "فاصله‌های مرور",
            color = LeitnerGold,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            reviewIntervals.forEachIndexed { index, days ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        color = Color(0xFF1B3B60),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            "${index + 1}",
                            modifier = Modifier.padding(10.dp),
                            color = LeitnerGold,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(5.dp))

                    Text(
                        "${days}روز",
                        color = Color.White,
                        fontSize = 11.sp
                    )
                }
            }
        }

        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun ReviewStat(
    title: String,
    value: Int
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            value.toString(),
            color = Color.White,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            title,
            color = LeitnerGold,
            fontSize = 12.sp
        )
    }
}
