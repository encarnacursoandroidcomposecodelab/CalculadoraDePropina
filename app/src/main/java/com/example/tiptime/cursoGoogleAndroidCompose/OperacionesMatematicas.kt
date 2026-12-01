package com.example.tiptime.cursoGoogleAndroidCompose



fun Ejercicio4() {
    val firstNumber = 10
    val secondNumber = 5
    val thirdNumber = 8

    val result = add(firstNumber,secondNumber)
    val anotherResult = add(firstNumber,thirdNumber)

    println("$firstNumber + $secondNumber = $result")
    println("$firstNumber + $thirdNumber = $anotherResult")
}

fun add(number1: Int, number2: Int): Int {
    return number1 + number2
}