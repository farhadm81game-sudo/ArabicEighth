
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

private val QuizNavy = Color(0xFF102447)
private val QuizGold = Color(0xFFFFC857)
private val QuizBlue = Color(0xFF1B355E)
private val QuizGreen = Color(0xFF2E9D68)
private val QuizRed = Color(0xFFD9534F)

private data class QuizQuestion(
    val word: ArabicWord,
    val options: List<String>
)

@Composable
fun VocabularyQuizScreen(
    lessonNumber: Int,
    onBack: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val lesson = VocabularyData.getLesson(lessonNumber)

    if (lesson == null || lesson.words.size < 4) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "تعداد واژه‌های این درس برای آزمون کافی نیست.",
                color = Color.White
            )
            TextButton(onClick = onBack) {
                Text("بازگشت", color = QuizGold)
            }
        }
        return
    }

    val questions = remember(lessonNumber) {
        val allWords = lesson.words
            .distinctBy { it.meaning.trim() }
            .shuffled()

        allWords.map { correctWord ->
            val wrongOptions = allWords
                .filter { it.meaning != correctWord.meaning }
                .shuffled()
                .take(3)
                .map { it.meaning }

            QuizQuestion(
                word = correctWord,
                options = (wrongOptions + correctWord.meaning).shuffled()
            )
        }
    }

    var questionIndex by remember(lessonNumber) {
        mutableIntStateOf(0)
    }

    var selectedAnswer by remember(lessonNumber) {
        mutableStateOf<String?>(null)
    }

    var correctCount by remember(lessonNumber) {
        mutableIntStateOf(0)
    }

    var finished by remember(lessonNumber) {
        mutableStateOf(false)
    }

    // ثبت خودکار نتیجه آزمون در کارنامه
    // این بخش با هر بار بازترکیب صفحه، نتیجه را دوباره ثبت نمی‌کند.
    LaunchedEffect(finished) {
        if (finished) {
            ArabicProgressManager.recordResult(
                context = context,
                category = "آزمون واژگان درس $lessonNumber",
                correctAnswers = correctCount,
                totalQuestions = questions.size
            )
        }
    }

    val question = questions[questionIndex]

    if (finished) {
        val score = correctCount * 20f / questions.size

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "🏆",
                fontSize = 64.sp
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "آزمون به پایان رسید!",
                color = QuizGold,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "پاسخ‌های صحیح: $correctCount از ${questions.size}",
                color = Color.White,
                fontSize = 19.sp
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "نمره شما: ${"%.1f".format(java.util.Locale.US, score)} از ۲۰",
                color = QuizGold,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "نتیجه شما در کارنامه ذخیره شد.",
                color = QuizGreen,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(30.dp))

            Button(
                onClick = {
                    questionIndex = 0
                    selectedAnswer = null
                    correctCount = 0
                    finished = false
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = QuizGold,
                    contentColor = QuizNavy
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("شروع دوباره آزمون")
            }

            Spacer(Modifier.height(10.dp))

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("بازگشت به درس", color = Color.White)
            }
        }

        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("← بازگشت", color = QuizGold)
            }

            Text(
                text = "آزمون واژگان",
                color = QuizGold,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(20.dp))

        Text(
            text = "سؤال ${questionIndex + 1} از ${questions.size}",
            color = Color.White,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(10.dp))

        LinearProgressIndicator(
            progress = {
                (questionIndex + 1).toFloat() / questions.size
            },
            modifier = Modifier.fillMaxWidth(),
            color = QuizGold,
            trackColor = QuizBlue
        )

        Spacer(Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = QuizBlue
            ),
            shape = RoundedCornerShape(22.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "معنی واژه زیر کدام است؟",
                    color = Color.White,
                    fontSize = 17.sp
                )

                Spacer(Modifier.height(20.dp))

                Text(
                    text = question.word.arabic,
                    color = QuizGold,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(Modifier.height(12.dp))

                ArabicPronunciationButton(
                    word = question.word.arabic
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "یکی از گزینه‌ها را انتخاب کن:",
            color = Color.White,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(12.dp))

        question.options.forEachIndexed { index, option ->

            val isCorrect = option == question.word.meaning
            val isSelected = selectedAnswer == option

            val optionColor = when {
                selectedAnswer == null -> QuizBlue
                isCorrect -> QuizGreen
                isSelected -> QuizRed
                else -> QuizBlue
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp)
                    .clickable(enabled = selectedAnswer == null) {
                        selectedAnswer = option

                        if (isCorrect) {
                            correctCount++
                        }
                    },
                colors = CardDefaults.cardColors(
                    containerColor = optionColor
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${index + 1}.",
                        color = QuizGold,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.width(12.dp))

                    Text(
                        text = option,
                        color = Color.White,
                        fontSize = 16.sp
                    )

                    Spacer(Modifier.weight(1f))

                    if (selectedAnswer != null && isCorrect) {
                        Text("✓", color = Color.White, fontSize = 22.sp)
                    } else if (isSelected && !isCorrect) {
                        Text("✕", color = Color.White, fontSize = 22.sp)
                    }
                }
            }
        }

        if (selectedAnswer != null) {
            Spacer(Modifier.height(14.dp))

            val answerIsCorrect =
                selectedAnswer == question.word.meaning

            Text(
                text = if (answerIsCorrect) {
                    "آفرین! پاسخ صحیح است 🌟"
                } else {
                    "پاسخ صحیح: ${question.word.meaning}"
                },
                color = if (answerIsCorrect) QuizGreen else QuizGold,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = {
                    if (questionIndex < questions.lastIndex) {
                        questionIndex++
                        selectedAnswer = null
                    } else {
                        finished = true
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = QuizGold,
                    contentColor = QuizNavy
                )
            ) {
                Text(
                    text = if (questionIndex == questions.lastIndex) {
                        "مشاهده نتیجه آزمون"
                    } else {
                        "سؤال بعدی ←"
                    },
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = "پاسخ صحیح تا اینجا: $correctCount",
            color = Color.LightGray,
            fontSize = 14.sp
        )
    }
}
