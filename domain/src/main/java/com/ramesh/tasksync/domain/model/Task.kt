package com.ramesh.tasksync.domain.model

data class Task(
    val id: String = "",
    val title: String = "",
    val updatedAt: Long = System.currentTimeMillis(),
    val ownerId: String = "",
    val isDeleted: Boolean = false
)

