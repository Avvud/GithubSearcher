package com.example.retrofiapp

import android.content.Context
import com.example.retrofiapp.data.local.AppDatabase
import com.example.retrofiapp.data.remote.RetrofitInstance
import com.example.retrofiapp.data.repository.GitRepositoryImpl
import com.example.retrofiapp.domain.repository.GitRepository

object ServiceLocator {
    lateinit var gitRepository: GitRepository
        private set

    fun init(context: Context) {
        val database = AppDatabase.getDatabase(context)
        gitRepository = GitRepositoryImpl(
            apiService = RetrofitInstance.apiService,
            dao = database.favoriteRepositoryDao()
        )
    }
}
