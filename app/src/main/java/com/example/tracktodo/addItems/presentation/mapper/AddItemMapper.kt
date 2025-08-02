package com.example.tracktodo.addItems.presentation.mapper

import com.example.tracktodo.addItems.presentation.AddItemUIContract
import com.example.tracktodo.todo.domain.model.ShoppingItems

fun AddItemUIContract.State.toShoppingItems(): ShoppingItems {
    return ShoppingItems(
        name = name,
        description = description,
        quantity = quantity,
        priority = priority,
        cardColor = cardColor,
        isShopped = false,
        createdAt = createdAt
    )
}