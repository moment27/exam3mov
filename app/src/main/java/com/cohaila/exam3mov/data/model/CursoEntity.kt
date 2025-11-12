package com.cohaila.exam3mov.data.model

import androidx.room.PrimaryKey
import androidx.room.Entity

@Entity(tableName = "cursos")
data class CursoEntity(
    @PrimaryKey
    val id: Int,
    val nombre: String,
    val docente: String,
    val creditos: Int,
    val ciclo: String
)