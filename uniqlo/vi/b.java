package vi;

import android.hardware.Camera;
import android.util.Log;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: CameraConfigurationUtils.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f33450a = 0;

    static {
        Pattern.compile(";");
    }

    public static String a(String str, List list, String... strArr) {
        StringBuilder o10 = a0.f.o("Requesting ", str, " value from among: ");
        o10.append(Arrays.toString(strArr));
        Log.i("CameraConfiguration", o10.toString());
        Log.i("CameraConfiguration", "Supported " + str + " values: " + list);
        if (list != null) {
            for (String str2 : strArr) {
                if (list.contains(str2)) {
                    Log.i("CameraConfiguration", "Can set " + str + " to: " + str2);
                    return str2;
                }
            }
        }
        Log.i("CameraConfiguration", "No supported values match");
        return null;
    }

    public static void b(Camera.Parameters parameters, boolean z10) {
        String a10;
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (z10) {
            a10 = a("flash mode", supportedFlashModes, "torch", "on");
        } else {
            a10 = a("flash mode", supportedFlashModes, "off");
        }
        if (a10 != null) {
            if (a10.equals(parameters.getFlashMode())) {
                Log.i("CameraConfiguration", "Flash mode already set to ".concat(a10));
            } else {
                Log.i("CameraConfiguration", "Setting flash mode to ".concat(a10));
                parameters.setFlashMode(a10);
            }
        }
    }
}
