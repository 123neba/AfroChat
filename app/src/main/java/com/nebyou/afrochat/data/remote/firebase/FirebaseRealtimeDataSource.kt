package com.nebyou.afrochat.data.remote.firebase

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.nebyou.afrochat.data.remote.firebase.model.FirebaseMessageDto
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class FirebaseRealtimeDataSource @Inject constructor(
    private val database: FirebaseDatabase
) {
    suspend fun sendMessage(chatRoomId: String, messageDto: FirebaseMessageDto): Result<Unit> {
        return try {
            val ref = database.getReference("messages").child(chatRoomId).child(messageDto.id)
            ref.setValue(messageDto).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchMessagesByChat(chatRoomId: String, timestamp: Long): List<FirebaseMessageDto> = suspendCancellableCoroutine { continuation ->
        val ref = database.getReference("messages").child(chatRoomId)
            .orderByChild("timestamp").startAt(timestamp.toDouble())
            
        ref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val messages = mutableListOf<FirebaseMessageDto>()
                for (child in snapshot.children) {
                    child.getValue(FirebaseMessageDto::class.java)?.let { messages.add(it) }
                }
                if (continuation.isActive) continuation.resume(messages)
            }

            override fun onCancelled(error: DatabaseError) {
                if (continuation.isActive) continuation.resumeWithException(error.toException())
            }
        })
    }
}
