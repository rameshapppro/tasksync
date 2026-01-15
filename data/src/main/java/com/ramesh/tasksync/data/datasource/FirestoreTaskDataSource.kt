package com.ramesh.tasksync.data.datasource

import com.google.firebase.firestore.FirebaseFirestore
import com.ramesh.tasksync.domain.model.Task
import jakarta.inject.Inject

class FirestoreTaskDataSource @Inject constructor(
    private val firestore: FirebaseFirestore
) {

    fun observeTasks(
        userId: String,
        onChange: (List<Task>) -> Unit
    ) {
        firestore.collection("tasks")
            .whereEqualTo("ownerId", userId)
            .whereEqualTo("isDeleted", false)
            .addSnapshotListener { snapshot, _ ->
                val tasks = snapshot?.documents?.mapNotNull {
                    it.toObject(Task::class.java)?.copy(id = it.id)
                }.orEmpty()
                onChange(tasks)
            }
    }

    fun addTask(task: Task) {
        firestore.collection("tasks").add(task)
    }

    fun softDelete(taskId: String) {
        firestore.collection("tasks")
            .document(taskId)
            .update("isDeleted", true)
    }
}


