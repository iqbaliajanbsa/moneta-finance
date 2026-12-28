# Moneta AI Worker (Cloudflare)

Worker ini menjadi perantara aman antara aplikasi Moneta dan API AI. API key tidak boleh ditaruh di `app.js`, `ai-config.js`, atau file frontend.

## Persiapan
1. Dengan bantuan orang tua/wali, buat dan kelola akun Cloudflare serta akun penyedia AI bila diperlukan. Periksa ketentuan usia, biaya, dan batas penggunaan sebelum mengaktifkan layanan.
2. Pasang Wrangler dan jalankan `wrangler login` dari komputer.
3. Dari folder `cloudflare-worker`, deploy dengan `npx wrangler deploy`.
4. Simpan API key sebagai secret Worker, bukan file: `npx wrangler secret put OPENAI_API_KEY`.
5. Opsional: atur model melalui Worker variable `OPENAI_MODEL`. Default saat ini `gpt-4o-mini`.
6. Salin URL Worker hasil deploy ke `ai-config.js` pada baris `window.MONETA_AI_ENDPOINT`.
7. Commit perubahan konfigurasi tersebut pada branch fitur, lalu uji dari website.

## Privasi dan batasan
- Aplikasi mengirim pesan chat, riwayat percakapan sesi, serta ringkasan agregat (total pemasukan/pengeluaran, kategori, dan jumlah transaksi) ke Worker dan penyedia AI.
- Daftar transaksi lengkap, nama dompet, nomor rekening, PIN, dan kredensial tidak dikirim oleh integrasi ini.
- Jangan memasukkan data rahasia ke chat.
- CORS dibatasi ke domain GitHub Pages Moneta.
- Worker memberi batas panjang pesan dan jumlah riwayat, tetapi belum memiliki autentikasi pengguna atau kuota per pengguna. Untuk penggunaan publik, tambahkan rate limiting/Turnstile sebelum dibuka luas.
- Fitur catat transaksi tetap diproses lokal dan tidak dikirim sebagai instruksi untuk melakukan transaksi bank.
