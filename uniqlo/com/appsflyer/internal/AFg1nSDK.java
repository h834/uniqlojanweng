package com.appsflyer.internal;

import ag.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFg1nSDK {

    @NotNull
    final String AFInAppEventParameterName;
    final int AFInAppEventType;
    final int AFKeystoreWrapper;
    final int valueOf;
    final int values;

    public AFg1nSDK(int i10, int i11, int i12, int i13, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.valueOf = i10;
        this.values = i11;
        this.AFKeystoreWrapper = i12;
        this.AFInAppEventType = i13;
        this.AFInAppEventParameterName = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFg1nSDK)) {
            return false;
        }
        AFg1nSDK aFg1nSDK = (AFg1nSDK) obj;
        if (this.valueOf == aFg1nSDK.valueOf && this.values == aFg1nSDK.values && this.AFKeystoreWrapper == aFg1nSDK.AFKeystoreWrapper && this.AFInAppEventType == aFg1nSDK.AFInAppEventType && Intrinsics.a(this.AFInAppEventParameterName, aFg1nSDK.AFInAppEventParameterName)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.AFInAppEventParameterName.hashCode() + x.c(this.AFInAppEventType, x.c(this.AFKeystoreWrapper, x.c(this.values, Integer.hashCode(this.valueOf) * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CmpTcfData(policyVersion=");
        sb2.append(this.valueOf);
        sb2.append(", gdprApplies=");
        sb2.append(this.values);
        sb2.append(", cmpSdkId=");
        sb2.append(this.AFKeystoreWrapper);
        sb2.append(", cmpSdkVersion=");
        sb2.append(this.AFInAppEventType);
        sb2.append(", tcString=");
        sb2.append(this.AFInAppEventParameterName);
        sb2.append(')');
        return sb2.toString();
    }
}
