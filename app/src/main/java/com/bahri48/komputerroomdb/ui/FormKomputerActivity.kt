package com.bahri48.komputerroomdb.ui

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bahri48.komputerroomdb.data.Komputer
import com.bahri48.komputerroomdb.databinding.ActivityFormKomputerBinding
import com.bahri48.komputerroomdb.viewmodel.KomputerViewModel
import kotlinx.coroutines.launch

class FormKomputerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormKomputerBinding

    private val viewModel: KomputerViewModel by viewModels()

    private var komputer: Komputer? = null

    private var id: Int = 0

    private lateinit var statusList: List<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityFormKomputerBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        // Ambil ID dari MainActivity
        id = intent.getIntExtra("ID", 0)

        // Data Spinner
        statusList = listOf(
            "bagus",
            "maintenance",
            "rusak"
        )

        binding.spStatus.adapter =
            ArrayAdapter(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                statusList
            )

        // Jika ID ada berarti mode edit
        if (id != 0) {

            loadDataEdit()
        }

        setupButtonSimpan()

        setupButtonHapus()
    }

    /**
     * Mengambil data berdasarkan ID
     * lalu menampilkan ke form
     */
    private fun loadDataEdit() {

        lifecycleScope.launch {

            komputer = viewModel.getById(id)

            komputer?.let { data ->

                binding.etNamaLab.setText(
                    data.nama_lab
                )

                binding.etKode.setText(
                    data.kode_komputer
                )

                binding.etCpu.setText(
                    data.merk_cpu
                )

                binding.etMonitor.setText(
                    data.merk_monitor
                )

                binding.etUkuran.setText(
                    data.ukuran_monitor
                )

                binding.etOs.setText(
                    data.sistem_operasi
                )

                binding.etKeterangan.setText(
                    data.keterangan
                )

                val posisi =
                    statusList.indexOf(
                        data.status
                    )

                if (posisi >= 0) {

                    binding.spStatus.setSelection(
                        posisi
                    )
                }

                binding.btnSimpan.text =
                    "Update Data"

                binding.btnHapus.visibility =
                    View.VISIBLE
            }
        }
    }

    /**
     * Tombol simpan/update
     */
    private fun setupButtonSimpan() {

        binding.btnSimpan.setOnClickListener {

            val data = Komputer(

                id = komputer?.id ?: 0,

                nama_lab =
                    binding.etNamaLab.text.toString(),

                kode_komputer =
                    binding.etKode.text.toString(),

                merk_cpu =
                    binding.etCpu.text.toString(),

                merk_monitor =
                    binding.etMonitor.text.toString(),

                ukuran_monitor =
                    binding.etUkuran.text.toString(),

                sistem_operasi =
                    binding.etOs.text.toString(),

                status =
                    binding.spStatus.selectedItem.toString(),

                keterangan =
                    binding.etKeterangan.text.toString(),

                created_at =
                    komputer?.created_at
                        ?: System.currentTimeMillis(),

                updated_at =
                    System.currentTimeMillis()
            )

            if (komputer == null) {

                viewModel.insert(data)

            } else {

                viewModel.update(data)
            }

            finish()
        }
    }

    /**
     * Tombol hapus
     */
    private fun setupButtonHapus() {

        binding.btnHapus.setOnClickListener {

            komputer?.let {

                viewModel.delete(it)

                finish()
            }
        }
    }
}