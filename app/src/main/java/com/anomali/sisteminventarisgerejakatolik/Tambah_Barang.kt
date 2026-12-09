package com.anomali.sisteminventarisgerejakatolik

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.anomali.sisteminventarisgerejakatolik.api.ApiConfig
import com.anomali.sisteminventarisgerejakatolik.databinding.ActivityTambahBarangBinding
import com.anomali.sisteminventarisgerejakatolik.model.Kategori
import com.anomali.sisteminventarisgerejakatolik.model.Lokasi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.IOException
import java.net.SocketTimeoutException
import retrofit2.HttpException

class TambahBarangActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTambahBarangBinding

    private var daftarKategori = listOf<Kategori>()
    private var daftarLokasi = listOf<Lokasi>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityTambahBarangBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Tambah Barang"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        loadKategori()
        loadLokasi()

        binding.btnSimpan.setOnClickListener {
            simpan()
        }

        binding.btnBatal.setOnClickListener {
            finish()
        }

        val kondisi = listOf("Baik", "Kurang Baik")

        val adapterKondisi = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            kondisi
        )

        adapterKondisi.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.spinnerKondisi.adapter = adapterKondisi
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun loadKategori() {
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    ApiConfig.getApiService().getDaftarKategori()
                }

                if (response.isSuccessful && response.body()?.status == true) {
                    daftarKategori = response.body()?.data ?: emptyList()

                    val namaKategori = daftarKategori.map {
                        it.namaKategori
                    }

                    val adapter = ArrayAdapter(
                        this@TambahBarangActivity,
                        android.R.layout.simple_spinner_item,
                        namaKategori
                    )

                    adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                    )

                    binding.spinnerKategori.adapter = adapter
                } else {
                    Toast.makeText(
                        this@TambahBarangActivity,
                        "Gagal mengambil data kategori",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@TambahBarangActivity,
                    "Gagal mengambil kategori: ${e.message}",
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

                if (response.isSuccessful && response.body()?.status == true) {
                    daftarLokasi = response.body()?.data ?: emptyList()

                    val namaLokasi = daftarLokasi.map {
                        it.namaLokasi
                    }

                    val adapter = ArrayAdapter(
                        this@TambahBarangActivity,
                        android.R.layout.simple_spinner_item,
                        namaLokasi
                    )

                    adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                    )

                    binding.spinnerLokasi.adapter = adapter
                } else {
                    Toast.makeText(
                        this@TambahBarangActivity,
                        "Gagal mengambil data lokasi",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@TambahBarangActivity,
                    "Gagal mengambil lokasi: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun simpan() {
        val kodeBarang = binding.etKodeBarang.text.toString().trim()
        val namaBarang = binding.etNamaBarang.text.toString().trim()
        val jumlah = binding.etJumlah.text.toString().trim()

        if (kodeBarang.isEmpty()) {
            binding.etKodeBarang.error = "Kode barang wajib diisi"
            binding.etKodeBarang.requestFocus()
            return
        }

        if (namaBarang.isEmpty()) {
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

        if (daftarKategori.isEmpty() || daftarLokasi.isEmpty()) {
            Toast.makeText(
                this,
                "Data kategori atau lokasi belum tersedia",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val posisiKategori = binding.spinnerKategori.selectedItemPosition
        val posisiLokasi = binding.spinnerLokasi.selectedItemPosition

        if (posisiKategori !in daftarKategori.indices ||
            posisiLokasi !in daftarLokasi.indices
        ) {
            Toast.makeText(
                this,
                "Silakan pilih kategori dan lokasi",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val idKategori = daftarKategori[posisiKategori].idKategori
            .toString().toIntOrNull()

        val idLokasi = daftarLokasi[posisiLokasi].idLokasi
            .toString().toIntOrNull()

        if (idKategori == null || idLokasi == null) {
            Toast.makeText(
                this,
                "ID kategori atau lokasi tidak valid",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val kondisi = binding.spinnerKondisi.selectedItem.toString()

        binding.btnSimpan.isEnabled = false
        binding.btnSimpan.text = "Menyimpan..."
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val body = mapOf(
                    "kode_barang" to kodeBarang,
                    "id_kategori" to idKategori.toString(),
                    "id_lokasi" to idLokasi.toString(),
                    "nama_barang" to namaBarang,
                    "jumlah" to jumlahAngka.toString(),
                    "kondisi" to kondisi
                )

                val response = withContext(Dispatchers.IO) {
                    ApiConfig.getApiService().tambahBarang(body)
                }

                val responseBody = response.body()

                if (response.code() == 201 && responseBody?.status == true) {
                    Toast.makeText(
                        this@TambahBarangActivity,
                        "Barang berhasil disimpan",
                        Toast.LENGTH_SHORT
                    ).show()

                    setResult(RESULT_OK)
                    finish()
                } else {
                    val pesan = if (responseBody?.message != null) {
                        responseBody.message
                    } else {
                        try {
                            JSONObject(
                                response.errorBody()?.string() ?: "{}"
                            ).optString("message", response.message())
                        } catch (e: Exception) {
                            response.message()
                        }
                    }

                    Toast.makeText(
                        this@TambahBarangActivity,
                        "Gagal (${response.code()}): $pesan",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: SocketTimeoutException) {
                Toast.makeText(
                    this@TambahBarangActivity,
                    "Koneksi timeout, coba lagi",
                    Toast.LENGTH_LONG
                ).show()
            } catch (e: IOException) {
                Toast.makeText(
                    this@TambahBarangActivity,
                    "Tidak dapat terhubung ke server",
                    Toast.LENGTH_LONG
                ).show()
            } catch (e: HttpException) {
                Toast.makeText(
                    this@TambahBarangActivity,
                    "Terjadi kesalahan server: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } catch (e: Exception) {
                Toast.makeText(
                    this@TambahBarangActivity,
                    "Terjadi kesalahan: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                binding.btnSimpan.isEnabled = true
                binding.btnSimpan.text = "SIMPAN"
                binding.progressBar.visibility = View.GONE
            }
        }
    }
}