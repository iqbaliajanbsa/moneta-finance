(() => {
  const CURRENT_VERSION = '1.1.0';
  const RELEASE_API = 'https://api.github.com/repos/iqbaliajanbsa/moneta-finance/releases/latest';
  const RELEASES_PAGE = 'https://github.com/iqbaliajanbsa/moneta-finance/releases/latest';
  const link = document.querySelector('.update-menu-link');
  const status = document.getElementById('updateStatus');
  if (!link || !status) return;
  const compare = (a, b) => {
    const aa = String(a).replace(/^v/i, '').split('.').map(x => parseInt(x, 10) || 0);
    const bb = String(b).replace(/^v/i, '').split('.').map(x => parseInt(x, 10) || 0);
    for (let i = 0; i < Math.max(aa.length, bb.length); i++) {
      if ((aa[i] || 0) !== (bb[i] || 0)) return (aa[i] || 0) - (bb[i] || 0);
    }
    return 0;
  };
  link.href = RELEASES_PAGE;
  status.textContent = 'Memeriksa versi terbaru…';
  fetch(RELEASE_API, { headers: { Accept: 'application/vnd.github+json' }, cache: 'no-store' })
    .then(response => {
      if (response.status === 404) throw new Error('NO_RELEASE');
      if (!response.ok) throw new Error('CHECK_FAILED');
      return response.json();
    })
    .then(release => {
      const apk = (release.assets || []).find(asset => /\.apk$/i.test(asset.name));
      if (!apk) {
        status.textContent = 'Rilis ditemukan, APK belum tersedia.';
        return;
      }
      link.href = apk.browser_download_url;
      link.setAttribute('download', apk.name);
      if (compare(release.tag_name || release.name || '0', CURRENT_VERSION) > 0) {
        status.textContent = 'Versi ' + (release.tag_name || release.name) + ' tersedia · ketuk untuk unduh APK.';
        link.querySelector('strong').textContent = 'Perbarui sekarang';
      } else {
        status.textContent = 'Aplikasi sudah menggunakan versi terbaru (' + CURRENT_VERSION + ').';
      }
    })
    .catch(error => {
      status.textContent = error.message === 'NO_RELEASE'
        ? 'Belum ada APK rilis bertanda tangan. Pembaruan otomatis belum tersedia.'
        : 'Tidak dapat memeriksa versi. Ketuk untuk membuka halaman rilis.';
    });
})();