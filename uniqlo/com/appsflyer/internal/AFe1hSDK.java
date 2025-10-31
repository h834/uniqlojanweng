package com.appsflyer.internal;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class AFe1hSDK {
    public boolean AFInAppEventParameterName;

    @NonNull
    final String AFInAppEventType;

    @NonNull
    public final String AFKeystoreWrapper;
    private final byte[] AFLogger;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7726d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7727e;
    public int registerClient;
    private final boolean unregisterClient;

    @NonNull
    final Map<String, String> valueOf;
    public boolean values;

    public AFe1hSDK(@NonNull String str, byte[] bArr, @NonNull String str2, @NonNull Map<String, String> map, boolean z10) {
        this(str, bArr, str2, map, z10, (byte) 0);
    }

    public final boolean AFInAppEventParameterName() {
        return this.f7726d;
    }

    public final boolean AFInAppEventType() {
        return this.AFInAppEventParameterName;
    }

    public final boolean AFKeystoreWrapper() {
        return this.unregisterClient;
    }

    public final boolean e() {
        return this.values;
    }

    public final boolean valueOf() {
        return this.f7727e;
    }

    public final byte[] values() {
        return this.AFLogger;
    }

    private AFe1hSDK(@NonNull String str, byte[] bArr, @NonNull String str2, @NonNull Map<String, String> map, boolean z10, byte b9) {
        this.f7726d = true;
        this.AFInAppEventParameterName = false;
        this.values = true;
        this.registerClient = -1;
        this.AFKeystoreWrapper = str;
        this.AFLogger = bArr;
        this.AFInAppEventType = str2;
        this.valueOf = map;
        this.f7727e = z10;
        this.unregisterClient = true;
    }

    public AFe1hSDK(@NonNull String str, @NonNull String str2) {
        this(str, null, str2, new HashMap(), false);
    }
}
