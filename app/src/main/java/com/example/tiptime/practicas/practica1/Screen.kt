package com.example.tiptime.practicas.practica1

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicio(onContinuar: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(title = {Text("Inicio")})
        }
    ) { padding ->
        Column() {
            Text("======BIENVENIDO/A======")
            Button(onClick =  {
                onContinuar()
            }) {
                Text("Continuar")
            }
        }
    }


}

