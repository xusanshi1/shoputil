package com.example.shoputil.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ProductTest {
    
    @Test
    fun `getFormattedPrice should return formatted price`() {
        val product = Product(
            id = 1,
            name = "Test Product",
            price = 99.99
        )
        
        // 注意：这个测试结果可能因本地化设置而异
        val formattedPrice = product.getFormattedPrice()
        assert(formattedPrice.contains("99"))
    }
    
    @Test
    fun `getIntegerPrice should return integer price`() {
        val product = Product(
            id = 1,
            name = "Test Product",
            price = 99.99
        )
        
        val integerPrice = product.getIntegerPrice()
        assertEquals("99", integerPrice)
    }
}