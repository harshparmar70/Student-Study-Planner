package com.studyplanner.weather.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "alert")
data class Alert(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val city: String,
    val alertType: String,
    val message: String,
    val severity: String,
    val startTime: Long,
    val endTime: Long,
    val isSeen: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
