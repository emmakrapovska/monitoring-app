package mk.ukim.finki.monitoring_app.data.remote

import mk.ukim.finki.monitoring_app.data.model.AuthResponse
import mk.ukim.finki.monitoring_app.data.model.LoginRequest
import mk.ukim.finki.monitoring_app.data.model.RegisterRequest
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    companion object {
        // Base URL agreed with team (can be updated to backend service URL)
        private const val BASE_URL = "https://monitoring-api.finki.ukim.mk/"

        fun create(): AuthApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(AuthApiService::class.java)
        }
    }
}
