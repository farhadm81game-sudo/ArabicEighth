
package com.farhad.arabiceighth

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ProgressNavy = Color(0xFF102747)
private val ProgressGold = Color(0xFFFFC857)
private val ProgressCream = Color(0xFFFFF8E8)
private val ProgressGreen = Color(0xFF23865A)
private val ProgressRed = Color(0xFFB84040)

data class ArabicProgressData(
    val quizCount: Int = 0,
    val totalQuestions: Int = 0,
    val correctAnswers: Int = 0,
    val bestPercent: Int = 0
) {
    val successPercent: Int
        get() = if (totalQuestions == 0) 0
        else correctAnswers * 100 / totalQuestions
}

object ArabicProgressManager {

    private const val PREFS_NAME = "arabic_eighth_progress"

    private fun preferences(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun recordResult(
        context: Context,
        category: String,
        correctAnswers: Int,
        totalQuestions: Int
    ) {
        if (totalQuestions <= 0) return

        val prefs = preferences(context)
        val correct = correctAnswers.coerceIn(0, totalQuestions)
        val percent = correct * 100 / totalQuestions

        val quizzes = prefs.getInt("quiz_count", 0) + 1
        val total = prefs.getInt("total_questions", 0) + totalQuestions
        val correctTotal = prefs.getInt("correct_answers", 0) + correct
        val best = maxOf(prefs.getInt("best_percent", 0), percent)

        val categoryKey = category.trim()
            .ifBlank { "عمومی" }

        val categoryCountKey = "category_${categoryKey}_count"
        val categoryTotalKey = "category_${categoryKey}_total"
        val categoryCorrectKey = "category_${categoryKey}_correct"
        val categoryBestKey = "category_${categoryKey}_best"

        prefs.edit()
            .putInt("quiz_count", quizzes)
            .putInt("total_questions", total)
            .putInt("correct_answers", correctTotal)
            .putInt("best_percent", best)
            .putInt(
                categoryCountKey,
                prefs.getInt(categoryCountKey, 0) + 1
            )
            .putInt(
                categoryTotalKey,
                prefs.getInt(categoryTotalKey, 0) + totalQuestions
            )
            .putInt(
                categoryCorrectKey,
                prefs.getInt(categoryCorrectKey, 0) + correct
            )
            .putInt(
                categoryBestKey,
                maxOf(prefs.getInt(categoryBestKey, 0), percent)
            )
            .apply()
    }

    fun getProgress(context: Context): ArabicProgressData {
        val prefs = preferences(context)

        return ArabicProgressData(
            quizCount = prefs.getInt("quiz_count", 0),
            totalQuestions = prefs.getInt("total_questions", 0),
            correctAnswers = prefs.getInt("correct_answers", 0),
            bestPercent = prefs.getInt("best_percent", 0)
        )
    }

    fun getCategoryProgress(
        context: Context,
        category: String
    ): ArabicProgressData {
        val prefs = preferences(context)
        val key = category.trim().ifBlank { "عمومی" }

        return ArabicProgressData(
            quizCount = prefs.getInt("category_${key}_count", 0),
            totalQuestions = prefs.getInt("category_${key}_total", 0),
            correctAnswers = prefs.getInt("category_${key}_correct", 0),
            bestPercent = prefs.getInt("category_${key}_best", 0)
        )
    }

    fun resetProgress(context: Context) {
        preferences(context).edit().clear().apply()
    }
}

@Composable
fun ProgressScreen(
    onBack: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current

    var progress by remember {
        mutableStateOf(ArabicProgressManager.getProgress(context))
    }

    var showResetDialog by remember {
        mutableStateOf(false)
    }

    fun refreshProgress() {
        progress = ArabicProgressManager.getProgress(context)
    }

    LaunchedEffect(Unit) {
        refreshProgress()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ProgressNavy)
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("بازگشت", color = ProgressGold)
            }

            Spacer(Modifier.weight(1f))

            Text(
                "کارنامه من",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(25.dp))

        Text("🏆", fontSize = 55.sp)

        Text(
            "گزارش پیشرفت تحصیلی",
            color = ProgressGold,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = ProgressCream
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    "درصد موفقیت کلی",
                    color = ProgressNavy,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(15.dp))

                Text(
                    "${progress.successPercent}٪",
                    color = when {
                        progress.successPercent >= 80 -> ProgressGreen
                        progress.successPercent >= 50 -> ProgressNavy
                        else -> ProgressRed
                    },
                    fontSize = 42.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(Modifier.height(15.dp))

                LinearProgressIndicator(
                    progress = {
                        progress.successPercent / 100f
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp),
                    color = ProgressGreen,
                    trackColor = Color.LightGray
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    when {
                        progress.quizCount == 0 ->
                            "هنوز آزمونی در کارنامه ثبت نشده است."
                        progress.successPercent >= 90 ->
                            "عالی! عملکرد فوق‌العاده‌ای داری."
                        progress.successPercent >= 75 ->
                            "آفرین! پیشرفت بسیار خوبی داری."
                        progress.successPercent >= 50 ->
                            "خوب است؛ با تمرین بیشتر بهتر می‌شوی."
                        else ->
                            "ناامید نشو؛ مرور و تمرین را ادامه بده."
                    },
                    color = ProgressNavy,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ProgressStatCard(
                title = "آزمون‌ها",
                value = progress.quizCount.toString(),
                modifier = Modifier.weight(1f)
            )

            ProgressStatCard(
                title = "سؤال‌ها",
                value = progress.totalQuestions.toString(),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ProgressStatCard(
                title = "پاسخ صحیح",
                value = progress.correctAnswers.toString(),
                modifier = Modifier.weight(1f)
            )

            ProgressStatCard(
                title = "بهترین نتیجه",
                value = "${progress.bestPercent}٪",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = ProgressCream
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {

                Text(
                    "راهنمای کارنامه",
                    color = ProgressNavy,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(15.dp))

                ProgressGuide("۹۰ تا ۱۰۰ درصد", "عالی", ProgressGreen)
                ProgressGuide("۷۵ تا ۸۹ درصد", "خیلی خوب", Color(0xFF2479B5))
                ProgressGuide("۵۰ تا ۷۴ درصد", "قابل قبول", Color(0xFFB17B18))
                ProgressGuide("کمتر از ۵۰ درصد", "نیازمند تمرین", ProgressRed)
            }
        }

        Spacer(Modifier.height(20.dp))

        OutlinedButton(
            onClick = { showResetDialog = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = ProgressGold
            )
        ) {
            Text("پاک کردن کارنامه")
        }

        Spacer(Modifier.height(10.dp))

        Button(
            onClick = { refreshProgress() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = ProgressGold
            )
        ) {
            Text(
                "به‌روزرسانی کارنامه",
                color = ProgressNavy,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(20.dp))
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = {
                showResetDialog = false
            },
            title = {
                Text("پاک کردن کارنامه")
            },
            text = {
                Text("آیا مطمئنی که می‌خواهی تمام سوابق و امتیازها پاک شوند؟")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        ArabicProgressManager.resetProgress(context)
                        refreshProgress()
                        showResetDialog = false
                    }
                ) {
                    Text("بله، پاک شود", color = ProgressRed)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                    }
                ) {
                    Text("انصراف")
                }
            }
        )
    }
}

@Composable
private fun ProgressStatCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = ProgressCream
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                value,
                color = ProgressNavy,
                fontSize = 27.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(Modifier.height(5.dp))

            Text(
                title,
                color = ProgressNavy,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ProgressGuide(
    range: String,
    description: String,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(color, RoundedCornerShape(50))
        )

        Spacer(Modifier.width(10.dp))

        Text(
            range,
            color = ProgressNavy,
            modifier = Modifier.weight(1f),
            fontSize = 14.sp
        )

        Text(
            description,
            color = color,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}
