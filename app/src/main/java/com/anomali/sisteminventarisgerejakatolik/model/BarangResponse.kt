package com.anomali.sisteminventarisgerejakatolik.model

import com.google.gson.annotations.SerializedName

data class BarangResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String,

    @SerializedName("data")
    val data: List<Barang>
)

data class Barang(
    @SerializedName("id_barang")
    val idBarang: String,

    @SerializedName("kode_barang")
    val kodeBarang: String,

    @SerializedName("id_kategori")
    val idKategori: String,

    @SerializedName("id_lokasi")
    val idLokasi: String,

    @SerializedName("nama_barang")
    val namaBarang: String,

    @SerializedName("jumlah")
    val jumlah: String,

    @SerializedName("kondisi")
    val kondisi: String,

    @SerializedName("nama_kategori")
    val namaKategori: String? = null,

    @SerializedName("nama_lokasi")
    val namaLokasi: String? = null
)

// Untuk GET by ID: data = object tunggal, bukan list
data class BarangDetailResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("data")
    val data: Barang? = null
)

// Untuk POST: data berisi informasi hasil penyimpanan
data class BarangPostResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("data")
    val data: PostId? = null
)

data class PostId(
    @SerializedName("id_barang")
    val idBarang: String? = null
)
