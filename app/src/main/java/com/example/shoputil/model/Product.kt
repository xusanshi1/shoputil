package com.example.shoputil.model

import com.example.shoputil.utils.NumberFormatter

data class Product(
    val id: Long,
    val name: String,
    val price: Double,
    val description: String = "",
    val imageUrl: String = ""
) {
    /**
     * 获取格式化的价格字符串
     */
    fun getFormattedPrice(): String {
        return NumberFormatter.formatCurrency(price)
    }
    
    /**
     * 获取整数形式的价格（去除小数点）
     */
    fun getIntegerPrice(): String {
        return NumberFormatter.formatInteger(price)
    }
}