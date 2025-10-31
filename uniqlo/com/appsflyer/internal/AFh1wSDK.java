package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkResult;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFh1wSDK {
    public final AFd1pSDK AFInAppEventParameterName;
    public long AFInAppEventType;
    public final Map<String, Object> AFKeystoreWrapper;
    public long AFLogger;

    /* renamed from: d, reason: collision with root package name */
    public long f7802d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f7803e;
    public long force;
    public final long[] registerClient;
    public final long[] unregisterClient;
    public final Map<String, Object> valueOf;
    public final Map<String, Object> values;

    /* renamed from: w, reason: collision with root package name */
    public long f7804w;

    public AFh1wSDK(AFd1pSDK aFd1pSDK) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.AFKeystoreWrapper = concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        this.values = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        this.valueOf = concurrentHashMap3;
        this.AFInAppEventType = 0L;
        this.AFLogger = 0L;
        this.unregisterClient = new long[2];
        this.f7803e = new long[2];
        this.registerClient = new long[2];
        this.f7802d = 0L;
        this.force = 0L;
        this.AFInAppEventParameterName = aFd1pSDK;
        concurrentHashMap.putAll(AFInAppEventParameterName("first_launch"));
        concurrentHashMap2.putAll(AFInAppEventParameterName("ddl"));
        concurrentHashMap3.putAll(AFInAppEventParameterName("gcd"));
        this.f7804w = aFd1pSDK.AFInAppEventParameterName("prev_session_dur", 0L);
    }

    private Map<String, Object> AFInAppEventParameterName(String str) {
        Map<String, Object> emptyMap = Collections.emptyMap();
        String AFKeystoreWrapper = this.AFInAppEventParameterName.AFKeystoreWrapper(str, (String) null);
        if (AFKeystoreWrapper != null) {
            try {
                return AFa1mSDK.AFInAppEventParameterName(new JSONObject(AFKeystoreWrapper));
            } catch (Exception e10) {
                AFLogger.afErrorLog("Error while parsing cached json data", e10, true);
                return emptyMap;
            }
        }
        return emptyMap;
    }

    public final void AFInAppEventType() {
        this.AFLogger = System.currentTimeMillis();
        if (values()) {
            long j10 = this.AFInAppEventType;
            if (j10 != 0) {
                this.AFKeystoreWrapper.put("init_to_fg", Long.valueOf(this.AFLogger - j10));
                this.AFInAppEventParameterName.AFInAppEventParameterName("first_launch", new JSONObject(this.AFKeystoreWrapper).toString());
                return;
            }
            AFLogger.afInfoLog("Metrics: init ts is missing");
        }
    }

    public final void AFKeystoreWrapper(int i10) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f7802d = currentTimeMillis;
        if (i10 == 1) {
            long j10 = this.AFLogger;
            if (j10 != 0) {
                this.AFKeystoreWrapper.put("from_fg", Long.valueOf(currentTimeMillis - j10));
                this.AFInAppEventParameterName.AFInAppEventParameterName("first_launch", new JSONObject(this.AFKeystoreWrapper).toString());
                return;
            }
            AFLogger.afInfoLog("Metrics: fg ts is missing");
        }
    }

    public final void values(int i10) {
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = this.force;
        if (j10 != 0) {
            this.valueOf.put("net", Long.valueOf(currentTimeMillis - j10));
        } else {
            AFLogger.afInfoLog("Metrics: gcdStart ts is missing");
        }
        this.valueOf.put("retries", Integer.valueOf(i10));
        this.AFInAppEventParameterName.AFInAppEventParameterName("gcd", new JSONObject(this.valueOf).toString());
    }

    public final void AFInAppEventType(AFh1uSDK aFh1uSDK) {
        if (values()) {
            this.AFKeystoreWrapper.put("start_with", aFh1uSDK.toString());
            this.AFInAppEventParameterName.AFInAppEventParameterName("first_launch", new JSONObject(this.AFKeystoreWrapper).toString());
        }
    }

    public final boolean values() {
        return this.AFInAppEventParameterName.valueOf("appsFlyerCount", 0) == 0;
    }

    public final void AFInAppEventType(DeepLinkResult deepLinkResult, long j10) {
        this.values.put("status", deepLinkResult.getStatus().toString());
        this.values.put("timeout_value", Long.valueOf(j10));
        this.AFInAppEventParameterName.AFInAppEventParameterName("ddl", new JSONObject(this.values).toString());
    }
}
