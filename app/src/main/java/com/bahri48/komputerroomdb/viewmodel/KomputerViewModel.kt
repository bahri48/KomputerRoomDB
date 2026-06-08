package com.bahri48.komputerroomdb.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.bahri48.komputerroomdb.data.AppDatabase
import com.bahri48.komputerroomdb.data.Komputer
import com.bahri48.komputerroomdb.repository.KomputerRepository
import kotlinx.coroutines.launch

class KomputerViewModel(application: Application)
    : AndroidViewModel(application) {

    private val repository: KomputerRepository

    val allData: LiveData<List<Komputer>>

    init {

        val dao = AppDatabase
            .getDatabase(application)
            .komputerDao()

        repository = KomputerRepository(dao)
        allData = repository.allData
    }

    fun insert(data: Komputer) = viewModelScope.launch {
        repository.insert(data)
    }

    fun update(data: Komputer) = viewModelScope.launch {
        repository.update(data)
    }

    fun delete(data: Komputer) = viewModelScope.launch {
        repository.delete(data)
    }
    suspend fun getById(id: Int): Komputer? {
        return repository.getById(id)
    }
}