# Moneta AI Worker (Cloudflare)

Worker ini menjadi backend perantara agar kunci API tidak ditanam di website atau APK.

## Prasyarat
- Akun Cloudflare dan akun API AI harus dikelola orang tua/wali atau orang dewasa tepercaya.
- API AI dapat menimbulkan biaya. Periksa harga, tetapkan batas penggunaan/budget, dan aktifkan notifikasi sebelum dipakai.
- Jangan mengirim PIN, OTP, kata sandi, nomor rekening lengkap, atau data rahasia ke chat.

## Deploy oleh pengelola dewasa
1. Masuk ke Cloudflare Dashboard → Workers & Pages → Create → Worker.
2. Buat Worker bernama, misalnya `moneta-ai`, lalu tempel isi `backend/worker.js`.
3. Pada Settings → Variables and Secrets, tambahkan secret bernama `OPENAI_API_KEY`. Masukkan kunci API di dashboard Cloudflare saja; jangan commit atau mengirimnya lewat chat.
4. Deploy. Salin URL Worker yang berakhiran `.workers.dev`.
5. Isi URL tersebut ke `ai-config.js` pada website dan `app/src/main/assets/www/ai-config.js` pada APK. Kedua file harus memakai URL yang sama.
6. Uji dari website dan APK. Jangan rilis APK sebelum kedua target diuji.

## Keamanan dan batasan
- CORS hanya menerima origin GitHub Pages Moneta dan Android WebView asset origin.
- Pesan dibatasi 2.000 karakter; riwayat dibatasi 10 pesan; jawaban dibatasi 700 token.
- Worker tidak menyimpan percakapan; permintaan API memakai `store: false`.
- Ini bukan sistem autentikasi. CORS bukan pengganti autentikasi dan endpoint dapat disalahgunakan oleh klien non-browser. Sebelum penggunaan publik, pengelola perlu menambahkan Cloudflare rate limiting/WAF dan memantau biaya.
- Jangan masukkan data keuangan yang sangat sensitif. Aplikasi hanya mengirim ringkasan agregat dan isi pesan.
