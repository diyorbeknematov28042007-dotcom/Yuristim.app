package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ChatMessage::class, UserInquiry::class, SavedDocument::class],
    version = 1,
    exportSchema = false
)
abstract class YuristimuzDatabase : RoomDatabase() {
    abstract fun yuristimuzDao(): YuristimuzDao

    companion object {
        @Volatile
        private var INSTANCE: YuristimuzDatabase? = null

        fun getDatabase(context: Context): YuristimuzDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    YuristimuzDatabase::class.java,
                    "yuristimuz_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
