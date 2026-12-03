package com.example.a2doparcial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a2doparcial.ui.navigation.AppNavigation
import com.example.a2doparcial.ui.theme._2doParcialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _2doParcialTheme {
                AppNavigation()
            }
        }
    }
}
