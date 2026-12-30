
package com.farhad.arabiceighth

import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import java.util.Locale

@Composable
fun ArabicPronunciationButton(word: String) {
    val context = LocalContext.current

    var ready by remember { mutableStateOf(false) }
    var speech by remember { mutableStateOf<TextToSpeech?>(null) }

    DisposableEffect(context) {

        var engine: TextToSpeech? = null

        engine = TextToSpeech(context) { status ->

            val currentEngine = engine

            if (status == TextToSpeech.SUCCESS && currentEngine != null) {

                val result = currentEngine.setLanguage(Locale("ar"))

                ready =
                    result != TextToSpeech.LANG_MISSING_DATA &&
                    result != TextToSpeech.LANG_NOT_SUPPORTED

            } else {
                ready = false
            }
        }

        speech = engine

        onDispose {
            engine?.stop()
            engine?.shutdown()

            speech = null
            ready = false
        }
    }

    Text(
        text = "🔊 شنیدن تلفظ",
        color = Color(0xFFFFC857),
        fontSize = 14.sp,
        modifier = Modifier.clickable {

            if (ready) {

                speech?.speak(
                    word,
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    "arabic_word"
                )

            } else {

                Toast.makeText(
                    context,
                    "موتور گفتار عربی آماده نیست.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    )
}
