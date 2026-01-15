package com.ramesh.tasksync.domain.usecase

import com.ramesh.tasksync.domain.model.Task
import com.ramesh.tasksync.domain.repository.TaskRepository
import javax.inject.Inject

class ObserveTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(userId: String, onChange: (List<Task>) -> Unit) {
        repository.observeTasks(userId, onChange)
    }
}
