package com.example.tiptime.cursoGoogleAndroidCompose

fun ClimaCiudades(city: String, lowTemperature: String, highTemperature: String, chanceOfRain: String): String {
    return city + lowTemperature + highTemperature + chanceOfRain
}

fun main() {
    ClimaCiudades("Ankara","27","31","82%")
    ClimaCiudades("Tokyo","32","36","10%")
    ClimaCiudades("Cape Town","59","64","2%")
    ClimaCiudades("Guatemala City","50","55","7%")
}