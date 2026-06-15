package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "consultations")
data class ConsultationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val question: String,
    val response: String,
    val timestamp: Long = System.currentTimeMillis(),
    val lawyerId: String? = null, // "ai", "diyorbek_nematov", "nodira_karimova", etc.
    val status: String = "Javob berilgan" // "Javob berilgan", "Kutilmoqda"
)

@Entity(tableName = "saved_documents")
data class SavedDocumentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val content: String,
    val templateType: String,
    val timestamp: Long = System.currentTimeMillis()
)
