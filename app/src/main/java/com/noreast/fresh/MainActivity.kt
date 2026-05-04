package com.noreast.fresh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.noreast.fresh.ui.composable.approot.AppRoot
import com.noreast.fresh.ui.theme.ProductAppXQLITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProductAppXQLITheme {
                AppRoot()
            }
        }
    }
}