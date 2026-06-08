package com.bahri48.komputerroomdb.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface KomputerDao {

    @Query("SELECT * FROM komputers ORDER BY id DESC")
    fun getAll(): LiveData<List<Komputer>>

    @Insert
    suspend fun insert(komputer: Komputer)

    @Query("SELECT * FROM komputers WHERE id = :id")
    suspend fun getById(id: Int): Komputer?

    @Update
    suspend fun update(komputer: Komputer)

    @Delete
    suspend fun delete(komputer: Komputer)
}