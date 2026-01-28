package com.info.toa.repo

import com.info.toa.models.LoginRequest
import com.info.toa.models.LoginResponse
import com.info.toa.service.ApiService


class LoginRepository(private val api: ApiService) {
    suspend fun login(username: String, password: String): Result<LoginResponse> {
        return try {
            val response = api.login(LoginRequest(username, password))
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Login failed: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}