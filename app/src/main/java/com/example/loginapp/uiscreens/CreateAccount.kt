package com.example.loginapp.uiscreens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
fun CreateAccount(navController: NavHostController)
{
    var emailaddress by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmpassword  by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color(0xFFE3F2FD))
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(24.dp, top = 40.dp, end = 24.dp)
        ) {
            Text(text = "Create Account",fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.Blue)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = " SignUp to Continue", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(29.dp))
            Text(text = " Email Address", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(

                value = emailaddress,
                onValueChange = {emailaddress=it},
                label = {Text(text = "Enter Email Address", color = Color.Gray)},
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(

                    focusedBorderColor = Color.Blue,

                    unfocusedBorderColor = Color.Gray,focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,

                    )


            )
            Spacer(modifier = Modifier.height(25.dp))
            Text(text = " Password", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = password,
                onValueChange = {password=it},
                label = {Text(text = "Create Password", color = Color.Gray)},
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(

                    focusedBorderColor = Color.Blue,

                    unfocusedBorderColor = Color.Gray,focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black

                )

            )
            Spacer(modifier = Modifier.height(25.dp))
            Text(text = "Confirm Password", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = confirmpassword,
                onValueChange = {confirmpassword=it},
                label = {Text(text = "Re-Enter Password", color = Color.Gray)},

                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(

                    focusedBorderColor = Color.Blue,

                    unfocusedBorderColor = Color.Gray,focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,

                    )


            )
            Spacer(modifier = Modifier.height(25.dp))
            Button(onClick = {navController.navigate(route = MyNavRoutes.loginAccount)},
                modifier = Modifier.width(320.dp).size(48.dp).offset(x = (7).dp),colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White, disabledContainerColor = Color.Blue.copy(alpha = 0.35f),
                    disabledContentColor = Color.White.copy(alpha = 0.7f)),

                shape = RoundedCornerShape(10.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 12.dp), enabled = emailaddress.isNotEmpty() && password.isNotEmpty()&&confirmpassword.isNotEmpty()) {
                Text(text = "Sign Up", fontSize = 17.sp)


            }
            Spacer(modifier = Modifier.height(35.dp))
            Row(
                modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(
                    modifier = Modifier.height(2.dp).width(100.dp), color = Color.Gray
                )
                Text(text = "Or Sign Up With")
                HorizontalDivider(
                    modifier = Modifier.height(2.dp).width(100.dp), color = Color.Gray
                )
            }
            Spacer(modifier = Modifier.height(35.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {

                Box(modifier = Modifier.height(60.dp).width(100.dp).clickable(){

                }
                    .background(Color.White, shape =RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center
                )
                {
                    Image(
                        painter = painterResource(com.example.loginapp.R.drawable.google)
                        , contentDescription = "welcome image",
                        modifier = Modifier.size(30.dp)


                    )
                }
                Spacer(modifier = Modifier.width(15.dp))
                Box(modifier = Modifier.height(60.dp).width(100.dp).clickable(){

                }
                    .background(Color.White, shape =RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center
                )
                {
                    Image(
                        painter = painterResource(com.example.loginapp.R.drawable.apple)
                        , contentDescription = "welcome image",
                        modifier = Modifier.size(30.dp)


                    )
                }
                Spacer(modifier = Modifier.width(15.dp))
                Box(modifier = Modifier.height(60.dp).width(100.dp).clickable(){

                }
                    .background(Color.White, shape =RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center
                )
                {
                    Image(
                        painter = painterResource(com.example.loginapp.R.drawable.facebook)
                        , contentDescription = "welcome image",
                        modifier = Modifier.size(30.dp)


                    )
                }

            }
            Spacer(modifier = Modifier.height(25.dp))
            TextButton(onClick = {navController.navigate(route = MyNavRoutes.loginAccount)}, modifier = Modifier.padding(start = 60.dp),colors = ButtonDefaults.textButtonColors(
                contentColor = Color.Black
            )) {
                Text(text = "Already have an account?Login",fontSize = 15.sp)
            }


        }

    }
}