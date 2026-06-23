package com.example.c9_103_a2

import androidx.compose.runtime.Composable

data class BakeryItem(
    val name: String,
    val sold: Double,
    val price: Double
) {
    fun revenue(): Double {
        return sold * price
    }

    @Composable
    fun BakeryRevenueScreen() {

    }
}