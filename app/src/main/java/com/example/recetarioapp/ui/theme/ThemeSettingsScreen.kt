package com.example.recetarioapp.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.recetarioapp.data.ThemePreference
import kotlinx.coroutines.launch

@Composable
fun ThemeSettingsScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // Observa la preferencia guardada (Flow -> State)
    val isDark by ThemePreference.getTheme(context).collectAsState(initial = false)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Selecciona un tema", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = if (isDark) "Modo oscuro" else "Modo claro")
            Spacer(modifier = Modifier.width(12.dp))
            Switch(
                checked = isDark,
                onCheckedChange = { checked ->
                    scope.launch {
                        ThemePreference.saveTheme(context, checked)
                    }
                }
            )
        }
    }
}
