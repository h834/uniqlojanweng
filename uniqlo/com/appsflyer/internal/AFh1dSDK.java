package com.appsflyer.internal;

import ag.x;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: classes.dex */
public final class AFh1dSDK {
    public final float AFInAppEventParameterName;

    @NotNull
    public final String AFInAppEventType;
    public long AFKeystoreWrapper;

    @NotNull
    public final String unregisterClient;
    public final int valueOf;

    @NotNull
    public List<String> values;

    public AFh1dSDK(long j10, float f10, @NotNull List<String> list, int i10, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.AFKeystoreWrapper = j10;
        this.AFInAppEventParameterName = f10;
        this.values = list;
        this.valueOf = i10;
        this.AFInAppEventType = str;
        this.unregisterClient = str2;
    }

    public final boolean AFInAppEventType() {
        if (TimeUnit.SECONDS.toMillis(this.AFKeystoreWrapper) > AFb1rSDK.AFInAppEventParameterName().AFInAppEventType().AFLogger().AFInAppEventType()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        boolean z10;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(AFh1dSDK.class, cls)) {
            return false;
        }
        if (obj != null) {
            AFh1dSDK aFh1dSDK = (AFh1dSDK) obj;
            if (this.AFKeystoreWrapper != aFh1dSDK.AFKeystoreWrapper) {
                return false;
            }
            if (this.AFInAppEventParameterName == aFh1dSDK.AFInAppEventParameterName) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && Intrinsics.a(this.values, aFh1dSDK.values) && this.valueOf == aFh1dSDK.valueOf && Intrinsics.a(this.AFInAppEventType, aFh1dSDK.AFInAppEventType) && Intrinsics.a(this.unregisterClient, aFh1dSDK.unregisterClient)) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.appsflyer.internal.model.rc.RDConfiguration");
    }

    public final int hashCode() {
        return this.unregisterClient.hashCode() + ((this.AFInAppEventType.hashCode() + ((a2.p.c(this.values, x.b(this.AFInAppEventParameterName, Long.hashCode(this.AFKeystoreWrapper) * 31, 31), 31) + this.valueOf) * 31)) * 31);
    }
}
