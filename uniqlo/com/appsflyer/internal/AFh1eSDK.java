package com.appsflyer.internal;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFh1eSDK {
    public final int AFInAppEventType;
    public final String AFKeystoreWrapper;
    public final long valueOf;
    public final int values;

    public AFh1eSDK(String str, int i10, int i11, long j10) {
        this.AFKeystoreWrapper = str;
        this.AFInAppEventType = i10;
        this.values = i11;
        this.valueOf = j10;
    }

    public final String AFInAppEventType() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_ver", this.AFKeystoreWrapper);
            jSONObject.put("min", this.AFInAppEventType);
            jSONObject.put("expire", this.values);
            jSONObject.put("ttl", this.valueOf);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public final boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj != null && AFh1eSDK.class == obj.getClass()) {
            AFh1eSDK aFh1eSDK = (AFh1eSDK) obj;
            if (this.AFInAppEventType == aFh1eSDK.AFInAppEventType && this.values == aFh1eSDK.values && this.valueOf == aFh1eSDK.valueOf && (str = this.AFKeystoreWrapper) != null && str.equals(aFh1eSDK.AFKeystoreWrapper)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        String str = this.AFKeystoreWrapper;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return (((((i10 * 31) + this.AFInAppEventType) * 31) + this.values) * 31) + ((int) this.valueOf);
    }
}
