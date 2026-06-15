package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_messages")
data class ChatMessage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val sender: String, // "user" or "lawyer" or "ai"
    val messageText: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "user_inquiries")
data class UserInquiry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String,
    val questionText: String,
    val status: String = "Ko'rib chiqilmoqda", // "Ko'rib chiqilmoqda" (Pending) or "Javob berildi" (Answered)
    val lawyerAnswer: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "saved_documents")
data class SavedDocument(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String,
    val contentText: String,
    val timestamp: Long = System.currentTimeMillis()
)
