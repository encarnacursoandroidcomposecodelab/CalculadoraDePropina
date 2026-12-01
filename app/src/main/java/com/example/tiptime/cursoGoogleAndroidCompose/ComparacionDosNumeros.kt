package com.example.tiptime.cursoGoogleAndroidCompose

fun comparacionCantidadMinutos(timeSpentToday: Int, timeSpentYesterday: Int): Boolean {
    if (timeSpentToday > timeSpentYesterday) {
        return true
    } else {
        return false
    }
}

fun main() {
    comparacionCantidadMinutos(300,250)
    comparacionCantidadMinutos(300,300)
    comparacionCantidadMinutos(200,220)
}