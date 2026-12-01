package com.example.tiptime.practicas.practica1

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import kotlinx.serialization.Serializable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay

@Serializable
data object Inicio: NavKey

@Serializable
data object PantallaSecundaria: NavKey

@Composable
fun AppNavigation() {
    val pantallaInicio = rememberNavBackStack(Inicio)
    NavDisplay(
        backStack = pantallaInicio,
        onBack = {
            if (pantallaInicio.size >1) {
            pantallaInicio.removeLastOrNull()
            }
        },
        entryProvider = entryProvider {
            entry<Inicio> {
                PantallaInicio(
                    onContinuar = {
                        pantallaInicio.add(PantallaSecundaria)
                    }
                )
            }
            entry<PantallaSecundaria> {
                SegundaPantalla()
            }
        }
    )

}