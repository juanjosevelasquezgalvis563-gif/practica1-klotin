package com.example.clase2.ui.section.login

import androidx.compose.runtime.Composable
import com.example.clase2.ui.components.login.Information

@Composable
fun Persona1_information(){
    val information = mapOf<String, String>(
        "Nombre" to "Ana lopez",
        "Correo" to "ana.lopez@estudiante.com",
        "Curso" to "Desarrolo android",
         "Estado" to "Activo"
    )
    information.forEach { (key, value) ->
        Information(info1=key,info2=value)
    }
}