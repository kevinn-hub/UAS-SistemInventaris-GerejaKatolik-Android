package com.anomali.sisteminventarisgerejakatolik.model

import com.google.gson.annotations.SerializedName

data class LokasiResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String,

    @SerializedName("data")
    val data: List<Lokasi>
)

data class Lokasi(
    @SerializedName("id_lokasi")
    val idLokasi: String,

    @SerializedName("nama_lokasi")
    val namaLokasi: String
)
