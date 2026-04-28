package com.example.asgproxy.ui.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.asgproxy.R
import com.example.asgproxy.ui.navigation.Screen
import com.example.asgproxy.utils.NetworkUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    val context = LocalContext.current
    var isRegistered by remember { mutableStateOf<Boolean?>(null) }
    val userId = "user123"

    // Проверка регистрации пользователя
    LaunchedEffect(Unit) {
        isRegistered = NetworkUtils.isUserRegistered(context, userId)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent, // 🔥 Делаем Scaffold прозрачным
        bottomBar = {
            NavigationBar(
                modifier = Modifier.fillMaxWidth(),
                containerColor = Color.Transparent // 🔥 и навигацию тоже
            ) {
                NavigationBarItem(
                    icon = {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_dialog_email),
                            contentDescription = "VPN"
                        )
                    },
                    label = { Text("Главная") },
                    selected = true,
                    onClick = { navController.navigate(Screen.Setting) }
                )
                NavigationBarItem(
                    icon = {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_dialog_alert),
                            contentDescription = "ЧатБот"
                        )
                    },
                    label = { Text("ЧатБот") },
                    selected = false,
                    onClick = { navController.navigate(Screen.Setting) }
                )
                NavigationBarItem(
                    icon = {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_secure),
                            contentDescription = "Settings"
                        )
                    },
                    label = { Text("Настройки") },
                    selected = false,
                    onClick = { navController.navigate(Screen.Setting) }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            when (isRegistered) {
                null -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))

                true -> {
                    Text(
                        text = "Здравствуйте, User",
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = 16.dp)
                    )

                    Button(
                        onClick = { navController.navigate(Screen.Vpn) },
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(top = 16.dp, start = 16.dp),
                        enabled = true
                    ) {
                        Text("Старт!")
                    }

                    Button(
                        onClick = { navController.navigate(Screen.Setting) },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 16.dp, end = 16.dp),
                        enabled = true
                    ) {
                        Text("Настройки")
                    }
                }

                false -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceEvenly,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Button(
                            onClick = { /* действие */ },
                            modifier = Modifier.size(200.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent) // убираем фон
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.turnon),
                                contentDescription = "Кнопка",
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        Button(
                            onClick = { navController.navigate(Screen.Choice) },
                            modifier = Modifier.padding(bottom = 16.dp)
                        ) {
                            Text("Перейти к входу")
                        }
                    }
                }
            }
        }
    }
}

