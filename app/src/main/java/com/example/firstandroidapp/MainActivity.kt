package com.example.firstandroidapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.firstandroidapp.ui.theme.FirstAndroidAppTheme
import com.example.firstandroidapp.ui.theme.screens.Home
import com.example.firstandroidapp.ui.theme.screens.LogIn
import com.example.firstandroidapp.ui.theme.screens.SignUp
import com.example.firstandroidapp.ui.theme.screens.WelcomePage

// RUTA: /Users/benjamincastiella/AndroidStudioProjects/FirstAndroidApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            FirstAndroidAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "welcome"
                    ){
                        composable(route = "welcome") {
                            WelcomePage(modifier = Modifier.padding(innerPadding), navController)
                        }
                        composable(route = "signup") {
                            SignUp(modifier = Modifier.padding(innerPadding), navController)
                        }
                        composable(route = "login") {
                            LogIn(modifier = Modifier.padding(innerPadding), navController)
                        }
                        composable(route = "home") {
                            Home(navController)
                        }
                    }
                }
            }
        }
    }
}

@Composable // Cualquier función con esta directiva es un componente, que solo renderiza el contenido en la pantalla
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hola $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FirstAndroidAppTheme {
        Greeting("Android")
    }
}