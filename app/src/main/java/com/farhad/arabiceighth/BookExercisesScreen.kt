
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

private val BookNavy = Color(0xFF102747)
private val BookGold = Color(0xFFFFC857)
private val BookCream = Color(0xFFFFF8E8)
private val BookGreen = Color(0xFF23865A)
private val BookRed = Color(0xFFB84040)

private data class BookExerciseQuestion(
    val section: String,
    val instruction: String,
    val question: String,
    val options: List<String>,
    val answer: String,
    val explanation: String
)

private val bookExerciseQuestions = listOf(

    BookExerciseQuestion(
        "ترجمه",
        "معنی جمله را انتخاب کن.",
        "هٰذا الشُّرْطِيُّ إيرانيٌّ",
        listOf(
            "این مأمور پلیس ایرانی است.",
            "این آشپز ایرانی است.",
            "آن کارمند ایرانی است.",
            "این پرستار ایرانی است."
        ),
        "این مأمور پلیس ایرانی است.",
        "هٰذا یعنی این، الشُّرْطِيُّ یعنی مأمور پلیس و إيرانيٌّ یعنی ایرانی."
    ),

    BookExerciseQuestion(
        "ترجمه",
        "ترجمه صحیح را انتخاب کن.",
        "هٰذِهِ الْحَلْوانِيَّةُ ماهِرَةٌ",
        listOf(
            "این شیرینی‌فروش زن ماهر است.",
            "این آشپز مرد ماهر است.",
            "آن پرستار صبور است.",
            "این کارمند صادق است."
        ),
        "این شیرینی‌فروش زن ماهر است.",
        "هٰذِهِ برای مؤنث است و ماهِرَةٌ یعنی ماهر."
    ),

    BookExerciseQuestion(
        "ترجمه",
        "معنی جمله را مشخص کن.",
        "ذٰلِكَ الطَّبّاخُ نَظيفٌ",
        listOf(
            "آن آشپز تمیز است.",
            "این آشپز خسته است.",
            "آن کارمند صادق است.",
            "این پرستار صبور است."
        ),
        "آن آشپز تمیز است.",
        "ذٰلِكَ یعنی آن، الطَّبّاخُ یعنی آشپز و نَظيفٌ یعنی تمیز."
    ),

    BookExerciseQuestion(
        "ترجمه",
        "ترجمه صحیح کدام است؟",
        "هٰذانِ الْمُوَظَّفانِ صادِقانِ",
        listOf(
            "این دو کارمند صادق هستند.",
            "این دو پرستار صبور هستند.",
            "آن دو آشپز ماهر هستند.",
            "این کارمند صادق است."
        ),
        "این دو کارمند صادق هستند.",
        "هٰذانِ برای اشاره به دو مذکر نزدیک و الْمُوَظَّفانِ به معنی دو کارمند است."
    ),

    BookExerciseQuestion(
        "ترجمه",
        "معنی عبارت را انتخاب کن.",
        "هاتانِ الْمُمَرِّضَتانِ صابِرَتانِ",
        listOf(
            "این دو پرستار زن صبور هستند.",
            "آن دو کارمند صادق هستند.",
            "این دو آشپز ماهر هستند.",
            "این پرستار صبور است."
        ),
        "این دو پرستار زن صبور هستند.",
        "هاتانِ برای دو مؤنث نزدیک به کار می‌رود."
    ),

    BookExerciseQuestion(
        "ترجمه",
        "ترجمه صحیح را پیدا کن.",
        "هُمْ لَعِبوا كُرَةَ الْقَدَمِ",
        listOf(
            "آنها فوتبال بازی کردند.",
            "آنها فوتبال بازی می‌کنند.",
            "ما فوتبال بازی کردیم.",
            "آنها نامه‌ها را نوشتند."
        ),
        "آنها فوتبال بازی کردند.",
        "لَعِبوا فعل ماضی جمع مذکر غایب است."
    ),

    BookExerciseQuestion(
        "ترجمه",
        "معنی جمله را انتخاب کن.",
        "أَنا طَبَخْتُ رُزّاً لَذيذاً",
        listOf(
            "من برنج خوشمزه‌ای پختم.",
            "من غذای خوشمزه‌ای خوردم.",
            "او برنج خوشمزه‌ای پخت.",
            "ما برنج می‌پزیم."
        ),
        "من برنج خوشمزه‌ای پختم.",
        "طَبَخْتُ یعنی پختم و رُزّاً یعنی برنج."
    ),

    BookExerciseQuestion(
        "ضمیر و فعل",
        "ضمیر مناسب را انتخاب کن.",
        "........ كَتَبْتُ رِسالَةً",
        listOf("أَنا", "هُوَ", "هِيَ", "هُمْ"),
        "أَنا",
        "كَتَبْتُ یعنی من نوشتم؛ پس ضمیر مناسب أَنا است."
    ),

    BookExerciseQuestion(
        "ضمیر و فعل",
        "کدام ضمیر با فعل زیر تناسب دارد؟",
        "هُمْ لَعِبوا",
        listOf("هُمْ", "هِيَ", "أَنا", "أَنْتِ"),
        "هُمْ",
        "لَعِبوا فعل ماضی جمع مذکر غایب است."
    ),

    BookExerciseQuestion(
        "ضمیر و فعل",
        "ضمیر مناسب را انتخاب کن.",
        "........ وَصَلْنَ إِلَى الْمَوْقِفِ",
        listOf("هُنَّ", "هُمْ", "هُوَ", "أَنا"),
        "هُنَّ",
        "وَصَلْنَ برای سوم شخص جمع مؤنث به کار می‌رود."
    ),

    BookExerciseQuestion(
        "صرف فعل",
        "ماضی فعل ذَهَبَ برای هُما مذکر کدام است؟",
        "هُما ........",
        listOf("ذَهَبا", "ذَهَبوا", "ذَهَبْتُ", "ذَهَبْنَ"),
        "ذَهَبا",
        "ذَهَبا یعنی آن دو مرد رفتند."
    ),

    BookExerciseQuestion(
        "صرف فعل",
        "فعل مناسب برای هُنَّ را انتخاب کن.",
        "هُنَّ ........",
        listOf("ذَهَبْنَ", "ذَهَبا", "ذَهَبوا", "ذَهَبْتُ"),
        "ذَهَبْنَ",
        "ذَهَبْنَ فعل ماضی جمع مؤنث غایب است."
    ),

    BookExerciseQuestion(
        "مترادف",
        "مترادف کلمه بَيْت کدام است؟",
        "بَيْت",
        listOf("مَنْزِل", "مَسْجِد", "مَدْرَسَة", "مَكْتَبَة"),
        "مَنْزِل",
        "بَيْت و مَنْزِل هر دو به معنی خانه هستند."
    ),

    BookExerciseQuestion(
        "مترادف",
        "مترادف کلمه خَلْف چیست؟",
        "خَلْف",
        listOf("وَراء", "أَمام", "فَوْق", "تَحْت"),
        "وَراء",
        "خَلْف و وَراء هر دو به معنی پشت هستند."
    ),

    BookExerciseQuestion(
        "متضاد",
        "متضاد کلمه قَريب را انتخاب کن.",
        "قَريب",
        listOf("بَعيد", "جَميل", "قَليل", "كَبير"),
        "بَعيد",
        "قَريب یعنی نزدیک و بَعيد یعنی دور."
    ),

    BookExerciseQuestion(
        "متضاد",
        "متضاد کلمه حارّ کدام است؟",
        "حارّ",
        listOf("بارِد", "غالٍ", "قَريب", "جَديد"),
        "بارِد",
        "حارّ یعنی گرم و بارِد یعنی سرد."
    ),

    BookExerciseQuestion(
        "عددها",
        "عدد هفت به عربی کدام است؟",
        "۷",
        listOf("سَبْعَة", "ثَمانِيَة", "تِسْعَة", "سِتَّة"),
        "سَبْعَة",
        "سَبْعَة یعنی هفت."
    ),

    BookExerciseQuestion(
        "روزهای هفته",
        "روز جمعه به عربی چیست؟",
        "جمعه",
        listOf("الْجُمُعَة", "السَّبْت", "الْأَحَد", "الْخَميس"),
        "الْجُمُعَة",
        "الْجُمُعَة به معنی جمعه است."
    ),

    BookExerciseQuestion(
        "رنگ‌ها",
        "معنی کلمه أَخْضَر چیست؟",
        "أَخْضَر",
        listOf("سبز", "قرمز", "آبی", "زرد"),
        "سبز",
        "أَخْضَر به معنی سبز است."
    ),

    BookExerciseQuestion(
        "تشخیص کلمه ناهماهنگ",
        "کدام گزینه از نظر معنایی با بقیه متفاوت است؟",
        "مَدْرَسَة - مَكْتَبَة - مَصْنَع - وَرْدَة",
        listOf("وَرْدَة", "مَدْرَسَة", "مَكْتَبَة", "مَصْنَع"),
        "وَرْدَة",
        "سه کلمه اول نام مکان هستند؛ وَرْدَة به معنی گل است."
    )
)

@Composable
fun BookExercisesScreen(
    onBack: () -> Unit
) {
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    val question = bookExerciseQuestions[index]
    val isCorrect = selected == question.answer

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BookNavy)
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("بازگشت", color = BookGold)
            }

            Spacer(Modifier.weight(1f))

            Text(
                "تمرین‌های کتاب",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(20.dp))

        if (!finished) {

            Text(
                "تمرین ${index + 1} از ${bookExerciseQuestions.size}",
                color = BookGold,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = {
                    (index + 1).toFloat() /
                        bookExerciseQuestions.size
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = BookGold,
                trackColor = Color.White.copy(alpha = 0.2f)
            )

            Spacer(Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BookCream
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        question.section,
                        color = BookGreen,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(15.dp))

                    Text(
                        question.instruction,
                        color = BookNavy,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(22.dp))

                    Text(
                        question.question,
                        color = BookNavy,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(22.dp))

                    question.options.forEach { option ->

                        val optionColor = when {
                            !checked && selected == option -> BookGold
                            checked && option == question.answer -> BookGreen
                            checked && selected == option && !isCorrect -> BookRed
                            else -> Color.White
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = optionColor
                            ),
                            onClick = {
                                if (!checked) selected = option
                            }
                        ) {
                            Text(
                                option,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(15.dp),
                                color = BookNavy,
                                fontSize = 17.sp,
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
                                containerColor = BookNavy
                            )
                        ) {
                            Text("بررسی پاسخ")
                        }

                    } else {

                        Text(
                            if (isCorrect)
                                "آفرین! پاسخ صحیح است ✓"
                            else
                                "پاسخ صحیح: ${question.answer}",
                            color = if (isCorrect) BookGreen else BookRed,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(12.dp))

                        Text(
                            question.explanation,
                            color = BookNavy,
                            fontSize = 15.sp,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(20.dp))

                        Button(
                            onClick = {
                                if (index < bookExerciseQuestions.lastIndex) {
                                    index++
                                    selected = ""
                                    checked = false
                                } else {
                                    finished = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BookGreen
                            )
                        ) {
                            Text(
                                if (index == bookExerciseQuestions.lastIndex)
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
                color = BookGold,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

        } else {

            Spacer(Modifier.height(35.dp))

            Text("🏆", fontSize = 65.sp)

            Spacer(Modifier.height(15.dp))

            Text(
                "تمرین‌های کتاب تمام شد!",
                color = BookGold,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            Text(
                "امتیاز شما: ${score * 20 / bookExerciseQuestions.size} از ۲۰",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "پاسخ صحیح: $score از ${bookExerciseQuestions.size}",
                color = BookCream,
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
                    containerColor = BookGold
                )
            ) {
                Text("شروع دوباره", color = BookNavy)
            }

            TextButton(onClick = onBack) {
                Text("بازگشت", color = Color.White)
            }
        }
    }
}
