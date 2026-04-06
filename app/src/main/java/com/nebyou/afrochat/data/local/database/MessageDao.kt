package com.nebyou.afrochat.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nebyou.afrochat.data.local.entities.MessageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {
    @Query("SELECT * FROM messages WHERE chatRoomId = :chatId ORDER BY timestamp DESC")
    fun observeMessages(chatId: String): Flow<List<MessageEntity>>

    @Query("SELECT DISTINCT chatRoomId FROM messages")
    suspend fun getDistinctChatRoomIds(): List<String>

    @Query("SELECT * FROM messages WHERE id = :id")
    suspend fun getById(id: String): MessageEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(message: MessageEntity)

    @Query("UPDATE messages SET status = :status WHERE id = :id")
    suspend fun updateStatus(id: String, status: String)

    @Query("UPDATE messages SET isDeleted = 1 WHERE id = :id")
    suspend fun softDelete(id: String)
    
    @Query("DELETE FROM messages")
    suspend fun clear()
}
