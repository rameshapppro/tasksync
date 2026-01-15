package com.ramesh.tasksync.ui

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.ramesh.tasksync.domain.usecase.AddTaskUseCase
import com.ramesh.tasksync.domain.usecase.DeleteTaskUseCase
import com.ramesh.tasksync.domain.usecase.ObserveTasksUseCase
import com.ramesh.tasksync.domain.model.Task
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
@HiltViewModel
class TaskViewModel @Inject constructor(
    private val observeTasks: ObserveTasksUseCase,
    private val addTask: AddTaskUseCase,
    private val deleteTask: DeleteTaskUseCase,
    auth: FirebaseAuth
) : ViewModel() {

    private val userId = auth.currentUser?.uid ?: ""

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    init {
        observeTasks(userId) {
            _tasks.value = it
        }
    }

    fun onAddTask(title: String) {
        addTask(Task(title = title, ownerId = userId))
    }

    fun onDeleteTask(id: String) {
        deleteTask(id)
    }
}

