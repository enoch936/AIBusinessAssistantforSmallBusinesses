package com.example.aibusinessassistantforsmallbusinesses

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.aibusinessassistantforsmallbusinesses.ui.navigation.MainScaffold
import com.example.aibusinessassistantforsmallbusinesses.ui.theme.ParchxaTheme
import com.example.aibusinessassistantforsmallbusinesses.util.BusinessProfileManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        BusinessProfileManager.init(this)

        setContent {
            ParchxaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScaffold()
                }
            }
        }
    }
}
