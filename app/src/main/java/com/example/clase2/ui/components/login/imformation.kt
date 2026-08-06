package com.example.clase2.ui.components.login

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Information(info1: String, info2: String) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = "$info1:",
        )

        Text(
            text = info2
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )
    }
}