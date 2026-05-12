package com.example.kreedaankana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.kreedaankana.ui.navigation.AppNavigation
import com.example.kreedaankana.ui.theme.KreedaAnkanaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KreedaAnkanaTheme {
                AppNavigation()
            }
        }
    }
}