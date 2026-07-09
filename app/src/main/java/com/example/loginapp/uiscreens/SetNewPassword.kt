package com.example.loginapp.uiscreens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.loginapp.Routes.MyNavRoutes


@Composable
fun SetNewPassword(navController: NavHostController) {
    var newpassword by remember { mutableStateOf("") }
    var confirmpasswordd by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color(0xFFE3F2FD))
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(29.dp, top = 60.dp, end = 29.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Set New Password",fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.Blue)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = "Create Unique Password!", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(29.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center

            ) {
                Image(
                    painter = painterResource(com.example.loginapp.R.drawable.padlock)
                    , contentDescription = "welcome image",
                    modifier = Modifier.size(200.dp)


                )
            }


            Spacer(modifier = Modifier.height(29.dp))
            Text(text = " New Password", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(

                value = newpassword,
                onValueChange = {newpassword=it},
                label = {Text(text = "Create New Password", color = Color.Gray)},
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(

                    focusedBorderColor = Color.Blue,

                    unfocusedBorderColor = Color.Gray,focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,

                    )


            )
            Spacer(modifier = Modifier.height(25.dp))
            Text(text = "Confirm Password", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = confirmpasswordd,
                onValueChange = {confirmpasswordd=it},
                label = {Text(text = "Re-Enter Password", color = Color.Gray)},
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(

                    focusedBorderColor = Color.Blue,

                    unfocusedBorderColor = Color.Gray,focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black

                ))

            Spacer(modifier = Modifier.height(25.dp))
            Button(onClick = {navController.navigate(route = MyNavRoutes.passwordChanged)},
                modifier = Modifier.width(310.dp).size(48.dp).offset(x = (8).dp),colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White,disabledContainerColor = Color.Blue.copy(alpha = 0.35f),
                    disabledContentColor = Color.White.copy(alpha = 0.7f)),

                shape = RoundedCornerShape(10.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 12.dp), enabled = newpassword.isNotEmpty()&& confirmpasswordd.isNotEmpty()) {
                Text(text = "Reset Password", fontSize = 17.sp)


            }


        }
    }
}