
package com.filko.autofactory;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText("FILKO AUTO FACTORY");
        title.setTextSize(24);

        Button start = new Button(this);
        start.setText("ЗАПУСТИТЬ ПАНЕЛЬ");

        Button permission = new Button(this);
        permission.setText("РАЗРЕШИТЬ ОТОБРАЖЕНИЕ ПОВЕРХ ОКОН");

        layout.addView(title);
        layout.addView(start);
        layout.addView(permission);

        setContentView(layout);

        permission.setOnClickListener(v -> {
            Intent intent = new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
        });

        start.setOnClickListener(v -> {
            if (Settings.canDrawOverlays(this)) {
                startService(new Intent(this, OverlayService.class));
            } else {
                permission.performClick();
            }
        });
    }
}
