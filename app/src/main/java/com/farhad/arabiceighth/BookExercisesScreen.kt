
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

private data class BookExercise(
    val category: String,
    val instruction: String,
    val arabicText: String,
    val options: List<String>,
    val correctAnswer: String,
    val explanation: String
)

private val bookExerciseQuestions = listOf(

    BookExercise(
        "درک مطلب",
        "معنی جمله را انتخاب کن.",
        "ذَهَبَ الطّالِبُ إِلَى الْمَدْرَسَةِ.",
        listOf(
            "دانش‌آموز به مدرسه رفت.",
            "دانش‌آموز در خانه ماند.",
            "معلم به مدرسه آمد.",
            "دانش‌آموز درس نوشت."
        ),
        "دانش‌آموز به مدرسه رفت.",
        "ذَهَبَ یعنی رفت، الطّالِب یعنی دانش‌آموز و الْمَدْرَسَة یعنی مدرسه."
    ),

    BookExercise(
        "درک مطلب",
        "ترجمه درست را مشخص کن.",
        "أَنا أُحِبُّ كُرَةَ الْقَدَمِ.",
        listOf(
            "من فوتبال را دوست دارم.",
            "من به مدرسه می‌روم.",
            "من کتاب می‌خوانم.",
            "من غذا می‌پزم."
        ),
        "من فوتبال را دوست دارم.",
        "أُحِبُّ یعنی دوست دارم و كُرَةُ الْقَدَم یعنی فوتبال."
    ),

    BookExercise(
        "درک مطلب",
        "معنی عبارت را انتخاب کن.",
        "هٰذا مُوَظَّفٌ في الْمُؤَسَّسَةِ.",
        listOf(
            "این کارمند در مؤسسه است.",
            "این دانش‌آموز در مدرسه است.",
            "این پزشک در بیمارستان است.",
            "این آشپز در آشپزخانه است."
        ),
        "این کارمند در مؤسسه است.",
        "هٰذا یعنی این، مُوَظَّف یعنی کارمند و الْمُؤَسَّسَة یعنی مؤسسه."
    ),

    BookExercise(
        "درک مطلب",
        "ترجمه درست جمله را انتخاب کن.",
        "نَحْنُ نَذْهَبُ إِلَى الْمَكْتَبَةِ.",
        listOf(
            "ما به کتابخانه می‌رویم.",
            "آنها از کتابخانه برگشتند.",
            "من کتاب را نوشتم.",
            "شما به مدرسه رفتید."
        ),
        "ما به کتابخانه می‌رویم.",
        "نَحْنُ یعنی ما، نَذْهَبُ یعنی می‌رویم و الْمَكْتَبَة یعنی کتابخانه."
    ),

    BookExercise(
        "معنی واژگان",
        "معنی کلمه مشخص‌شده را پیدا کن.",
        "مُمَرِّض",
        listOf(
            "پرستار",
            "آشپز",
            "کارمند",
            "دانش‌آموز"
        ),
        "پرستار",
        "مُمَرِّض به معنی پرستار است."
    ),

    BookExercise(
        "معنی واژگان",
        "معنی کلمه را انتخاب کن.",
        "مَوْقِف",
        listOf(
            "ایستگاه",
            "بیمارستان",
            "مدرسه",
            "کتابخانه"
        ),
        "ایستگاه",
        "مَوْقِف به معنی ایستگاه یا محل توقف است."
    ),

    BookExercise(
        "معنی واژگان",
        "معنی درست را انتخاب کن.",
        "نَجَحَ",
        listOf(
            "موفق شد",
            "شکست خورد",
            "نوشت",
            "برگشت"
        ),
        "موفق شد",
        "نَجَحَ فعل ماضی و به معنی موفق شد است."
    ),

    BookExercise(
        "معنی واژگان",
        "معنی واژه را پیدا کن.",
        "رَسائِل",
        listOf(
            "نامه‌ها",
            "کتاب‌ها",
            "دانش‌آموزان",
            "دوستان"
        ),
        "نامه‌ها",
        "رَسائِل جمع رِسالَة و به معنی نامه‌ها است."
    ),

    BookExercise(
        "تشخیص ترجمه",
        "کدام ترجمه درست است؟",
        "الطّالِبُ يَكْتُبُ الرِّسالَةَ.",
        listOf(
            "دانش‌آموز نامه را می‌نویسد.",
            "دانش‌آموز نامه را خواند.",
            "معلم نامه را نوشت.",
            "دانش‌آموز نامه را می‌خرد."
        ),
        "دانش‌آموز نامه را می‌نویسد.",
        "يَكْتُبُ یعنی می‌نویسد و الرِّسالَة یعنی نامه."
    ),

    BookExercise(
        "تشخیص ترجمه",
        "ترجمه صحیح را انتخاب کن.",
        "لا أَكْذِبُ.",
        listOf(
            "دروغ نمی‌گویم.",
            "دروغ گفتم.",
            "دروغ می‌گویم.",
            "دروغ نگو!"
        ),
        "دروغ نمی‌گویم.",
        "حرف لا در این جمله فعل مضارع را منفی کرده است."
    ),

    BookExercise(
        "مفهوم جمله",
        "مفهوم جمله را مشخص کن.",
        "سَأَكْتُبُ الدَّرْسَ.",
        listOf(
            "درس را خواهم نوشت.",
            "درس را نوشتم.",
            "درس را می‌نویسم.",
            "درس را نخواهم نوشت."
        ),
        "درس را خواهم نوشت.",
        "سَـ بر سر فعل مضارع، مفهوم آینده ایجاد می‌کند."
    ),

    BookExercise(
        "مفهوم جمله",
        "ترجمه درست را انتخاب کن.",
        "هُمْ يَرْجِعُونَ مِنَ السَّفَرِ.",
        listOf(
            "آنها از سفر برمی‌گردند.",
            "آنها به سفر رفتند.",
            "ما از سفر برمی‌گردیم.",
            "او از سفر برگشت."
        ),
        "آنها از سفر برمی‌گردند.",
        "هُمْ یعنی آنها و يَرْجِعُونَ یعنی برمی‌گردند."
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
    val isCorrect = selected == question.correctAnswer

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
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = {
                    (index + 1).toFloat() /
                        bookExerciseQuestions.size
                },
                modifier = Modifier.fillMaxWidth(),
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
                        question.category,
                        color = BookGreen,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        question.instruction,
                        color = BookNavy,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(24.dp))

                    Text(
                        question.arabicText,
                        color = BookNavy,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(24.dp))

                    question.options.forEach { option ->

                        val optionColor = when {
                            !checked && selected == option ->
                                BookGold

                            checked && option == question.correctAnswer ->
                                BookGreen

                            checked && selected == option && !isCorrect ->
                                BookRed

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
                                color = if (
                                    checked &&
                                    option != question.correctAnswer &&
                                    selected != option
                                ) BookNavy else BookNavy,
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

                                    if (isCorrect) {
                                        score++
                                    }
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
                                "پاسخ صحیح: ${question.correctAnswer}",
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
                                    "تمرین بعدی"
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
                "تمرین‌ها به پایان رسید!",
                color = BookGold,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(22.dp))

            Text(
                "امتیاز شما: ${score * 20 / bookExerciseQuestions.size} از ۲۰",
                color = Color.White,
                fontSize = 24.sp,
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
                Text("بازگشت به منوی اصلی", color = Color.White)
            }
        }
    }
}
