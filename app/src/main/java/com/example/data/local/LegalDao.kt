package com.example.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface LegalDao {
    @Query("SELECT * FROM consultations ORDER BY timestamp DESC")
    fun getAllConsultations(): Flow<List<ConsultationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConsultation(consultation: ConsultationEntity)

    @Query("DELETE FROM consultations WHERE id = :id")
    suspend fun deleteConsultationById(id: Long)

    @Query("SELECT * FROM saved_documents ORDER BY timestamp DESC")
    fun getAllSavedDocuments(): Flow<List<SavedDocumentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSavedDocument(document: SavedDocumentEntity)

    @Query("DELETE FROM saved_documents WHERE id = :id")
    suspend fun deleteSavedDocumentById(id: Long)
}
