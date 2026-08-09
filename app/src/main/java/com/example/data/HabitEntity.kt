package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val currentValue: Float,
    val targetValue: Float,
    val unit: String,
    val iconName: String, // e.g. "water_drop", "psychology", "menu_book"
    val isCompleted: Boolean = false,
    val isActive: Boolean = false,
    val note: String = ""
)
