package widgets.widgets

import Controller.validateField
import Model.ValidationModel
import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class SignInController : ViewModel() {

    //checkbox
    var rememberMe = mutableStateOf(false)

    fun onRememberMeChanged(newValue: Boolean) {
        rememberMe.value = newValue
    }

    // 👇 These are like TextEditingController.text
    var email = mutableStateOf("")
    var password = mutableStateOf("")

    var emailModel = mutableStateOf(ValidationModel(""))
    var passwordModel = mutableStateOf(ValidationModel(""))

    fun onEmailChanged(newValue: String) {
        email.value = newValue
    }

    fun onPasswordChanged(newValue: String) {
        password.value = newValue
    }

    fun login() {
        // Put your login logic here
        println("Email: ${email.value}")
        println("Password: ${password.value}")
    }

    fun validateFields(
        value: String,
        model: MutableState<ValidationModel>,
        error1: String? = null,
        error2: String? = null,
        error3: String? = null,
        isCommon: Boolean = false,
        isEmail: Boolean = false,
        isPassword: Boolean = false
    ) {
        validateField(
            value = value,
            model = model,
            error1 = error1,
            error2 = error2,
            error3 = error3,
            isCommon = isCommon,
            isEmail = isEmail,
            isPassword = isPassword,


            )

        enableSignUpButton()

    }

    var isFormValid = mutableStateOf(false)

    fun enableSignUpButton() {
        isFormValid.value =
            emailModel.value.isValid && passwordModel.value.isValid

        Log.e("SignIn", "Form Valid: ${isFormValid.value}")
    }

}
