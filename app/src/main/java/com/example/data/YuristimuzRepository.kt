package com.example.data

import kotlinx.coroutines.flow.Flow

class YuristimuzRepository(private val dao: YuristimuzDao) {

    val chatMessages: Flow<List<ChatMessage>> = dao.getChatMessages()
    val inquiries: Flow<List<UserInquiry>> = dao.getAllInquiries()
    val documents: Flow<List<SavedDocument>> = dao.getAllDocuments()

    suspend fun insertChatMessage(message: ChatMessage) {
        dao.insertChatMessage(message)
    }

    suspend fun clearChat() {
        dao.clearChat()
    }

    suspend fun insertInquiry(inquiry: UserInquiry) {
        dao.insertInquiry(inquiry)
    }

    suspend fun updateInquiry(inquiry: UserInquiry) {
        dao.updateInquiry(inquiry)
    }

    suspend fun insertDocument(document: SavedDocument) {
        dao.insertDocument(document)
    }

    suspend fun deleteDocumentById(id: Int) {
        dao.deleteDocumentById(id)
    }
}
