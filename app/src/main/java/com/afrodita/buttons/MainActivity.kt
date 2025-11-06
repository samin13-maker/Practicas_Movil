package com.afrodita.buttons

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.afrodita.buttons.ui.theme.ButtonsTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ButtonsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Dashboard(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Dashboard(modifier: Modifier = Modifier) {
    var switchState by remember { mutableStateOf(false) }
    var buttonText by remember { mutableStateOf("Presióname") }
    var iconPressed by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = if (switchState) "Modo Activado" else "Modo Desactivado")
        Switch(
            checked = switchState,
            onCheckedChange = { switchState = it }
        )

        Spacer(modifier = Modifier.padding(10.dp))

        Button(onClick = {
            buttonText = if (buttonText == "Clik") "Gracias" else "Clik"
        }) {
            Text(buttonText)
        }

        Spacer(modifier = Modifier.padding(10.dp))

        Button(onClick = {
            iconPressed = !iconPressed
        }) {
            if (iconPressed) {
                Icon(imageVector = Icons.Default.Star, contentDescription = null)
                Text("Brillando")
            } else {
                Text("Estrellita")
                Icon(imageVector = Icons.Default.Star, contentDescription = null)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    ButtonsTheme {
        Dashboard()
    }
}



