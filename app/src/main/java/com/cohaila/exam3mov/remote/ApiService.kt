package com.cohaila.exam3mov.remote

import retrofit2.http.GET
import retrofit2.Retrofit
import com.cohaila.exam3mov.remote.model.Curso
import retrofit2.converter.gson.GsonConverterFactory
interface ApiService{
    @GET("cursos")
    suspend fun getCursos(): List<Curso>

    companion object{
        private const val BASE_URL = "https://api.jsonbin.io/v3/b/"

        fun create(): ApiService{
            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            return retrofit.create(ApiService::class.java)
        }

    }
}