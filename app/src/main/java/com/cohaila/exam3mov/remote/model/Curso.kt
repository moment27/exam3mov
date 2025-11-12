package com.cohaila.exam3mov.remote.model
import com.google.gson.annotations.SerializedName
data class Curso(
    @SerializedName("id")
    val id: Int,

    @SerializedName("nombre")
    val nombre: String,

    @SerializedName("docente")
    val docente: String,

    @SerializedName("creditos")
    val creditos: Int,

    @SerializedName("ciclo")
    val ciclo: String
)