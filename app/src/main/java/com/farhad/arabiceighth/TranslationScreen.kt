
package com.farhad.arabiceighth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.platform.LocalContext

private val TranslationNavy = Color(0xFF102747)
private val TranslationGold = Color(0xFFFFC857)
private val TranslationCream = Color(0xFFFFF8E8)
private val TranslationGreen = Color(0xFF23865A)
private val TranslationRed = Color(0xFFB84040)

private data class TranslationQuestion(
    val prompt: String,
    val answer: String,
    val alternatives: List<String>,
    val explanation: String,
    val direction: String
)

private val translationQuestions = listOf(
    TranslationQuestion(
        "السَّلامُ عَلَيْكُم",
        "سلام بر شما",
        listOf("سلام بر شما", "صبح بخیر", "خداحافظ", "شب بخیر"),
        "السَّلامُ عَلَيْكُم یعنی سلام بر شما.",
        "عربی به فارسی"
    ),
    TranslationQuestion(
        "كَيْفَ حالُكَ؟",
        "حالت چطور است؟",
        listOf("حالت چطور است؟", "نام تو چیست؟", "کجا می‌روی؟", "چند سال داری؟"),
        "كَيْفَ حالُكَ برای پرسیدن حال مخاطب به کار می‌رود.",
        "عربی به فارسی"
    ),
    TranslationQuestion(
        "أَنا طالِبٌ",
        "من دانش‌آموز هستم",
        listOf("من دانش‌آموز هستم", "او معلم است", "تو پزشک هستی", "من خسته هستم"),
        "أَنا یعنی من و طالِب یعنی دانش‌آموز.",
        "عربی به فارسی"
    ),
    TranslationQuestion(
        "كِتاب",
        "کتاب",
        listOf("دفتر", "کتاب", "مداد", "مدرسه"),
        "کِتاب به معنی کتاب است.",
        "عربی به فارسی"
    ),
    TranslationQuestion(
        "مَدْرَسَة",
        "مدرسه",
        listOf("بیمارستان", "خانه", "مدرسه", "کتابخانه"),
        "مَدْرَسَة به معنی مدرسه است.",
        "عربی به فارسی"
    ),
    TranslationQuestion(
        "من دانش‌آموز هستم",
        "أَنا طالِبٌ",
        listOf("أَنا طالِبٌ", "أَنا مُعَلِّمٌ", "هُوَ طالِبٌ", "أَنْتَ طالِبٌ"),
        "برای گفتن من دانش‌آموز هستم می‌گوییم: أَنا طالِبٌ.",
        "فارسی به عربی"
    ),
    TranslationQuestion(
        "صبح بخیر",
        "صَباحُ الْخَيْر",
        listOf("مَساءُ الْخَيْر", "صَباحُ الْخَيْر", "إِلى اللِّقاء", "مَعَ السَّلامَة"),
        "صَباحُ الْخَيْر یعنی صبح بخیر.",
        "فارسی به عربی"
    ),
    TranslationQuestion(
        "خانه",
        "بَيْت",
        listOf("مَدْرَسَة", "بَيْت", "كِتاب", "مَسْجِد"),
        "بَيْت به معنی خانه است.",
        "فارسی به عربی"
    ),
    TranslationQuestion(
        "معلم",
        "مُعَلِّم",
        listOf("طالِب", "مُعَلِّم", "طَبيب", "مُهَنْدِس"),
        "مُعَلِّم به معنی معلم است.",
        "فارسی به عربی"
    ),
    TranslationQuestion(
        "خداحافظ",
        "مَعَ السَّلامَة",
        listOf("أَهْلاً", "شُكْراً", "مَعَ السَّلامَة", "عَفْواً"),
        "مَعَ السَّلامَة برای خداحافظی به کار می‌رود.",
        "فارسی به عربی"
    ),
    TranslationQuestion(
        "نَجَحَ الطّالِبُ",
        "دانش‌آموز موفق شد",
        listOf(
            "دانش‌آموز موفق شد",
            "دانش‌آموز آمد",
            "معلم درس خواند",
            "دانش‌آموز شکست خورد"
        ),
        "نَجَحَ یعنی موفق شد و الطّالِب یعنی دانش‌آموز.",
        "عربی به فارسی"
    ),
    TranslationQuestion(
        "دوست",
        "صَديق",
        listOf("عَدُوّ", "صَديق", "أَخ", "أُسْتاذ"),
        "صَديق به معنی دوست است.",
        "فارسی به عربی"
    )
)

private fun normalizeTranslation(value: String): String {
    return value.trim()
        .replace("ي", "ی")
        .replace("ى", "ی")
        .replace("ك", "ک")
        .replace("أ", "ا")
        .replace("إ", "ا")
        .replace("آ", "ا")
        .replace("ة", "ه")
        .replace("ـ", "")
        .replace(Regex("[\\u064B-\\u065F\\u0670]"), "")
        .replace(Regex("[؟?!.،,:;]"), "")
        .replace(Regex("\\s+"), " ")
}

@Composable
fun TranslationScreen(
    onBack: () -> Unit
) {
    var index by remember { mutableIntStateOf(0) }
    var answer by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var attempts by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    val context = LocalContext.current

    // ثبت نتیجه آزمون ترجمه در کارنامه
    LaunchedEffect(finished) {
        if (finished) {
            ArabicProgressManager.recordResult(
                context = context,
                category = "آزمون ترجمه",
                correctAnswers = score,
                totalQuestions = translationQuestions.size
            )
        }
    }

    val question = translationQuestions[index]

    val isCorrect = remember(answer, checked, index) {
        normalizeTranslation(answer) ==
            normalizeTranslation(question.answer) ||
            question.alternatives.any {
                normalizeTranslation(answer) ==
                    normalizeTranslation(it)
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TranslationNavy)
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("بازگشت", color = TranslationGold)
            }

            Spacer(Modifier.weight(1f))

            Text(
                "تمرین ترجمه",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(18.dp))

        if (!finished) {
            Text(
                "سؤال ${index + 1} از ${translationQuestions.size}",
                color = TranslationGold,
                fontSize = 17.sp
            )

            Spacer(Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = {
                    (index + 1).toFloat() /
                        translationQuestions.size
                },
                modifier = Modifier.fillMaxWidth(),
                color = TranslationGold
            )

            Spacer(Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = TranslationCream
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        question.direction,
                        color = TranslationGreen,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(18.dp))

                    Text(
                        question.prompt,
                        color = TranslationNavy,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(20.dp))

                    OutlinedTextField(
                        value = answer,
                        onValueChange = {
                            if (!checked) answer = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !checked,
                        placeholder = {
                            Text("پاسخ خود را اینجا بنوی...")
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = TranslationNavy,
                            unfocusedTextColor = TranslationNavy,
                            focusedBorderColor = TranslationGreen,
                            unfocusedBorderColor = TranslationNavy
                        )
                    )

                    Spacer(Modifier.height(18.dp))

                    if (!checked) {
                        Button(
                            onClick = {
                                if (answer.isNotBlank()) {
                                    checked = true
                                    attempts++
                                    if (isCorrect) score++
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = TranslationNavy
                            )
                        ) {
                            Text("بررسی پاسخ")
                        }
                    } else {
                        Text(
                            if (isCorrect) "آفرین! پاسخ صحیح است ✓"
                            else "پاسخ صحیح: ${question.answer}",
                            color = if (isCorrect) TranslationGreen
                                else TranslationRed,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            question.explanation,
                            color = TranslationNavy,
                            textAlign = TextAlign.Center,
                            fontSize = 14.sp
                        )

                        Spacer(Modifier.height(18.dp))

                        Button(
                            onClick = {
                                if (index < translationQuestions.lastIndex) {
                                    index++
                                    answer = ""
                                    checked = false
                                } else {
                                    finished = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = TranslationGreen
                            )
                        ) {
                            Text(
                                if (index == translationQuestions.lastIndex)
                                    "مشاهده نتیجه"
                                else
                                    "سؤال بعدی"
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                "امتیاز فعلی: $score",
                color = TranslationGold,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        } else {
            Spacer(Modifier.height(30.dp))

            Text("🏆", fontSize = 60.sp)

            Text(
                "آزمون ترجمه تمام شد!",
                color = TranslationGold,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            Text(
                "امتیاز: ${score * 20 / translationQuestions.size} از ۲۰",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "پاسخ صحیح: $score از ${translationQuestions.size}",
                color = TranslationCream,
                fontSize = 18.sp
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "نتیجه آزمون در کارنامه ذخیره شد.",
                color = TranslationGold,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(25.dp))

            Button(
                onClick = {
                    index = 0
                    answer = ""
                    checked = false
                    score = 0
                    attempts = 0
                    finished = false
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = TranslationGold
                )
            ) {
                Text("شروع دوباره", color = TranslationNavy)
            }

            TextButton(onClick = onBack) {
                Text("بازگشت به منو", color = Color.White)
            }
        }
    }
}
