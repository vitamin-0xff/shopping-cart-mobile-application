package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.screens.ShopScreen
import com.example.myapplication.screens.WelcomeScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.ThemedCard
import com.example.myapplication.viewmodels.SharedViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val shareViewModel: SharedViewModel = viewModel()
            MyApplicationTheme{
                val navController = rememberNavController()
                ThemedCard(
                    shape = RoundedCornerShape(0),
                ) {
                NavHost(
                    navController = navController,
                    startDestination = Screen.Welcome.route
                ) {
                    composable(Screen.Welcome.route) { bse ->
                        WelcomeScreen(
                            viewModel = shareViewModel,
                            toShopScreen = {
                                navController.navigate(Screen.Shop.route)
                            }
                        )
                    }
                    composable(Screen.Shop.route) { bse ->
                        ShopScreen (
                            viewModel = shareViewModel,
                            shoppingViewModel = viewModel(),
                            toWelcomeScree = {
                                navController.navigate(Screen.Welcome.route)
                            }
                        )
                    }
                }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Box(
            contentAlignment = Alignment.Center,
        ) {
            Greeting("Android")
        }
    }
}

sealed class Screen(val route: String) {
    object Welcome : Screen("Shop")
    object Shop : Screen("details")
}