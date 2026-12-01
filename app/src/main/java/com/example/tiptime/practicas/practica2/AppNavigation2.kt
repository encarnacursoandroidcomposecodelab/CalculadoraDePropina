package com.example.tiptime.practicas.practica2

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable
data object Inicio2: NavKey
@Serializable
data class SegundaPantalla2 (
    val nombre : String
) : NavKey

@Composable
fun AppNavigation2() {
    val pantallaInicio2 = rememberNavBackStack(Inicio2)

    NavDisplay(
        backStack = pantallaInicio2,
        onBack = {

        },
        entryProvider = entryProvider {
            entry<Inicio2> {
                pantallaInicio2(
                    onContinuar = {
                        pantallaInicio2.add(
                            SegundaPantalla2("Lucia")
                        )
                    }
                )

            }
            entry<SegundaPantalla2> { pantalla ->
                SegundaPantalla2(
                    nombre = pantalla.nombre
                )

            }
        }
    )
}