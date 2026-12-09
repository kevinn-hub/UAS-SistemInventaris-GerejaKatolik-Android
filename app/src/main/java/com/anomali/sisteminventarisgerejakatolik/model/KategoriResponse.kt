package com.anomali.sisteminventarisgerejakatolik.model

import com.google.gson.annotations.SerializedName

data class KategoriResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String,

    @SerializedName("data")
    val data: List<Kategori>
)

data class Kategori(
    @SerializedName("id_kategori")
    val idKategori: String,

    @SerializedName("nama_kategori")
    val namaKategori: String
)
