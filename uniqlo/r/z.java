package r;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: DeviceUtils.java */
/* loaded from: classes.dex */
public final class z {
    public static boolean a(int i10, @NonNull Context context, String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i10)) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(int i10, @NonNull Context context, String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i10)) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }
}
