package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val project: String = "",
    val durationMinutes: Int = 45,
    val timeRemainingSeconds: Int = 2700,
    val dueText: String = "",
    val categoryTag: String = "general",
    val assignee: String = "",
    val isCompleted: Boolean = false,
    val isPriority: Boolean = true,
    val isFocusActive: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val subTasksJson: String = "" // Comma-separated or JSON list of subtasks
)
