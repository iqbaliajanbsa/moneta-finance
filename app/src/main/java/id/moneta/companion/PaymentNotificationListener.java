package id.moneta.companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.app.Notification;
import android.os.Bundle;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PaymentNotificationListener extends NotificationListenerService {
    // Only explicitly selected payment apps are observed. No notification is uploaded.
    private static final String[] ALLOWED = { "id.dana", "com.gojek.app" };
    private static final Pattern AMOUNT = Pattern.compile("(?i)(?:Rp\\s?)[0-9][0-9.,]*");

    @Override public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn == null || !allowed(sbn.getPackageName())) return;
        Notification n = sbn.getNotification();
        if (n == null || n.extras == null) return;
        Bundle extras = n.extras;
        String title = clean(extras.getCharSequence(Notification.EXTRA_TITLE));
        String text = clean(extras.getCharSequence(Notification.EXTRA_TEXT));
        String big = clean(extras.getCharSequence(Notification.EXTRA_BIG_TEXT));
        String detail = (text + " " + big).trim();
        if (title.isEmpty() && detail.isEmpty()) return;

        // Ignore obvious non-transaction notifications; uncertain entries remain for user review.
        String combined = (title + " " + detail).toLowerCase(Locale.ROOT);
        if (!(combined.contains("transaksi") || combined.contains("berhasil") ||
              combined.contains("pembayaran") || combined.contains("diterima") ||
              combined.contains("dibayar") || combined.contains("transfer") ||
              combined.contains("payment") || combined.contains("saldo"))) return;

        Matcher m = AMOUNT.matcher(title + " " + detail);
        String amount = m.find() ? m.group() : "Nominal tidak terbaca";
        save(sbn.getPackageName(), title, detail + " | " + amount, sbn.getPostTime());
    }

    private boolean allowed(String pkg) {
        for (String value : ALLOWED) if (value.equals(pkg)) return true;
        return false;
    }

    private String clean(CharSequence value) {
        return value == null ? "" : value.toString().trim();
    }

    private void save(String pkg, String title, String detail, long time) {
        try {
            SharedPreferences prefs = getSharedPreferences("moneta_local", MODE_PRIVATE);
            JSONArray old = new JSONArray(prefs.getString("events", "[]"));
            // Notification key prevents a single notification from being saved repeatedly.
            String key = pkg + ":" + title + ":" + detail + ":" + time;
            for (int i = 0; i < old.length(); i++) {
                if (key.equals(old.getJSONObject(i).optString("key"))) return;
            }
            JSONObject row = new JSONObject();
            row.put("key", key);
            row.put("app", pkg.equals("id.dana") ? "DANA" : "Gojek / kemungkinan GoPay");
            row.put("title", title);
            row.put("detail", detail);
            row.put("time", new SimpleDateFormat("dd MMM yyyy HH:mm", new Locale("id", "ID")).format(new Date(time)));
            old.put(row);
            JSONArray capped = new JSONArray();
            int start = Math.max(0, old.length() - 300);
            for (int i = start; i < old.length(); i++) capped.put(old.get(i));
            prefs.edit().putString("events", capped.toString()).apply();
        } catch (Exception ignored) { }
    }
}
