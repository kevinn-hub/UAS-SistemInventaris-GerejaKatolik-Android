package com.anomali.sisteminventarisgerejakatolik.api

import com.anomali.sisteminventarisgerejakatolik.model.BarangDetailResponse
import com.anomali.sisteminventarisgerejakatolik.model.BarangPostResponse
import com.anomali.sisteminventarisgerejakatolik.model.BarangResponse
import com.anomali.sisteminventarisgerejakatolik.model.KategoriResponse
import com.anomali.sisteminventarisgerejakatolik.model.LokasiResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ApiInterface {

    @GET("barang.php")
    suspend fun getBarang(): Response<BarangResponse>

    @GET("barang.php")
    suspend fun searchBarang(
        @Query("search") search: String
    ): Response<BarangResponse>

    @GET("barang.php")
    suspend fun getBarangById(
        @Query("id") id: String
    ): Response<BarangDetailResponse>

    @POST("barang.php")
    suspend fun tambahBarang(
        @Body data: Map<String, String>
    ): Response<BarangPostResponse>

    @PUT("barang.php")
    suspend fun editBarang(
        @Query("id") id: String,
        @Body data: Map<String, String>
    ): Response<BarangPostResponse>

    @DELETE("barang.php")
    suspend fun hapusBarang(
        @Query("id") id: String
    ): Response<BarangPostResponse>

    @GET("kategori_barang.php")
    suspend fun getDaftarKategori(): Response<KategoriResponse>

    @GET("lokasi.php")
    suspend fun getDaftarLokasi(): Response<LokasiResponse>
}
