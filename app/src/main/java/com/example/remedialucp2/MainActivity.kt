package com.example.remedialucp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.remedialucp2.ui.theme.Remedialucp2Theme
import com.example.remedialucp2.view.route.uicontroller.BukuApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Remedialucp2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BukuApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

