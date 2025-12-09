import Controller.validateField
import Model.ValidationModel
import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class SignUpController : ViewModel() {

    var rememberMe = mutableStateOf(false)
    fun onRememberMeChanged(value: Boolean) { rememberMe.value = value }

    // Input fields
    var emailModel = mutableStateOf(ValidationModel(""))
    var passwordModel = mutableStateOf(ValidationModel(""))
    var confirmPasswordModel = mutableStateOf(ValidationModel(""))

    var isFormValid = mutableStateOf(false)

    fun validateFields(
        value: String,
        model: MutableState<ValidationModel>,
        error1: String? = null,
        error2: String? = null,
        error3: String? = null,
        isEmail: Boolean = false,
        isPassword: Boolean = false,
        isConfirmPassword: Boolean = false
    ) {

        validateField(
            value = value,
            model = model,
            error1 = error1,
            error2 = error2,
            error3 = error3,
            isEmail = isEmail,
            isPassword = isPassword,
            isConfirmPassword = isConfirmPassword,
            confirmPassword = passwordModel.value.value
        )

        enableSignUpButton()
    }

    fun enableSignUpButton() {
        isFormValid.value =
            emailModel.value.isValid &&
                    passwordModel.value.isValid &&
                    confirmPasswordModel.value.isValid &&
                    rememberMe.value  // must check Terms

        Log.e("SignUp", "Form Valid: ${isFormValid.value}")
    }
}
