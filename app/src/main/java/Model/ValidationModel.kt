package Model

data class ValidationModel(
    val value: String,
    val errorMessage: String? = null,
    val isValid: Boolean = false
)
