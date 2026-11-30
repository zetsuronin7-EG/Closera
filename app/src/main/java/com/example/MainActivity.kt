package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.closera.app.CloseraApplication
import com.closera.app.ui.navigation.CloseraRoot

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val appContainer = (application as CloseraApplication).container
        setContent {
            CloseraRoot(appContainer = appContainer)
        }
    }
}
