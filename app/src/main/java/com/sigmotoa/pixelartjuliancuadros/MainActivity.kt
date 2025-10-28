package com.sigmotoa.pixelartjuliancuadros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sigmotoa.pixelartjuliancuadros.ui.theme.PixelArtJulianCuadrosTheme
import androidx.compose.foundation.border

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PixelArtJulianCuadrosTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFF1E1E1E)
                ) { innerPadding ->
                    ButtonsScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ButtonsScreen(modifier: Modifier = Modifier) {
    // Estados para cada botón (inicialmente todos habilitados)
    var enabled1 by remember { mutableStateOf(true) }
    var enabled2 by remember { mutableStateOf(true) }
    var enabled3 by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick = { enabled2 = !enabled2 },
            enabled = enabled1,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Cyan,
                contentColor = Color.Black,
                disabledContainerColor = Color.Gray,
                disabledContentColor = Color.DarkGray
            ),
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Botón 1")
        }

        OutlinedButton(
            onClick = { enabled3 = !enabled3 },
            enabled = enabled2,
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.Magenta,
                contentColor = Color.White,
                disabledContentColor = Color.LightGray
            ),
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Botón 2")
        }

        TextButton(
            onClick = { enabled1 = !enabled1 },
            enabled = enabled3,
            colors = ButtonDefaults.textButtonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Red,
                disabledContentColor = Color.Gray
            ),
            modifier = Modifier
                .padding(20.dp)
                .border(
                    width = 2.dp,
                    color = if (enabled3) Color.Yellow else Color.Gray,
                    shape = RoundedCornerShape(8.dp)
                )
        ) {
            Text("Botón 3")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonsScreenPreview() {
    PixelArtJulianCuadrosTheme {
        ButtonsScreen()
    }
}