
package com.farhad.arabiceighth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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

private val PictureNavy = Color(0xFF102747)
private val PictureGold = Color(0xFFFFC857)
private val PictureCream = Color(0xFFFFF8E8)
private val PictureGreen = Color(0xFF23865A)
private val PictureRed = Color(0xFFB84040)

private data class PictureQuestion(
    val emoji: String,
    val question: String,
    val options: List<String>,
    val answer: String,
    val explanation: String
)

private val pictureQuestions = listOf(
    PictureQuestion(
        "🍎🍎🍎🍎🍎",
        "كَمْ تُفّاحَةً فِي السَّلَّةِ؟",
        listOf("اِثْنَتانِ", "ثَلاثٌ", "خَمْسٌ", "سِتٌّ"),
        "خَمْسٌ",
        "پنج سیب در تصویر دیده می‌شود."
    ),
    PictureQuestion(
        "🐱🐱🐱",
        "كَمْ قِطَّةً هُنا؟",
        listOf("واحِدَةٌ", "اِثْنَتانِ", "ثَلاثٌ", "أَرْبَعٌ"),
        "ثَلاثٌ",
        "سه گربه در تصویر وجود دارد."
    ),
    PictureQuestion(
        "⚽⚽",
        "كَمْ كُرَةً هُنا؟",
        listOf("واحِدَةٌ", "اِثْنَتانِ", "ثَلاثٌ", "أَرْبَعٌ"),
        "اِثْنَتانِ",
        "دو توپ در تصویر دیده می‌شود."
    ),
    PictureQuestion(
        "📚📚📚📚",
        "كَمْ كِتاباً هُنا؟",
        listOf("ثَلاثَةٌ", "أَرْبَعَةٌ", "خَمْسَةٌ", "سِتَّةٌ"),
        "أَرْبَعَةٌ",
        "چهار کتاب در تصویر وجود دارد."
    ),
    PictureQuestion(
        "🌸🌸🌸🌸🌸🌸",
        "كَمْ زَهْرَةً هُنا؟",
        listOf("أَرْبَعٌ", "خَمْسٌ", "سِتٌّ", "سَبْعٌ"),
        "سِتٌّ",
        "شش گل در تصویر وجود دارد."
    ),
    PictureQuestion(
        "🚗🚗🚗",
        "كَمْ سَيّارَةً هُنا؟",
        listOf("واحِدَةٌ", "اِثْنَتانِ", "ثَلاثٌ", "أَرْبَعٌ"),
        "ثَلاثٌ",
        "سه خودرو در تصویر دیده می‌شود."
    ),
    PictureQuestion(
        "🍌🍌🍌🍌",
        "كَمْ مَوْزَةً هُنا؟",
        listOf("ثَلاثٌ", "أَرْبَعٌ", "خَمْسٌ", "سِتٌّ"),
        "أَرْبَعٌ",
        "چهار موز در تصویر وجود دارد."
    ),
    PictureQuestion(
        "🐦🐦🐦🐦🐦",
        "كَمْ عُصْفوراً هُنا؟",
        listOf("ثَلاثَةٌ", "أَرْبَعَةٌ", "خَمْسَةٌ", "سِتَّةٌ"),
        "خَمْسَةٌ",
        "پنج پرنده در تصویر دیده می‌شود."
    ),
    PictureQuestion(
        "🌳🌳🌳🌳",
        "كَمْ شَجَرَةً هُنا؟",
        listOf("ثَلاثٌ", "أَرْبَعٌ", "خَمْسٌ", "سِتٌّ"),
        "أَرْبَعٌ",
        "چهار درخت در تصویر وجود دارد."
    ),
    PictureQuestion(
        "⭐ ⭐ ⭐ ⭐ ⭐ ⭐ ⭐",
        "كَمْ نَجْمَةً هُنا؟",
        listOf("خَمْسٌ", "سِتٌّ", "سَبْعٌ", "ثَمانٍ"),
        "سَبْعٌ",
        "هفت ستاره در تصویر وجود دارد."
    )
)

@Composable
fun PictureQuizScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current

    var questionIndex by remember {
        mutableIntStateOf(0)
    }

    var selectedAnswer by remember {
        mutableStateOf<String?>(null)
    }

    var score by remember {
        mutableIntStateOf(0)
    }

    var finished by remember {
        mutableStateOf(false)
    }

    // ثبت خودکار نتیجه در کارنامه، فقط یک بار در پایان هر آزمون
    LaunchedEffect(finished) {
        if (finished) {
            ArabicProgressManager.recordResult(
                context = context,
                category = "آزمون تصویری",
                correctAnswers = score,
                totalQuestions = pictureQuestions.size
            )
        }
    }

    val question = pictureQuestions[questionIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PictureNavy)
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("بازگشت", color = PictureGold)
            }

            Spacer(Modifier.weight(1f))

            Text(
                "آزمون تصویری",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(20.dp))

        if (!finished) {
            Text(
                "سؤال ${questionIndex + 1} از ${pictureQuestions.size}",
                color = PictureGold,
                fontSize = 17.sp
            )

            Spacer(Modifier.height(15.dp))

            LinearProgressIndicator(
                progress = {
                    (questionIndex + 1).toFloat() /
                            pictureQuestions.size
                },
                modifier = Modifier.fillMaxWidth(),
                color = PictureGold,
                trackColor = PictureNavy.copy(alpha = 0.4f)
            )

            Spacer(Modifier.height(30.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = PictureCream
                ),
                shape = RoundedCornerShape(22.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        question.emoji,
                        fontSize = 42.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(Modifier.height(25.dp))

            Text(
                question.question,
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(25.dp))

            question.options.forEach { option ->
                val isSelected = selectedAnswer == option

                val color = when {
                    selectedAnswer == null -> PictureCream
                    option == question.answer -> PictureGreen
                    isSelected -> PictureRed
                    else -> PictureCream
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = color
                    ),
                    shape = RoundedCornerShape(14.dp),
                    onClick = {
                        if (selectedAnswer == null) {
                            selectedAnswer = option

                            if (option == question.answer) {
                                score++
                            }
                        }
                    }
                ) {
                    Text(
                        option,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(15.dp),
                        color = if (
                            selectedAnswer != null &&
                            option == question.answer
                        ) {
                            Color.White
                        } else {
                            PictureNavy
                        },
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }

            if (selectedAnswer != null) {
                Spacer(Modifier.height(12.dp))

                Text(
                    if (selectedAnswer == question.answer)
                        "آفرین! پاسخ صحیح است. ✓"
                    else
                        "پاسخ صحیح: ${question.answer}",
                    color = PictureGold,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    question.explanation,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(12.dp))

                Button(
                    onClick = {
                        if (questionIndex < pictureQuestions.lastIndex) {
                            questionIndex++
                            selectedAnswer = null
                        } else {
                            finished = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PictureGold
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (questionIndex == pictureQuestions.lastIndex)
                            "مشاهده نتیجه"
                        else
                            "سؤال بعدی",
                        color = PictureNavy
                    )
                }
            }
        } else {
            Spacer(Modifier.weight(1f))

            Text("🏆", fontSize = 65.sp)

            Text(
                "آزمون تمام شد!",
                color = PictureGold,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            Text(
                "امتیاز شما: ${score * 2} از ۲۰",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "پاسخ صحیح: $score از ${pictureQuestions.size}",
                color = PictureCream,
                fontSize = 18.sp
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "نتیجه در کارنامه ذخیره شد.",
                color = PictureGreen,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(25.dp))

            Button(
                onClick = {
                    questionIndex = 0
                    selectedAnswer = null
                    score = 0
                    finished = false
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = PictureGold
                )
            ) {
                Text(
                    "شروع دوباره",
                    color = PictureNavy
                )
            }

            Spacer(Modifier.height(12.dp))

            TextButton(onClick = onBack) {
                Text("بازگشت به منو", color = Color.White)
            }

            Spacer(Modifier.weight(1f))
        }
    }
}
