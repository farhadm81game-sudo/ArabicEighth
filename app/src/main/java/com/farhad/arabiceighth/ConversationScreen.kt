
package com.farhad.arabiceighth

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
import androidx.compose.ui.platform.LocalContext

private val ConversationNavy = Color(0xFF102747)
private val ConversationGold = Color(0xFFFFC857)
private val ConversationCream = Color(0xFFFFF8E8)
private val ConversationGreen = Color(0xFF23865A)
private val ConversationRed = Color(0xFFB84040)

private data class ConversationQuestion(
    val question: String,
    val meaning: String,
    val answer: String,
    val acceptedAnswers: List<String>,
    val answerMeaning: String,
    val explanation: String
)

private val conversationQuestions = listOf(

    ConversationQuestion(
        question = "ما اسْمُكَ؟",
        meaning = "نام تو چیست؟",
        answer = "اسْمي عَلِيٌّ",
        acceptedAnswers = listOf(
            "اسمي علي",
            "اسمي أحمد",
            "اسمي محمد"
        ),
        answerMeaning = "نام من علی است.",
        explanation = "برای معرفی نام خود می‌توانیم بگوییم: اسْمي عَلِيٌّ."
    ),

    ConversationQuestion(
        question = "كَيْفَ حالُكَ؟",
        meaning = "حالت چطور است؟",
        answer = "أَنا بِخَيْرٍ",
        acceptedAnswers = listOf(
            "انا بخير",
            "بخير",
            "انا جيد"
        ),
        answerMeaning = "من خوب هستم.",
        explanation = "أَنا بِخَيْرٍ یعنی من خوب هستم."
    ),

    ConversationQuestion(
        question = "مِنْ أَيْنَ أَنْتَ؟",
        meaning = "اهل کجا هستی؟",
        answer = "أَنا مِنْ إِيرانَ",
        acceptedAnswers = listOf(
            "انا من ايران",
            "من ايران"
        ),
        answerMeaning = "من اهل ایران هستم.",
        explanation = "مِنْ أَيْنَ برای پرسیدن محل یا کشور استفاده می‌شود."
    ),

    ConversationQuestion(
        question = "كَمْ عُمْرُكَ؟",
        meaning = "چند سال داری؟",
        answer = "عُمْري أَرْبَعَ عَشْرَةَ سَنَةً",
        acceptedAnswers = listOf(
            "عمري اربع عشرة سنة",
            "عمري اربعة عشر عاما"
        ),
        answerMeaning = "چهارده سال دارم.",
        explanation = "كَمْ عُمْرُكَ؟ برای پرسیدن سن استفاده می‌شود."
    ),

    ConversationQuestion(
        question = "ماذا تَدْرُسُ؟",
        meaning = "چه چیزی می‌خوانی؟",
        answer = "أَدْرُسُ اللُّغَةَ الْعَرَبِيَّةَ",
        acceptedAnswers = listOf(
            "ادرس اللغة العربية",
            "ادرس العربية"
        ),
        answerMeaning = "زبان عربی می‌خوانم.",
        explanation = "أَدْرُسُ یعنی درس می‌خوانم."
    ),

    ConversationQuestion(
        question = "أَيْنَ تَسْكُنُ؟",
        meaning = "کجا زندگی می‌کنی؟",
        answer = "أَسْكُنُ في إِيرانَ",
        acceptedAnswers = listOf(
            "اسكن في ايران",
            "اسكن في طهران"
        ),
        answerMeaning = "در ایران زندگی می‌کنم.",
        explanation = "أَسْكُنُ یعنی زندگی می‌کنم."
    ),

    ConversationQuestion(
        question = "مَنْ هٰذا؟",
        meaning = "این چه کسی است؟",
        answer = "هٰذا أَبي",
        acceptedAnswers = listOf(
            "هذا ابي",
            "هذا والدي"
        ),
        answerMeaning = "این پدر من است.",
        explanation = "هٰذا برای اشاره به اسم مذکر نزدیک به کار می‌رود."
    ),

    ConversationQuestion(
        question = "مَنْ هٰذِهِ؟",
        meaning = "این چه کسی است؟",
        answer = "هٰذِهِ أُمّي",
        acceptedAnswers = listOf(
            "هذه امي",
            "هذه والدتي"
        ),
        answerMeaning = "این مادر من است.",
        explanation = "هٰذِهِ برای اشاره به اسم مؤنث نزدیک به کار می‌رود."
    ),

    ConversationQuestion(
        question = "ماذا تُحِبُّ؟",
        meaning = "چه چیزی را دوست داری؟",
        answer = "أُحِبُّ كُرَةَ الْقَدَمِ",
        acceptedAnswers = listOf(
            "احب كرة القدم",
            "احب القراءة",
            "احب الرياضة"
        ),
        answerMeaning = "من فوتبال را دوست دارم.",
        explanation = "أُحِبُّ یعنی دوست دارم."
    ),

    ConversationQuestion(
        question = "هَلْ أَنْتَ طالِبٌ؟",
        meaning = "آیا تو دانش‌آموز هستی؟",
        answer = "نَعَمْ، أَنا طالِبٌ",
        acceptedAnswers = listOf(
            "نعم انا طالب",
            "نعم"
        ),
        answerMeaning = "بله، من دانش‌آموز هستم.",
        explanation = "نَعَمْ به معنی بله و لا به معنی نه است."
    ),

    ConversationQuestion(
        question = "مَتى تَذْهَبُ إِلَى الْمَدْرَسَةِ؟",
        meaning = "چه زمانی به مدرسه می‌روی؟",
        answer = "أَذْهَبُ صَباحاً",
        acceptedAnswers = listOf(
            "اذهب صباحا",
            "اذهب الى المدرسة صباحا"
        ),
        answerMeaning = "صبح به مدرسه می‌روم.",
        explanation = "صَباحاً یعنی در صبح."
    ),

    ConversationQuestion(
        question = "ماذا تَفْعَلُ في الْمَدْرَسَةِ؟",
        meaning = "در مدرسه چه کار می‌کنی؟",
        answer = "أَتَعَلَّمُ الدُّروسَ",
        acceptedAnswers = listOf(
            "اتعلم الدروس",
            "ادرس الدروس"
        ),
        answerMeaning = "درس‌ها را یاد می‌گیرم.",
        explanation = "أَتَعَلَّمُ یعنی یاد می‌گیرم."
    )
)

private fun normalizeConversation(value: String): String {
    return value.trim()
        .replace("ي", "ی")
        .replace("ى", "ی")
        .replace("ك", "ک")
        .replace("أ", "ا")
        .replace("إ", "ا")
        .replace("آ", "ا")
        .replace("ؤ", "و")
        .replace("ئ", "ی")
        .replace("ة", "ه")
        .replace("ـ", "")
        .replace(Regex("[\\u064B-\\u065F\\u0670]"), "")
        .replace(Regex("[؟?!.،,:;]"), "")
        .replace(Regex("\\s+"), " ")
}

@Composable
fun ConversationScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current

    var questionIndex by remember {
        mutableIntStateOf(0)
    }

    var answer by remember {
        mutableStateOf("")
    }

    var checked by remember {
        mutableStateOf(false)
    }

    var score by remember {
        mutableIntStateOf(0)
    }

    var finished by remember {
        mutableStateOf(false)
    }

    val question = conversationQuestions[questionIndex]

    val isCorrect = remember(answer, questionIndex) {
        val normalizedAnswer = normalizeConversation(answer)

        normalizedAnswer.isNotBlank() &&
            (
                normalizedAnswer == normalizeConversation(question.answer) ||
                question.acceptedAnswers.any {
                    normalizedAnswer == normalizeConversation(it)
                }
            )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ConversationNavy)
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
                    color = ConversationGold
                )
            }

            Spacer(Modifier.weight(1f))

            Text(
                "مکالمه عربی",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(20.dp))

        if (!finished) {

            Text(
                "سؤال ${questionIndex + 1} از ${conversationQuestions.size}",
                color = ConversationGold,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = {
                    (questionIndex + 1).toFloat() /
                        conversationQuestions.size
                },
                modifier = Modifier.fillMaxWidth(),
                color = ConversationGold,
                trackColor = Color.White.copy(alpha = 0.2f)
            )

            Spacer(Modifier.height(22.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = ConversationCream
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        "به سؤال زیر به زبان عربی پاسخ بده:",
                        color = ConversationNavy,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(20.dp))

                    Text(
                        question.question,
                        color = ConversationNavy,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(14.dp))

                    Text(
                        question.meaning,
                        color = ConversationGreen,
                        fontSize = 17.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(24.dp))

                    OutlinedTextField(
                        value = answer,
                        onValueChange = {
                            if (!checked) {
                                answer = it
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !checked,
                        placeholder = {
                            Text("پاسخ عربی خود را بنویس...")
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = ConversationNavy,
                            unfocusedTextColor = ConversationNavy,
                            focusedBorderColor = ConversationGreen,
                            unfocusedBorderColor = ConversationNavy
                        )
                    )

                    Spacer(Modifier.height(18.dp))

                    if (!checked) {

                        Button(
                            onClick = {
                                if (answer.isNotBlank()) {
                                    checked = true

                                    if (isCorrect) {
                                        score++
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ConversationNavy
                            )
                        ) {
                            Text("بررسی پاسخ")
                        }

                    } else {

                        Text(
                            if (isCorrect)
                                "آفرین! پاسخ صحیح است ✓"
                            else
                                "پاسخ صحیح:",
                            color = if (isCorrect)
                                ConversationGreen
                            else
                                ConversationRed,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            question.answer,
                            color = ConversationNavy,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            question.answerMeaning,
                            color = ConversationGreen,
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(12.dp))

                        Text(
                            question.explanation,
                            color = ConversationNavy,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(20.dp))

                        Button(
                            onClick = {
                                if (questionIndex <
                                    conversationQuestions.lastIndex
                                ) {
                                    questionIndex++
                                    answer = ""
                                    checked = false
                                } else {

                                    // ثبت نتیجه مکالمه در کارنامه
                                    ArabicProgressManager.recordResult(
                                        context = context,
                                        category = "مکالمه",
                                        correctAnswers = score,
                                        totalQuestions = conversationQuestions.size
                                    )

                                    finished = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ConversationGreen
                            )
                        ) {
                            Text(
                                if (questionIndex ==
                                    conversationQuestions.lastIndex
                                ) {
                                    "مشاهده نتیجه"
                                } else {
                                    "سؤال بعدی"
                                }
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                "امتیاز فعلی: $score",
                color = ConversationGold,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

        } else {

            Spacer(Modifier.height(35.dp))

            Text(
                "🏆",
                fontSize = 65.sp
            )

            Spacer(Modifier.height(15.dp))

            Text(
                "آفرین! مکالمه تمام شد",
                color = ConversationGold,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(22.dp))

            Text(
                "امتیاز شما: ${score * 20 / conversationQuestions.size} از ۲۰",
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "پاسخ صحیح: $score از ${conversationQuestions.size}",
                color = ConversationCream,
                fontSize = 18.sp
            )

            Spacer(Modifier.height(25.dp))

            Button(
                onClick = {
                    questionIndex = 0
                    answer = ""
                    checked = false
                    score = 0
                    finished = false
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = ConversationGold
                )
            ) {
                Text(
                    "شروع دوباره",
                    color = ConversationNavy
                )
            }

            TextButton(onClick = onBack) {
                Text(
                    "بازگشت به منوی اصلی",
                    color = Color.White
                )
            }
        }
    }
}
