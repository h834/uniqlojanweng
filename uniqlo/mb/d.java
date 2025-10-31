package mb;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f23147a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f23148b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f23149c;

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f23150d;

    public static boolean a(@NonNull Context context) {
        boolean z10;
        PackageManager packageManager = context.getPackageManager();
        if (f23147a == null) {
            f23147a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f23147a.booleanValue();
        if (f23148b == null) {
            f23148b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f23148b.booleanValue()) {
            if (Build.VERSION.SDK_INT >= 30) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }
}
