package com.cohaila.exam3mov

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.cohaila.exam3mov.ui.theme.Exam3movTheme
import com.cohaila.exam3mov.viewmodel.CursoViewModel
import androidx.activity.viewModels
import com.cohaila.exam3mov.data.db.AppDatabase
import com.cohaila.exam3mov.repository.CursoRepository
import com.cohaila.exam3mov.remote.ApiService
import com.cohaila.exam3mov.viewmodel.CursoViewModelFactory
import androidx.compose.material3.Surface
import com.cohaila.exam3mov.screen.CursoListScreen

class MainActivity : ComponentActivity() {
    private val cursoViewModel: CursoViewModel by viewModels {
        val database = AppDatabase.getDatabase(applicationContext)
        val cursoDao = database.cursoDao()
        val apiService = ApiService.create()
        val repository = CursoRepository(cursoDao, apiService)
        CursoViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Exam3movTheme {
                Surface(
                    modifier = androidx.compose.ui.Modifier.fillMaxSize(),
                    color = androidx.compose.material3.MaterialTheme.colorScheme.background
                ) {
                    CursoListScreen(viewModel = cursoViewModel)
                }
            }
        }
    }
}