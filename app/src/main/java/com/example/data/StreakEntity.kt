package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "streak_info")
data class StreakEntity(
    @PrimaryKey val id: Int = 1,
    val currentStreakDays: Int = 14,
    val freezesLeft: Int = 2,
    val gracePeriodEnabled: Boolean = true,
    val allowedDaysBehind: Int = 2,
    val cognitiveLoadPercent: Int = 85,
    val productivityScore: Int = 94,
    val taskVelocity: Float = 2.4f,
    val burnoutRiskLevel: String = "Low"
)
