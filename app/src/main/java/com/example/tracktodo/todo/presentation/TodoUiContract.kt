package com.example.tracktodo.todo.presentation

import com.example.tracktodo.todo.domain.model.ShoppingItems

interface TodoUiContract {

    data class State(
        val items: List<ShoppingItems> = emptyList(),
        val isDialogOpen: Boolean = false
    )

    sealed class Event {
        data object onFabClicked: Event()
        data class onItemMarkedShopped(val value: Boolean): Event()
        data object onDialogClosed: Event()
    }

    sealed class Effect {

    }
}