<h1 align="center">UAS PDCS</h1>

<h2 align="center">SISTEM INVENTARIS GEREJA KATOLIK</h2>

<p align="center">
    <strong>KELOMPOK ANOMALI</strong>
</p>

<hr>

<h2>1. IDENTITAS KELOMPOK</h2>

<table border="1" cellpadding="8" cellspacing="0" width="100%">
    <tr>
        <th>No</th>
        <th>Nama Anggota</th>
        <th>NIM</th>
        <th>Tugas</th>
    </tr>
    <tr>
        <td>1</td>
        <td>Leonard Kevin Fernando</td>
        <td>2511500012</td>
        <td>[ISI TUGAS]</td>
    </tr>
    <tr>
        <td>2</td>
        <td>Randy</td>
        <td>2511500038</td>
        <td>[ISI TUGAS]</td>
    </tr>
    <tr>
        <td>3</td>
        <td>Melvyn</td>
        <td>2511500005</td>
        <td>[ISI TUGAS]</td>
    </tr>
    <tr>
        <td>4</td>
        <td>Peter</td>
        <td>2511500036</td>
        <td>[ISI TUGAS]</td>
    </tr>
</table>

<hr>

<h2>2. DESKRIPSI PROJECT</h2>

<p>
    Sistem Inventaris Gereja Katolik merupakan aplikasi Android
    yang digunakan untuk mengelola data inventaris barang gereja.
    Aplikasi ini dikembangkan menggunakan Kotlin dan terhubung
    dengan REST API kelompok hasil UTS.
</p>

<p>Fitur aplikasi meliputi:</p>

<ul>
    <li>Menampilkan daftar barang.</li>
    <li>Mencari data barang.</li>
    <li>Melihat detail barang.</li>
    <li>Menambahkan data barang.</li>
    <li>Mengubah data barang.</li>
    <li>Menghapus data barang.</li>
    <li>Memilih kategori dan lokasi barang.</li>
</ul>

<hr>

<h2>3. REPOSITORY PROJECT</h2>

<table border="1" cellpadding="8" cellspacing="0" width="100%">
    <tr>
        <th>No</th>
        <th>Repository</th>
        <th>Link</th>
    </tr>
    <tr>
        <td>1</td>
        <td>REST API</td>
        <td><a href="https://github.com/kevinn-hub/UTS-SistemInventaris-GerejaKatolik">Repository API</a></td>
    </tr>
    <tr>
        <td>2</td>
        <td>Android</td>
        <td><a href="https://github.com/kevinn-hub/UAS-SistemInventaris-GerejaKatolik-Android">Repository Android</a></td>
    </tr>
</table>

<hr>

<h2>4. ENDPOINT REST API</h2>

<p><strong>Base Endpoint:</strong></p>

<pre>
http://localhost/UTS-SistemInventaris-GerejaKatolik/api/
</pre>

<table border="1" cellpadding="8" cellspacing="0" width="100%">
    <tr>
        <th>No</th>
        <th>Endpoint</th>
        <th>Fungsi</th>
    </tr>
    <tr>
        <td>1</td>
        <td>barang.php</td>
        <td>Endpoint utama CRUD barang.</td>
    </tr>
    <tr>
        <td>2</td>
        <td>kategori_barang.php</td>
        <td>Mengambil data kategori barang.</td>
    </tr>
    <tr>
        <td>3</td>
        <td>lokasi.php</td>
        <td>Mengambil data lokasi barang.</td>
    </tr>
</table>

<h3>Operasi CRUD Barang</h3>

<table border="1" cellpadding="8" cellspacing="0" width="100%">
    <tr>
        <th>Method</th>
        <th>Endpoint</th>
        <th>Fungsi</th>
    </tr>
    <tr>
        <td>GET</td>
        <td>barang.php</td>
        <td>Menampilkan seluruh data barang.</td>
    </tr>
    <tr>
        <td>GET</td>
        <td>barang.php?search=keyword</td>
        <td>Mencari data barang.</td>
    </tr>
    <tr>
        <td>GET</td>
        <td>barang.php?id=1</td>
        <td>Menampilkan detail barang.</td>
    </tr>
    <tr>
        <td>POST</td>
        <td>barang.php</td>
        <td>Menambahkan data barang.</td>
    </tr>
    <tr>
        <td>PUT</td>
        <td>barang.php?id=1</td>
        <td>Mengubah data barang.</td>
    </tr>
    <tr>
        <td>DELETE</td>
        <td>barang.php?id=1</td>
        <td>Menghapus data barang.</td>
    </tr>
</table>

<hr>

<h2>5. MAPPING FIELD API KE ANDROID</h2>

<table border="1" cellpadding="8" cellspacing="0" width="100%">
    <tr>
        <th>No</th>
        <th>Field API</th>
        <th>Komponen Android</th>
        <th>Keterangan</th>
    </tr>
    <tr>
        <td>1</td>
        <td>id_barang</td>
        <td>Data ID</td>
        <td>ID barang.</td>
    </tr>
    <tr>
        <td>2</td>
        <td>kode_barang</td>
        <td>EditText</td>
        <td>Kode barang.</td>
    </tr>
    <tr>
        <td>3</td>
        <td>nama_barang</td>
        <td>EditText</td>
        <td>Nama barang.</td>
    </tr>
    <tr>
        <td>4</td>
        <td>id_kategori</td>
        <td>Spinner</td>
        <td>Pilihan kategori.</td>
    </tr>
    <tr>
        <td>5</td>
        <td>id_lokasi</td>
        <td>Spinner</td>
        <td>Pilihan lokasi.</td>
    </tr>
    <tr>
        <td>6</td>
        <td>jumlah</td>
        <td>EditText</td>
        <td>Jumlah barang.</td>
    </tr>
    <tr>
        <td>7</td>
        <td>kondisi</td>
        <td>Spinner / EditText</td>
        <td>Kondisi barang.</td>
    </tr>
    <tr>
        <td>8</td>
        <td>nama_kategori</td>
        <td>TextView</td>
        <td>Nama kategori hasil JOIN.</td>
    </tr>
    <tr>
        <td>9</td>
        <td>nama_lokasi</td>
        <td>TextView</td>
        <td>Nama lokasi hasil JOIN.</td>
    </tr>
</table>

<hr>

<h2>6. KONFIGURASI ANDROID</h2>

<p><strong>Package Name:</strong></p>

<pre>
com.anomali.sisteminventarisgerejakatolik
</pre>

<p><strong>BASE_URL Emulator:</strong></p>

<pre>
http://10.0.2.2/UTS-SistemInventaris-GerejaKatolik/api/
</pre>

<p><strong>Perangkat Pengujian:</strong></p>

<ul>
    <li>Android Studio Emulator.</li>
    <li>Pixel Emulator.</li>
    <li>API Level 33.</li>
</ul>

<p><strong>Teknologi yang Digunakan:</strong></p>

<ul>
    <li>Kotlin</li>
    <li>Android Studio</li>
    <li>Retrofit</li>
    <li>Gson</li>
    <li>OkHttp Logging Interceptor</li>
    <li>RecyclerView</li>
    <li>ViewBinding</li>
    <li>Coroutines</li>
    <li>REST API</li>
    <li>PHP dan MySQL</li>
</ul>

<hr>

<h2>7. DOKUMENTASI SCREENSHOT</h2>

<p>Screenshot pengujian aplikasi disimpan pada folder <strong>screenshot</strong>.</p>

<table border="1" cellpadding="8" cellspacing="0" width="100%">
    <tr>
        <th>No</th>
        <th>Nama File</th>
        <th>Keterangan</th>
    </tr>
    <tr>
        <td>1</td>
        <td>01-koneksi.png</td>
        <td>Bukti koneksi Android ke REST API.</td>
    </tr>
    <tr>
        <td>2</td>
        <td>02-list.png</td>
        <td>Tampilan daftar barang.</td>
    </tr>
    <tr>
        <td>3</td>
        <td>03-search-atau-detail.png</td>
        <td>Bukti pencarian atau detail barang.</td>
    </tr>
    <tr>
        <td>4</td>
        <td>04-form-tambah.png</td>
        <td>Form tambah barang.</td>
    </tr>
    <tr>
        <td>5</td>
        <td>05-post-201.png</td>
        <td>Bukti POST berhasil.</td>
    </tr>
    <tr>
        <td>6</td>
        <td>06-put-200.png</td>
        <td>Bukti PUT berhasil.</td>
    </tr>
    <tr>
        <td>7</td>
        <td>07-delete-200.png</td>
        <td>Bukti DELETE berhasil.</td>
    </tr>
    <tr>
        <td>8</td>
        <td>08-gagal.png</td>
        <td>Bukti pengujian kondisi gagal.</td>
    </tr>
</table>

<h3>7.1 Koneksi API</h3>


<h2>7. DOKUMENTASI SCREENSHOT</h2>

<p>
    Screenshot pengujian aplikasi disimpan pada folder
    <strong>screenshot</strong>.
</p>

<h3>7.1 Koneksi API</h3>

<p>Bukti koneksi aplikasi Android dengan REST API.</p>

<img src="./screenshot/01-koneksi.png" width="700" alt="Koneksi API">

<h3>7.2 Daftar Barang</h3>

<p>Tampilan daftar barang menggunakan RecyclerView.</p>

<img src="./screenshot/02-list.png" width="700" alt="Daftar Barang">

<h3>7.3 Search atau Detail</h3>

<p>Bukti fitur pencarian atau detail barang.</p>

<img src="./screenshot/03-search-atau-detail.png" width="700" alt="Search atau Detail">

<h3>7.4 Form Tambah Barang</h3>

<p>Tampilan form untuk menambahkan data barang.</p>

<img src="./screenshot/04-form-tambah.png" width="700" alt="Form Tambah Barang">

<h3>7.5 POST Tambah Barang</h3>

<p>Bukti data barang berhasil ditambahkan dan daftar barang diperbarui.</p>

<p><strong>Daftar barang setelah POST:</strong></p>

<img src="./screenshot/05a-post-list.png" width="700" alt="Daftar Barang Setelah POST">

<p><strong>Logcat POST dengan respons HTTP 201:</strong></p>

<img src="./screenshot/05b-post-logcat.png" width="700" alt="Logcat POST 201">

<h3>7.6 PUT Edit Barang</h3>

<p>Bukti data barang berhasil diperbarui.</p>

<p><strong>Daftar barang setelah PUT:</strong></p>

<img src="./screenshot/06a-put-list.png" width="700" alt="Daftar Barang Setelah PUT">

<p><strong>Logcat PUT dengan respons HTTP 200:</strong></p>

<img src="./screenshot/06b-put-logcat.png" width="700" alt="Logcat PUT 200">

<h3>7.7 DELETE Hapus Barang</h3>

<p>Bukti proses penghapusan data barang.</p>

<p><strong>Konfirmasi penghapusan barang:</strong></p>

<img src="./screenshot/07a-delete-konfirmasi.png" width="700" alt="Konfirmasi Hapus Barang">

<p><strong>Daftar barang setelah DELETE:</strong></p>

<img src="./screenshot/07b-delete-list.png" width="700" alt="Daftar Barang Setelah DELETE">

<p><strong>Logcat DELETE dengan respons HTTP 200:</strong></p>

<img src="./screenshot/07c-delete-logcat.png" width="700" alt="Logcat DELETE 200">

<h3>7.8 Pengujian Gagal</h3>

<p>
    Bukti pengujian kondisi gagal untuk memastikan aplikasi
    dapat menangani respons error dari REST API.
</p>

<img src="./screenshot/08-gagal.png" width="700" alt="Pengujian Gagal">

<hr>

<h2>8. CARA MENJALANKAN APLIKASI</h2>

<ol>
    <li>Clone repository Android dari GitHub.</li>
    <li>Buka project menggunakan Android Studio.</li>
    <li>Jalankan Laragon.</li>
    <li>Aktifkan Apache dan MySQL.</li>
    <li>Pastikan REST API dapat diakses.</li>
    <li>Pastikan BASE_URL pada ApiConfig.kt sudah sesuai.</li>
    <li>Jalankan Android Emulator.</li>
    <li>Jalankan aplikasi melalui Android Studio.</li>
</ol>

<hr>

<h2>9. PENGUJIAN KONDISI GAGAL</h2>

<p>
    Pengujian kondisi gagal dilakukan untuk memastikan aplikasi
    dapat menangani respons error dari REST API.
</p>

<p><strong>Kasus yang diuji:</strong></p>

<p>[ISI KASUS YANG BENAR-BENAR DIUJI]</p>

<p><strong>Hasil pengujian:</strong></p>

<p>[ISI HASIL PENGUJIAN DAN RESPONS APLIKASI]</p>

<hr>

<p align="center">
    <strong>UAS PRAKTIKUM CLIENT-SERVER</strong><br>
    KELOMPOK ANOMALI<br>
    SISTEM INVENTARIS GEREJA KATOLIK
</p>
