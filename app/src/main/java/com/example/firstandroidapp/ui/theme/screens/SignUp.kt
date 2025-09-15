package com.example.firstandroidapp.ui.theme.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import com.example.firstandroidapp.R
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.navigation.NavController
import com.example.firstandroidapp.ui.theme.composables.Title

@Composable
fun SignUp(modifier: Modifier, navController: NavController){
    val context = LocalContext.current
    /*
    Context es la clase que contiene el entorno de ejecución de Android (recursos del
    sistema, acciones, servicios, etc. LocalContext es una clase que hereda de Context,
    que permite acceder a los servicios de Context en un Composable, como este.
    */
    var email by remember { mutableStateOf("") }
    var psswd by remember { mutableStateOf("") }
    var confirmPsswd by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Title(modifier = Modifier.padding(top = 50.dp), "Create Account")
        Text(
            modifier = Modifier.fillMaxWidth(.9f),
            text = "Create an account so you can explore all the existing jobs",
            fontSize = 16.sp,
            fontWeight = FontWeight.W500,
            textAlign = TextAlign.Center,
        )
        OutlinedTextField(
            modifier = Modifier.padding(top = 60.dp, start = 10.dp, end = 10.dp).fillMaxWidth(.9f),
            value = email,
            onValueChange = { email = it },
            label = { Text("Email", fontSize = 16.sp,) } ,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF1E40AF),
                unfocusedBorderColor = Color(0x00000000),
                focusedLabelColor = Color(0xFF1E40AF),
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color(0xFF1E40AF),
                unfocusedContainerColor = Color(0xFFF1F4FF),
                focusedContainerColor = Color(0xFFF1F4FF),
            ),
        )
        OutlinedTextField(
            modifier = Modifier.padding(top = 20.dp, start = 10.dp, end = 10.dp).fillMaxWidth(.9f),
            value = psswd,
            onValueChange = { psswd = it },
            label = { Text("Contraseña", fontSize = 16.sp,) },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF1E40AF),
                unfocusedBorderColor = Color(0x00000000),
                focusedLabelColor = Color(0xFF1E40AF),
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color(0xFF1E40AF),
                unfocusedContainerColor = Color(0xFFF1F4FF),
                focusedContainerColor = Color(0xFFF1F4FF),
            ),
        )
        OutlinedTextField(
            modifier = Modifier.padding(top = 20.dp, start = 10.dp, end = 10.dp).fillMaxWidth(.9f),
            value = confirmPsswd,
            onValueChange = { confirmPsswd = it },
            label = { Text("Confirmar contraseña", fontSize = 16.sp,) },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF1E40AF),
                unfocusedBorderColor = Color(0x00000000),
                focusedLabelColor = Color(0xFF1E40AF),
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color(0xFF1E40AF),
                unfocusedContainerColor = Color(0xFFF1F4FF),
                focusedContainerColor = Color(0xFFF1F4FF),
            ),
        )

        Button(
            onClick = {
                if (email.isBlank() || psswd.isBlank() || confirmPsswd.isBlank()){
                    println("No ingresaste tus datos correctamente")
                } else {
                    navController.navigate("home")
                }
            },
            modifier = Modifier.padding(top = 50.dp, start = 50.dp, end = 50.dp).height(60.dp).fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E40AF)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Sign Up", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
        Button(
            onClick = {navController.navigate("login")},
            modifier = Modifier.padding(start = 50.dp, top = 20.dp, end = 50.dp).height(60.dp).fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0x00FFFFFF)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                "Already have an account",
                color = Color(0xFF000000),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            "Or continue with",
            color = Color(0xFF1E40AF),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 50.dp,)
        )
        Row(modifier = Modifier.padding(top = 20.dp)) {
            Button(
                onClick = {
                    val url = "https://youtu.be/-o849SEUQiQ?si=friuRuE4-mp6Mt4M"
                    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
                    // la constante intent contiene una acción que habre una activity
                    // en otra app, con la url del 2do parametro
                    context.startActivity(intent)

                },
                modifier = Modifier.padding(5.dp).height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCCCCCC)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Image(
                    modifier = Modifier.width(30.dp).height(30.dp),
                    painter = painterResource(id = R.mipmap.g),
                    contentDescription = "Google"
                )
            }
            Button(
                onClick = {
                    val url = "https://youtu.be/-o849SEUQiQ?si=friuRuE4-mp6Mt4M"
                    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
                    context.startActivity(intent)
                },
                modifier = Modifier.padding(5.dp).height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCCCCCC)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Image(
                    modifier = Modifier.width(30.dp).height(30.dp),
                    painter = painterResource(id = R.mipmap.f),
                    contentDescription = "FaceBook"
                )
            }
            Button(
                onClick = {
                    val url = "https://youtu.be/-o849SEUQiQ?si=friuRuE4-mp6Mt4M"
                    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
                    context.startActivity(intent)
                },
                modifier = Modifier.padding(5.dp).height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCCCCCC)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Image(
                    modifier = Modifier.width(30.dp).height(30.dp),
                    painter = painterResource(id = R.mipmap.a),
                    contentDescription = "Apple"
                )
            }
        }
    }
}