package com.example.loginapp.uiscreens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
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
fun ForgotPassword(navController: NavHostController) {
    var emailaddress by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color(0xFFE3F2FD))
    ) {
        Column(
            modifier = Modifier.padding(25.dp, top = 55.dp, end = 25.dp)

        ) {
            Text(text = "Forgot Password?", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.Blue)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = "No Worries, We Got You.", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(50.dp))
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,




                ) {
                Box(

                    modifier = Modifier
                        .size(270.dp)
                        .background(
                            Color(0xFFC3D7F6),
                            RoundedCornerShape(24.dp),

                            )
                    ,
                    contentAlignment = Alignment.Center
                ){
                    Image(
                        painter = painterResource(com.example.loginapp.R.drawable.forgotpassword)
                        , contentDescription = "welcome image",
                        modifier = Modifier.size(180.dp),
//                    colorFilter = ColorFilter.tint(Color.Blue.copy(alpha = .4f))


                    )

                }
                Spacer(modifier = Modifier.height(25.dp))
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
                Button(onClick = {navController.navigate(route = MyNavRoutes.setNewPassword)},
                    modifier = Modifier.width(300.dp).size(48.dp).offset(x = (2).dp),colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue,
                        contentColor = Color.White,disabledContainerColor = Color.Blue.copy(alpha = 0.35f),
                        disabledContentColor = Color.White.copy(alpha = 0.7f)),

                    shape = RoundedCornerShape(10.dp),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 12.dp), enabled = emailaddress.isNotEmpty() ) {
                    Text(text = "Set New", fontSize = 17.sp)


                }
                Spacer(modifier = Modifier.height(25.dp))
                TextButton(onClick = {navController.navigate(route = MyNavRoutes.loginAccount)}, modifier = Modifier.padding(start = 21.dp),colors = ButtonDefaults.textButtonColors(
                    contentColor = Color.Black
                )) {
                    Text(text = "Back to Login?",fontSize = 15.sp)
                }



            }
        }
    }
}