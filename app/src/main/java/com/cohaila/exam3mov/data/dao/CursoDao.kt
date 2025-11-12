package com.cohaila.exam3mov.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.cohaila.exam3mov.data.model.CursoEntity
import androidx.lifecycle.LiveData

@Dao
interface CursoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(curso: List<CursoEntity>)

    @Query("SELECT * FROM cursos")
    fun getAll(): LiveData<List<CursoEntity>>

    @Query("DELETE FROM cursos")
    suspend fun deleteAll()

}