package com.filko.autofactory;

import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final int CAPTURE_REQUEST = 1001;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText("FILKO AUTO FACTORY");
        title.setTextSize(24);

        status = new TextView(this);
        status.setText("Статус: ожидание");

        Button overlay = new Button(this);
        overlay.setText("ЗАПУСТИТЬ ПЛАВАЮЩУЮ ПАНЕЛЬ");

        Button capture = new Button(this);
        capture.setText("РАЗРЕШИТЬ ЗАХВАТ ЭКРАНА");

        layout.addView(title);
        layout.addView(status);
        layout.addView(overlay);
        layout.addView(capture);

        setContentView(layout);

        overlay.setOnClickListener(v -> {
            if (android.provider.Settings.canDrawOverlays(this)) {
                startService(new Intent(this, OverlayService.class));
            } else {
                Intent permission = new Intent(
                    android.provider.Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    android.net.Uri.parse("package:" + getPackageName())
                );
                startActivity(permission);
            }
        });

        capture.setOnClickListener(v -> {
            MediaProjectionManager manager =
                (MediaProjectionManager) getSystemService(
                    MEDIA_PROJECTION_SERVICE);

            startActivityForResult(
                manager.createScreenCaptureIntent(),
                CAPTURE_REQUEST
            );
        });
    }

    @Override
    protected void onActivityResult(
            int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CAPTURE_REQUEST) {
            if (resultCode == RESULT_OK && data != null) {
                Intent service = new Intent(
                    this, ScreenCaptureService.class);

                service.putExtra(
                    ScreenCaptureService.EXTRA_RESULT_CODE,
                    resultCode);

                service.putExtra(
                    ScreenCaptureService.EXTRA_RESULT_DATA,
                    data);

                if (Build.VERSION.SDK_INT >= 26) {
                    startForegroundService(service);
                } else {
                    startService(service);
                }

                status.setText("Статус: захват экрана включён");
            } else {
                status.setText("Статус: разрешение не выдано");
            }
        }
    }
}
