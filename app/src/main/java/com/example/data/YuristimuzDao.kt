package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface YuristimuzDao {

    // Chat
    @Query("SELECT * FROM chat_messages ORDER BY timestamp ASC")
    fun getChatMessages(): Flow<List<ChatMessage>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChatMessage(message: ChatMessage)

    @Query("DELETE FROM chat_messages")
    suspend fun clearChat()

    // Inquiries
    @Query("SELECT * FROM user_inquiries ORDER BY timestamp DESC")
    fun getAllInquiries(): Flow<List<UserInquiry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInquiry(inquiry: UserInquiry)

    @Update
    suspend fun updateInquiry(inquiry: UserInquiry)

    // Saved Documents
    @Query("SELECT * FROM saved_documents ORDER BY timestamp DESC")
    fun getAllDocuments(): Flow<List<SavedDocument>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDocument(document: SavedDocument)

    @Query("DELETE FROM saved_documents WHERE id = :id")
    suspend fun deleteDocumentById(id: Int)
}
