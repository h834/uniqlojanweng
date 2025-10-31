package com.appsflyer.internal;

import android.content.SharedPreferences;
import com.appsflyer.AFLogger;

/* loaded from: classes.dex */
public final class AFd1qSDK implements AFd1pSDK {
    private final SharedPreferences AFInAppEventType;

    public AFd1qSDK(SharedPreferences sharedPreferences) {
        this.AFInAppEventType = sharedPreferences;
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void AFInAppEventParameterName(String str, String str2) {
        a0.a.r(this.AFInAppEventType, str, str2);
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final String AFKeystoreWrapper(String str, String str2) {
        try {
            return this.AFInAppEventType.getString(str, str2);
        } catch (ClassCastException e10) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e10);
            return str2;
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final int valueOf(String str, int i10) {
        try {
            return this.AFInAppEventType.getInt(str, i10);
        } catch (ClassCastException e10) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e10);
            return i10;
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void values(String str, long j10) {
        this.AFInAppEventType.edit().putLong(str, j10).apply();
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final boolean AFKeystoreWrapper(String str) {
        try {
            return this.AFInAppEventType.getBoolean(str, false);
        } catch (ClassCastException e10) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e10);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final boolean valueOf(String str) {
        return this.AFInAppEventType.contains(str);
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void AFKeystoreWrapper(String str, boolean z10) {
        androidx.activity.b.m(this.AFInAppEventType, str, z10);
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final long AFInAppEventParameterName(String str, long j10) {
        try {
            return this.AFInAppEventType.getLong(str, j10);
        } catch (ClassCastException e10) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e10);
            return j10;
        }
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void AFInAppEventParameterName(String str, int i10) {
        this.AFInAppEventType.edit().putInt(str, i10).apply();
    }

    @Override // com.appsflyer.internal.AFd1pSDK
    public final void AFInAppEventParameterName(String str) {
        this.AFInAppEventType.edit().remove(str).apply();
    }
}
