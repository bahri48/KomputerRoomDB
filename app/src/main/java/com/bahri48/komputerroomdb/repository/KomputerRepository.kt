package com.bahri48.komputerroomdb.repository

import androidx.lifecycle.LiveData
import com.bahri48.komputerroomdb.data.Komputer
import com.bahri48.komputerroomdb.data.KomputerDao

class KomputerRepository(
    private val dao: KomputerDao
) {

    val allData: LiveData<List<Komputer>> = dao.getAll()

    suspend fun insert(data: Komputer) {
        dao.insert(data)
    }

    suspend fun update(data: Komputer) {
        dao.update(data)
    }

    suspend fun delete(data: Komputer) {
        dao.delete(data)
    }
    suspend fun getById(id: Int): Komputer? {
        return dao.getById(id)
    }
}