package com.example.loginapp.uiscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.loginapp.Routes.MyNavRoutes


@Composable
fun HomePage(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color(0xFFE3F2FD)), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center)
    {
        Text(text = "Welcome To Home Page", fontWeight = FontWeight.Bold, fontSize = 30.sp, color = Color.Blue)
        Spacer(modifier = Modifier.height(15.dp))
        Button(onClick = {navController.navigate(route = MyNavRoutes.welcomeScreen)},
            modifier = Modifier.width(320.dp).size(48.dp),colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue,
                contentColor = Color.White,disabledContainerColor = Color.Blue.copy(alpha = 0.35f),
                disabledContentColor = Color.White.copy(alpha = 0.7f)),
            shape = RoundedCornerShape(10.dp),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 12.dp)) {
            Text(text = "Welcome", fontSize = 17.sp)

        }
    }
}
