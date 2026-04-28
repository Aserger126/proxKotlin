package com.example.asgproxy

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

object UrlUtils {
    fun openUrl(url: String, context: Context) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        context.startActivity(intent)
    }

    @Composable
    fun OpenUrlButton(url: String) {
        val context = LocalContext.current
        val tgk = "https://t.me/MyCutePetOfficial" // Пример значения, можно параметризовать
        val intent = remember { Intent(Intent.ACTION_VIEW, Uri.parse(tgk)) }

        androidx.compose.material3.Button(
            onClick = { context.startActivity(intent) }
        ) {
            Text("Открыть $tgk")
        }
    }
}