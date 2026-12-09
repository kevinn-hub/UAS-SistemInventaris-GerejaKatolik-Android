
<div align="center">

<img
src="screenshots/SS-Logo.png"
width="200"
height="200"
alt="Logo Kelompok Anomali"
>

  <h1>UAS PRAKTIKUM CLIENT-SERVER</h1>
  <h2>SISTEM INVENTARIS GEREJA KATOLIK</h2>

<h3>KELOMPOK ANOMALI</h3>
  <p>Aplikasi Android Berbasis REST API</p>
  <p>Tahun Akademik 2026/2027 Ganjil</p>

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
      <td>Pengembangan aplikasi Android dan integrasi REST API.</td>
    </tr>
    <tr>
      <td align="center">2</td>
      <td>Randy</td>
      <td>2511500038</td>
      <td>Pengembangan dan pengujian REST API.</td>
    </tr>
    <tr>
      <td align="center">3</td>
      <td>Melvyn</td>
      <td>2511500005</td>
      <td>Pengelolaan database dan relasi data.</td>
    </tr>
    <tr>
      <td align="center">4</td>
      <td>Peter</td>
      <td>2511500036</td>
      <td>Pengujian aplikasi, dokumentasi, dan README.</td>
    </tr>
  </tbody>
</table>

<hr>

<h2>2. DESKRIPSI PROJECT</h2>

<p>
  Sistem Inventaris Gereja Katolik merupakan aplikasi Android
  yang digunakan untuk membantu pengelolaan data inventaris
  barang gereja. Aplikasi dikembangkan menggunakan bahasa
  pemrograman Kotlin melalui Android Studio dan terhubung
  dengan REST API kelompok yang telah dikembangkan pada UTS.
</p>

<h3>2.1 Tujuan Aplikasi</h3>

<ul>
  <li>Mengelola data inventaris barang gereja.</li>
  <li>Mempermudah pencarian data barang.</li>
  <li>Menampilkan informasi kategori dan lokasi barang.</li>
  <li>Mempermudah proses penambahan, perubahan, dan penghapusan barang.</li>
  <li>Menghubungkan aplikasi Android dengan REST API menggunakan Retrofit.</li>
</ul>

<h3>2.2 Fitur Aplikasi</h3>

<ul>
  <li>Menampilkan seluruh data barang menggunakan RecyclerView.</li>
  <li>Mencari barang berdasarkan keyword.</li>
  <li>Menampilkan detail barang berdasarkan ID.</li>
  <li>Menambahkan data barang menggunakan POST.</li>
  <li>Mengubah data barang menggunakan PUT.</li>
  <li>Menghapus data barang menggunakan DELETE.</li>
  <li>Menampilkan kategori dan lokasi melalui Spinner.</li>
  <li>Menampilkan pesan berhasil dan gagal menggunakan Toast.</li>
  <li>Memperbarui daftar barang setelah proses CRUD berhasil.</li>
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
      <th>Respons Berhasil</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>GET</td>
      <td>barang.php</td>
      <td>Mengambil seluruh data barang.</td>
      <td>200 OK</td>
    </tr>
    <tr>
      <td>GET</td>
      <td>barang.php?search=keyword</td>
      <td>Mencari data barang.</td>
      <td>200 OK</td>
    </tr>
    <tr>
      <td>GET</td>
      <td>barang.php?id=1</td>
      <td>Mengambil detail barang berdasarkan ID.</td>
      <td>200 OK</td>
    </tr>
    <tr>
      <td>POST</td>
      <td>barang.php</td>
      <td>Menambahkan data barang.</td>
      <td>201 Created</td>
    </tr>
    <tr>
      <td>PUT</td>
      <td>barang.php?id=1</td>
      <td>Mengubah data barang berdasarkan ID.</td>
      <td>200 OK</td>
    </tr>
    <tr>
      <td>DELETE</td>
      <td>barang.php?id=1</td>
      <td>Menghapus data barang berdasarkan ID.</td>
      <td>200 OK</td>
    </tr>
  </tbody>
</table>

<h3>4.4 Format Respons JSON</h3>

<p>
  REST API menggunakan format respons JSON dengan tiga bagian
  utama, yaitu status, message, dan data.
</p>

<pre>
{
  "status": true,
  "message": "Data berhasil diambil",
  "data": []
}
</pre>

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
      <td>ID utama barang.</td>
    </tr>
    <tr>
      <td align="center">2</td>
      <td>kode_barang</td>
      <td>EditText</td>
      <td>Kode unik barang.</td>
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
      <td>Memilih kategori berdasarkan ID kategori.</td>
    </tr>
    <tr>
      <td align="center">5</td>
      <td>id_lokasi</td>
      <td>Spinner</td>
      <td>Memilih lokasi berdasarkan ID lokasi.</td>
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
      <td>Nama kategori yang diperoleh dari JOIN.</td>
    </tr>
    <tr>
      <td align="center">9</td>
      <td>nama_lokasi</td>
      <td>TextView</td>
      <td>Nama lokasi yang diperoleh dari JOIN.</td>
    </tr>
  </tbody>
</table>

<h3>5.1 Penggunaan Foreign Key</h3>

<p>
  Pada form tambah dan edit, pengguna memilih nama kategori
  dan lokasi melalui Spinner. Android mengirimkan ID kategori
  dan ID lokasi sebagai foreign key kepada REST API.
</p>

<p>
  Pada tampilan daftar dan detail barang, aplikasi menampilkan
  nama kategori dan nama lokasi yang diperoleh dari hasil JOIN
  REST API, bukan hanya menampilkan ID relasi.
</p>

<h3>5.2 Field POST dan PUT</h3>

<pre>
{
  "kode_barang": "BRG001",
  "id_kategori": "1",
  "id_lokasi": "1",
  "nama_barang": "Lilin Gereja",
  "jumlah": "10",
  "kondisi": "Baik"
}
</pre>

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
      <td>ViewBinding</td>
      <td>Mengakses komponen layout.</td>
    </tr>
    <tr>
      <td>Retrofit</td>
      <td>Komunikasi aplikasi dengan REST API.</td>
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
      <td>Coroutines</td>
      <td>Menjalankan proses asynchronous.</td>
    </tr>
    <tr>
      <td>Lifecycle KTX</td>
      <td>Mengelola coroutine berdasarkan lifecycle Activity.</td>
    </tr>
    <tr>
      <td>RecyclerView</td>
      <td>Menampilkan daftar barang.</td>
    </tr>
    <tr>
      <td>Material Components</td>
      <td>Komponen antarmuka aplikasi.</td>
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
  Dokumentasi berikut digunakan untuk menunjukkan hasil
  implementasi dan pengujian aplikasi Android terhadap
  REST API. Seluruh gambar disimpan pada folder
  <strong>screenshots/</strong> di repository Android.
</p>

<h3>7.1 Koneksi API</h3>

<p>
  Bukti aplikasi berhasil terhubung dengan REST API dan
  mengambil data barang melalui HTTP GET.
</p>

<div align="center">
  <img src="screenshots/01-koneksi.png" width="750" alt="Koneksi API">
</div>

<h3>7.2 Daftar Barang</h3>

<p>
  Tampilan daftar barang menggunakan RecyclerView.
  Setiap item menampilkan informasi barang, kode barang,
  kategori, lokasi, jumlah, dan kondisi.
</p>

<div align="center">
  <img src="screenshots/02-list.png" width="750" alt="Daftar Barang">
</div>

<h3>7.3 Search atau Detail Barang</h3>

<p>
  Bukti fitur pencarian barang atau pengambilan detail
  barang berdasarkan ID.
</p>

<div align="center">
  <img src="screenshots/03-search-atau-detail.png" width="750" alt="Search atau Detail Barang">
</div>

<h3>7.4 Form Tambah Barang</h3>

<p>
  Tampilan form tambah barang sebelum data dikirim ke REST API.
  Form menggunakan input barang serta pilihan kategori dan lokasi.
</p>

<div align="center">
  <img src="screenshots/04-form-tambah.png" width="750" alt="Form Tambah Barang">
</div>

<h3>7.5 POST Tambah Barang</h3>

<p>
  Bukti proses penambahan data barang menggunakan method POST.
  Respons berhasil yang diharapkan adalah HTTP 201 Created
  dan aplikasi menampilkan pesan berhasil.
</p>

<p><strong>Daftar barang setelah POST:</strong></p>

<div align="center">
  <img src="screenshots/05a-post-list.png" width="750" alt="Daftar Barang Setelah POST">
</div>

<p><strong>Logcat POST dengan respons HTTP 201:</strong></p>

<div align="center">
  <img src="screenshots/05b-post-logcat.png" width="750" alt="Logcat POST 201">
</div>

<h3>7.6 PUT Edit Barang</h3>

<p>
  Bukti proses perubahan data barang menggunakan method PUT.
  Form edit menampilkan ID dan data barang sebelumnya.
  Setelah berhasil, daftar barang diperbarui.
</p>

<p><strong>Daftar barang setelah PUT:</strong></p>

<div align="center">
  <img src="screenshots/06a-put-list.png" width="750" alt="Daftar Barang Setelah PUT">
</div>

<p><strong>Logcat PUT dengan respons HTTP 200:</strong></p>

<div align="center">
  <img src="screenshots/06b-put-logcat.png" width="750" alt="Logcat PUT 200">
</div>

<h3>7.7 DELETE Hapus Barang</h3>

<p>
  Bukti proses penghapusan data barang menggunakan method DELETE.
  Penghapusan dilakukan setelah pengguna menyetujui dialog konfirmasi.
</p>

<p><strong>Konfirmasi penghapusan barang:</strong></p>

<div align="center">
  <img src="screenshots/07a-delete-konfirmasi.png" width="750" alt="Konfirmasi Hapus Barang">
</div>

<p><strong>Daftar barang setelah DELETE:</strong></p>

<div align="center">
  <img src="screenshots/07b-delete-list.png" width="750" alt="Daftar Barang Setelah DELETE">
</div>

<p><strong>Logcat DELETE dengan respons HTTP 200:</strong></p>

<div align="center">
  <img src="screenshots/07c-delete-logcat.png" width="750" alt="Logcat DELETE 200">
</div>

<h3>7.8 Pengujian Kondisi Gagal</h3>

<p>
  Pengujian kondisi gagal dilakukan untuk memastikan aplikasi
  dapat menangani respons error dari REST API dan menampilkan
  pesan kesalahan kepada pengguna.
</p>

<p><strong>Form dengan kode barang duplikat:</strong></p>

<div align="center">
  <img src="screenshots/08a-form-kode-duplikat.png" width="750" alt="Form Kode Barang Duplikat">
</div>

<p><strong>Logcat dengan respons HTTP 409 Conflict:</strong></p>

<div align="center">
  <img src="screenshots/08b-logcat-409.png" width="750" alt="Logcat HTTP 409">
</div>

<p><strong>Toast pesan gagal pada aplikasi:</strong></p>

<div align="center">
  <img src="screenshots/08c-toast-gagal.png" width="750" alt="Toast Gagal">
</div>

<hr>

<h2>8. CARA MENJALANKAN APLIKASI</h2>

<ol>
  <li>Clone repository Android dari GitHub.</li>
  <li>Buka project menggunakan Android Studio.</li>
  <li>Jalankan Laragon.</li>
  <li>Aktifkan Apache dan MySQL.</li>
  <li>Pastikan database dan project REST API telah tersedia.</li>
  <li>Pastikan REST API berada pada folder web server Laragon.</li>
  <li>Pastikan REST API dapat diakses melalui browser.</li>
  <li>Periksa BASE_URL pada file ApiConfig.kt.</li>
  <li>Jalankan Android Emulator.</li>
  <li>Build dan jalankan aplikasi melalui Android Studio.</li>
</ol>

<h3>8.1 BASE_URL Android Emulator</h3>

<pre>
http://10.0.2.2/UTS-SistemInventaris-GerejaKatolik/api/
</pre>

<p>
  Alamat 10.0.2.2 digunakan oleh Android Emulator untuk
  mengakses localhost pada komputer.
</p>

<h3>8.2 BASE_URL Perangkat Fisik</h3>

<p>
  Apabila menggunakan perangkat Android fisik, BASE_URL
  harus menggunakan alamat IP LAN komputer yang menjalankan
  Apache dan REST API. Komputer dan perangkat Android harus
  terhubung ke jaringan yang sama.
</p>

<hr>

<h2>9. PENGUJIAN KONDISI GAGAL</h2>

<p>
  Pengujian kondisi gagal dilakukan untuk memastikan aplikasi
  mampu menangani respons kesalahan dari REST API. Pengujian
  ini juga memastikan pesan kesalahan dapat ditampilkan
  kepada pengguna melalui Toast.
</p>

<h3>9.1 Pengujian Kode Barang Duplikat</h3>

<p>
  Pengujian dilakukan dengan mencoba menambahkan barang
  menggunakan kode barang yang sudah terdaftar di database.
  Kode barang bersifat unik sehingga data dengan kode yang
  sama tidak boleh ditambahkan kembali.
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
      <th align="left">Endpoint</th>
      <td>barang.php</td>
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
    <tr>
      <th align="left">Kondisi Form</th>
      <td>Form tetap terbuka agar pengguna dapat memperbaiki data.</td>
    </tr>
  </tbody>
</table>

<h3>9.2 Langkah Pengujian</h3>

<ol>
  <li>Membuka aplikasi Sistem Inventaris Gereja Katolik.</li>
  <li>Membuka form tambah barang.</li>
  <li>Mengisi kode barang menggunakan kode yang sudah terdaftar.</li>
  <li>Mengisi field lainnya dengan data yang valid.</li>
  <li>Menekan tombol Simpan.</li>
  <li>Memeriksa respons HTTP melalui Logcat.</li>
  <li>Memastikan respons yang diterima adalah 409 Conflict.</li>
  <li>Memastikan aplikasi menampilkan pesan gagal melalui Toast.</li>
  <li>Memastikan form tidak tertutup ketika proses gagal.</li>
</ol>

<h3>9.3 Hasil Pengujian</h3>

<p>
  Hasil aktual pengujian dicatat berdasarkan respons REST API
  dan pesan yang benar-benar ditampilkan oleh aplikasi.
  Pengujian dinyatakan berhasil apabila kode barang duplikat
  ditolak oleh API, aplikasi menerima respons 409 Conflict,
  dan pesan kesalahan ditampilkan kepada pengguna.
</p>

<p>
  Bukti pengujian disertakan pada bagian 7.8.
</p>

<hr>

<h2>10. KESIMPULAN</h2>

<p>
  Aplikasi Sistem Inventaris Gereja Katolik merupakan implementasi
  client Android yang terhubung dengan REST API kelompok UTS.
  Aplikasi menerapkan operasi CRUD menggunakan Retrofit,
  Gson, Kotlin Coroutines, dan komponen Android lainnya.
</p>

<p>
  Fitur aplikasi meliputi pengambilan daftar barang, pencarian,
  detail barang, penambahan, perubahan, dan penghapusan data.
  Aplikasi juga menggunakan Spinner untuk pemilihan kategori
  dan lokasi berdasarkan foreign key.
</p>

<p>
  Melalui implementasi ini, mahasiswa menerapkan komunikasi
  antara aplikasi Android dan REST API serta penanganan
  respons HTTP dalam proses pengelolaan data.
</p>

<hr>

<div align="center">

<h3>UAS PRAKTIKUM CLIENT-SERVER</h3>
<strong>KELOMPOK ANOMALI</strong>
  <p>SISTEM INVENTARIS GEREJA KATOLIK</p>
  <p>2026/2027 GANJIL</p>

</div>
