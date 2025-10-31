package com.appsflyer.internal;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: classes.dex */
public final class AFh1tSDK {
    public Boolean AFInAppEventParameterName;
    public Boolean AFInAppEventType;
    public Boolean AFKeystoreWrapper;
    public String AFLogger;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public Map<String, Object> f7801d;
    public Boolean registerClient;
    public String valueOf;
    public Boolean values;

    public AFh1tSDK() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFh1tSDK)) {
            return false;
        }
        AFh1tSDK aFh1tSDK = (AFh1tSDK) obj;
        if (Intrinsics.a(this.valueOf, aFh1tSDK.valueOf) && Intrinsics.a(this.values, aFh1tSDK.values) && Intrinsics.a(this.AFKeystoreWrapper, aFh1tSDK.AFKeystoreWrapper) && Intrinsics.a(this.AFInAppEventParameterName, aFh1tSDK.AFInAppEventParameterName) && Intrinsics.a(this.AFInAppEventType, aFh1tSDK.AFInAppEventType) && Intrinsics.a(this.AFLogger, aFh1tSDK.AFLogger) && Intrinsics.a(this.registerClient, aFh1tSDK.registerClient) && Intrinsics.a(this.f7801d, aFh1tSDK.f7801d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        String str = this.valueOf;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Boolean bool = this.values;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool2 = this.AFKeystoreWrapper;
        if (bool2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Boolean bool3 = this.AFInAppEventParameterName;
        if (bool3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Boolean bool4 = this.AFInAppEventType;
        if (bool4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = bool4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str2 = this.AFLogger;
        if (str2 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str2.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Boolean bool5 = this.registerClient;
        if (bool5 != null) {
            i10 = bool5.hashCode();
        }
        return this.f7801d.hashCode() + ((i16 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AFh1tSDK(AFInAppEventType=");
        sb2.append(this.valueOf);
        sb2.append(", unregisterClient=");
        sb2.append(this.values);
        sb2.append(", AFInAppEventParameterName=");
        sb2.append(this.AFKeystoreWrapper);
        sb2.append(", valueOf=");
        sb2.append(this.AFInAppEventParameterName);
        sb2.append(", AFKeystoreWrapper=");
        sb2.append(this.AFInAppEventType);
        sb2.append(", values=");
        sb2.append(this.AFLogger);
        sb2.append(", AFLogger=");
        sb2.append(this.registerClient);
        sb2.append(", e=");
        sb2.append(this.f7801d);
        sb2.append(')');
        return sb2.toString();
    }

    private AFh1tSDK(String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str2, Boolean bool5, @NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.valueOf = str;
        this.values = bool;
        this.AFKeystoreWrapper = bool2;
        this.AFInAppEventParameterName = bool3;
        this.AFInAppEventType = bool4;
        this.AFLogger = str2;
        this.registerClient = bool5;
        this.f7801d = map;
    }

    public /* synthetic */ AFh1tSDK(String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str2, Boolean bool5, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : bool2, (i10 & 8) != 0 ? null : bool3, (i10 & 16) != 0 ? null : bool4, (i10 & 32) != 0 ? null : str2, (i10 & 64) == 0 ? bool5 : null, (i10 & 128) != 0 ? new HashMap() : map);
    }
}
