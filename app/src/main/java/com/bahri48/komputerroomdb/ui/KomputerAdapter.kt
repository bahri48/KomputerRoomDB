package com.bahri48.komputerroomdb.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bahri48.komputerroomdb.data.Komputer
import com.bahri48.komputerroomdb.databinding.ItemKomputerBinding

class KomputerAdapter(

    // Callback ketika item diklik (edit)
    private val onEdit: (Komputer) -> Unit,

    // Callback ketika item dihapus
    private val onDelete: (Komputer) -> Unit

) : ListAdapter<Komputer, KomputerAdapter.ViewHolder>(DIFF_CALLBACK) {

    /**
     * Menampung ViewBinding item
     */
    inner class ViewHolder(
        val binding: ItemKomputerBinding
    ) : RecyclerView.ViewHolder(binding.root)

    /**
     * Membuat layout item
     */
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding = ItemKomputerBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    /**
     * Mengisi data ke item RecyclerView
     */
    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val data = getItem(position)

        with(holder.binding) {

            txtKode.text = data.kode_komputer
            txtLab.text = data.nama_lab
            txtStatus.text = data.status

            txtCpu.text = "CPU : ${data.merk_cpu}"
            txtMonitor.text = "Monitor : ${data.merk_monitor}"
            txtUkuran.text = "Ukuran : ${data.ukuran_monitor}"
            txtOs.text = "OS : ${data.sistem_operasi}"
            txtKeterangan.text = "Keterangan : ${data.keterangan}"

            // Klik item = edit
            root.setOnClickListener {
                onEdit(data)
            }

            // Long klik = hapus
            root.setOnLongClickListener {

                onDelete(data)

                true
            }
        }
    }

    companion object {

        /**
         * Digunakan untuk mendeteksi perubahan data
         */
        private val DIFF_CALLBACK =
            object : DiffUtil.ItemCallback<Komputer>() {

                /**
                 * Membandingkan ID item
                 */
                override fun areItemsTheSame(
                    oldItem: Komputer,
                    newItem: Komputer
                ): Boolean {

                    return oldItem.id == newItem.id
                }

                /**
                 * Membandingkan seluruh isi data
                 */
                override fun areContentsTheSame(
                    oldItem: Komputer,
                    newItem: Komputer
                ): Boolean {

                    return oldItem == newItem
                }
            }
    }
}