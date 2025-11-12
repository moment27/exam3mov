package com.cohaila.exam3mov.viewmodel
import com.cohaila.exam3mov.repository.CursoRepository
import androidx.lifecycle.ViewModel
import com.cohaila.exam3mov.data.model.CursoEntity
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModelProvider

class CursoViewModel(private val repository: CursoRepository) : ViewModel() {
    val cursos: LiveData<List<CursoEntity>> = repository.allCursos

    fun syncCursos() {
        viewModelScope.launch {
            repository.syncCursos()
        }
    }
    fun deleteAllCursos(){
        viewModelScope.launch {
            repository.deteleAll()
        }
    }
    fun getCursosFromApi(){
        viewModelScope.launch {
            try{
                val cursosFromApi = repository.getCursosFromApi()

            } catch (e : Exception){
                e.printStackTrace()
            }
        }
    }
}
 class CursoViewModelFactory(
    private val repository: CursoRepository
) : ViewModelProvider.Factory{
     override  fun <T : ViewModel> create(modelClass: Class<T>): T {
         if (modelClass.isAssignableFrom(CursoViewModel::class.java)) {
             @Suppress("UNCHECKED_CAST")
             return CursoViewModel(repository) as T
         }
         throw IllegalArgumentException("Unknown ViewModel class")
     }
}