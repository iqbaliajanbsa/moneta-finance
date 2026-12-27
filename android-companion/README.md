# Moneta Android Companion (prototype)

Proyek Android native awal untuk menerima notifikasi transaksi secara lokal pada INFINIX.

## Status
- Listener Android memakai izin Notification Listener yang diaktifkan sendiri oleh pengguna.
- Filter awal hanya untuk paket DANA (`id.dana`) dan Gojek (`com.gojek.app`). GoPay mungkin tampil melalui aplikasi Gojek; identifikasi sumber harus diverifikasi di perangkat.
- Notifikasi yang cocok disimpan lokal di SharedPreferences, maksimum 300 entri.
- Entri belum otomatis menjadi transaksi Moneta. Ini sengaja: pengguna perlu memeriksa notifikasi, nominal, dan kategori.
- Tidak ada PIN, password, OTP, atau token yang diminta.
- Tidak ada pengiriman notifikasi ke server atau cloud.

## Batasan prototipe
Teks notifikasi berbeda menurut versi aplikasi, bahasa, dan pengaturan privasi Android. Nama merchant atau nominal mungkin tidak tersedia. Filter kata kunci dan nominal hanyalah pendeteksi awal, bukan bukti transaksi berhasil. Jangan gunakan notifikasi ini sebagai sumber saldo resmi. Sinkronisasi ke PWA Moneta memerlukan mekanisme impor lokal yang aman atau backend resmi yang disetujui pengguna.

## Build
Buka repository di Android Studio, pilih proyek Gradle root, lalu build modul `:app`. Proyek memerlukan Android SDK 35 dan Android Gradle Plugin 8.7.3.
