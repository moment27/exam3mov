package com.cohaila.exam3mov.repository

import com.cohaila.exam3mov.remote.ApiService
import com.cohaila.exam3mov.data.dao.CursoDao
import com.cohaila.exam3mov.data.model.CursoEntity
import androidx.lifecycle.LiveData
import kotlinx.coroutines.withContext
import com.cohaila.exam3mov.remote.model.Curso
import kotlinx.coroutines.Dispatchers
class CursoRepository(
    private val cursoDao: CursoDao,
    private val apiService: ApiService
) {
    val allCursos: LiveData<List<CursoEntity>> = cursoDao.getAll()

    suspend fun syncCursos() {
        withContext(Dispatchers.IO) {
            try {
                val cursosFromApi = apiService.getCursos()
                val cursoEntity = cursosFromApi.map { it.toEntity() }
                cursoDao.insertAll(cursoEntity)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    suspend fun getCursosFromApi(): List<Curso> {
        return withContext(Dispatchers.IO) {
            apiService.getCursos()

        }
    }
    suspend fun deteleAll(){
        withContext(Dispatchers.IO){
            cursoDao.deleteAll()
        }
    }
    private fun Curso.toEntity(): CursoEntity{
        return CursoEntity(
            id = this.id,
            nombre = this.nombre,
            docente = this.docente,
            creditos = this.creditos,
            ciclo = this.ciclo
        )
    }
}