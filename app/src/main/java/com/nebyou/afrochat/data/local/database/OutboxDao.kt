package com.nebyou.afrochat.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nebyou.afrochat.data.local.entities.OutboxEntity

@Dao
interface OutboxDao {
    @Query("SELECT * FROM outbox WHERE status = 'PENDING' OR status = 'FAILED' ORDER BY timestamp ASC")
    suspend fun getPending(): List<OutboxEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(outboxEntity: OutboxEntity)

    @Query("UPDATE outbox SET status = :status WHERE id = :id")
    suspend fun updateStatus(id: String, status: String)

    @Query("UPDATE outbox SET retryCount = retryCount + 1 WHERE id = :id")
    suspend fun incrementRetry(id: String)
    
    @Query("DELETE FROM outbox")
    suspend fun clear()
}
