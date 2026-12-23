package com.goddy.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                GoddyScreen()
            }
        }
    }
}

@Composable
fun GoddyScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(24.dp)) {
        Text(text = "Goddy")
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Cloud chat and on-device model modes are not implemented yet.")
    }
}

@Preview(showBackground = true)
@Composable
fun GoddyScreenPreview() {
    MaterialTheme {
        GoddyScreen()
    }
}
