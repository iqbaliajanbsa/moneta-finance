package id.moneta.companion;

import android.app.Activity;
import android.content.Intent;
import android.provider.Settings;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends Activity {
    private LinearLayout list;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 32, 24, 24);
        root.setBackgroundColor(0xFFF5F8F6);

        TextView title = new TextView(this);
        title.setText("Moneta Companion");
        title.setTextSize(26);
        title.setTextColor(0xFF087F5B);
        root.addView(title);

        TextView intro = new TextView(this);
        intro.setText("Catat notifikasi transaksi pembayaran di perangkat ini. Data disimpan lokal dan perlu diperiksa sebelum dimasukkan ke Moneta Finance.");
        intro.setTextSize(15);
        intro.setPadding(0, 12, 0, 16);
        root.addView(intro);

        status = new TextView(this);
        status.setTextSize(14);
        root.addView(status);

        Button permission = new Button(this);
        permission.setText("Atur izin akses notifikasi");
        permission.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)));
        root.addView(permission);

        Button refresh = new Button(this);
        refresh.setText("Muat ulang riwayat");
        refresh.setOnClickListener(v -> render());
        root.addView(refresh);

        ScrollView scroll = new ScrollView(this);
        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(list);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
        render();
    }

    @Override protected void onResume() { super.onResume(); render(); }

    private void render() {
        if (status == null || list == null) return;
        status.setText("Penerimaan notifikasi: aktifkan izin Android di atas. Sumber yang dipantau: DANA dan Gojek/GoPay jika notifikasinya tersedia.");
        list.removeAllViews();
        try {
            JSONArray rows = new JSONArray(getSharedPreferences("moneta_local", MODE_PRIVATE).getString("events", "[]"));
            if (rows.length() == 0) {
                addText("Belum ada notifikasi transaksi yang tersimpan.");
                return;
            }
            for (int i = rows.length() - 1; i >= 0; i--) {
                JSONObject item = rows.getJSONObject(i);
                addText(item.optString("app") + "\n" + item.optString("title") + "\n" + item.optString("detail") + "\n" + item.optString("time") + "\nStatus: Perlu diperiksa");
            }
        } catch (Exception e) { addText("Riwayat lokal belum dapat dibaca."); }
    }

    private void addText(String value) {
        TextView row = new TextView(this);
        row.setText(value);
        row.setTextSize(14);
        row.setTextColor(0xFF20332B);
        row.setPadding(14, 16, 14, 16);
        row.setBackgroundColor(0xFFFFFFFF);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 8, 0, 8);
        list.addView(row, p);
    }
}
