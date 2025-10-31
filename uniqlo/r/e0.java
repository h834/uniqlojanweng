package r;

import android.app.KeyguardManager;
import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: KeyguardUtils.java */
/* loaded from: classes.dex */
public final class e0 {
    public static KeyguardManager a(@NonNull Context context) {
        return (KeyguardManager) context.getSystemService(KeyguardManager.class);
    }

    public static boolean b(@NonNull KeyguardManager keyguardManager) {
        return keyguardManager.isDeviceSecure();
    }
}
