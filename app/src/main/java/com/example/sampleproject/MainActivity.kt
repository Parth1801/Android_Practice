package com.example.sampleproject

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import view.ui_Screen.testscreens.AppNavigation


class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {


            AppNavigation()
//            SampleProjectTheme {
//                Scaffold(
//                    modifier = Modifier.fillMaxSize()
//                ) {
//                    Greeting(name = "Android")
//                }
//            }
        }
    }
}

@Composable
fun Greeting(name: String) {


    var isVisible by remember { mutableStateOf(false) }

    fun toggleVisibility() {
        isVisible = !isVisible
    }


    Box(
        contentAlignment = Alignment.Center,
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(10.dp)
            .background(Color.Red)
            .fillMaxSize()
            .height(
                200.dp
            )
            .size(400.dp)
    ) {


//        Column {
//            Text(
//                text = name,
//                color = Color.White,
//                fontSize = 20.sp,
//                modifier = Modifier
//                    .padding(10.dp)
//                    .align(Alignment.CenterHorizontally)
//            )
//
//            Row(
//                modifier = Modifier
//                    .background(Color.Green)
//                    .padding(10.dp)
//                    .background(Color.Red)
//                    .padding(5.dp)
//                    .background(Color.White)
//                    .clickable { Log.e("First Log", "Click") }
//            ) {
//
//                Text(
//                    text = "Hello",
//                    color = Color.Red,
//                    fontSize = 20.sp,
////                modifier = Modifier
////                    .background(Color.Green)
////                    .padding(10.dp)
////                    .background(Color.Red)
////                    .padding(5.dp)
////                    .background(Color.White)
////                    .clickable { Log.e("First Log", "Click") }
//                )
//
//                Text(
//                    text = "I Am Developer",
//                    color = Color.Red,
//                    fontSize = 20.sp,
////                modifier = Modifier
////                    .background(Color.Green)
////                    .padding(10.dp)
////                    .background(Color.Red)
////                    .padding(5.dp)
////                    .background(Color.White)
////                    .clickable { Log.e("First Log", "Click") }
//
//                )
//
//
//            }
//            if (isVisible) {
//                Image(
//                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
//                    contentDescription = "My Image",
//                    modifier = Modifier
//                        .size(100.dp)
//                        .align(Alignment.CenterHorizontally)
//                )
//            } else {
//                Spacer(
//                    modifier = Modifier
//                        .size(100.dp)
//                        .align(Alignment.CenterHorizontally)
//                )
//            }
//
//
//            Icon(
//                imageVector = Icons.Default.Add,
//                contentDescription = null,
//                modifier = Modifier
//                    .align(Alignment.CenterHorizontally)
//                    .size(50.dp)
//                    .clickable { toggleVisibility() }
//            )
//
//            rememberTextFieldState(initialText = "Enter Name")
//        }

//        LazyRow() {
//
//            items(10) {  // 10 items
//                Icon(
//                    imageVector = Icons.Default.Add,
//                    contentDescription = null,
//                    modifier = Modifier
//                        .size(100.dp)
//                        .clickable { toggleVisibility() }
//                )
//            }
//        }
    }
}


