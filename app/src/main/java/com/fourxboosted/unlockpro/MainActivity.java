package com.fourxboosted.unlockpro;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.content.pm.PackageManager;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 40, 25, 25);
        layout.setBackgroundColor(0xFF090B10);

        TextView title = new TextView(this);
        title.setText("120 UNLOCK PRO\nMADE BY 4X BOOSTED");
        title.setTextColor(0xFFFF334D);
        title.setTextSize(27);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("\nFREE FIRE GAMING COMPANION");
        subtitle.setTextColor(0xFFFFFFFF);
        subtitle.setTextSize(17);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        addButton(layout, "OPEN FREE FIRE",
            () -> openGame("com.dts.freefireth"));

        addButton(layout, "OPEN FREE FIRE MAX",
            () -> openGame("com.dts.freefiremax"));

        addButton(layout, "COPY SENSITIVITY PRESET", () -> {
            android.content.ClipboardManager clipboard =
                (android.content.ClipboardManager)
                getSystemService(CLIPBOARD_SERVICE);

            clipboard.setPrimaryClip(
                android.content.ClipData.newPlainText(
                    "Sensitivity",
                    "General: 95\nRed Dot: 90\n2x: 85\n4x: 80\nSniper: 50\nFree Look: 75"
                )
            );

            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        });

        addButton(layout, "CUSTOMER SUPPORT WHATSAPP", () -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://wa.me/94758088399"));
            startActivity(intent);
        });

        TextView info = new TextView(this);
        info.setText("\nBOOST TIPS\n\n" +
            "• Close unused apps.\n" +
            "• Keep your phone cool.\n" +
            "• Use a stable internet connection.\n" +
            "• Select FPS supported by your device.\n\n" +
            "120 FPS depends on device and game support.");
        info.setTextColor(0xFFFFFFFF);
        info.setTextSize(15);
        layout.addView(info);

        setContentView(layout);
    }

    private void addButton(LinearLayout layout,
                           String text, Runnable action) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(0xFFFFFFFF);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(0xFFB5122B));

        layout.addView(button);
        button.setOnClickListener(v -> action.run());
    }

    private void openGame(String packageName) {
        PackageManager pm = getPackageManager();
        Intent intent = pm.getLaunchIntentForPackage(packageName);

        if (intent != null) {
            startActivity(intent);
        } else {
            startActivity(new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://play.google.com/store/apps/details?id="
                    + packageName)));
        }
    }
}
