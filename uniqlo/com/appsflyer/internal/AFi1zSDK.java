package com.appsflyer.internal;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public final class AFi1zSDK {
    public final String AFInAppEventParameterName;
    public final long AFInAppEventType;

    @NonNull
    public final String AFKeystoreWrapper;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f7808e;
    public final AFh1cSDK registerClient;
    public final String unregisterClient;
    public final int valueOf;
    public final long values;

    public AFi1zSDK(String str, @NonNull String str2, long j10, long j11, int i10, AFh1cSDK aFh1cSDK, String str3, Throwable th2) {
        this.AFInAppEventParameterName = str;
        this.AFKeystoreWrapper = str2;
        this.values = j10;
        this.AFInAppEventType = j11;
        this.valueOf = i10;
        this.registerClient = aFh1cSDK;
        this.unregisterClient = str3;
        this.f7808e = th2;
    }
}
