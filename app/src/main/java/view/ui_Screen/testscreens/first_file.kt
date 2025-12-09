package view.ui_Screen.testscreens

import PlusJakartaSans
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.example.sampleproject.R


@OptIn(ExperimentalMaterial3Api::class)
//@Preview(showBackground = true)
@Composable
fun FirstScreen(navController: NavController) {

    var name by remember {
        mutableStateOf("")
    }

    var names by remember {
        mutableStateOf(listOf<String>())
    }
    val context = LocalContext.current

    // ⭐ Added Scaffold with App Bar
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My First App") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->

        Box(
            contentAlignment = Alignment.Center, modifier = Modifier
                .padding(innerPadding) // ← REQUIRED
                .padding(10.dp)
                .background(Color.Transparent)
                .fillMaxSize()
                .safeDrawingPadding()   // ⭐ respects top + bottom safe areas
                .imePadding()           // ⭐ moves content above keyboard
                .height(
                    200.dp
                )
                .size(400.dp)
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
            ) {

                Spacer(Modifier.height(10.dp))

                Image(
                    painterResource(R.drawable.splashimage),
                    modifier = Modifier.size(150.dp),
                    contentDescription = null
                )

                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data("file:///android_asset/dropoff.svg")
                        .decoderFactory(SvgDecoder.Factory())
                        .build(),
                    contentDescription = null,
                    modifier = Modifier.size(80.dp)
                )

                GetTextFields("Name", name) { name = it }

                Spacer(Modifier.height(10.dp))

                Button(
                    shape = RoundedCornerShape(10.dp),
                    onClick = {
                        if (name.isNotBlank()) {
                            names = names + name
                            name = ""
                        }
                    }
                ) {
                    Text(text = "Add")
                }

                Spacer(Modifier.height(10.dp))



                Button(
                    shape = RoundedCornerShape(10.dp),

                    onClick = {

                        Log.e("First Log", "Next Screen")

                        val listAsString = names.joinToString(separator = ",")

                        navController.navigate("second/$listAsString")

                    }

                ) {

                    Text(text = "NextScreen")
                }

//                LazyColumn(
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    items(names) { currentName ->
//                        Text(
//                            text = currentName,
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .padding(16.dp)
//                        )
//                        HorizontalDivider()
//                    }
//                }
            }
        }
    }
}

@Composable
fun GetTextFields(label: String, text1: String, onValueChange: (String) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth()) {

        Text(label, fontFamily = PlusJakartaSans)
        Spacer(Modifier.width(10.dp))
        OutlinedTextField(
            value = text1,
            onValueChange = { newValue ->
                onValueChange(newValue)    // ⭐ send value back to parent
            })

        Spacer(Modifier.height(10.dp))

    }
    Spacer(Modifier.height(10.dp))
}

//fun FirstScreen() {
//
//    var counter by remember { mutableStateOf(0) }
//
//    fun increment() {
//        counter++
//    }
//
//    fun decrement() {
//        counter--
//    }
//
//    Box(
//        contentAlignment = Alignment.Center, modifier = Modifier
//            .padding(10.dp)
//            .background(Color.Transparent)
//            .fillMaxSize()
//            .height(
//                200.dp
//            )
//            .size(400.dp)
//    ) {
//
//        Column(
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally,   // ⭐ Center everything inside Column
//            modifier = Modifier.fillMaxSize()
//
//        ) {
//
//            if (counter >= 0) {
//
//                Text(
//                    text = counter.toString(),
//                    fontSize = 20.sp,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(50.dp),
//                    textAlign = TextAlign.Center
//
//                )
//            } else if (counter > 10) {
//
//                Text(
//                    text = "Number can't be Greater than 10",
//                    fontSize = 20.sp,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(50.dp),
//                    textAlign = TextAlign.Center
//                )
//            } else {
//
//                Text(
//                    text = "Number can't be Negative",
//                    fontSize = 20.sp,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(50.dp),
//                    textAlign = TextAlign.Center
//                )
//            }
//
//            Spacer(Modifier.height(5.dp))
//
//            Spacer(Modifier.height(10.dp))
//            Row(
//
//                verticalAlignment = Alignment.CenterVertically,
//                modifier = Modifier.align(Alignment.CenterHorizontally)
//            ) {
//
//
//                Button(
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = if (counter > 1) Color.Blue else Color.Red
//                    ),
//                    modifier = Modifier
//                        .width(150.dp)
//                        .height(50.dp),
//                    shape = RoundedCornerShape(12.dp),   // ← border radius here
//                    onClick = {
//
//                        if (counter >=1) {
//                            decrement()
//                        }
//
//                    }
//                ) {
//
//                    Text("Decrement")
//
//                }
//
//                Spacer(Modifier.width(50.dp))
//                Button(
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = if (counter > 9) Color.Red  else Color.Blue
//                    ),
//                    modifier = Modifier
//                        .width(150.dp)
//                        .height(50.dp),
//                    shape = RoundedCornerShape(12.dp),
//                    onClick = {
//                        if (counter <= 9) {
//                            increment()
//                        }
//
//                    }
//
//                ) {
//                    Text("Increment")
//
//                }
//
//            }
//
//
//        }
//    }
//}
