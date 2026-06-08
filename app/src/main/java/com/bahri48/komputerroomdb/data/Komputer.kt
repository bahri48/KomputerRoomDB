package com.bahri48.komputerroomdb.data

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.android.parcel.Parcelize

@Parcelize
@Entity(tableName = "komputers")
data class Komputer(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nama_lab: String,
    val kode_komputer: String,
    val merk_cpu: String,
    val merk_monitor: String,
    val ukuran_monitor: String,
    val sistem_operasi: String,
    val status: String,
    val keterangan: String,

    val created_at: Long = System.currentTimeMillis(),
    val updated_at: Long = System.currentTimeMillis()
) : Parcelable
