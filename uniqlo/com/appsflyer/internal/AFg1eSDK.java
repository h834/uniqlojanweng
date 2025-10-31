package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFg1eSDK extends AFf1qSDK<Map<String, Object>> {
    private static final List<String> AFLogger = Arrays.asList("googleplay", "playstore", "googleplaystore");
    private final AFd1sSDK afInfoLog;
    private String afWarnLog;
    private final AFe1rSDK force;

    /* renamed from: i, reason: collision with root package name */
    private final AFh1wSDK f7786i;

    /* renamed from: v, reason: collision with root package name */
    private Map<String, Object> f7787v;

    /* renamed from: w, reason: collision with root package name */
    private final AFd1pSDK f7788w;

    public AFg1eSDK(@NonNull AFd1fSDK aFd1fSDK) {
        super(AFf1ySDK.GCDSDK, new AFf1ySDK[]{AFf1ySDK.RC_CDN}, aFd1fSDK, "GCD-FETCH");
        this.force = aFd1fSDK.values();
        this.f7788w = aFd1fSDK.AFInAppEventType();
        this.f7786i = aFd1fSDK.registerClient();
        this.afInfoLog = aFd1fSDK.valueOf();
        this.valueOf.add(AFf1ySDK.CONVERSION);
        this.valueOf.add(AFf1ySDK.LAUNCH);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d A[Catch: all -> 0x0105, Exception -> 0x0107, AFf1zSDK -> 0x0136, TryCatch #3 {AFf1zSDK -> 0x0136, Exception -> 0x0107, blocks: (B:11:0x0025, B:17:0x002f, B:23:0x003f, B:30:0x0052, B:37:0x0069, B:39:0x007d, B:41:0x0097, B:43:0x009d, B:44:0x00a8, B:46:0x00ae, B:48:0x00b4, B:49:0x00ca, B:50:0x00db, B:52:0x00fa, B:53:0x00ff), top: B:10:0x0025, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae A[Catch: all -> 0x0105, Exception -> 0x0107, AFf1zSDK -> 0x0136, TryCatch #3 {AFf1zSDK -> 0x0136, Exception -> 0x0107, blocks: (B:11:0x0025, B:17:0x002f, B:23:0x003f, B:30:0x0052, B:37:0x0069, B:39:0x007d, B:41:0x0097, B:43:0x009d, B:44:0x00a8, B:46:0x00ae, B:48:0x00b4, B:49:0x00ca, B:50:0x00db, B:52:0x00fa, B:53:0x00ff), top: B:10:0x0025, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fa A[Catch: all -> 0x0105, Exception -> 0x0107, AFf1zSDK -> 0x0136, TryCatch #3 {AFf1zSDK -> 0x0136, Exception -> 0x0107, blocks: (B:11:0x0025, B:17:0x002f, B:23:0x003f, B:30:0x0052, B:37:0x0069, B:39:0x007d, B:41:0x0097, B:43:0x009d, B:44:0x00a8, B:46:0x00ae, B:48:0x00b4, B:49:0x00ca, B:50:0x00db, B:52:0x00fa, B:53:0x00ff), top: B:10:0x0025, outer: #1 }] */
    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AFe1fSDK AFInAppEventParameterName() {
        boolean z10;
        AFe1fSDK aFe1fSDK;
        boolean z11;
        Map<String, Object> map;
        int statusCode;
        Boolean bool;
        AFe1fSDK aFe1fSDK2;
        if (!((AFf1qSDK) this).unregisterClient.valueOf()) {
            AFe1fSDK aFe1fSDK3 = AFe1fSDK.FAILURE;
            int i10 = 0;
            while (i10 <= 2) {
                if (i10 >= 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f7786i.force = System.currentTimeMillis();
                try {
                    try {
                        aFe1fSDK = super.AFInAppEventParameterName();
                        ResponseNetwork responseNetwork = ((AFf1qSDK) this).f7765d;
                        if (responseNetwork != null) {
                            int statusCode2 = responseNetwork.getStatusCode();
                            if (statusCode2 != 403 && statusCode2 < 500) {
                                z11 = false;
                                if (!responseNetwork.isSuccessful() && statusCode2 != 404) {
                                    if (!z10) {
                                        if (!z11) {
                                        }
                                    }
                                    this.afWarnLog = "Error connection to server: ".concat(String.valueOf(statusCode2));
                                    aFe1fSDK2 = AFe1fSDK.FAILURE;
                                    return aFe1fSDK2;
                                }
                                map = (Map) responseNetwork.getBody();
                                statusCode = responseNetwork.getStatusCode();
                                bool = (Boolean) map.get("iscache");
                                if (statusCode == 404) {
                                    map.remove("error_reason");
                                    map.remove("status_code");
                                    map.put("af_status", "Organic");
                                    map.put("af_message", "organic install");
                                }
                                if (bool != null && !bool.booleanValue()) {
                                    this.f7788w.values("appsflyerConversionDataCacheExpiration", System.currentTimeMillis());
                                }
                                if (map.containsKey("af_siteid")) {
                                    if (map.containsKey(AFInAppEventParameterName.AF_CHANNEL)) {
                                        StringBuilder sb2 = new StringBuilder("[Invite] Detected App-Invite via channel: ");
                                        sb2.append(map.get(AFInAppEventParameterName.AF_CHANNEL));
                                        AFLogger.afDebugLog(sb2.toString());
                                    } else {
                                        AFLogger.afDebugLog(String.format("[CrossPromotion] App was installed via %s's Cross Promotion", map.get("af_siteid")));
                                    }
                                }
                                map.put("is_first_launch", Boolean.FALSE);
                                this.f7788w.AFInAppEventParameterName("attributionId", new JSONObject(map).toString());
                                if (!this.f7788w.AFKeystoreWrapper("sixtyDayConversionData")) {
                                    map.put("is_first_launch", Boolean.TRUE);
                                }
                                this.f7787v = map;
                                aFe1fSDK2 = AFe1fSDK.SUCCESS;
                                return aFe1fSDK2;
                            }
                            z11 = true;
                            if (!responseNetwork.isSuccessful()) {
                                if (!z10) {
                                }
                                this.afWarnLog = "Error connection to server: ".concat(String.valueOf(statusCode2));
                                aFe1fSDK2 = AFe1fSDK.FAILURE;
                                return aFe1fSDK2;
                            }
                            map = (Map) responseNetwork.getBody();
                            statusCode = responseNetwork.getStatusCode();
                            bool = (Boolean) map.get("iscache");
                            if (statusCode == 404) {
                            }
                            if (bool != null) {
                                this.f7788w.values("appsflyerConversionDataCacheExpiration", System.currentTimeMillis());
                            }
                            if (map.containsKey("af_siteid")) {
                            }
                            map.put("is_first_launch", Boolean.FALSE);
                            this.f7788w.AFInAppEventParameterName("attributionId", new JSONObject(map).toString());
                            if (!this.f7788w.AFKeystoreWrapper("sixtyDayConversionData")) {
                            }
                            this.f7787v = map;
                            aFe1fSDK2 = AFe1fSDK.SUCCESS;
                            return aFe1fSDK2;
                        }
                    } catch (AFf1zSDK e10) {
                        AFLogger.afDebugLog("[GCD-E05] AppsFlyer dev key is missing");
                        this.afWarnLog = "AppsFlyer dev key is missing";
                        throw e10;
                    } catch (Exception e11) {
                        StringBuilder sb3 = new StringBuilder("[GCD] Error: ");
                        sb3.append(e11.getMessage());
                        AFLogger.afErrorLog(sb3.toString(), e11, false, false);
                        aFe1fSDK = AFe1fSDK.FAILURE;
                        if (z10) {
                            this.afWarnLog = e11.getMessage();
                            throw e11;
                        }
                    }
                    aFe1fSDK3 = aFe1fSDK;
                    i10++;
                } finally {
                    this.f7786i.values(i10);
                    AFLogger.afDebugLog("[GCD-A03] Server retrieving attempt finished");
                }
            }
            return aFe1fSDK3;
        }
        AFLogger.afDebugLog("[GCD-E03] 'isStopTracking' enabled");
        this.afWarnLog = "'isStopTracking' enabled";
        throw new AFf1vSDK();
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final void AFInAppEventType() {
        super.AFInAppEventType();
        Map<String, Object> map = this.f7787v;
        String str = this.afWarnLog;
        if (map != null) {
            AFg1gSDK.AFInAppEventParameterName(map);
        } else if (str != null && !str.isEmpty()) {
            AFg1gSDK.values(str);
        } else {
            AFg1gSDK.values("Unknown error");
        }
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final AFe1uSDK<Map<String, Object>> AFKeystoreWrapper(@NonNull String str) {
        String str2;
        String AFInAppEventType = AFb1rSDK.AFInAppEventType(this.f7788w, this.afInfoLog.AFLogger());
        if (AFInAppEventType != null && !AFInAppEventType.trim().isEmpty()) {
            if (!AFLogger.contains(AFInAppEventType.toLowerCase(Locale.getDefault()))) {
                str2 = "-".concat(AFInAppEventType);
                AFe1uSDK<Map<String, Object>> values = this.force.values(str2, str);
                StringBuilder sb2 = new StringBuilder("[GCD-B01] URL: ");
                sb2.append(values.AFKeystoreWrapper.AFKeystoreWrapper);
                AFb1kSDK.AFInAppEventType(sb2.toString());
                return values;
            }
            AFLogger.afWarnLog(String.format("[GCD] AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", AFInAppEventType));
        }
        str2 = "";
        AFe1uSDK<Map<String, Object>> values2 = this.force.values(str2, str);
        StringBuilder sb22 = new StringBuilder("[GCD-B01] URL: ");
        sb22.append(values2.AFKeystoreWrapper.AFKeystoreWrapper);
        AFb1kSDK.AFInAppEventType(sb22.toString());
        return values2;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final AppsFlyerRequestListener e() {
        return null;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final boolean force() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final boolean values() {
        return false;
    }
}
