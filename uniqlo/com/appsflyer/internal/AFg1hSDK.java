package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class AFg1hSDK extends AFf1xSDK<Void> {
    private final Throwable AFLogger;

    /* renamed from: d, reason: collision with root package name */
    private final AFd1pSDK f7789d;

    /* renamed from: e, reason: collision with root package name */
    private final AFe1jSDK<String> f7790e;

    public AFg1hSDK(AFf1fSDK aFf1fSDK, AFd1pSDK aFd1pSDK) {
        super(AFf1ySDK.GCDSDK, new AFf1ySDK[]{AFf1ySDK.RC_CDN}, "GCD-CHECK");
        this.AFLogger = aFf1fSDK.d();
        this.f7790e = ((AFf1qSDK) aFf1fSDK).f7765d;
        this.f7789d = aFd1pSDK;
    }

    private Map<String, Object> e() {
        String AFKeystoreWrapper = this.f7789d.AFKeystoreWrapper("attributionId", (String) null);
        if (AFKeystoreWrapper == null) {
            return null;
        }
        try {
            new AFe1lSDK();
            return AFe1lSDK.valueOf(AFKeystoreWrapper);
        } catch (JSONException e10) {
            StringBuilder sb2 = new StringBuilder("[GCD] Failed to parse GCD response: ");
            sb2.append(e10.getMessage());
            AFLogger.afErrorLog(sb2.toString(), e10);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    @NonNull
    public final AFe1fSDK AFInAppEventParameterName() {
        AFLogger.afDebugLog("[GCD-A01] Loading conversion data. Counter: ".concat(String.valueOf(this.f7789d.valueOf("appsFlyerCount", 0))));
        long AFInAppEventParameterName = this.f7789d.AFInAppEventParameterName("appsflyerConversionDataCacheExpiration", 0L);
        if (AFInAppEventParameterName != 0 && System.currentTimeMillis() - AFInAppEventParameterName > 5184000000L) {
            AFLogger.afDebugLog("[GCD-E02] Cached conversion data expired");
            this.f7789d.AFKeystoreWrapper("sixtyDayConversionData", true);
            this.f7789d.AFInAppEventParameterName("attributionId", (String) null);
            this.f7789d.values("appsflyerConversionDataCacheExpiration", 0L);
        }
        Map<String, Object> e10 = e();
        if (e10 != null) {
            try {
                if (!e10.containsKey("is_first_launch")) {
                    e10.put("is_first_launch", Boolean.FALSE);
                }
                AFg1gSDK.AFInAppEventParameterName(e10);
            } catch (Exception e11) {
                StringBuilder sb2 = new StringBuilder("[GCD] Error executing conversion data callback: ");
                sb2.append(e11.getLocalizedMessage());
                AFLogger.afErrorLog(sb2.toString(), e11);
            }
            return AFe1fSDK.SUCCESS;
        }
        try {
        } catch (Exception e12) {
            StringBuilder sb3 = new StringBuilder("[GCD] Error executing conversion data callback: ");
            sb3.append(e12.getLocalizedMessage());
            AFLogger.afErrorLog(sb3.toString(), e12);
        }
        if (this.AFLogger != null) {
            StringBuilder sb4 = new StringBuilder("Launch exception: ");
            sb4.append(this.AFLogger.getMessage());
            AFg1gSDK.values(sb4.toString());
            return AFe1fSDK.SUCCESS;
        }
        AFe1jSDK<String> aFe1jSDK = this.f7790e;
        if (aFe1jSDK != null && !aFe1jSDK.isSuccessful()) {
            StringBuilder sb5 = new StringBuilder("Launch status code: ");
            sb5.append(this.f7790e.getStatusCode());
            AFg1gSDK.values(sb5.toString());
            return AFe1fSDK.SUCCESS;
        }
        return AFe1fSDK.FAILURE;
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final long valueOf() {
        return 1000L;
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final boolean values() {
        return false;
    }
}
