package com.example.asgproxy.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.asgproxy.ui.auth.LoginScreen
import com.example.asgproxy.ui.choice.ChoiceScreen
import com.example.asgproxy.ui.main.MainScreen
import com.example.asgproxy.ui.chat.ChatBotScreen
import com.example.asgproxy.ui.splash.SplashScreen
import com.example.asgproxy.ui.vpn.VpnScreen
import com.example.asgproxy.ui.setting.SettingScreen

object Screen {
    const val Splash = "splash"
    const val Choice = "choice"
    const val Login = "login"
    const val Main = "main"
    const val Vpn = "vpn"
    const val Bot = "bot"
    const val Setting = "setting"

}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Splash) {
        composable(Screen.Splash) { SplashScreen(navController) }
        composable(Screen.Choice) { ChoiceScreen(navController) }
        composable(Screen.Login) { LoginScreen(navController) }
        composable(Screen.Main) { MainScreen(navController) }
        composable(Screen.Vpn) { VpnScreen(navController) }
        composable(Screen.Bot) { ChatBotScreen(navController) }
        composable(Screen.Main) { MainScreen(navController) }
        composable(Screen.Setting) {SettingScreen(navController)}
    }
}