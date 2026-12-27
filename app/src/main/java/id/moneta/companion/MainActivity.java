package id.moneta.companion;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_VERTICAL);
        root.setPadding(28, 32, 28, 32);
        root.setBackgroundColor(Color.rgb(245, 248, 246));

        TextView title = new TextView(this);
        title.setText("Moneta");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(8, 127, 91));
        root.addView(title);

        TextView message = new TextView(this);
        message.setText("Mode aman aktif\n\nAplikasi ini tidak membaca notifikasi, SMS, atau data dari DANA dan GoPay. Aplikasi ini juga tidak meminta izin akses notifikasi.\n\nUntuk mencatat transaksi, gunakan fitur Impor CSV di aplikasi Moneta. Unduh riwayat transaksi dari layanan pembayaran melalui fitur resmi yang tersedia, lalu periksa file sebelum mengimpornya.\n\nImpor CSV tidak memperbarui saldo e-wallet secara real-time. Periksa dan cocokkan transaksi secara manual.");
        message.setTextSize(16);
        message.setTextColor(Color.rgb(32, 51, 43));
        message.setPadding(0, 20, 0, 0);
        root.addView(message);

        setContentView(root);
    }
}
