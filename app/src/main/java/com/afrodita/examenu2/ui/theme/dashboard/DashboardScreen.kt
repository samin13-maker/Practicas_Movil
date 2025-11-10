package com.afrodita.examenu2.ui.theme.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(onNavigate: (String) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Dashboard General") }) }) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Selecciona una opción:", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = { onNavigate("settings") }, modifier = Modifier.fillMaxWidth()) {
                Text("Ir a Cambiar Tema (DataStore)")
            }
            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { onNavigate("user") }, modifier = Modifier.fillMaxWidth()) {
                Text("Ir a Guardar Usuario (Room)")
            }
        }
    }
}

