
package com.farhad.arabiceighth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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

private val GrammarNavy = Color(0xFF102747)
private val GrammarDark = Color(0xFF0A192D)
private val GrammarGold = Color(0xFFFFC857)
private val GrammarCream = Color(0xFFFFF8E8)
private val GrammarGreen = Color(0xFF26734D)

@Composable
fun GrammarScreen(
    onBack: () -> Unit
) {
    var selectedLesson by remember { mutableIntStateOf(1) }
    var expandedRuleId by remember { mutableIntStateOf(-1) }

    val lesson = GrammarData.getLesson(selectedLesson)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GrammarDark)
    ) {

        // نوار بالای صفحه
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(GrammarNavy)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text(
                    text = "بازگشت",
                    color = GrammarGold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "آموزش قواعد عربی",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(14.dp)
        ) {

            Text(
                text = "دستور زبان عربی هشتم",
                color = GrammarGold,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "قواعد را درس به درس یاد بگیر و با مثال‌ها تمرین کن.",
                color = Color.LightGray,
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "انتخاب درس",
                color = GrammarGold,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            // فهرست ده درس
            GrammarData.lessons.forEach { item ->

                val isSelected = selectedLesson == item.lesson

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            selectedLesson = item.lesson
                            expandedRuleId = -1
                        },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected)
                            GrammarGold
                        else
                            GrammarNavy
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "درس ${item.lesson}",
                            color = if (isSelected)
                                GrammarNavy
                            else
                                Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            text = item.title,
                            color = if (isSelected)
                                GrammarNavy
                            else
                                GrammarGold,
                            fontSize = 15.sp
                        )

                        Spacer(modifier = Modifier.weight(1f))

                        Text(
                            text = if (isSelected) "✓" else "مشاهده",
                            color = if (isSelected)
                                GrammarNavy
                            else
                                Color.White,
                            fontSize = 13.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            if (lesson != null) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = GrammarNavy
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = lesson.title,
                            color = GrammarGold,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = lesson.description,
                            color = Color.White,
                            fontSize = 15.sp,
                            lineHeight = 25.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "قواعد این درس",
                    color = GrammarGold,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                lesson.rules.forEach { rule ->

                    val isExpanded = expandedRuleId == rule.id

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = GrammarCream
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    expandedRuleId =
                                        if (isExpanded) -1 else rule.id
                                }
                                .padding(15.dp)
                        ) {

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = rule.title,
                                        color = GrammarNavy,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(5.dp))

                                    Text(
                                        text = rule.category,
                                        color = GrammarGreen,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Text(
                                    text = if (isExpanded) "▲" else "▼",
                                    color = GrammarNavy,
                                    fontSize = 18.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(9.dp))

                            Text(
                                text = rule.summary,
                                color = GrammarNavy,
                                fontSize = 14.sp,
                                lineHeight = 22.sp
                            )

                            if (isExpanded) {

                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 12.dp),
                                    color = Color.LightGray
                                )

                                Text(
                                    text = "توضیح کامل قاعده",
                                    color = GrammarGreen,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = rule.explanation,
                                    color = Color.DarkGray,
                                    fontSize = 14.sp,
                                    lineHeight = 25.sp
                                )

                                Spacer(modifier = Modifier.height(15.dp))

                                Text(
                                    text = "مثال‌ها",
                                    color = GrammarGreen,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                rule.examples.forEachIndexed { index, example ->

                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 5.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = Color.White
                                        ),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp)
                                        ) {
                                            Text(
                                                text = "مثال ${index + 1}",
                                                color = GrammarGreen,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 12.sp
                                            )

                                            Spacer(modifier = Modifier.height(6.dp))

                                            Text(
                                                text = example.arabic,
                                                color = GrammarNavy,
                                                fontSize = 19.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.fillMaxWidth(),
                                                textAlign = TextAlign.Right
                                            )

                                            Spacer(modifier = Modifier.height(6.dp))

                                            Text(
                                                text = example.translation,
                                                color = Color.DarkGray,
                                                fontSize = 14.sp
                                            )

                                            if (example.explanation.isNotBlank()) {
                                                Spacer(modifier = Modifier.height(5.dp))

                                                Text(
                                                    text = example.explanation,
                                                    color = Color.Gray,
                                                    fontSize = 12.sp
                                                )
                                            }
                                        }
                                    }
                                }

                                if (rule.نکته.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(12.dp))

                                    Card(
                                        colors = CardDefaults.cardColors(
                                            containerColor = Color(0xFFFFE7B0)
                                        ),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp)
                                        ) {
                                            Text(
                                                text = "نکته مهم",
                                                color = GrammarNavy,
                                                fontWeight = FontWeight.Bold
                                            )

                                            Spacer(modifier = Modifier.height(5.dp))

                                            Text(
                                                text = rule.نکته,
                                                color = GrammarNavy,
                                                fontSize = 13.sp,
                                                lineHeight = 22.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "برای یادگیری بهتر، قواعد هر درس را به ترتیب مطالعه کن.",
                color = Color.LightGray,
                fontSize = 13.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}
