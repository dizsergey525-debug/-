
package com.filko.autofactory;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class OverlayService extends Service {

    private WindowManager windowManager;
    private LinearLayout panel;
    private TextView status;

    @Override
    public void onCreate() {
        super.onCreate();

        windowManager = (WindowManager)
                getSystemService(WINDOW_SERVICE);

        panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(20, 20, 20, 20);
        panel.setBackgroundColor(0xEE202020);

        TextView title = new TextView(this);
        title.setText("FILKO AUTO FACTORY");
        title.setTextColor(0xFFFFFFFF);
        title.setTextSize(17);

        status = new TextView(this);
        status.setText("Статус: ожидание");
        status.setTextColor(0xFFFFFFFF);

        Button start = new Button(this);
        start.setText("СТАРТ");

        Button pause = new Button(this);
        pause.setText("ПАУЗА");

        Button stop = new Button(this);
        stop.setText("СТОП");

        panel.addView(title);
        panel.addView(status);
        panel.addView(start);
        panel.addView(pause);
        panel.addView(stop);

        start.setOnClickListener(v ->
                status.setText("Статус: запущено"));

        pause.setOnClickListener(v ->
                status.setText("Статус: пауза"));

        stop.setOnClickListener(v ->
                stopSelf());

        int type = Build.VERSION.SDK_INT >= 26
                ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                : WindowManager.LayoutParams.TYPE_PHONE;

        WindowManager.LayoutParams params =
                new WindowManager.LayoutParams(
                        WindowManager.LayoutParams.WRAP_CONTENT,
                        WindowManager.LayoutParams.WRAP_CONTENT,
                        type,
                        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                        PixelFormat.TRANSLUCENT
                );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 30;
        params.y = 150;

        windowManager.addView(panel, params);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        if (panel != null) {
            windowManager.removeView(panel);
            panel = null;
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
