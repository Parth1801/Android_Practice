package Controller

import Model.ValidationModel
import androidx.compose.runtime.MutableState

fun validateField(
    value: String,
    model: MutableState<ValidationModel>,
    error1: String? = null,
    error2: String? = null,
    error3: String? = null,
    isOtp: Boolean = false,
    isCommon: Boolean = false,
    isNumber: Boolean = false,
    isPassword: Boolean = false,
    isEmail: Boolean = false,
    isPinCode: Boolean = false,
    isConfirmPassword: Boolean = false,
    confirmPassword: String? = null
) {
    val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
    val passwordRegex = Regex("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d@\$!%*?&]+$")

    when {
        isOtp -> {
            when {
                value.isEmpty() -> model.value = ValidationModel(value, error1, false)
                value.length != 4 -> model.value = ValidationModel(value, error2, false)
                value.startsWith(" ") ->
                    model.value = ValidationModel(value, "Leading space not allowed", false)

                else -> model.value = ValidationModel(value, null, true)
            }
        }

        isEmail -> {
            when {
                value.isEmpty() -> model.value = ValidationModel(value, error1, false)
                !emailRegex.containsMatchIn(value) ->
                    model.value = ValidationModel(value, error2, false)

                else -> model.value = ValidationModel(value, null, true)
            }
        }

        isPinCode -> {
            when {
                value.isEmpty() -> model.value = ValidationModel(value, error1, false)
                value.length != 6 -> model.value = ValidationModel(value, error2, false)
                else -> model.value = ValidationModel(value, null, true)
            }
        }

        isNumber -> {
            val num = value.toDoubleOrNull()
            when {
                value.isEmpty() -> model.value = ValidationModel(value, error1, false)
                num == null || num <= 0 -> model.value = ValidationModel(value, error1, false)
                else -> model.value = ValidationModel(value, null, true)
            }
        }

        isPassword -> {
            when {
                value.isEmpty() -> model.value = ValidationModel(value, error1, false)
                value.length < 8 -> model.value = ValidationModel(value, error2, false)
                value.length > 16 ->
                    model.value = ValidationModel(value, "Max 16 characters", false)

                !passwordRegex.containsMatchIn(value) ->
                    model.value = ValidationModel(value, "Must include letters & numbers", false)

                else -> model.value = ValidationModel(value, null, true)
            }
        }

        isConfirmPassword -> {
            when {
                value.isEmpty() -> model.value = ValidationModel(value, error1, false)
                value != confirmPassword -> model.value = ValidationModel(value, error2, false)
                else -> model.value = ValidationModel(value, null, true)
            }
        }

        isCommon -> {
            when {
                value.isEmpty() -> model.value = ValidationModel(value, error1, false)
                value.startsWith(" ") ->
                    model.value = ValidationModel(value, "Leading space not allowed", false)

                else -> model.value = ValidationModel(value, null, true)
            }
        }

        else -> {
            model.value = ValidationModel(value, null, true)
        }
    }
}
