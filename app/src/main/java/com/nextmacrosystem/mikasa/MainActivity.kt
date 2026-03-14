package com.nextmacrosystem.mikasa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.nextmacrosystem.mikasa.presentation.screens.HomeScreen
import com.nextmacrosystem.mikasa.presentation.screens.InteriorDecorationScreen
import com.nextmacrosystem.mikasa.ui.theme.MiKasaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiKasaTheme {
//                NavigationHost()
                InteriorDecorationScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    MiKasaTheme {
        HomeScreen({})
    }
}