# Moneta Android Companion — mode aman

Aplikasi pendamping ini sengaja tidak lagi membaca notifikasi.

## Privasi dan izin
- Tidak mendaftarkan NotificationListenerService.
- Tidak meminta izin Notification Access, SMS, kontak, lokasi, atau Internet.
- AndroidManifest hanya mendeklarasikan activity utama.
- Tidak membaca saldo atau riwayat DANA/GoPay secara langsung.
- Tidak mengirim data ke server atau cloud.

## Cara mencatat transaksi
Gunakan fitur **Impor CSV** pada aplikasi web/PWA Moneta:
1. Buka aplikasi DANA atau layanan pembayaran terkait.
2. Gunakan fitur resmi yang tersedia untuk mengunduh/mengekspor riwayat transaksi.
3. Periksa file ekspor sebelum digunakan.
4. Buka Moneta, pilih Impor CSV, petakan kolom, periksa pratinjau, lalu konfirmasi transaksi yang benar.

Ketersediaan ekspor bergantung pada penyedia dan versi aplikasinya. Jika tidak tersedia, catat transaksi secara manual atau gunakan bukti transaksi yang diunduh dari aplikasi resmi.

## Batasan
Impor CSV bukan sinkronisasi real-time dan tidak membuktikan saldo terkini. Data yang diimpor harus diperiksa pengguna. Jangan pernah memasukkan PIN, password, OTP, atau kredensial e-wallet ke Moneta.

## Build
Proyek memerlukan Android SDK 35, Android Gradle Plugin 8.7.3, Gradle 8.9, dan Java 17.
