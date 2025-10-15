package com.example.shoputil.utils

import java.text.DecimalFormat
import java.text.NumberFormat
import java.util.Locale

/**
 * 数字格式化工具类，符合用户偏好设置
 */
object NumberFormatter {
    
    /**
     * 格式化数字，去除小数点，适用于整数型数值展示场景
     */
    fun formatInteger(number: Number): String {
        return when (number) {
            is Int -> number.toString()
            is Long -> number.toString()
            is Float -> number.toInt().toString()
            is Double -> number.toLong().toString()
            else -> number.toString()
        }
    }
    
    /**
     * 格式化货币，使用本地化格式
     */
    fun formatCurrency(amount: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale.getDefault())
        return format.format(amount)
    }
    
    /**
     * 格式化为两位小数
     */
    fun formatDecimal(number: Double): String {
        val df = DecimalFormat("#.##")
        return df.format(number)
    }
}