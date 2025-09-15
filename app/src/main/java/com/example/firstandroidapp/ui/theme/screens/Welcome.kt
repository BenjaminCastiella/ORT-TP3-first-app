package com.example.firstandroidapp.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.firstandroidapp.R
import com.example.firstandroidapp.ui.theme.composables.Title

@Composable
fun WelcomePage(modifier: Modifier, navController: NavController){
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Image(modifier = modifier, painter = painterResource(id = R.mipmap.welcomeimg), contentDescription = "Welcome")
        Title(Modifier, "Discover Your Dream Job here")
        Text(
            modifier = Modifier.fillMaxWidth(.9f),
            text = "Explore all the existing job roles based on your interest and study major",
            fontSize = 18.sp,
            fontWeight = FontWeight.W500,
            textAlign = TextAlign.Center,
        )
        Row(
            modifier = Modifier.padding(vertical = 30.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = { navController.navigate("login") },
                modifier = Modifier.padding(10.dp).width(150.dp).height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E40AF)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Login", fontSize = 20.sp, fontWeight = FontWeight.Bold,)
            }
            Button(
                onClick = {navController.navigate("signup")},
                modifier = Modifier.padding(10.dp).width(150.dp).height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0x00FFFFFF)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Register", color = Color(0xFF000000), fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}