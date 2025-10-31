package a8;

import android.os.Build;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceNameProviderImpl.kt */
/* loaded from: classes.dex */
public final class e implements d {
    @Override // a8.d
    @NotNull
    public final String a() {
        return Build.BRAND + ' ' + Build.MODEL + ' ' + Build.MANUFACTURER;
    }
}
