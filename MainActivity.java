package com.fourxboosted.unlockpro;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    private final String ff = "com.dts.freefireth";
    private final String ffmax = "com.dts.freefiremax";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 36, 24, 24);
        root.setBackgroundColor(0xFF090B10);

        TextView brand = new TextView(this);
        brand.setText("120 UNLOCK PRO\nMADE BY 4X BOOSTED");
        brand.setTextColor(0xFFFF334D);
        brand.setTextSize(27);
        brand.setGravity(Gravity.CENTER);
        brand.setPadding(0, 12, 0, 28);
        root.addView(brand);

        TextView desc = new TextView(this);
        desc.setText("FREE FIRE GAMING COMPANION\nSafe tips • Sensitivity presets • Game launcher");
        desc.setTextColor(0xFFFFFFFF);
        desc.setTextSize(15);
        desc.setGravity(Gravity.CENTER);
        root.addView(desc);

        addButton(root, "OPEN FREE FIRE", () -> launchGame(ff, "com.dts.freefireth"));
        addButton(root, "OPEN FREE FIRE MAX", () -> launchGame(ffmax, "com.dts.freefiremax"));
        addButton(root, "COPY SENSITIVITY PRESET", () -> {
            android.content.ClipboardManager cm = (android.content.ClipboardManager)getSystemService(CLIPBOARD_SERVICE);
            cm.setPrimaryClip(android.content.ClipData.newPlainText("Sensitivity", "General: 95\nRed Dot: 90\n2x Scope: 85\n4x Scope: 80\nSniper: 50\nFree Look: 75"));
            Toast.makeText(this, "Sensitivity preset copied", Toast.LENGTH_SHORT).show();
        });
        addButton(root, "DEVICE INFO", () -> {
            android.app.AlertDialog.Builder b = new android.app.AlertDialog.Builder(this);
            b.setTitle("Device information").setMessage("Android version: " + android.os.Build.VERSION.RELEASE +
                    "\nDevice: " + android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL +
                    "\nNote: 120 FPS depends on your phone and game support.")
                    .setPositiveButton("OK", null).show();
        });
        addButton(root, "CUSTOMER SUPPORT - WHATSAPP", () ->
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/94758088399"))));

        TextView note = new TextView(this);
        note.setText("\nBOOST TIPS\n• Close unused apps before playing.\n• Use a stable Wi-Fi/mobile connection.\n• Keep your phone cool.\n• Choose graphics/FPS options supported by your device.\n\n120 FPS cannot be forced if the device or game does not support it.");
        note.setTextColor(0xFFCDD2DC);
        note.setTextSize(14);
        note.setPadding(4, 22, 4, 0);
        root.addView(note);
        setContentView(root);
    }

    private void addButton(LinearLayout root, String label, Runnable action) {
        Button btn = new Button(this);
        btn.setText(label);
        btn.setTextColor(0xFFFFFFFF);
        btn.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFB5122B));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 12, 0, 0);
        root.addView(btn, p);
        btn.setOnClickListener(v -> action.run());
    }

    private void launchGame(String pkg, String storePkg) {
        PackageManager pm = getPackageManager();
        Intent launch = pm.getLaunchIntentForPackage(pkg);
        if (launch != null) startActivity(launch);
        else startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + storePkg)));
    }
}
