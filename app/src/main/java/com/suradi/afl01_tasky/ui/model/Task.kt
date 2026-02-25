package com.suradi.afl01_tasky.ui.model

data class Task (
    val id: Int,
    val title: String,
    val subtitle: String,
    val isDone: Boolean = false
)
