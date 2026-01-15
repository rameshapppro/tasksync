package com.ramesh.tasksync.domain.repository

import com.ramesh.tasksync.domain.model.Task

interface TaskRepository {
    fun observeTasks(userId: String, onChange: (List<Task>) -> Unit)
    fun addTask(task: Task)
    fun deleteTask(taskId: String)
    fun getAll(): List<Task>
}

