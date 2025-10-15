package com.example.shoputil.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoputil.repository.AuthRepository
import com.example.shoputil.repository.AuthRepositoryImpl
import com.example.shoputil.repository.AuthResult
import kotlinx.coroutines.launch

/**
 * 登录 ViewModel
 */
class LoginViewModel(
    private val authRepository: AuthRepository = AuthRepositoryImpl()
) : ViewModel() {
    
    var uiState by mutableStateOf(LoginUiState())
        private set
    
    /**
     * 登录函数
     */
    fun login(username: String, password: String) {
        // 重置错误状态
        uiState = uiState.copy(isLoading = true, error = null)
        
        viewModelScope.launch {
            val result = authRepository.login(username, password)
            when (result) {
                is AuthResult.Success -> {
                    uiState = uiState.copy(isLoading = false, isLoggedIn = true)
                }
                is AuthResult.Error -> {
                    uiState = uiState.copy(isLoading = false, error = result.message)
                }
            }
        }
    }
    
    /**
     * 更新用户名
     */
    fun updateUsername(username: String) {
        uiState = uiState.copy(username = username)
    }
    
    /**
     * 更新密码
     */
    fun updatePassword(password: String) {
        uiState = uiState.copy(password = password)
    }
    
    /**
     * 重置状态
     */
    fun resetState() {
        uiState = LoginUiState()
    }
}

/**
 * 登录 UI 状态数据类
 */
data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val error: String? = null
)