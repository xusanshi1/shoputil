package com.example.shoputil.utils

import org.junit.Assert.assertEquals
import org.junit.Test

class NumberFormatterTest {
    
    @Test
    fun `formatInteger should remove decimal points`() {
        assertEquals("10", NumberFormatter.formatInteger(10))
        assertEquals("10", NumberFormatter.formatInteger(10.5))
        assertEquals("10", NumberFormatter.formatInteger(10.9))
        assertEquals("0", NumberFormatter.formatInteger(0.1))
        assertEquals("0", NumberFormatter.formatInteger(0.9))
    }
    
    @Test
    fun `formatCurrency should format currency correctly`() {
        // 注意：这个测试结果可能因本地化设置而异
        val result = NumberFormatter.formatCurrency(100.0)
        assert(result.contains("100"))
    }
    
    @Test
    fun `formatDecimal should format to two decimal places`() {
        assertEquals("10.5", NumberFormatter.formatDecimal(10.5))
        assertEquals("10.56", NumberFormatter.formatDecimal(10.555))
        assertEquals("10", NumberFormatter.formatDecimal(10.0))
    }
}