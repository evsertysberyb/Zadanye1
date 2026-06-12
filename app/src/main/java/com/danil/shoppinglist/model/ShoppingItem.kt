package com.danil.shoppinglist.model

import kotlinx.serialization.Serializable

@Serializable
data class ShoppingItem(
    val id: Long = System.currentTimeMillis(),
    val name: String,
    val isDone: Boolean = false
)