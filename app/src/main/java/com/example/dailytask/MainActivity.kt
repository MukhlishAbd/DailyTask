package com.example.dailytask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.dailytask.navigation.AppNavigation
import com.example.dailytask.ui.theme.DailyTaskTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DailyTaskTheme {
                AppNavigation()
            }
        }
    }
}