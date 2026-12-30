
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

private val PracticeNavy = Color(0xFF102747)
private val PracticeGold = Color(0xFFFFC857)
private val PracticeCream = Color(0xFFFFF8E8)
private val PracticeGreen = Color(0xFF23865A)
private val PracticeRed = Color(0xFFB84040)

private data class GrammarPracticeQuestion(
    val type: String,
    val instruction: String,
    val question: String,
    val options: List<String>,
    val correctAnswer: String,
    val explanation: String
)

private val grammarPracticeQuestions = listOf(

    GrammarPracticeQuestion(
        "تشخیص زمان فعل",
        "زمان فعل مشخص‌شده را انتخاب کن.",
        "ذَهَبَ الطّالِبُ إِلَى الْمَدْرَسَةِ",
        listOf("ماضی", "مضارع", "امر", "اسم"),
        "ماضی",
        "ذَهَبَ به معنی رفت است و انجام کار در گذشته را نشان می‌دهد."
    ),

    GrammarPracticeQuestion(
        "تشخیص زمان فعل",
        "زمان فعل را مشخص کن.",
        "يَكْتُبُ عَلِيٌّ الدَّرْسَ",
        listOf("ماضی", "مضارع", "امر", "مصدر"),
        "مضارع",
        "يَكْتُبُ یعنی می‌نویسد و فعل مضارع است."
    ),

    GrammarPracticeQuestion(
        "تشخیص زمان فعل",
        "کدام گزینه درست است؟",
        "قَرَأَ",
        listOf("ماضی", "مضارع", "امر", "نهی"),
        "ماضی",
        "قَرَأَ یعنی خواند؛ پس فعل ماضی است."
    ),

    GrammarPracticeQuestion(
        "تشخیص زمان فعل",
        "زمان فعل را انتخاب کن.",
        "نَذْهَبُ",
        listOf("ماضی", "مضارع", "امر", "اسم"),
        "مضارع",
        "نَذْهَبُ یعنی می‌رویم و فعل مضارع است."
    ),

    GrammarPracticeQuestion(
        "تبدیل فعل",
        "مضارع این فعل را انتخاب کن.",
        "ذَهَبَ",
        listOf("يَذْهَبُ", "ذَهَبْتُ", "اِذْهَبْ", "يَكْتُبُ"),
        "يَذْهَبُ",
        "ذَهَبَ یعنی رفت و يَذْهَبُ یعنی می‌رود."
    ),

    GrammarPracticeQuestion(
        "تبدیل فعل",
        "ماضی فعل يَكْتُبُ کدام است؟",
        "يَكْتُبُ",
        listOf("كَتَبَ", "يَذْهَبُ", "اُكْتُبْ", "يَقْرَأُ"),
        "كَتَبَ",
        "كَتَبَ به معنی نوشت و يَكْتُبُ به معنی می‌نویسد."
    ),

    GrammarPracticeQuestion(
        "تبدیل فعل",
        "ماضی فعل يَجْلِسُ را انتخاب کن.",
        "يَجْلِسُ",
        listOf("جَلَسَ", "يَجْلِسُ", "اِجْلِسْ", "ذَهَبَ"),
        "جَلَسَ",
        "جَلَسَ یعنی نشست و يَجْلِسُ یعنی می‌نشیند."
    ),

    GrammarPracticeQuestion(
        "تبدیل فعل",
        "مضارع فعل شَرِبَ چیست؟",
        "شَرِبَ",
        listOf("يَشْرَبُ", "يَكْتُبُ", "شَرِبْتُ", "اِشْرَبْ"),
        "يَشْرَبُ",
        "شَرِبَ یعنی نوشید و يَشْرَبُ یعنی می‌نوشد."
    ),

    GrammarPracticeQuestion(
        "انتخاب ضمیر",
        "ضمیر مناسب را انتخاب کن.",
        "........ طالِبٌ مُجْتَهِدٌ",
        listOf("هُوَ", "هِيَ", "نَحْنُ", "أَنْتِ"),
        "هُوَ",
        "هُوَ برای سوم شخص مفرد مذکر استفاده می‌شود."
    ),

    GrammarPracticeQuestion(
        "انتخاب ضمیر",
        "کدام ضمیر مناسب است؟",
        "........ طالِبَةٌ مُجْتَهِدَةٌ",
        listOf("هُوَ", "هِيَ", "هُمْ", "أَنْتَ"),
        "هِيَ",
        "هِيَ ضمیر سوم شخص مفرد مؤنث است."
    ),

    GrammarPracticeQuestion(
        "انتخاب ضمیر",
        "ضمیر مناسب را انتخاب کن.",
        "........ نَكْتُبُ الدَّرْسَ",
        listOf("نَحْنُ", "هُوَ", "هِيَ", "أَنْتَ"),
        "نَحْنُ",
        "نَحْنُ به معنی ما است و با فعل نَكْتُبُ تناسب دارد."
    ),

    GrammarPracticeQuestion(
        "انتخاب ضمیر",
        "کدام ضمیر با فعل تَذْهَبِينَ مناسب است؟",
        "........ تَذْهَبِينَ",
        listOf("أَنْتِ", "هُوَ", "أَنا", "هُمْ"),
        "أَنْتِ",
        "تَذْهَبِينَ برای مخاطب مفرد مؤنث به کار می‌رود."
    ),

    GrammarPracticeQuestion(
        "انتخاب فعل",
        "فعل مناسب را انتخاب کن.",
        "أَنا ........ إِلَى الْمَدْرَسَةِ",
        listOf("أَذْهَبُ", "يَذْهَبُ", "تَذْهَبُ", "نَذْهَبُ"),
        "أَذْهَبُ",
        "برای ضمیر أَنا از فعل أَذْهَبُ استفاده می‌کنیم."
    ),

    GrammarPracticeQuestion(
        "انتخاب فعل",
        "فعل مناسب را انتخاب کن.",
        "هِيَ ........ الدَّرْسَ",
        listOf("تَقْرَأُ", "يَقْرَأُ", "أَقْرَأُ", "نَقْرَأُ"),
        "تَقْرَأُ",
        "برای هِيَ، فعل مضارع با تاء آغاز می‌شود."
    ),

    GrammarPracticeQuestion(
        "انتخاب فعل",
        "فعل مناسب را انتخاب کن.",
        "نَحْنُ ........ اللُّغَةَ الْعَرَبِيَّةَ",
        listOf("نَتَعَلَّمُ", "يَتَعَلَّمُ", "أَتَعَلَّمُ", "تَتَعَلَّمُ"),
        "نَتَعَلَّمُ",
        "نَحْنُ به معنی ما است و فعل مناسب آن نَتَعَلَّمُ است."
    ),

    GrammarPracticeQuestion(
        "جای خالی",
        "گزینه مناسب را انتخاب کن.",
        "الطّالِبُ ........ الدَّرْسَ أَمْسِ",
        listOf("كَتَبَ", "يَكْتُبُ", "اُكْتُبْ", "نَكْتُبُ"),
        "كَتَبَ",
        "أَمْسِ به معنی دیروز است؛ بنابراین فعل ماضی مناسب است."
    ),

    GrammarPracticeQuestion(
        "جای خالی",
        "جای خالی را کامل کن.",
        "الْبِنْتُ ........ في الْبَيْتِ",
        listOf("تَجْلِسُ", "يَجْلِسُ", "جَلَسَ", "اِجْلِسْ"),
        "تَجْلِسُ",
        "الْبِنْتُ مؤنث است و فعل مضارع مناسب آن تَجْلِسُ است."
    ),

    GrammarPracticeQuestion(
        "جای خالی",
        "گزینه صحیح را انتخاب کن.",
        "الطّالِبانِ ........ الدَّرْسَ",
        listOf("يَكْتُبانِ", "يَكْتُبُ", "تَكْتُبُ", "أَكْتُبُ"),
        "يَكْتُبانِ",
        "الطّالِبانِ مثنای مذکر است و فعل مناسب آن يَكْتُبانِ است."
    ),

    GrammarPracticeQuestion(
        "جای خالی",
        "جمله را کامل کن.",
        "أَنْتُمْ ........ إِلَى الْمَدْرَسَةِ",
        listOf("تَذْهَبُونَ", "يَذْهَبُ", "أَذْهَبُ", "تَذْهَبِينَ"),
        "تَذْهَبُونَ",
        "أَنْتُمْ ضمیر جمع مذکر مخاطب است و فعل آن تَذْهَبُونَ است."
    ),

    GrammarPracticeQuestion(
        "جای خالی",
        "فعل مناسب را انتخاب کن.",
        "هُمْ ........ في الْمَلْعَبِ",
        listOf("يَلْعَبُونَ", "تَلْعَبِينَ", "أَلْعَبُ", "تَلْعَبُ"),
        "يَلْعَبُونَ",
        "هُمْ ضمیر جمع مذکر غایب است و فعل مناسب آن يَلْعَبُونَ است."
    )
)

@Composable
fun GrammarPracticeScreen(
    onBack: () -> Unit
) {
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    val question = grammarPracticeQuestions[index]

    val isCorrect = selected == question.correctAnswer

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PracticeNavy)
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("بازگشت", color = PracticeGold)
            }

            Spacer(Modifier.weight(1f))

            Text(
                "تمرین قواعد",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(20.dp))

        if (!finished) {

            Text(
                "سؤال ${index + 1} از ${grammarPracticeQuestions.size}",
                color = PracticeGold,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = {
                    (index + 1).toFloat() /
                        grammarPracticeQuestions.size
                },
                modifier = Modifier.fillMaxWidth(),
                color = PracticeGold,
                trackColor = Color.White.copy(alpha = 0.2f)
            )

            Spacer(Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = PracticeCream
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        question.type,
                        color = PracticeGreen,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(15.dp))

                    Text(
                        question.instruction,
                        color = PracticeNavy,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(22.dp))

                    Text(
                        question.question,
                        color = PracticeNavy,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(22.dp))

                    question.options.forEach { option ->

                        val selectedColor = when {
                            !checked && selected == option ->
                                PracticeGold
                            checked && option == question.correctAnswer ->
                                PracticeGreen
                            checked && selected == option && !isCorrect ->
                                PracticeRed
                            else -> Color.White
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = selectedColor
                            ),
                            onClick = {
                                if (!checked) {
                                    selected = option
                                }
                            }
                        ) {
                            Text(
                                option,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(15.dp),
                                color = PracticeNavy,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(Modifier.height(18.dp))

                    if (!checked) {

                        Button(
                            onClick = {
                                if (selected.isNotBlank()) {
                                    checked = true
                                    if (isCorrect) score++
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PracticeNavy
                            )
                        ) {
                            Text("بررسی پاسخ")
                        }

                    } else {

                        Text(
                            if (isCorrect)
                                "آفرین! پاسخ صحیح است ✓"
                            else
                                "پاسخ صحیح: ${question.correctAnswer}",
                            color = if (isCorrect)
                                PracticeGreen
                            else
                                PracticeRed,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(12.dp))

                        Text(
                            question.explanation,
                            color = PracticeNavy,
                            fontSize = 15.sp,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(20.dp))

                        Button(
                            onClick = {
                                if (index < grammarPracticeQuestions.lastIndex) {
                                    index++
                                    selected = ""
                                    checked = false
                                } else {
                                    finished = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PracticeGreen
                            )
                        ) {
                            Text(
                                if (index == grammarPracticeQuestions.lastIndex)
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
                color = PracticeGold,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

        } else {

            Spacer(Modifier.height(35.dp))

            Text("🏆", fontSize = 65.sp)

            Spacer(Modifier.height(15.dp))

            Text(
                "تمرین قواعد به پایان رسید!",
                color = PracticeGold,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(22.dp))

            Text(
                "امتیاز شما: ${score * 20 / grammarPracticeQuestions.size} از ۲۰",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "پاسخ صحیح: $score از ${grammarPracticeQuestions.size}",
                color = PracticeCream,
                fontSize = 18.sp
            )

            Spacer(Modifier.height(25.dp))

            Button(
                onClick = {
                    index = 0
                    selected = ""
                    checked = false
                    score = 0
                    finished = false
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = PracticeGold
                )
            ) {
                Text("شروع دوباره", color = PracticeNavy)
            }

            TextButton(onClick = onBack) {
                Text("بازگشت به منوی اصلی", color = Color.White)
            }
        }
    }
}
