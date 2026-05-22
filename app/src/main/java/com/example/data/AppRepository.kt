package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.onStart

class AppRepository(
    private val levelProgressDao: LevelProgressDao,
    private val childToGuideDao: ChildToGuideDao
) {
    val allLevelProgress: Flow<List<LevelProgress>> = levelProgressDao.getAllProgress()
        .onStart {
            // Populate initial records if empty
            val currentList = levelProgressDao.getAllProgress().first()
            if (currentList.isEmpty()) {
                val initialLevels = listOf(
                    LevelProgress(1, "Página Dorada: Quién es Dios", isCompleted = false, unlocked = true),
                    LevelProgress(2, "Página Oscura: El Pecado", isCompleted = false, unlocked = false),
                    LevelProgress(3, "Página Roja: El Camino", isCompleted = false, unlocked = false),
                    LevelProgress(4, "Página Limpia: Recibir a Cristo", isCompleted = false, unlocked = false),
                    LevelProgress(5, "Página Verde: Crecer ALTO", isCompleted = false, unlocked = false),
                    LevelProgress(6, "Simulación de Práctica", isCompleted = false, unlocked = false)
                )
                for (level in initialLevels) {
                    levelProgressDao.insertOrUpdate(level)
                }
            }
        }

    val allChildren: Flow<List<ChildToGuide>> = childToGuideDao.getAllChildren()

    suspend fun completeLevel(levelId: Int, score: Int, totalQuestions: Int) {
        levelProgressDao.updateLevelSuccess(levelId, completed = true, score, totalQuestions)
        // Unlock next level automatically
        val nextLevelId = levelId + 1
        levelProgressDao.updateUnlockStatus(nextLevelId, unlocked = true)
    }

    suspend fun insertChild(child: ChildToGuide) {
        childToGuideDao.insertChild(child)
    }

    suspend fun deleteChild(id: Int) {
        childToGuideDao.deleteChild(id)
    }
}
