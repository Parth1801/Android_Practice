package view.ui_Screen.splashscreen

import PlusJakartaSans
import SignUpController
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
fun SignUpScreenPreview() {
    SignUpScreenContent()
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreenContent(
    navController: NavController? = null,
    controller: SignUpController = androidx.lifecycle.viewmodel.compose.viewModel()
) {

    val focusManager = LocalFocusManager.current

    CustomScaffold { innerPadding ->

        Box(
            modifier = Modifier
                .padding(10.dp)
                .background(backgroundLightGreen)
                .imePadding()
                .pointerInput(Unit) {
                    detectTapGestures { focusManager.clearFocus() }
                }
        ) {
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .background(backgroundLightGreen),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "Create Account",
                    fontSize = 22.sp,
                    fontFamily = PlusJakartaSans,
                    fontWeight = FontWeight.ExtraBold
                )

                GetDynamicSpace(20.dp)

                Box(
                    modifier = Modifier
                        .shadow(8.dp, RoundedCornerShape(5.dp))
                        .background(Color.White, RoundedCornerShape(5.dp))
                        .border(1.dp, Color.Transparent, RoundedCornerShape(5.dp))
                        .padding(16.dp)
                ) {

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {

                        /* ---------------- EMAIL ---------------- */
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
                            errorMessage = controller.emailModel.value.errorMessage
                        )
                        GetDynamicSpace(10.dp)

                        /* ---------------- PASSWORD ---------------- */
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
                            errorMessage = controller.passwordModel.value.errorMessage
                        )
                        GetDynamicSpace(10.dp)

                        /* ---------------- CONFIRM PASSWORD ---------------- */
                        CustomTextField(
                            value = controller.confirmPasswordModel.value.value,
                            onValueChange = {
                                controller.validateFields(
                                    value = it,
                                    model = controller.confirmPasswordModel,
                                    error1 = "Confirm password required",
                                    error2 = "Password does not match",
                                    isConfirmPassword = true
                                )
                            },
                            label = "Confirm Password",
                            errorMessage = controller.confirmPasswordModel.value.errorMessage
                        )
                        GetDynamicSpace(10.dp)

                        /* ---------------- TERMS CHECKBOX ---------------- */
                        CustomCheckBox(
                            checked = controller.rememberMe.value,
                            onCheckedChange = {
                                controller.onRememberMeChanged(it)
                                controller.enableSignUpButton()
                            },
                            label = "I agree to Terms & Policy",
                            modifier = Modifier.align(Alignment.Start)
                        )

                        GetDynamicSpace(10.dp)

                        /* ---------------- REGISTER BUTTON ---------------- */
                        CustomOutlinedButton(
                            text = "Create Account",
                            onClick = {
                                if (controller.isFormValid.value) {
                                    logcat("SignUp", "Submitting Registration")
                                }
                            },
                            modifier = Modifier.padding(horizontal = 20.dp),
                            enabled = controller.isFormValid.value
                        )
                    }
                }

                GetDynamicSpace(20.dp)
                OnboardingScreen()

            }
        }
    }
}

