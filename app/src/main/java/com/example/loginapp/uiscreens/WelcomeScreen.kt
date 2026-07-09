package com.example.loginapp.uiscreens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.loginapp.Routes.MyNavRoutes


@Composable
fun WelcomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color(0xFFE3F2FD))
    ) {
        Column(
            modifier = Modifier.padding(16.dp, top = 40.dp, end = 16.dp)

        ) {
            Text(text = "Welcome", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.Blue)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = "Login or SignUp to Continue", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(50.dp))
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,



                ) {
                Image(
                    painter = painterResource(com.example.loginapp.R.drawable.welimg)
                    , contentDescription = "welcome image",
                    modifier = Modifier.size(290.dp)


                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = "LoginApp", fontSize = 25.sp, fontWeight = FontWeight.SemiBold, color = Color.Blue)
                Spacer(modifier = Modifier.height(10.dp),)
                Text(text = "This is Login App Just for You",fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(15.dp))
                Button(onClick = {navController.navigate(route = MyNavRoutes.createAccount)},
                    modifier = Modifier.width(320.dp).size(48.dp),colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue,
                        contentColor = Color.White,disabledContainerColor = Color.Blue.copy(alpha = 0.35f),
                        disabledContentColor = Color.White.copy(alpha = 0.7f)),
                    shape = RoundedCornerShape(10.dp),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 12.dp)) {
                    Text(text = "Create Account", fontSize = 17.sp)

                }
                Spacer(modifier = Modifier.height(15.dp))

                Button(onClick = {navController.navigate(route = MyNavRoutes.loginAccount)},
                    modifier = Modifier.width(320.dp).size(48.dp),colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue,
                        contentColor = Color.White),

                    shape = RoundedCornerShape(10.dp),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 12.dp)) {
                    Text(text = "Already have an account", fontSize = 17.sp)

                }
                Spacer(modifier = Modifier.height(30.dp))
                Text(text = "Continue as a guest?", fontSize = 15.sp)




            }





        }
    }

}