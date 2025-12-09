package view.ui_Screen.splashscreen

import PlusJakartaSans
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.sampleproject.ui.theme.backgroundLightGreen
import logcat
import widgets.widgets.CustomCheckBox
import widgets.widgets.CustomOutlinedButton
import widgets.widgets.CustomScaffold
import widgets.widgets.CustomTextField
import widgets.widgets.GetDynamicSpace
import widgets.widgets.OnboardingScreen
import widgets.widgets.SignInController

@Preview(showBackground = true)
@Composable
fun SigninScreenPreview() {
    SigninScreenContent()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SigninScreenContent(


    navController: NavController? = null,
    controller: SignInController = androidx.lifecycle.viewmodel.compose.viewModel()


) {

    val focusManager = LocalFocusManager.current


    CustomScaffold { innerPadding ->

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .padding(10.dp)
                .background(backgroundLightGreen)
                .imePadding()
                .pointerInput(Unit) {
                    detectTapGestures(onTap = {
                        focusManager.clearFocus()   // 👈 Hide keyboard
                    })
                }


        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .background(backgroundLightGreen)
                    .imePadding()
            ) {

                Text(
                    text = "Please login or register",
                    fontSize = 22.sp,
                    fontFamily = PlusJakartaSans,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.Black,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    textAlign = TextAlign.Center
                )

                GetDynamicSpace(20.dp)
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .shadow(
                            elevation = 8.dp,
                            shape = RoundedCornerShape(5.dp),
                            clip = false
                        )
                        .background(Color.White, RoundedCornerShape(5.dp))
                        .border(1.dp, Color.Transparent, RoundedCornerShape(5.dp))
                        .padding(10.dp)
                ) {

                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        CustomTextField(
                            value = controller.emailModel.value.value,
                            onValueChange = {
                                controller.validateFields(
                                    value = it,
                                    model = controller.emailModel,
                                    error1 = "Email required",
                                    error2 = "Invalid email",
                                    isEmail = true
                                )
                            },
                            label = "Email",
                            errorMessage = controller.emailModel.value.errorMessage   // 👈 SHOW ERROR
                        )
                        GetDynamicSpace(10.dp)

                        // 🔥 Password Text Field
                        CustomTextField(
                            value = controller.passwordModel.value.value,
                            onValueChange = {
                                controller.validateFields(
                                    value = it,
                                    model = controller.passwordModel,
                                    error1 = "Password required",
                                    error2 = "Too short",
                                    isPassword = true
                                )
                            },
                            label = "Password",
                            errorMessage = controller.passwordModel.value.errorMessage   // 👈 SHOW ERROR
                        )

                        GetDynamicSpace(10.dp)

                        CustomCheckBox(
                            checked = controller.rememberMe.value,
                            onCheckedChange = controller::onRememberMeChanged,
                            label = "Remember Me",
                            modifier = Modifier.align(Alignment.Start)
                        )

                        GetDynamicSpace(10.dp)

                        CustomOutlinedButton(
                            text = "Login",
                            onClick = {


                                if (controller.isFormValid.value) {

                                    logcat("print", "logcat")
                                }
                            },

                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                            enabled = controller.isFormValid.value
                        )

                        GetDynamicSpace(10.dp)

                        CustomOutlinedButton(
                            text = "Register",
                            onClick = { /* navigate */

                                navController?.navigate("signupScreen")
                            },
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                            enabled = true
                        )
                        GetDynamicSpace(10.dp)

                        Text(
                            text = "Forgot Password?",
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .padding(top = 10.dp)
                                .imePadding()
                                .clickable {
                                    // TODO: Navigate or open screen
                                },
                            color = Color.Blue
                        )
                        GetDynamicSpace(10.dp)


                    }


                }
                OnboardingScreen()


            }
        }
    }
}
