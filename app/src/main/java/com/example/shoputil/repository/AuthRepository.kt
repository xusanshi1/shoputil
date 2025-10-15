package com.example.shoputil.repository

/**
 * 认证结果密封类
 */
sealed class AuthResult {
    object Success : AuthResult()
    data class Error(val message: String) : AuthResult()
}

/**
 * 认证仓库接口
 */
interface AuthRepository {
    suspend fun login(username: String, password: String): AuthResult
}

/**
 * 认证仓库实现类
 * 使用测试账号进行登录验证
 */
class AuthRepositoryImpl : AuthRepository {
    // 测试账号信息
    private val testUsers = mapOf(
        "admin" to "admin123",
        "user" to "password",
        "test" to "test123"
    )
    
    override suspend fun login(username: String, password: String): AuthResult {
        // 检查用户名和密码是否匹配
        val expectedPassword = testUsers[username]
        return if (expectedPassword != null && expectedPassword == password) {
            AuthResult.Success
        } else {
            AuthResult.Error("用户名或密码错误")
        }
    }
}