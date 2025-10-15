package com.example.shoputil.repository

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class AuthRepositoryTest {
    
    private lateinit var authRepository: AuthRepository
    
    @Before
    fun setup() {
        authRepository = AuthRepositoryImpl()
    }
    
    @Test
    fun `login with valid credentials should return success`() = runBlocking {
        val result = authRepository.login("admin", "admin123")
        assertTrue(result is AuthResult.Success)
    }
    
    @Test
    fun `login with invalid username should return error`() = runBlocking {
        val result = authRepository.login("invalid", "admin123")
        assertTrue(result is AuthResult.Error)
    }
    
    @Test
    fun `login with invalid password should return error`() = runBlocking {
        val result = authRepository.login("admin", "wrongpassword")
        assertTrue(result is AuthResult.Error)
    }
    
    @Test
    fun `login with empty credentials should return error`() = runBlocking {
        val result = authRepository.login("", "")
        assertTrue(result is AuthResult.Error)
    }
}