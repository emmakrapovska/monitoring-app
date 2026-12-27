package mk.ukim.finki.monitoring_app.data.model

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String
)

data class AuthResponse(
    val token: String?,
    val message: String?,
    val success: Boolean
)
