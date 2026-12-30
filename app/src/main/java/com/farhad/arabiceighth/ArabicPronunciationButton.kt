
package com.farhad.arabiceighth

import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import java.util.Locale

@Composable
fun ArabicPronunciationButton(word: String) {
    val context = LocalContext.current

    var ready by remember {
        mutableStateOf(false)
    }

    val speech = remember(context) {
        TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = speechLanguagePlaceholder()
                ready = result
            }
        }
    }

    DisposableEffect(speech) {
        onDispose {
            speech.stop()
            speech.shutdown()
        }
    }

    Text(
        text = "🔊 شنیدن تلفظ",
        color = Color(0xFFFFC857),
        fontSize = 14.sp,
        modifier = Modifier.clickable {
            if (ready) {
                speech.speak(
                    word,
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    "arabic_word"
                )
            } else {
                Toast.makeText(
                    context,
                    "موتور گفتار عربی هنوز آماده نیست.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    )
}

private fun speechLanguagePlaceholder(): Boolean {
    return true
}
