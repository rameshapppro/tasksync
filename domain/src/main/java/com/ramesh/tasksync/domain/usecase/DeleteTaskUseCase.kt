package com.ramesh.tasksync.domain.usecase

import com.ramesh.tasksync.domain.repository.TaskRepository
import javax.inject.Inject

class DeleteTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(taskId: String) {
        repository.deleteTask(taskId)
    }
}
