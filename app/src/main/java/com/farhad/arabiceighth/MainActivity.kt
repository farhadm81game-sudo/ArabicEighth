package com.farhad.arabiceighth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF102447)
private val Gold = Color(0xFFFFC857)
private val Light = Color(0xFFF4F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Gold,
                background = Navy,
                surface = Color(0xFF1B355E),
                onPrimary = Navy,
                onBackground = Color.White,
                onSurface = Color.White
            )) {
                ArabicEighthHome()
            }
        }
    }
}

private data class HomeItem(val title: String, val subtitle: String, val emoji: String)

@Composable
private fun ArabicEighthHome() {
    val items = listOf(
        HomeItem("آموزش لغات", "واژه‌های ۱۰ درس کتاب", "📚"),
        HomeItem("قواعد عربی", "یادگیری و تمرین قواعد", "🧩"),
        HomeItem("آزمون تصویری", "یادگیری با تصویر", "🖼️"),
        HomeItem("آزمون جامع", "سنجش آموخته‌ها", "🏆"),
        HomeItem("ترجمه و مکالمه", "عربی و فارسی", "💬"),
        HomeItem("مرور لایتنر", "مرور هوشمند واژه‌ها", "🔁")
    )

    Surface(modifier = Modifier.fillMaxSize(), color = Navy) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("عربی هشتم", fontSize = 30.sp, fontWeight = FontWeight.ExtraBold, color = Gold)
            Spacer(Modifier.height(8.dp))
            Text("قدم‌به‌قدم تا تسلط بر عربی", color = Light, fontSize = 15.sp)
            Spacer(Modifier.height(22.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(bottom = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth().height(142.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1B355E)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(14.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(item.emoji, fontSize = 30.sp)
                            Spacer(Modifier.height(8.dp))
                            Text(item.title, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Gold)
                            Spacer(Modifier.height(4.dp))
                            Text(item.subtitle, fontSize = 11.sp, color = Light)
                        }
                    }
                }
            }
        }
    }
}
