<div align="center">

<div align="center">
  <img
    src="screenshot/SS-Logo.png"
    width="200"
    height="200"
    alt="Logo Kelompok Anomali"
    style="border-radius: 50%;"
  >
</div>

  <h1>UAS PDCS ANDROID STUDIO</h1>
  <h2>SISTEM INVENTARIS GEREJA KATOLIK</h2>

  <p><strong>KELOMPOK ANOMALI</strong></p>
  <p>Aplikasi Android Berbasis REST API</p>

</div>

<hr>

<h2>1. IDENTITAS KELOMPOK</h2>

<table border="1" cellpadding="10" cellspacing="0" width="100%">
  <thead>
    <tr>
      <th>No</th>
      <th>Nama Anggota</th>
      <th>NIM</th>
      <th>Pembagian Tugas</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center">1</td>
      <td>Leonard Kevin Fernando</td>
      <td>2511500012</td>
      <td>[ISI TUGAS]</td>
    </tr>
    <tr>
      <td align="center">2</td>
      <td>Randy</td>
      <td>2511500038</td>
      <td>[ISI TUGAS]</td>
    </tr>
    <tr>
      <td align="center">3</td>
      <td>Melvyn</td>
      <td>2511500005</td>
      <td>[ISI TUGAS]</td>
    </tr>
    <tr>
      <td align="center">4</td>
      <td>Peter</td>
      <td>2511500036</td>
      <td>[ISI TUGAS]</td>
    </tr>
  </tbody>
</table>

<hr>

<h2>2. DESKRIPSI PROJECT</h2>

<p>
  Sistem Inventaris Gereja Katolik merupakan aplikasi Android
  yang dikembangkan untuk membantu pengelolaan data inventaris
  barang gereja. Aplikasi ini dibuat menggunakan bahasa
  pemrograman Kotlin melalui Android Studio dan terhubung
  dengan REST API kelompok yang telah dikembangkan pada UTS.
</p>

<h3>Fitur Aplikasi</h3>

<ul>
  <li>Menampilkan seluruh data barang.</li>
  <li>Mencari data barang berdasarkan keyword.</li>
  <li>Melihat detail barang berdasarkan ID.</li>
  <li>Menambahkan data barang.</li>
  <li>Mengubah data barang.</li>
  <li>Menghapus data barang dengan konfirmasi.</li>
  <li>Mengambil data kategori dan lokasi untuk pilihan Spinner.</li>
</ul>

<hr>

<h2>3. REPOSITORY PROJECT</h2>

<table border="1" cellpadding="10" cellspacing="0" width="100%">
  <thead>
    <tr>
      <th>No</th>
      <th>Jenis Repository</th>
      <th>Link GitHub</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center">1</td>
      <td>REST API UTS</td>
      <td>
        <a href="https://github.com/kevinn-hub/UTS-SistemInventaris-GerejaKatolik">
          Repository REST API
        </a>
      </td>
    </tr>
    <tr>
      <td align="center">2</td>
      <td>Android UAS</td>
      <td>
        <a href="https://github.com/kevinn-hub/UAS-SistemInventaris-GerejaKatolik-Android">
          Repository Android
        </a>
      </td>
    </tr>
  </tbody>
</table>

<hr>

<h2>4. ENDPOINT REST API</h2>

<p>
  Aplikasi Android menggunakan REST API dari repository
  kelompok UTS sebagai sumber data.
</p>

<h3>4.1 Base Endpoint API</h3>

<pre>
http://localhost/UTS-SistemInventaris-GerejaKatolik/api/
</pre>

<h3>4.2 Daftar Endpoint</h3>

<table border="1" cellpadding="10" cellspacing="0" width="100%">
  <thead>
    <tr>
      <th>No</th>
      <th>File Endpoint</th>
      <th>Fungsi</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center">1</td>
      <td>barang.php</td>
      <td>Endpoint utama untuk operasi CRUD barang.</td>
    </tr>
    <tr>
      <td align="center">2</td>
      <td>kategori_barang.php</td>
      <td>Mengambil data kategori barang.</td>
    </tr>
    <tr>
      <td align="center">3</td>
      <td>lokasi.php</td>
      <td>Mengambil data lokasi barang.</td>
    </tr>
  </tbody>
</table>

<h3>4.3 Operasi CRUD Barang</h3>

<table border="1" cellpadding="10" cellspacing="0" width="100%">
  <thead>
    <tr>
      <th>Method</th>
      <th>Endpoint</th>
      <th>Fungsi</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>GET</td>
      <td><code>barang.php</code></td>
      <td>Mengambil seluruh data barang.</td>
    </tr>
    <tr>
      <td>GET</td>
      <td><code>barang.php?search=keyword</code></td>
      <td>Mencari data barang.</td>
    </tr>
    <tr>
      <td>GET</td>
      <td><code>barang.php?id=1</code></td>
      <td>Mengambil detail barang berdasarkan ID.</td>
    </tr>
    <tr>
      <td>POST</td>
      <td><code>barang.php</code></td>
      <td>Menambahkan data barang.</td>
    </tr>
    <tr>
      <td>PUT</td>
      <td><code>barang.php?id=1</code></td>
      <td>Mengubah data barang berdasarkan ID.</td>
    </tr>
    <tr>
      <td>DELETE</td>
      <td><code>barang.php?id=1</code></td>
      <td>Menghapus data barang berdasarkan ID.</td>
    </tr>
  </tbody>
</table>

<hr>

<h2>5. MAPPING FIELD API KE ANDROID</h2>

<p>
  Berikut pemetaan field REST API dengan komponen yang
  digunakan pada aplikasi Android.
</p>

<table border="1" cellpadding="10" cellspacing="0" width="100%">
  <thead>
    <tr>
      <th>No</th>
      <th>Field API</th>
      <th>Komponen Android</th>
      <th>Keterangan</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center">1</td>
      <td>id_barang</td>
      <td>Data ID</td>
      <td>ID barang.</td>
    </tr>
    <tr>
      <td align="center">2</td>
      <td>kode_barang</td>
      <td>EditText</td>
      <td>Kode barang.</td>
    </tr>
    <tr>
      <td align="center">3</td>
      <td>nama_barang</td>
      <td>EditText</td>
      <td>Nama barang.</td>
    </tr>
    <tr>
      <td align="center">4</td>
      <td>id_kategori</td>
      <td>Spinner</td>
      <td>Pilihan kategori barang.</td>
    </tr>
    <tr>
      <td align="center">5</td>
      <td>id_lokasi</td>
      <td>Spinner</td>
      <td>Pilihan lokasi barang.</td>
    </tr>
    <tr>
      <td align="center">6</td>
      <td>jumlah</td>
      <td>EditText</td>
      <td>Jumlah barang.</td>
    </tr>
    <tr>
      <td align="center">7</td>
      <td>kondisi</td>
      <td>Spinner / EditText</td>
      <td>Kondisi barang.</td>
    </tr>
    <tr>
      <td align="center">8</td>
      <td>nama_kategori</td>
      <td>TextView</td>
      <td>Nama kategori dari hasil JOIN.</td>
    </tr>
    <tr>
      <td align="center">9</td>
      <td>nama_lokasi</td>
      <td>TextView</td>
      <td>Nama lokasi dari hasil JOIN.</td>
    </tr>
  </tbody>
</table>

<hr>

<h2>6. KONFIGURASI DAN TEKNOLOGI ANDROID</h2>

<h3>6.1 Package Name</h3>

<pre>
com.anomali.sisteminventarisgerejakatolik
</pre>

<h3>6.2 BASE_URL Emulator</h3>

<pre>
http://10.0.2.2/UTS-SistemInventaris-GerejaKatolik/api/
</pre>

<h3>6.3 Perangkat Pengujian</h3>

<ul>
  <li>Android Studio Emulator.</li>
  <li>Pixel Emulator.</li>
  <li>Android API Level 33.</li>
</ul>

<h3>6.4 Teknologi yang Digunakan</h3>

<table border="1" cellpadding="10" cellspacing="0" width="100%">
  <thead>
    <tr>
      <th>Teknologi</th>
      <th>Kegunaan</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>Kotlin</td>
      <td>Bahasa pemrograman Android.</td>
    </tr>
    <tr>
      <td>Android Studio</td>
      <td>Lingkungan pengembangan aplikasi.</td>
    </tr>
    <tr>
      <td>Retrofit</td>
      <td>Komunikasi dengan REST API.</td>
    </tr>
    <tr>
      <td>Gson</td>
      <td>Konversi data JSON.</td>
    </tr>
    <tr>
      <td>OkHttp Logging Interceptor</td>
      <td>Melihat log komunikasi HTTP.</td>
    </tr>
    <tr>
      <td>RecyclerView</td>
      <td>Menampilkan daftar barang.</td>
    </tr>
    <tr>
      <td>ViewBinding</td>
      <td>Mengakses komponen layout.</td>
    </tr>
    <tr>
      <td>Coroutines</td>
      <td>Menjalankan proses asynchronous.</td>
    </tr>
    <tr>
      <td>PHP dan MySQL</td>
      <td>Backend dan database REST API.</td>
    </tr>
  </tbody>
</table>

<hr>

<h2>7. DOKUMENTASI SCREENSHOT PENGUJIAN</h2>

<p>
  Dokumentasi berikut memperlihatkan proses pengujian aplikasi
  Android terhadap REST API. Seluruh gambar disimpan di dalam
  folder <strong>screenshot</strong> pada repository Android.
</p>

<h3>7.1 Koneksi API</h3>

<p>
  Bukti aplikasi berhasil terhubung dengan REST API dan
  mengambil data barang.
</p>

<div align="center">
  <img src="./screenshot/01-koneksi.png" width="750" alt="Koneksi API">
</div>

<hr>

<h3>7.2 Daftar Barang</h3>

<p>
  Tampilan daftar barang yang dimuat menggunakan RecyclerView.
</p>

<div align="center">
  <img src="./screenshot/02-list.png" width="750" alt="Daftar Barang">
</div>

<hr>

<h3>7.3 Search atau Detail Barang</h3>

<p>
  Bukti fitur pencarian barang atau pengambilan detail
  barang berdasarkan ID.
</p>

<div align="center">
  <img src="./screenshot/03-search-atau-detail.png" width="750" alt="Search atau Detail Barang">
</div>

<hr>

<h3>7.4 Form Tambah Barang</h3>

<p>
  Tampilan form tambah barang sebelum data dikirim ke REST API.
</p>

<div align="center">
  <img src="./screenshot/04-form-tambah.png" width="750" alt="Form Tambah Barang">
</div>

<hr>

<h3>7.5 POST Tambah Barang</h3>

<p>
  Bukti proses penambahan data barang menggunakan method POST.
</p>

<p><strong>Daftar barang setelah POST:</strong></p>

<div align="center">
  <img src="./screenshot/05a-post-list.png" width="750" alt="Daftar Barang Setelah POST">
</div>

<p><strong>Logcat POST dengan respons HTTP 201:</strong></p>

<div align="center">
  <img src="./screenshot/05b-post-logcat.png" width="750" alt="Logcat POST 201">
</div>

<hr>

<h3>7.6 PUT Edit Barang</h3>

<p>
  Bukti proses perubahan data barang menggunakan method PUT.
</p>

<p><strong>Daftar barang setelah PUT:</strong></p>

<div align="center">
  <img src="./screenshot/06a-put-list.png" width="750" alt="Daftar Barang Setelah PUT">
</div>

<p><strong>Logcat PUT dengan respons HTTP 200:</strong></p>

<div align="center">
  <img src="./screenshot/06b-put-logcat.png" width="750" alt="Logcat PUT 200">
</div>

<hr>

<h3>7.7 DELETE Hapus Barang</h3>

<p>
  Bukti proses penghapusan data barang menggunakan method DELETE.
</p>

<p><strong>Konfirmasi penghapusan barang:</strong></p>

<div align="center">
  <img src="./screenshot/07a-delete-konfirmasi.png" width="750" alt="Konfirmasi Hapus Barang">
</div>

<p><strong>Daftar barang setelah DELETE:</strong></p>

<div align="center">
  <img src="./screenshot/07b-delete-list.png" width="750" alt="Daftar Barang Setelah DELETE">
</div>

<p><strong>Logcat DELETE dengan respons HTTP 200:</strong></p>

<div align="center">
  <img src="./screenshot/07c-delete-logcat.png" width="750" alt="Logcat DELETE 200">
</div>

<hr>

<h3>7.8 Pengujian Kondisi Gagal</h3>

<p>
  Bukti pengujian kondisi gagal untuk memastikan aplikasi
  dapat menangani respons error dari REST API.
</p>

<div align="center">
  <img src="./screenshot/08-gagal.png" width="750" alt="Pengujian Kondisi Gagal">
</div>

<hr>

<h2>8. CARA MENJALANKAN APLIKASI</h2>

<ol>
  <li>Clone repository Android dari GitHub.</li>
  <li>Buka project menggunakan Android Studio.</li>
  <li>Jalankan Laragon.</li>
  <li>Aktifkan Apache dan MySQL.</li>
  <li>Pastikan project REST API berada di folder web server Laragon.</li>
  <li>Pastikan REST API dapat diakses melalui browser.</li>
  <li>Periksa BASE_URL pada file ApiConfig.kt.</li>
  <li>Jalankan Android Emulator.</li>
  <li>Jalankan aplikasi melalui Android Studio.</li>
</ol>

<h3>BASE_URL untuk Android Emulator</h3>

<pre>
http://10.0.2.2/UTS-SistemInventaris-GerejaKatolik/api/
</pre>

<hr>

<h2>9. PENGUJIAN KONDISI GAGAL</h2>

<p>
  Pengujian kondisi gagal dilakukan untuk memastikan aplikasi
  dapat menangani kesalahan ketika data dikirim ke REST API.
</p>

<h3>9.1 Pengujian Kode Barang Duplikat</h3>

<p>
  Pengujian dilakukan dengan mencoba menambahkan barang
  menggunakan kode barang yang sudah terdaftar di database.
</p>

<table border="1" cellpadding="10" cellspacing="0" width="100%">
  <tbody>
    <tr>
      <th align="left">Skenario</th>
      <td>Menambahkan barang dengan kode barang duplikat.</td>
    </tr>
    <tr>
      <th align="left">Method</th>
      <td>POST</td>
    </tr>
    <tr>
      <th align="left">Respons HTTP yang Diharapkan</th>
      <td>409 Conflict</td>
    </tr>
    <tr>
      <th align="left">Hasil yang Diharapkan</th>
      <td>Data gagal ditambahkan karena kode barang sudah digunakan.</td>
    </tr>
    <tr>
      <th align="left">Penanganan Android</th>
      <td>Aplikasi menampilkan pesan kesalahan melalui Toast.</td>
    </tr>
  </tbody>
</table>

<p>
  Setelah pengujian dilakukan, dokumentasikan respons HTTP
  dan pesan kesalahan yang benar-benar ditampilkan aplikasi.
</p>

<p>
  Bukti pengujian dapat dilihat pada bagian 7.8.
</p>

<hr>

<div align="center">

<h3>UAS PDCS ANDROID STUDIO</h3>
<strong>KELOMPOK ANOMALI</strong>
  <p>SISTEM INVENTARIS GEREJA KATOLIK</p>

</div>
