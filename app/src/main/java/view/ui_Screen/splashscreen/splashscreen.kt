package view.ui_Screen.splashscreen

import PlusJakartaSans
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.sampleproject.R
import com.example.sampleproject.ui.theme.backgroundLightGreen
import com.example.sampleproject.ui.theme.splashLogoColor
import kotlinx.coroutines.delay


@Preview(showBackground = true)

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreenContent()
}

@Composable
fun SplashScreenContent(navController: NavController? = null) {
    // 🚀 Auto navigate after 2 sec
    LaunchedEffect(Unit) {
        delay(2000)
        navController?.navigate("signingScreen") {
            popUpTo("splashscreen") { inclusive = true } // remove splash from backstack
        }
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .padding(10.dp)
            .background(backgroundLightGreen)

    ) {


        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,

            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.height(50.dp))
            Image(
                painterResource(R.drawable.logoicon),
                modifier = Modifier
                    .height(120.dp)
                    .width(120.dp),
                contentDescription = null
            )
//            Spacer(modifier = Modifier.height(10.dp))
            Text(
                textAlign = TextAlign.Center,
                text = "SYNC-IN",
                fontSize = 35.sp,
                fontFamily = PlusJakartaSans,
                fontWeight = FontWeight.ExtraBold, color = splashLogoColor
            )
            Text(
                textAlign = TextAlign.Center,
                text = "CO-PARENTING APP",
                fontSize = 15.sp,
                fontFamily = PlusJakartaSans,
                fontWeight = FontWeight.ExtraBold, color = splashLogoColor
            )

            Spacer(modifier = Modifier.height(15.dp))
            Text(
                textAlign = TextAlign.Center,
                text = "Say hello to\n" +
                        "stress free\n" +
                        "parenting!",
                fontSize = 38.sp,
                fontFamily = PlusJakartaSans,
                fontWeight = FontWeight.Medium
            )
            Image(
                painterResource(R.drawable.splashimage),
                modifier = Modifier
                    .height(500.dp)
                    .width(600.dp),
                contentDescription = null
            )


        }
    }
}