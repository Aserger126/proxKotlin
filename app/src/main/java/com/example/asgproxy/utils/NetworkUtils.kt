package com.example.asgproxy.utils

import android.content.Context
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

object NetworkUtils {
    private val client = OkHttpClient()

    suspend fun isUserRegistered(context: Context, userId: String): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val url = "https://your-server.com/check-registration?userId=$userId" // Замени на свой URL
                val request = Request.Builder().url(url).build()
                val response = client.newCall(request).execute()
                val json = JSONObject(response.body?.string() ?: "{}")
                json.getBoolean("isRegistered") // Ожидает {"isRegistered": true/false}
            } catch (e: Exception) {
                Log.e("NetworkUtils", "Ошибка проверки регистрации: ${e.message}")
                false // По умолчанию false при ошибке
            }
        }
    }
}