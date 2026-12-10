
<div align="center">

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
      <td>Tema, ERD, database, endpoint API, BASE_URL, demo koneksi, README.md, dan screenshot</td>
    </tr>
    <tr>
      <td align="center">4</td>
      <td>Peter</td>
      <td>2511500036</td>
      <td>Fitur GET (list, search, detail), Adapter, dan RecyclerView</td>
    </tr>
    <tr>
      <td align="center">2</td>
      <td>Randy</td>
      <td>2511500038</td>
      <td> Form POST, validasi input, dan demo HTTP 201/409/404.</td>
    </tr>
    <tr>
      <td align="center">3</td>
      <td>Melvyn</td>
      <td>2511500005</td>
      <td>Fitur PUT/DELETE, refresh data</td>
    </tr>
  </tbody>
</table>

<hr>

<h2>2. REPOSITORY REST API</h2>

<p>
  Aplikasi Android Sistem Inventaris Gereja Katolik menggunakan
  REST API dari repository kelompok UTS.
</p>

<table border="1" cellpadding="10" cellspacing="0" width="100%">
  <tbody>
    <tr>
      <th align="left">Repository REST API</th>
      <td>
        <a href="https://github.com/kevinn-hub/UTS-SistemInventaris-GerejaKatolik">
          UTS-SistemInventaris-GerejaKatolik
        </a>
      </td>
    </tr>
    <tr>
      <th align="left">Repository Android</th>
      <td>
        <a href="https://github.com/kevinn-hub/UAS-SistemInventaris-GerejaKatolik-Android">
          UAS-SistemInventaris-GerejaKatolik-Android
        </a>
      </td>
    </tr>
    <tr>
      <th align="left">Endpoint Utama</th>
      <td><code>api/barang.php</code></td>
    </tr>
    <tr>
      <th align="left">Endpoint Kategori</th>
      <td><code>api/kategori_barang.php</code></td>
    </tr>
    <tr>
      <th align="left">Endpoint Lokasi</th>
      <td><code>api/lokasi.php</code></td>
    </tr>
  </tbody>
</table>

<h3>Operasi Endpoint Utama</h3>

<table border="1" cellpadding="8" cellspacing="0" width="100%">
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
      <td><code>api/barang.php</code></td>
      <td>Menampilkan daftar barang.</td>
    </tr>
    <tr>
      <td>GET</td>
      <td><code>api/barang.php?search=keyword</code></td>
      <td>Mencari barang.</td>
    </tr>
    <tr>
      <td>GET</td>
      <td><code>api/barang.php?id=1</code></td>
      <td>Menampilkan detail barang.</td>
    </tr>
    <tr>
      <td>POST</td>
      <td><code>api/barang.php</code></td>
      <td>Menambahkan barang.</td>
    </tr>
    <tr>
      <td>PUT</td>
      <td><code>api/barang.php?id=1</code></td>
      <td>Mengubah barang.</td>
    </tr>
    <tr>
      <td>DELETE</td>
      <td><code>api/barang.php?id=1</code></td>
      <td>Menghapus barang.</td>
    </tr>
  </tbody>
</table>

<hr>

<h2>3. MAPPING FIELD API KE ANDROID</h2>

<table border="1" cellpadding="10" cellspacing="0" width="100%">
  <thead>
    <tr>
      <th>No</th>
      <th>Jenis Field</th>
      <th>Nama Field API</th>
      <th>Penggunaan di Android</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center">1</td>
      <td>Field Utama</td>
      <td><code>nama_barang</code></td>
      <td>Menampilkan dan mengisi nama barang.</td>
    </tr>
    <tr>
      <td align="center">2</td>
      <td>Field Unik</td>
      <td><code>kode_barang</code></td>
      <td>Kode unik setiap barang.</td>
    </tr>
    <tr>
      <td align="center">3</td>
      <td>Foreign Key (FK)</td>
      <td><code>id_kategori</code></td>
      <td>Spinner menampilkan nama kategori dan mengirim ID kategori.</td>
    </tr>
    <tr>
      <td align="center">4</td>
      <td>Foreign Key (FK)</td>
      <td><code>id_lokasi</code></td>
      <td>Spinner menampilkan nama lokasi dan mengirim ID lokasi.</td>
    </tr>
    <tr>
      <td align="center">5</td>
      <td>Field Tambahan</td>
      <td><code>jumlah</code></td>
      <td>Menyimpan jumlah barang.</td>
    </tr>
    <tr>
      <td align="center">6</td>
      <td>Field Tambahan</td>
      <td><code>kondisi</code></td>
      <td>Menyimpan kondisi barang.</td>
    </tr>
  </tbody>
</table>

<p>
  Pada Spinner, aplikasi menampilkan nama kategori dan nama lokasi
  kepada pengguna, tetapi mengirimkan ID kategori dan ID lokasi
  ke REST API. Pada daftar barang, nama kategori dan nama lokasi
  ditampilkan melalui hasil JOIN.
</p>

<hr>

<h2>4. BASE_URL DAN PERANGKAT PENGUJIAN</h2>

<h3>4.1 BASE_URL Android Emulator</h3>

<pre>
http://10.0.2.2/UTS-SistemInventaris-GerejaKatolik/api/
</pre>

<h3>4.2 Perangkat Pengujian</h3>

<ul>
  <li>Android Studio Emulator.</li>
  <li>Pixel Emulator.</li>
  <li>Android API Level 33.</li>
  <li>Server lokal menggunakan Laragon (Apache dan MySQL).</li>
</ul>

<p>
  Alamat <code>10.0.2.2</code> digunakan oleh Android Emulator
  untuk mengakses server lokal pada komputer.
</p>

<hr>

<h2>5. CARA MENJALANKAN APLIKASI</h2>

<ol>
  <li>Clone repository REST API dari GitHub.</li>
  <li>Letakkan folder REST API di dalam folder web server Laragon.</li>
  <li>Jalankan Laragon, kemudian aktifkan Apache dan MySQL.</li>
  <li>Pastikan database dan REST API sudah tersedia.</li>
  <li>Uji endpoint API melalui browser.</li>
  <li>Clone repository Android dari GitHub.</li>
  <li>Buka project Android menggunakan Android Studio.</li>
  <li>Pastikan BASE_URL pada ApiConfig.kt sudah sesuai.</li>
  <li>Jalankan Android Emulator.</li>
  <li>Jalankan aplikasi melalui Android Studio.</li>
</ol>

<hr>

<h2>6. DAFTAR SCREENSHOT PENGUJIAN</h2>

<p>
  Seluruh dokumentasi pengujian aplikasi disimpan di dalam
  folder <strong>screenshots/</strong> pada repository Android.
</p>

<ul>
  <li><strong>01-koneksi.png</strong> — Aplikasi berhasil terhubung ke server API.</li>
  <li><strong>02-list.png</strong> — Menampilkan daftar barang yang diambil dari API.</li>
  <li><strong>03-search.png</strong> — Menampilkan hasil pencarian barang berdasarkan keyword.</li>
  <li><strong>04-form-tambah.png</strong> — Menampilkan form untuk menambah data barang baru.</li>
  <li><strong>05a-post-201.png</strong> — Berhasil menambah data barang dengan kode respons HTTP 201.</li>
  <li><strong>05b-toast-201.png</strong> — Menampilkan notifikasi bahwa barang berhasil ditambahkan.</li>
  <li><strong>05c-list-setelah-refresh.png</strong> — Daftar barang sudah diperbarui setelah data baru ditambahkan.</li>
  <li><strong>06a-form-edit.png</strong> — Menampilkan form untuk mengubah data barang.</li>
  <li><strong>06b-put-200.png</strong> — Berhasil mengubah data barang dengan kode respons HTTP 200.</li>
  <li><strong>06c-toast-berhasil-diupdate.png</strong> — Menampilkan notifikasi bahwa barang berhasil diperbarui.</li>
  <li><strong>07a-dialog-konfirmasi-delete.png</strong> — Menampilkan dialog konfirmasi sebelum menghapus barang.</li>
  <li><strong>07b-delete-200.png</strong> — Berhasil menghapus data barang dengan kode respons HTTP 200.</li>
  <li><strong>07c-list-setelah-dihapus.png</strong> — Daftar barang sudah diperbarui setelah data dihapus.</li>
  <li><strong>08-gagal.png</strong> — Pengujian gagal menambah barang karena kode barang sudah terdaftar sehingga server mengembalikan respons HTTP 409 Conflict.</li>
</ul>

<hr>

<div align="center">

<h3>UAS PDCS ANDROID STUDIO</h3>
<strong>KELOMPOK ANOMALI</strong>
  <p>SISTEM INVENTARIS GEREJA KATOLIK</p>

</div>
