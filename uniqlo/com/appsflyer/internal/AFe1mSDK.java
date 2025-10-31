package com.appsflyer.internal;

/* loaded from: classes.dex */
public class AFe1mSDK {
    public final long AFInAppEventParameterName;

    public AFe1mSDK(long j10) {
        this.AFInAppEventParameterName = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && this.AFInAppEventParameterName == ((AFe1mSDK) obj).AFInAppEventParameterName) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.AFInAppEventParameterName;
        return (int) (j10 ^ (j10 >>> 32));
    }
}
