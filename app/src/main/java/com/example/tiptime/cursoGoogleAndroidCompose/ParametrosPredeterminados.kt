package com.example.tiptime.cursoGoogleAndroidCompose

fun Ejercicio2() {
    val operatingSystem = "Chrome OS"
    val emailId = "sample@gmail.com"

    println(displayAlertMessage(operatingSystem, emailId))

    val operatingSystem1 = "Unknown-OS"
    val emailId1= "user_one@gmail.com"

    println(displayAlertMessage(operatingSystem1,emailId1))

    val operatingSystem2 = "Windows"
    val emailId2 = "user_two@gmail.com"

    println(displayAlertMessage(operatingSystem2,emailId2))

    val operatingSystem3 = "Mac OS"
    val emailId3 = "user_three@gmail.com"

    println(displayAlertMessage(operatingSystem3,emailId3))
}

fun displayAlertMessage(operating: String, email: String) {
    println("There's a new sign-in request on $operating for your Google Account $email .\n")
}
