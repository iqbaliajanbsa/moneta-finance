package id.moneta.companion;

import android.app.Notification;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PaymentNotificationListener extends NotificationListenerService {
    // Filter sumber; izin Android tetap memiliki cakupan sistem yang lebih luas.
    private static final String[] ALLOWED = { "id.dana", "com.gojek.app" };
    private static final Pattern AMOUNT =
        Pattern.compile("(?i)(?:Rp\\s?)[0-9][0-9.,]*");
    private static final String STORE = "events_min";

    @Override public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn == null || !allowed(sbn.getPackageName())) return;
        Notification n = sbn.getNotification();
        if (n == null || n.extras == null) return;

        Bundle extras = n.extras;
        CharSequence titleValue = extras.getCharSequence(Notification.EXTRA_TITLE);
        CharSequence textValue = extras.getCharSequence(Notification.EXTRA_TEXT);
        CharSequence bigValue = extras.getCharSequence(Notification.EXTRA_BIG_TEXT);
        String title = titleValue == null ? "" : titleValue.toString();
        String text = textValue == null ? "" : textValue.toString();
        String big = bigValue == null ? "" : bigValue.toString();
        String combined = (title + " " + text + " " + big).toLowerCase(Locale.ROOT);

        if (!(combined.contains("transaksi") || combined.contains("berhasil") ||
              combined.contains("pembayaran") || combined.contains("diterima") ||
              combined.contains("dibayar") || combined.contains("transfer") ||
              combined.contains("payment"))) return;

        Matcher matcher = AMOUNT.matcher(title + " " + text + " " + big);
        if (!matcher.find()) return;

        // Jangan simpan teks notifikasi, nama merchant, atau isi lengkapnya.
        save(sbn.getPackageName(), matcher.group(), sbn.getPostTime());
    }

    private boolean allowed(String pkg) {
        for (String value : ALLOWED) if (value.equals(pkg)) return true;
        return false;
    }

    private void save(String pkg, String amount, long time) {
        try {
            SharedPreferences prefs = getSharedPreferences("moneta_local", MODE_PRIVATE);
            JSONArray old = new JSONArray(prefs.getString(STORE, "[]"));
            String source = pkg.equals("id.dana") ? "DANA" : "Gojek";
            String key = pkg + ":" + amount + ":" + time;

            for (int i = 0; i < old.length(); i++) {
                if (key.equals(old.getJSONObject(i).optString("key"))) return;
            }

            JSONObject row = new JSONObject();
            row.put("key", key);
            row.put("app", source);
            row.put("amount", amount);
            row.put("time", new SimpleDateFormat(
                "dd MMM yyyy HH:mm", new Locale("id", "ID")
            ).format(new Date(time)));

            JSONArray capped = new JSONArray();
            int start = Math.max(0, old.length() - 99);
            for (int i = start; i < old.length(); i++) capped.put(old.get(i));
            capped.put(row);
            prefs.edit().putString(STORE, capped.toString()).apply();
        } catch (Exception ignored) { }
    }
}
