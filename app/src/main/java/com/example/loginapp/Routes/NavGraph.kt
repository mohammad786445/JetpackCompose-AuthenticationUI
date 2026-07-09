package com.example.loginapp.Routes

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.loginapp.uiscreens.CreateAccount
import com.example.loginapp.uiscreens.ForgotPassword
import com.example.loginapp.uiscreens.HomePage
import com.example.loginapp.uiscreens.LoginAccount
import com.example.loginapp.uiscreens.PasswordChanged
import com.example.loginapp.uiscreens.SetNewPassword
import com.example.loginapp.uiscreens.WelcomeScreen

@Composable
fun NavGraph(){
    val navController= rememberNavController()  //handle navigation
    NavHost(
        navController = navController,
        startDestination = MyNavRoutes.welcomeScreen
    )
    {
        composable<MyNavRoutes.welcomeScreen> {
            WelcomeScreen(navController)

        }
        composable<MyNavRoutes.createAccount> {
            CreateAccount(navController)

        }
        composable<MyNavRoutes.forgotPassword> {
            ForgotPassword(navController)

        }
        composable<MyNavRoutes.homePage> {
            HomePage(navController)

        }
        composable<MyNavRoutes.loginAccount> {
            LoginAccount(navController)

        }
        composable<MyNavRoutes.passwordChanged> {
            PasswordChanged(navController)

        }
        composable<MyNavRoutes.setNewPassword> {
            SetNewPassword(navController)

        }


    }
}