package com.anomali.sisteminventarisgerejakatolik

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.anomali.sisteminventarisgerejakatolik.api.ApiConfig
import com.anomali.sisteminventarisgerejakatolik.databinding.ActivityEditBarangBinding
import com.anomali.sisteminventarisgerejakatolik.model.Kategori
import com.anomali.sisteminventarisgerejakatolik.model.Lokasi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.IOException
import java.net.SocketTimeoutException

class EditBarangActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ID = "EXTRA_ID"
        const val EXTRA_KODE = "EXTRA_KODE"
        const val EXTRA_NAMA = "EXTRA_NAMA"
        const val EXTRA_KATEGORI_ID = "EXTRA_KATEGORI_ID"
        const val EXTRA_LOKASI_ID = "EXTRA_LOKASI_ID"
        const val EXTRA_JUMLAH = "EXTRA_JUMLAH"
        const val EXTRA_KONDISI = "EXTRA_KONDISI"
    }

    private lateinit var binding: ActivityEditBarangBinding
    private var barangId: String = ""
    private var daftarKategori: List<Kategori> = emptyList()
    private var daftarLokasi: List<Lokasi> = emptyList()

    private val kondisiBarang = listOf("Baik", "Kurang Baik")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityEditBarangBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Edit Barang"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        barangId = intent.getStringExtra(EXTRA_ID).orEmpty()

        binding.tvIdBarang.text = "ID Barang: $barangId"

        binding.etKodeBarang.setText(
            intent.getStringExtra(EXTRA_KODE).orEmpty()
        )
        binding.etNamaBarang.setText(
            intent.getStringExtra(EXTRA_NAMA).orEmpty()
        )
        binding.etJumlah.setText(
            intent.getStringExtra(EXTRA_JUMLAH).orEmpty()
        )

        if (barangId.isEmpty()) {
            Toast.makeText(
                this,
                "ID barang tidak valid",
                Toast.LENGTH_SHORT
            ).show()
            finish()
            return
        }

        setupKondisi()
        loadKategori()
        loadLokasi()

        binding.btnSimpan.setOnClickListener {
            updateBarang()
        }

        binding.btnBatal.setOnClickListener {
            finish()
        }
    }

    private fun setupKondisi() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            kondisiBarang
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.spinnerKondisi.adapter = adapter

        val kondisiLama = intent.getStringExtra(EXTRA_KONDISI).orEmpty()
        val posisi = kondisiBarang.indexOf(kondisiLama)

        if (posisi >= 0) {
            binding.spinnerKondisi.setSelection(posisi)
        }
    }

    private fun loadKategori() {
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    ApiConfig.getApiService().getDaftarKategori()
                }

                if (response.isSuccessful && response.body()?.status == true) {
                    daftarKategori = response.body()?.data ?: emptyList()

                    val adapter = ArrayAdapter(
                        this@EditBarangActivity,
                        android.R.layout.simple_spinner_item,
                        daftarKategori.map { it.namaKategori }
                    )

                    adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                    )

                    binding.spinnerKategori.adapter = adapter

                    val kategoriLama =
                        intent.getStringExtra(EXTRA_KATEGORI_ID).orEmpty()

                    val posisi = daftarKategori.indexOfFirst {
                        it.idKategori.toString() == kategoriLama
                    }

                    if (posisi >= 0) {
                        binding.spinnerKategori.setSelection(posisi)
                    }
                } else {
                    Toast.makeText(
                        this@EditBarangActivity,
                        "Gagal mengambil kategori (${response.code()})",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@EditBarangActivity,
                    "Gagal memuat kategori: ${e.localizedMessage}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun loadLokasi() {
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    ApiConfig.getApiService().getDaftarLokasi()
                }

                if (response.code() == 200 && response.body()?.status == true) {
                    daftarLokasi = response.body()?.data ?: emptyList()

                    val adapter = ArrayAdapter(
                        this@EditBarangActivity,
                        android.R.layout.simple_spinner_item,
                        daftarLokasi.map { it.namaLokasi }
                    )

                    adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                    )

                    binding.spinnerLokasi.adapter = adapter

                    val lokasiLama =
                        intent.getStringExtra(EXTRA_LOKASI_ID).orEmpty()

                    val posisi = daftarLokasi.indexOfFirst {
                        it.idLokasi.toString() == lokasiLama
                    }

                    if (posisi >= 0) {
                        binding.spinnerLokasi.setSelection(posisi)
                    }
                } else {
                    Toast.makeText(
                        this@EditBarangActivity,
                        "Gagal mengambil lokasi (${response.code()})",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@EditBarangActivity,
                    "Gagal memuat lokasi: ${e.localizedMessage}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun updateBarang() {
        val kode = binding.etKodeBarang.text.toString().trim()
        val nama = binding.etNamaBarang.text.toString().trim()
        val jumlah = binding.etJumlah.text.toString().trim()

        if (kode.isEmpty()) {
            binding.etKodeBarang.error = "Kode barang wajib diisi"
            binding.etKodeBarang.requestFocus()
            return
        }

        if (nama.isEmpty()) {
            binding.etNamaBarang.error = "Nama barang wajib diisi"
            binding.etNamaBarang.requestFocus()
            return
        }

        if (jumlah.isEmpty()) {
            binding.etJumlah.error = "Jumlah wajib diisi"
            binding.etJumlah.requestFocus()
            return
        }

        val jumlahAngka = jumlah.toIntOrNull()

        if (jumlahAngka == null || jumlahAngka <= 0) {
            binding.etJumlah.error = "Jumlah harus berupa angka lebih dari 0"
            binding.etJumlah.requestFocus()
            return
        }

        val posisiKategori = binding.spinnerKategori.selectedItemPosition
        val posisiLokasi = binding.spinnerLokasi.selectedItemPosition

        if (posisiKategori !in daftarKategori.indices) {
            Toast.makeText(
                this,
                "Pilih kategori terlebih dahulu",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if (posisiLokasi !in daftarLokasi.indices) {
            Toast.makeText(
                this,
                "Pilih lokasi terlebih dahulu",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val kategoriId =
            daftarKategori[posisiKategori].idKategori.toString()
        val lokasiId =
            daftarLokasi[posisiLokasi].idLokasi.toString()

        if (kategoriId.toIntOrNull() == null ||
            lokasiId.toIntOrNull() == null
        ) {
            Toast.makeText(
                this,
                "ID kategori atau lokasi tidak valid",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val kondisi = binding.spinnerKondisi.selectedItem?.toString().orEmpty()

        if (kondisi.isEmpty()) {
            Toast.makeText(
                this,
                "Pilih kondisi barang",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        binding.btnSimpan.isEnabled = false
        binding.btnSimpan.text = "Mengupdate..."
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val body = mapOf(
                    "kode_barang" to kode,
                    "id_kategori" to kategoriId,
                    "id_lokasi" to lokasiId,
                    "nama_barang" to nama,
                    "jumlah" to jumlahAngka.toString(),
                    "kondisi" to kondisi
                )

                val response = withContext(Dispatchers.IO) {
                    ApiConfig.getApiService().editBarang(barangId, body)
                }

                if (response.code() == 200 && response.body()?.status == true) {
                    Toast.makeText(
                        this@EditBarangActivity,
                        "Barang berhasil diperbarui",
                        Toast.LENGTH_SHORT
                    ).show()

                    setResult(RESULT_OK)
                    finish()
                } else {
                    val pesan = response.body()?.message ?: try {
                        JSONObject(
                            response.errorBody()?.string() ?: "{}"
                        ).optString("message", response.message())
                    } catch (e: Exception) {
                        response.message()
                    }

                    Toast.makeText(
                        this@EditBarangActivity,
                        "Gagal (${response.code()}): $pesan",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: SocketTimeoutException) {
                Toast.makeText(
                    this@EditBarangActivity,
                    "Timeout — periksa IP dan port",
                    Toast.LENGTH_LONG
                ).show()
            } catch (e: IOException) {
                Toast.makeText(
                    this@EditBarangActivity,
                    "Gagal terhubung: ${e.localizedMessage}",
                    Toast.LENGTH_LONG
                ).show()
            } catch (e: Exception) {
                Toast.makeText(
                    this@EditBarangActivity,
                    "Terjadi kesalahan: ${e.localizedMessage}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                binding.btnSimpan.isEnabled = true
                binding.btnSimpan.text = "SIMPAN PERUBAHAN"
                binding.progressBar.visibility = View.GONE
            }
        }
    }
}
