const corsHeaders = {
  "Access-Control-Allow-Origin": "https://iqbaliajanbsa.github.io",
  "Access-Control-Allow-Methods": "POST, OPTIONS",
  "Access-Control-Allow-Headers": "Content-Type",
  "Vary": "Origin"
};

function json(data, status = 200, origin = "") {
  const headers = new Headers({ "Content-Type": "application/json; charset=utf-8", ...corsHeaders });
  if (origin && origin !== "https://iqbaliajanbsa.github.io") headers.set("Access-Control-Allow-Origin", "null");
  return new Response(JSON.stringify(data), { status, headers });
}
function cleanHistory(value) {
  if (!Array.isArray(value)) return [];
  return value.slice(-10).filter(x => x && ["user", "assistant"].includes(x.role) && typeof x.content === "string")
    .map(x => ({ role: x.role, content: x.content.slice(0, 1800) }));
}
function cleanSummary(value) {
  const s = value && typeof value === "object" ? value : {};
  const n = x => Number.isFinite(Number(x)) ? Math.max(0, Math.min(Number(x), 1e12)) : 0;
  return {
    currency: "IDR",
    overall: { income: n(s.overall?.income), expense: n(s.overall?.expense), net: n(s.overall?.net) },
    thisMonth: { month: String(s.thisMonth?.month || "").slice(0, 7), income: n(s.thisMonth?.income), expense: n(s.thisMonth?.expense), net: n(s.thisMonth?.net), budget: s.thisMonth?.budget == null ? null : n(s.thisMonth.budget) },
    expenseByCategory: Array.isArray(s.expenseByCategory) ? s.expenseByCategory.slice(0, 10).map(x => ({ category: String(x.category || "Lainnya").slice(0, 50), amount: n(x.amount) })) : [],
    walletCount: n(s.walletCount), transactionCount: n(s.transactionCount)
  };
}
export default {
  async fetch(request, env) {
    const origin = request.headers.get("Origin") || "";
    if (request.method === "OPTIONS") return new Response(null, { status: 204, headers: { ...corsHeaders, "Access-Control-Max-Age": "86400" } });
    if (origin && origin !== "https://iqbaliajanbsa.github.io") return json({ error: "Origin tidak diizinkan." }, 403, origin);
    if (request.method !== "POST") return json({ error: "Gunakan POST." }, 405, origin);
    if (!env.OPENAI_API_KEY) return json({ error: "API key belum dipasang di Worker." }, 503, origin);
    let body;
    try { body = await request.json(); } catch { return json({ error: "Format permintaan tidak valid." }, 400, origin); }
    const message = typeof body.message === "string" ? body.message.trim().slice(0, 1800) : "";
    if (!message) return json({ error: "Pesan tidak boleh kosong." }, 400, origin);
    const summary = cleanSummary(body.financeSummary);
    const history = cleanHistory(body.history);
    const system = [
      "Kamu adalah Moneta AI, asisten edukasi keuangan berbahasa Indonesia yang ramah, jelas, dan tidak menghakimi.",
      "Bantu menjelaskan anggaran, kebiasaan menabung, konsep keuangan, dan risiko investasi secara umum. Jangan menjanjikan keuntungan atau memberi rekomendasi investasi personal maupun menyuruh pengguna membeli/menjual aset tertentu.",
      "Gunakan ringkasan keuangan aplikasi hanya untuk menjawab pertanyaan yang relevan. Jangan mengarang data yang tidak tersedia. Sebutkan bila data terbatas.",
      "Jangan meminta PIN, kata sandi, OTP, nomor rekening, atau data identitas. Jangan mengklaim dapat mengakses rekening/bank atau melakukan transfer.",
      "Jawab ringkas dan terstruktur. Mata uang adalah rupiah (IDR). Ringkasan berikut berasal dari catatan lokal pengguna dan dapat tidak lengkap: " + JSON.stringify(summary)
    ].join("\n");
    const messages = [{ role: "system", content: system }, ...history, { role: "user", content: message }];
    try {
      const upstream = await fetch("https://api.openai.com/v1/chat/completions", {
        method: "POST",
        headers: { "Authorization": "Bearer " + env.OPENAI_API_KEY, "Content-Type": "application/json" },
        body: JSON.stringify({ model: env.OPENAI_MODEL || "gpt-4o-mini", messages, temperature: 0.5, max_tokens: 650 })
      });
      const result = await upstream.json();
      if (!upstream.ok) return json({ error: "Penyedia AI menolak permintaan. Periksa konfigurasi Worker." }, 502, origin);
      const reply = result.choices?.[0]?.message?.content;
      if (typeof reply !== "string" || !reply.trim()) return json({ error: "Jawaban AI kosong." }, 502, origin);
      return json({ reply: reply.trim() }, 200, origin);
    } catch {
      return json({ error: "Worker gagal menghubungi layanan AI." }, 502, origin);
    }
  }
};
