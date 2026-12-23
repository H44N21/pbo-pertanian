# PBO Pertanian

Tugas PBO2: memodelkan tabel dari jurnal pertanian ke dalam project Java (NetBeans) dengan database MySQL. Pola kodenya mengikuti project praktekpbo2 dari dosen (package `konfigdb` dengan class `crud`, JDBC, `PreparedStatement`, dan tampilan `JFrame`).

Nama  :   Muhammad Raihan 
NPM  : 2210010403

## Jurnal yang dipakai

Komparasi Kelayakan Usahatani Budidaya Mina Padi Kolam Dalam (Piscicultura in Oryza)
Farid Samsul Bahri, Dedi Djuliansah, dan Zulfikar Noormansyah.
Jurnal Ilmiah Mahasiswa AGROINFO GALUH, Volume 13, Nomor 1, Januari 2026, hlm. 180-196.

## Tabel jurnal yang dimodelkan

| Tabel di jurnal | Tabel di database | Isi |
|---|---|---|
| Tabel 1 | `padi` | luas panen, produksi, dan produktivitas padi sawah Kab. Tasikmalaya 2020-2024 |
| Tabel 2 | `ikan_nila` | produksi ikan nila Kab. Tasikmalaya 2020-2024 |
| Tabel 5 | `lahan_desa` | luas lahan usahatani perikanan per desa di Kec. Leuwisari 2023 |

Data dimasukkan sesuai angka yang tercetak di jurnal. Kolom "Jumlah" pada Tabel 5 tidak disimpan karena bisa dihitung dari kolom lain.

## Struktur project

- `src/konfigdb/crud.java`: koneksi ke MySQL dan operasi data (simpan dengan cek duplikat, ubah, dan hapus untuk tiap tabel).
- `src/frame/frameutama.java`: jendela utama dengan tombol menuju halaman padi.
- `src/frame/framepadi.java`: halaman data padi (tabel data, simpan, dan ubah).
- `src/Pbo_pertanian.java`: class utama (`main`) yang membuka jendela utama.
- `lib/mysql-connector-java-5.1.23-bin.jar`: driver JDBC MySQL (sudah disertakan).
- `pbo_pertanian.sql`: ekspor database.

## Fitur

- Tabel data padi tampil otomatis saat halaman dibuka.
- Klik satu baris pada tabel untuk mengisi kolom isian.
- Simpan data baru, dengan pengecekan kolom kosong dan tahun yang sudah ada (duplikat).
- Ubah data berdasarkan tahun.
- Pencarian data padi berdasarkan tahun, luas panen, atau produksi (menyaring tabel saat mengetik).
- Method hapus tersedia di `crud` (`hapusPadi`, `hapusIkan`, `hapusLahan`). Tombol hapus belum dibuat di jendela.
- Jendela (GUI) baru dibuat untuk tabel `padi`. Tabel `ikan_nila` dan `lahan_desa` baru tersedia di database dan di `crud`.

## Cara menjalankan

1. Nyalakan Apache dan MySQL di XAMPP.
2. Buka phpMyAdmin, buat database kosong bernama `pbo_pertanian`, lalu import file `pbo_pertanian.sql`.
3. Buka folder project ini di NetBeans (File > Open Project).
4. Driver MySQL sudah ada di folder `lib` dan terpasang otomatis. Kalau NetBeans menandai Libraries dengan tanda seru, klik kanan **Libraries > Add JAR/Folder...** lalu pilih `lib/mysql-connector-java-5.1.23-bin.jar`.
5. Jalankan `Pbo_pertanian.java` (klik kanan > Run File).

Pengaturan koneksi (di `crud.java`): database `pbo_pertanian`, user `root`, password kosong, port 3306.
