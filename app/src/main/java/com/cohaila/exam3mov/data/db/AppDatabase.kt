package com.cohaila.exam3mov.data.db

import androidx.compose.foundation.layout.Row
import androidx.room.Database
import androidx.room.RoomDatabase
import com.cohaila.exam3mov.data.model.CursoEntity
import com.cohaila.exam3mov.data.dao.CursoDao
import android.content.Context
import androidx.room.Room

@Database(entities = [CursoEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun cursoDao(): CursoDao
    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "curso_database"
                    ).build()
                INSTANCE = instance
                instance


            }
        }
    }
}