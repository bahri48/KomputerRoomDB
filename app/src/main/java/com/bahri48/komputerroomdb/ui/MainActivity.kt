package com.bahri48.komputerroomdb.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.bahri48.komputerroomdb.databinding.ActivityMainBinding
import com.bahri48.komputerroomdb.viewmodel.KomputerViewModel

class MainActivity : AppCompatActivity() {

    // ViewBinding
    private lateinit var binding: ActivityMainBinding

    // ViewModel
    private val viewModel: KomputerViewModel by viewModels()

    // Adapter RecyclerView
    private lateinit var adapter: KomputerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupButtonTambah()
        observeData()
    }

    /**
     * Konfigurasi RecyclerView
     */
    private fun setupRecyclerView() {

        adapter = KomputerAdapter(

            // Klik item = edit
            onEdit = { komputer ->

                val intent =
                    Intent(
                        this,
                        FormKomputerActivity::class.java
                    )

                // Kirim ID komputer
                intent.putExtra(
                    "ID",
                    komputer.id
                )

                startActivity(intent)
            },

            // Long klik = hapus
            onDelete = { komputer ->

                AlertDialog.Builder(this)
                    .setTitle("Hapus Data")
                    .setMessage(
                        "Yakin ingin menghapus ${komputer.kode_komputer} ?"
                    )
                    .setPositiveButton("Ya") { _, _ ->

                        viewModel.delete(komputer)
                    }
                    .setNegativeButton("Batal", null)
                    .show()
            }
        )

        binding.recyclerView.apply {

            layoutManager =
                LinearLayoutManager(this@MainActivity)

            adapter = this@MainActivity.adapter
        }
    }

    /**
     * Tombol tambah data
     */
    private fun setupButtonTambah() {

        binding.btnTambah.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    FormKomputerActivity::class.java
                )
            )
        }
    }

    /**
     * Observe data dari Room Database
     */
    private fun observeData() {

        viewModel.allData.observe(this) { list ->

            adapter.submitList(list)
        }
    }
}