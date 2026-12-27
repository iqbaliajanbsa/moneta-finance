# Moneta Finance V2

Aplikasi pencatatan keuangan pribadi berbasis PWA.

## Fitur saat ini
- Dashboard saldo, pemasukan, dan pengeluaran.
- Catat transaksi pemasukan/pengeluaran, kategori, tanggal, dompet, dan catatan.
- Dompet manual dengan saldo awal dan saldo berjalan.
- Impor mutasi CSV generik dengan pemetaan kolom, pratinjau, dan pemeriksaan duplikat.
- Anggaran bulanan dan laporan pengeluaran per kategori.
- Pencarian dan filter riwayat transaksi.
- Ekspor CSV serta backup/pemulihan JSON.
- Alur pilih foto struk dan konfirmasi transaksi secara manual.
- Asisten ringkasan lokal berbasis aturan (belum menggunakan model AI generatif).

## Penyimpanan dan privasi
Data disimpan di localStorage browser pada perangkat ini. Data tidak otomatis tersinkron ke cloud atau antarperangkat. Buat backup JSON secara berkala. Backup versi lama berupa array transaksi tetap dapat dipulihkan.

## Batasan yang diketahui
- OCR/ekstraksi otomatis dari foto struk belum diintegrasikan.
- Foto struk tidak disimpan permanen pada versi ini.
- Moneta Assistant belum terhubung ke layanan AI eksternal.
- Impor CSV bergantung pada format file penyedia; format PDF/Excel dan variasi kolom yang tidak dikenali perlu dikonversi atau dipetakan terlebih dahulu. Periksa pratinjau sebelum konfirmasi.
- Impor CSV tidak membuat koneksi otomatis ke DANA, GoPay, OVO, atau bank.
- Data dompet dan transaksi bersifat lokal pada browser.

## Menjalankan
Aktifkan GitHub Pages melalui Settings > Pages > Deploy from a branch. Pilih branch pengembangan atau branch utama sesuai proses rilis. Buka URL HTTPS GitHub Pages melalui browser Android, lalu tambahkan ke layar utama jika diinginkan.
