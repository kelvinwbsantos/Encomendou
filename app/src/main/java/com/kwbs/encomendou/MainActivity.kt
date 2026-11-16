package com.kwbs.encomendou

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.kwbs.encomendou.ui.navigation.EncomendouAppScaffold
import com.kwbs.encomendou.ui.theme.EncomendouTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = (application as EncomendouApplication).repository
        setContent {
            EncomendouTheme {
                EncomendouAppScaffold(repository = repository)
            }
        }
    }
}
