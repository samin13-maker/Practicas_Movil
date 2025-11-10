package com.afrodita.examenu2.ui.theme.user

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun UserScreen(viewModel: UserViewModel = hiltViewModel()) {
    val user by viewModel.user.collectAsState()
    var usernameInput by remember { mutableStateOf("") }

    val savedUsername = user?.username ?: "Ningún usuario guardado"

    Scaffold(topBar = { TopAppBar(title = { Text("Guardar Usuario (Room)") }) }) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Almacenamiento Persistente con Room",
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(16.dp))

            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                Text(
                    text = "Usuario actual: ${savedUsername}",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = usernameInput,
                onValueChange = { usernameInput = it },
                label = { Text("Nuevo nombre de usuario") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (usernameInput.isNotBlank()) {
                        viewModel.saveUser(usernameInput)
                        usernameInput = ""
                    }
                },
                enabled = usernameInput.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Usuario")
            }
        }
    }
}