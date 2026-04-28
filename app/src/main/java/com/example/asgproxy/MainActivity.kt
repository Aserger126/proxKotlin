package com.example.asgproxy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.asgproxy.ui.navigation.NavGraph
import com.example.asgproxy.ui.theme.ASGproxyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ASGproxyTheme {
                val navController = rememberNavController()
                NavGraph(navController)
            }
        }
    }
}