package com.anomali.sisteminventarisgerejakatolik

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.anomali.sisteminventarisgerejakatolik.adapter.BarangAdapter
import com.anomali.sisteminventarisgerejakatolik.api.ApiConfig
import com.anomali.sisteminventarisgerejakatolik.databinding.ActivityMainBinding
import com.anomali.sisteminventarisgerejakatolik.model.Barang
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.IOException
import java.net.SocketTimeoutException

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: BarangAdapter

    private val apiService by lazy {
        ApiConfig.getApiService()
    }

    private val tambahLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                loadData()
            }
        }

    private val editLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                loadData()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupActions()
        loadData()
    }

    private fun setupRecyclerView() {
        adapter = BarangAdapter(
            onItemClick = { barang ->
                showDetail(barang)
            },
            onEdit = { barang ->
                val intent = Intent(this, EditBarangActivity::class.java)

                intent.putExtra("EXTRA_ID", barang.idBarang)
                intent.putExtra("EXTRA_KODE", barang.kodeBarang)
                intent.putExtra("EXTRA_NAMA", barang.namaBarang)
                intent.putExtra("EXTRA_KATEGORI_ID", barang.idKategori)
                intent.putExtra("EXTRA_LOKASI_ID", barang.idLokasi)
                intent.putExtra("EXTRA_JUMLAH", barang.jumlah)
                intent.putExtra("EXTRA_KONDISI", barang.kondisi)

                editLauncher.launch(intent)
            },
            onHapus = { barang ->
                konfirmasiHapus(barang)
            }
        )

        binding.rvBarang.layoutManager = LinearLayoutManager(this)
        binding.rvBarang.adapter = adapter
    }

    private fun setupActions() {
        binding.btnCari.setOnClickListener {
            val keyword = binding.etSearch.text.toString().trim()
            loadData(keyword)
        }

        binding.btnReset.setOnClickListener {
            binding.etSearch.text.clear()
            loadData()
        }

        binding.btnTambah.setOnClickListener {
            val intent = Intent(this, TambahBarangActivity::class.java)
            tambahLauncher.launch(intent)
        }
    }

    private fun loadData(search: String? = null) {
        binding.progressBar.visibility = View.VISIBLE
        binding.tvEmpty.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    if (search.isNullOrEmpty()) {
                        apiService.getBarang()
                    } else {
                        apiService.searchBarang(search)
                    }
                }

                if (response.isSuccessful) {
                    val body = response.body()

                    if (body?.status == true) {
                        val data = body.data ?: emptyList()

                        adapter.updateData(data)
                        binding.tvTotalBarang.text =
                            "Total: ${data.size} barang"

                        if (data.isEmpty()) {
                            binding.tvEmpty.text = "Data barang tidak ditemukan"
                            binding.tvEmpty.visibility = View.VISIBLE
                        } else {
                            binding.tvEmpty.visibility = View.GONE
                        }
                    } else {
                        adapter.updateData(emptyList())
                        binding.tvTotalBarang.text = "Total: 0 barang"
                        binding.tvEmpty.text =
                            body?.message ?: "Data barang tidak ditemukan"
                        binding.tvEmpty.visibility = View.VISIBLE
                    }
                } else {
                    adapter.updateData(emptyList())
                    binding.tvTotalBarang.text = "Total: 0 barang"
                    binding.tvEmpty.text = "Gagal memuat data barang"
                    binding.tvEmpty.visibility = View.VISIBLE

                    val pesan = ambilPesanError(
                        response.errorBody()?.string(),
                        response.message()
                    )

                    Toast.makeText(
                        this@MainActivity,
                        "Gagal (${response.code()}): $pesan",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: SocketTimeoutException) {
                adapter.updateData(emptyList())
                binding.tvTotalBarang.text = "Total: 0 barang"
                binding.tvEmpty.text = "Koneksi timeout"
                binding.tvEmpty.visibility = View.VISIBLE

                Toast.makeText(
                    this@MainActivity,
                    "Koneksi timeout, periksa server",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: IOException) {
                adapter.updateData(emptyList())
                binding.tvTotalBarang.text = "Total: 0 barang"
                binding.tvEmpty.text = "Gagal terhubung ke server"
                binding.tvEmpty.visibility = View.VISIBLE

                Toast.makeText(
                    this@MainActivity,
                    "Gagal terhubung: periksa IP dan server",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: Exception) {
                adapter.updateData(emptyList())
                binding.tvTotalBarang.text = "Total: 0 barang"
                binding.tvEmpty.text = "Gagal memuat data barang"
                binding.tvEmpty.visibility = View.VISIBLE

                Toast.makeText(
                    this@MainActivity,
                    "Terjadi kesalahan: ${e.localizedMessage}",
                    Toast.LENGTH_LONG
                ).show()

            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun showDetail(barang: Barang) {
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    apiService.getBarangById(barang.idBarang)
                }

                if (response.isSuccessful && response.body()?.status == true) {
                    val b = response.body()?.data

                    if (b != null) {
                        val detail = """
                            ID Barang: ${b.idBarang}
                            Kode Barang: ${b.kodeBarang}
                            Nama Barang: ${b.namaBarang}
                            Kategori: ${b.namaKategori ?: "-"}
                            Lokasi: ${b.namaLokasi ?: "-"}
                            Jumlah: ${b.jumlah}
                            Kondisi: ${b.kondisi}
                        """.trimIndent()

                        AlertDialog.Builder(this@MainActivity)
                            .setTitle("Detail Barang")
                            .setMessage(detail)
                            .setPositiveButton("Tutup", null)
                            .show()
                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "Detail barang tidak ditemukan",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } else {
                    val pesan = ambilPesanError(
                        response.errorBody()?.string(),
                        response.body()?.message ?: response.message()
                    )

                    Toast.makeText(
                        this@MainActivity,
                        "Gagal (${response.code()}): $pesan",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: SocketTimeoutException) {
                Toast.makeText(
                    this@MainActivity,
                    "Koneksi timeout, periksa server",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: IOException) {
                Toast.makeText(
                    this@MainActivity,
                    "Gagal terhubung: periksa IP dan server",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    "Terjadi kesalahan: ${e.localizedMessage}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun konfirmasiHapus(barang: Barang) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Barang")
            .setMessage(
                "Apakah kamu yakin ingin menghapus ${barang.namaBarang}?"
            )
            .setPositiveButton("Hapus") { _, _ ->
                hapusBarang(barang)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun hapusBarang(barang: Barang) {
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    apiService.hapusBarang(barang.idBarang)
                }

                if (response.code() == 200 && response.body()?.status == true) {
                    Toast.makeText(
                        this@MainActivity,
                        response.body()?.message ?: "Barang berhasil dihapus",
                        Toast.LENGTH_SHORT
                    ).show()

                    loadData()
                } else {
                    val pesan = ambilPesanError(
                        response.errorBody()?.string(),
                        response.body()?.message ?: response.message()
                    )

                    Toast.makeText(
                        this@MainActivity,
                        "Gagal (${response.code()}): $pesan",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: SocketTimeoutException) {
                Toast.makeText(
                    this@MainActivity,
                    "Koneksi timeout, periksa server",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: IOException) {
                Toast.makeText(
                    this@MainActivity,
                    "Gagal terhubung: periksa IP dan server",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    "Terjadi kesalahan: ${e.localizedMessage}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun ambilPesanError(
        errorBody: String?,
        fallback: String
    ): String {
        return try {
            JSONObject(errorBody ?: "{}")
                .optString("message", fallback)
                .ifBlank { fallback }
        } catch (e: Exception) {
            fallback
        }
    }
}
