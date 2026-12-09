package com.anomali.sisteminventarisgerejakatolik.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.anomali.sisteminventarisgerejakatolik.databinding.ItemBarangBinding
import com.anomali.sisteminventarisgerejakatolik.model.Barang

class BarangAdapter(
    private var items: List<Barang> = emptyList(),
    private val onItemClick: (Barang) -> Unit = {},
    private val onEdit: (Barang) -> Unit = {},
    private val onHapus: (Barang) -> Unit = {}
) : RecyclerView.Adapter<BarangAdapter.ViewHolder>() {

    inner class ViewHolder(
        private val binding: ItemBarangBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(b: Barang) {
            binding.tvNamaBarang.text = b.namaBarang
            binding.tvKodeBarang.text = "Kode: ${b.kodeBarang}"
            binding.tvKategoriLokasi.text =
                "${b.namaKategori ?: "-"} • ${b.namaLokasi ?: "-"}"
            binding.tvJumlahKondisi.text =
                "Jumlah: ${b.jumlah} | Kondisi: ${b.kondisi}"

            binding.root.setOnClickListener {
                onItemClick(b)
            }

            binding.btnEdit.setOnClickListener {
                onEdit(b)
            }

            binding.btnHapus.setOnClickListener {
                onHapus(b)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemBarangBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newData: List<Barang>) {
        items = newData
        notifyDataSetChanged()
    }
}
