package com.example.tiptime.practicas.practica2

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable
@Serializable
data object Listado : NavKey

@Serializable
data class Detalle (
    val nombreAsignatura: String,
    val descripcionAsignatura : String,
    val numeroDeHorasDeAsignatura : Int
) : NavKey

@Composable
fun AppNavigation2() {
    val backStack = rememberNavBackStack(Listado)

    val asignaturas = listOf<Asignatura>(
        Asignatura("Programacion",8,"Ana"),
        Asignatura("Bases de datos",6,"Luis"),
        Asignatura("Sistemas Informaticos",5,"Marta")
    )

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryProvider = entryProvider {
            entry<Listado> {
                PantallaListado(
                    asignaturas = asignaturas,
                    onSeleccionar = { asignatura ->
                        backStack.add(
                            Detalle (
                                nombreAsignatura = asignatura.nombre,
                                descripcionAsignatura = asignatura.descripcion,
                                numeroDeHorasDeAsignatura = asignatura.horas,

                            )
                        )
                    }
                )
            }
            entry<Detalle> {
                PantallaDetalle(
                    nombre = clave.nombre,
                    horas = clave.horas,
                    descripcion = clave.descripcion
                )
            }
        }
    )

}