package com.example.loginapp.Routes

import kotlinx.serialization.Serializable


@Serializable
sealed class MyNavRoutes {
    @Serializable
    object createAccount: MyNavRoutes()
    @Serializable
    object  forgotPassword: MyNavRoutes()
    @Serializable
    object homePage: MyNavRoutes()
    @Serializable
    object loginAccount: MyNavRoutes()
    @Serializable
    object passwordChanged: MyNavRoutes()
    @Serializable
    object setNewPassword: MyNavRoutes()
    @Serializable
    object welcomeScreen: MyNavRoutes()

}