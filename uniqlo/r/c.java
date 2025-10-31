package r;

import android.os.Build;

/* compiled from: AuthenticatorUtils.java */
/* loaded from: classes.dex */
public final class c {
    public static boolean a(int i10) {
        if ((i10 & 32768) != 0) {
            return true;
        }
        return false;
    }

    public static boolean b(int i10) {
        if (i10 == 15 || i10 == 255) {
            return true;
        }
        if (i10 != 32768) {
            if (i10 != 32783) {
                if (i10 == 33023 || i10 == 0) {
                    return true;
                }
                return false;
            }
            if (Build.VERSION.SDK_INT > 29) {
                return true;
            }
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }
}
