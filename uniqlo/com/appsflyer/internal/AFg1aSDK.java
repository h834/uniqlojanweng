package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFg1aSDK extends AFg1cSDK {

    @NotNull
    private final AFd1fSDK AFInAppEventParameterName;

    public AFg1aSDK(@NotNull AFd1fSDK aFd1fSDK) {
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        this.AFInAppEventParameterName = aFd1fSDK;
    }

    @Override // com.appsflyer.internal.AFg1cSDK
    public final void e(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, @NotNull Throwable th2, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th2, "");
        if (z12) {
            if (kotlin.text.n.k(str)) {
                str = "missing label";
            }
            this.AFInAppEventParameterName.getPrice().AFInAppEventParameterName(th2, withTag$SDK_prodRelease(str, aFg1bSDK));
        }
    }
}
