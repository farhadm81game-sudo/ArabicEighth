```kotlin
package com.farhad.arabiceighth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items as lazyItems
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF102447)
private val Gold = Color(0xFFFFC857)
private val CardBlue = Color(0xFF1B355E)
private val Light = Color(0xFFF4F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Gold,
                    background = Navy,
                    surface = CardBlue,
                    onPrimary = Navy,
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            ) {
                ArabicEighthApp()
            }
        }
    }
}

@Composable
fun ArabicEighthApp() {
    var currentScreen by remember { mutableStateOf("home") }
    var selectedLesson by remember { mutableIntStateOf(1) }

    fun goBack() {
        currentScreen = when (currentScreen) {
            "lessons" -> "home"
            "lessonMenu" -> "lessons"
            "vocabulary" -> "lessonMenu"
            "flashcards" -> "lessonMenu"
            "quiz" -> "lesson
