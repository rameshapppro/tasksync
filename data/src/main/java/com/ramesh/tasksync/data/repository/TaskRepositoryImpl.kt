package com.ramesh.tasksync.data.repository

import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.ramesh.tasksync.domain.model.Task
import com.ramesh.tasksync.domain.repository.TaskRepository
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor() : TaskRepository {
    private val db = Firebase.firestore

    override fun observeTasks(userId: String, onChange: (List<Task>) -> Unit) {
        db.collection("tasks").whereEqualTo("ownerId", userId).addSnapshotListener { snapshot, _ ->
            snapshot?.let {
                val tasks = it.documents.mapNotNull { doc ->
                    doc.toObject(Task::class.java)?.copy(id = doc.id)
                }
                onChange(tasks)
            }
        }
    }

    override fun addTask(task: Task) {
        db.collection("tasks").add(task)
    }

    override fun deleteTask(taskId: String) {
        db.collection("tasks").document(taskId).delete()
    }

    override fun getAll(): List<Task> {
        TODO("Not yet implemented")
    }
}
