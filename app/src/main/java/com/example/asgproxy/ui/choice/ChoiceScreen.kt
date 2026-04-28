package com.example.asgproxy.ui.choice

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.asgproxy.R
import com.example.asgproxy.UrlUtils
import androidx.compose.ui.draw.shadow
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign


@Composable
fun ChoiceScreen(navController: NavController) {
    val context = LocalContext.current

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Верхняя часть
            Column(
                modifier = Modifier
                    .weight(0.7f) // занимает половину экрана
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Логотип приложения",
                    modifier = Modifier.size(100.dp)
                )
                GlowingText(
                    text = "ASG client",
                    modifier = Modifier
                        .padding(top = 80.dp)  // Отступ сверху
                )

                // Абзац с информацией (вторая строка)
                Text(
                    text = "Войдите в систему, чтобы иметь полный доступ к приложению, для регистрации нажмите на '?'. Можете продолжить как гость и использовать урезанный функционал приложения.",
                    modifier = Modifier
                        .padding(horizontal = 32.dp, vertical = 20.dp)
                        .fillMaxWidth(),
                    color = Color.Gray,  // Серый цвет для абзаца
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )

            }


            // Нижняя часть
            Column(
                modifier = Modifier
                    .padding(bottom = 20.dp)
                    .weight(0.3f) // занимает вторую половину экрана
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {
                Button(
                    onClick = { navController.navigate("main") },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Gray.copy(alpha = 0.4f),  // Синий фон с 40% непрозрачностью
                        contentColor = Color.White  // Белый текст
                    ),
                    modifier = Modifier
                        .width(250.dp)
                        .height(70.dp)
                        .padding(vertical = 8.dp)
                        .shadow(
                            elevation = 8.dp,
                            shape = RoundedCornerShape(12.dp),
                            clip = true
                        )
                ) {
                    Text("Войти как гость")
                }
                Button(
                    onClick = { navController.navigate("login") },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White.copy(alpha = 0.9f),  // Синий фон с 40% непрозрачностью
                        contentColor = Color.Black  // Белый текст
                    ),
                    modifier = Modifier
                        .width(250.dp)
                        .height(70.dp)
                        .padding(vertical = 8.dp)

                ) {
                    Text("Войти")
                }
            }
        }

        // Кнопка "?"
        Button(
            onClick = { openUrl("https://t.me/MyCutePetOfficial", context) },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
                .width(50.dp)
                .height(50.dp),
            shape = RoundedCornerShape(50)
        ) {
            Text("?", fontSize = TextUnit.Unspecified, color = Color.White)
        }
    }
}


fun openUrl(url: String, context: Context) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
}

@Composable
fun GlowingText(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = text.uppercase(),
        color = Color.White,  // Белый текст сверху
        fontSize = 36.sp,
        fontWeight = FontWeight.Bold,
        modifier = modifier.shadow(
            elevation = 12.dp,
            ambientColor = Color.White,  // Ambient тень (мягкое свечение)
            spotColor = Color.White.copy(alpha = 0.8f),  // Spot тень (яркое свечение)
            shape = RoundedCornerShape(0.dp)
        )
    )
}