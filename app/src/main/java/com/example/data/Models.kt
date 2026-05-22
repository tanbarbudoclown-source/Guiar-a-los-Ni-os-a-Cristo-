package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "level_progress")
data class LevelProgress(
    @PrimaryKey val levelId: Int,
    val levelName: String,
    val isCompleted: Boolean = false,
    val score: Int = 0,
    val totalQuestions: Int = 0,
    val unlocked: Boolean = false
)

@Entity(tableName = "children_to_guide")
data class ChildToGuide(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val age: String,
    val status: String, // "Orando", "Evangelizado", "En Crecimiento"
    val notes: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
