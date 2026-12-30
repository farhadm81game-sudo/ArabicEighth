package com.farhad.arabiceighth

import android.content.Context
import org.json.JSONObject
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.platform.LocalContext
import java.util.Calendar

private val LeitnerNavy = Color(0xFF102747)
private val LeitnerGold = Color(0xFFFFC857)
private val LeitnerCream = Color(0xFFFFF8E8)
private val LeitnerGreen = Color(0xFF23865A)
private val LeitnerRed = Color(0xFFB84040)

private val leitnerIntervals = listOf(1, 2, 4, 8, 15, 30)

private data class LeitnerCard(
    val word: ArabicWord,
    val stage: Int,
    val dueAt: Long
)

private fun leitnerToday(): Long {
    val calendar = Calendar.getInstance()
    calendar.set(Calendar.HOUR_OF_DAY, 0)
    calendar.set(Calendar.MINUTE, 0)
    calendar.set(Calendar.SECOND, 0)
    calendar.set(Calendar.MILLISECOND, 0)
    return calendar.timeInMillis
}

private fun leitnerNextDate(days: Int): Long {
    val calendar = Calendar.getInstance()
    calendar.set(Calendar.HOUR_OF_DAY, 0)
    calendar.set(Calendar.MINUTE, 0)
    calendar.set(Calendar.SECOND, 0)
    calendar.set(Calendar.MILLISECOND, 0)
    calendar.add(Calendar.DAY_OF_YEAR, days)
    return calendar.timeInMillis
}

private fun loadLeitnerCards(context: Context): List<LeitnerCard> {
    val preferences = context.getSharedPreferences(
        "arabic_eighth_leitner",
        Context.MODE_PRIVATE
    )

    val savedText = preferences.getString("cards", null)
    val saved = try {
        if (savedText.isNullOrBlank()) JSONObject()
        else JSONObject(savedText)
    } catch (e: Exception) {
        JSONObject()
    }

    return VocabularyData.getAllWords().map { word ->
        val item = saved.optJSONObject(word.arabic)

        LeitnerCard(
            word = word,
            stage = (item?.optInt("stage", 0) ?: 0).coerceIn(0, 5),
            dueAt = item?.optLong("dueAt", leitnerToday())
                ?: leitnerToday()
        )
    }
}

private fun saveLeitnerCards(
    context: Context,
    cards: List<LeitnerCard>
) {
    val json = JSONObject()

    cards.forEach { card ->
        val item = JSONObject()
        item.put("stage", card.stage)
        item.put("dueAt", card.dueAt)
        json.put(card.word.arabic, item)
    }

    context.getSharedPreferences(
        "arabic_eighth_leitner",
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
        mutableStateListOf<LeitnerCard>()
    }

    var initialized by remember { mutableStateOf(false) }
    var showMeaning by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        cards.clear()
        cards.addAll(loadLeitnerCards(context))
        initialized = true
    }

    val today = leitnerToday()
    val dueCards = cards.filter { it.dueAt <= today }
    val currentCard = dueCards.firstOrNull()

    fun updateCard(card: LeitnerCard, remembered: Boolean) {
        val index = cards.indexOfFirst {
            it.word.arabic == card.word.arabic
        }

        if (index == -1) return

        val newStage = if (remembered) {
            (card.stage + 1).coerceAtMost(5)
        } else {
            0
        }

        val days = if (remembered) {
            leitnerIntervals[newStage]
        } else {
            1
        }

        val updated = card.copy(
            stage = newStage,
            dueAt = leitnerNextDate(days)
        )

        cards[index] = updated
        saveLeitnerCards(context, cards.toList())
        showMeaning = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LeitnerNavy)
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text(
                    "بازگشت",
                    color = LeitnerGold,
                    fontSize = 16.sp
                )
            }

            Spacer(Modifier.weight(1f))

            Text(
                "مرور هوشمند لغات",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "سیستم مرور لایتنر",
            color = LeitnerGold,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            "با مرور منظم، واژگان را به حافظه بلندمدت بسپار!",
            color = Color.White,
            textAlign = TextAlign.Center,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1B3B60)
            ),
            shape = RoundedCornerShape(18.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "وضعیت مرور امروز",
                    color = LeitnerGold,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    LeitnerStat(
                        "کل لغات",
                        cards.size.toString()
                    )
                    LeitnerStat(
                        "مستحق مرور",
                        dueCards.size.toString()
                    )
                    LeitnerStat(
                        "در انتظار",
                        (cards.size - dueCards.size).toString()
                    )
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        if (!initialized) {
            CircularProgressIndicator(color = LeitnerGold)
        } else if (currentCard == null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = LeitnerCream
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🎉", fontSize = 48.sp)

                    Spacer(Modifier.height(12.dp))

                    Text(
                        "آفرین!",
                        color = LeitnerGreen,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "فعلاً لغت دیگری برای مرور نداری.",
                        color = LeitnerNavy,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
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
                        "مرحله ${currentCard.stage + 1} از ۶",
                        color = LeitnerGreen,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(18.dp))

                    Text(
                        currentCard.word.arabic,
                        color = LeitnerNavy,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(16.dp))

                    if (showMeaning) {
                        HorizontalDivider(
                            color = Color.LightGray
                        )

                        Spacer(Modifier.height(16.dp))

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
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        Text(
                            "معنی این واژه را به خاطر بیاور.",
                            color = LeitnerNavy,
                            fontSize = 15.sp
                        )
                    }

                    Spacer(Modifier.height(22.dp))

                    if (!showMeaning) {
                        Button(
                            onClick = { showMeaning = true },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LeitnerNavy
                            )
                        ) {
                            Text(
                                "نمایش معنی",
                                fontSize = 17.sp
                            )
                        }
                    } else {
                        Text(
                            "آیا معنی واژه را به خاطر داشتی؟",
                            color = LeitnerNavy,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )

                        Spacer(Modifier.height(12.dp))

                        Button(
                            onClick = {
                                updateCard(currentCard, true)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LeitnerGreen
                            )
                        ) {
                            Text(
                                "بلدم ✓",
                                fontSize = 17.sp
                            )
                        }

                        Spacer(Modifier.height(8.dp))

                        Button(
                            onClick = {
                                updateCard(currentCard, false)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LeitnerRed
                            )
                        ) {
                            Text(
                                "فراموش کرده بودم ✗",
                                fontSize = 17.sp
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            "برنامه زمان‌بندی مرور",
            color = LeitnerGold,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            leitnerIntervals.forEachIndexed { index, days ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFF1B3B60)
                    ) {
                        Text(
                            "${index + 1}",
                            modifier = Modifier.padding(
                                horizontal = 13.dp,
                                vertical = 9.dp
                            ),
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

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun LeitnerStat(
    title: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            value,
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            title,
            color = LeitnerGold,
            fontSize = 12.sp
        )
    }
}
