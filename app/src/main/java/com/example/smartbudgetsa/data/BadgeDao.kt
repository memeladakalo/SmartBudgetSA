package com.example.smartbudgetsa.data

import androidx.room.*
import com.example.smartbudgetsa.models.Badge
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Badge operations
 */
@Dao
interface BadgeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBadge(badge: Badge): Long

    @Query("SELECT * FROM badges")
    fun getAllBadges(): Flow<List<Badge>>

    @Query("SELECT * FROM badges WHERE isUnlocked = 1")
    fun getUnlockedBadges(): Flow<List<Badge>>

    @Update
    suspend fun updateBadge(badge: Badge)

    @Query("UPDATE badges SET isUnlocked = 1 WHERE name = :badgeName")
    suspend fun unlockBadge(badgeName: String)
}
