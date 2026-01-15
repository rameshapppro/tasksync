package com.ramesh.tasksync.domain.usecase

import com.ramesh.tasksync.domain.model.Task
import com.ramesh.tasksync.domain.repository.TaskRepository
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(task: Task) {
        repository.addTask(task)
    }
}
