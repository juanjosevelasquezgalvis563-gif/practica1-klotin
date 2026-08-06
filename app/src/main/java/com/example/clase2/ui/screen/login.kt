package com.example.clase2.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.clase2.ui.section.login.Action
import com.example.clase2.ui.section.login.Header
import com.example.clase2.ui.section.login.ImagePeople
import com.example.clase2.ui.section.login.Persona1_information

@Composable
fun Login() {

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp)
        ) {

            Header()

            ImagePeople()

            Persona1_information()

            Action()
        }
    }
}