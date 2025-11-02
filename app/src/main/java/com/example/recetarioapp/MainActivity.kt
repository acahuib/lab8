package com.example.recetarioapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.recetarioapp.data.ThemePreference
import com.example.recetarioapp.ui.theme.ThemeSettingsScreen
import com.example.recetarioapp.ui.theme.RecetarioAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val isDark by ThemePreference.getTheme(applicationContext).collectAsState(initial = false)

            RecetarioAppTheme(darkTheme = isDark) {
                Surface {
                    ThemeSettingsScreen()
                }
            }
        }
    }
}
