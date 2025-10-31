package c1;

import android.content.pm.SigningInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CallingAppInfo.kt */
/* loaded from: classes.dex */
public final class j {
    public j(@NotNull String packageName, @NotNull SigningInfo signingInfo) {
        boolean z10;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(signingInfo, "signingInfo");
        if (packageName.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
        } else {
            throw new IllegalArgumentException("packageName must not be empty".toString());
        }
    }
}
