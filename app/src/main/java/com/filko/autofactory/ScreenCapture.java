
package com.filko.autofactory;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;

public class ScreenCapture {

    public static final int REQUEST_CODE = 1001;

    public static void requestPermission(Activity activity) {
        MediaProjectionManager manager =
                (MediaProjectionManager) activity.getSystemService(
                        Context.MEDIA_PROJECTION_SERVICE
                );

        activity.startActivityForResult(
                manager.createScreenCaptureIntent(),
                REQUEST_CODE
        );
    }

    public static boolean isPermissionResult(int requestCode) {
        return requestCode == REQUEST_CODE;
    }
}
