package view.ui_Screen.testscreens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import view.ui_Screen.splashscreen.SignUpScreenContent
import view.ui_Screen.splashscreen.SigninScreenContent
import view.ui_Screen.splashscreen.SplashScreenContent


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splashscreen"
    ) {

        composable("splashscreen") {
            SplashScreenContent(navController)
        }

        composable("signingScreen") {
            SigninScreenContent(navController)
        }

        composable("signupScreen") {
            SignUpScreenContent(navController)
        }
    }
}
