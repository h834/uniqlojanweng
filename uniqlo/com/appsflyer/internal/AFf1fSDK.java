package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFi1bSDK;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFf1fSDK extends AFf1gSDK {

    @NonNull
    private final AFg1ySDK afDebugLog;

    @NonNull
    private final AppsFlyerProperties afErrorLog;

    @NonNull
    private final AFh1wSDK afRDLog;

    @NonNull
    private final AFc1pSDK afWarnLog;

    /* renamed from: i, reason: collision with root package name */
    public Map<String, Object> f7741i;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    private final AFd1pSDK f7742v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    private final AFi1cSDK f7743w;

    /* renamed from: com.appsflyer.internal.AFf1fSDK$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] valueOf;

        static {
            int[] iArr = new int[AFi1bSDK.AFa1uSDK.values().length];
            valueOf = iArr;
            try {
                iArr[AFi1bSDK.AFa1uSDK.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                valueOf[AFi1bSDK.AFa1uSDK.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public AFf1fSDK(@NonNull AFa1pSDK aFa1pSDK, @NonNull AFd1fSDK aFd1fSDK) {
        super(aFa1pSDK, aFd1fSDK);
        this.f7743w = aFd1fSDK.force();
        this.f7742v = aFd1fSDK.AFInAppEventType();
        this.afRDLog = aFd1fSDK.registerClient();
        this.afDebugLog = aFd1fSDK.e();
        this.afErrorLog = AppsFlyerProperties.getInstance();
        this.afWarnLog = aFd1fSDK.getPurchaseToken();
        this.valueOf.add(AFf1ySDK.RESOLVE_ESP);
        this.valueOf.add(AFf1ySDK.DLSDK);
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final void AFInAppEventType() {
        super.AFInAppEventType();
        AFh1wSDK aFh1wSDK = this.afRDLog;
        int i10 = ((AFf1gSDK) this).AFLogger.registerClient;
        long currentTimeMillis = System.currentTimeMillis();
        if (i10 == 1) {
            long j10 = aFh1wSDK.f7802d;
            if (j10 != 0) {
                aFh1wSDK.AFKeystoreWrapper.put("net", Long.valueOf(currentTimeMillis - j10));
                aFh1wSDK.AFInAppEventParameterName.AFInAppEventParameterName("first_launch", new JSONObject(aFh1wSDK.AFKeystoreWrapper).toString());
                return;
            }
            AFLogger.afInfoLog("Metrics: launch start ts is missing");
        }
    }

    @Override // com.appsflyer.internal.AFf1gSDK
    public final void AFKeystoreWrapper(AFa1pSDK aFa1pSDK) {
        super.AFKeystoreWrapper(aFa1pSDK);
        int i10 = aFa1pSDK.registerClient;
        this.afRDLog.AFKeystoreWrapper(i10);
        Map map = (Map) aFa1pSDK.AFInAppEventType().get("meta");
        if (map == null) {
            map = new HashMap();
            aFa1pSDK.AFInAppEventType().put("meta", map);
        }
        if (!aFa1pSDK.AFInAppEventType().containsKey("af_deeplink")) {
            aFa1pSDK.AFInAppEventType(this.afWarnLog.AFInAppEventType());
        }
        AFi1zSDK AFInAppEventParameterName = this.afDebugLog.AFInAppEventParameterName();
        if (AFInAppEventParameterName != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("cdn_token", AFInAppEventParameterName.AFKeystoreWrapper);
            String str = AFInAppEventParameterName.AFInAppEventParameterName;
            if (str != null) {
                hashMap.put("c_ver", str);
            }
            long j10 = AFInAppEventParameterName.values;
            if (j10 > 0) {
                hashMap.put("latency", Long.valueOf(j10));
            }
            long j11 = AFInAppEventParameterName.AFInAppEventType;
            if (j11 > 0) {
                hashMap.put("delay", Long.valueOf(j11));
            }
            int i11 = AFInAppEventParameterName.valueOf;
            if (i11 > 0) {
                hashMap.put("res_code", Integer.valueOf(i11));
            }
            if (AFInAppEventParameterName.f7808e != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AFInAppEventParameterName.f7808e.getClass().getSimpleName());
                sb2.append(": ");
                sb2.append(AFInAppEventParameterName.f7808e.getMessage());
                hashMap.put("error", sb2.toString());
            }
            AFh1cSDK aFh1cSDK = AFInAppEventParameterName.registerClient;
            if (aFh1cSDK != null) {
                hashMap.put("sig", aFh1cSDK.toString());
            }
            String str2 = AFInAppEventParameterName.unregisterClient;
            if (str2 != null) {
                hashMap.put("cdn_cache_status", str2);
            }
            map.put("rc", hashMap);
        }
        ((AFf1gSDK) this).force.AFKeystoreWrapper(aFa1pSDK.AFInAppEventType());
        if (i10 != 1) {
            if (i10 == 2) {
                HashMap hashMap2 = new HashMap(this.afRDLog.AFKeystoreWrapper);
                if (!hashMap2.isEmpty()) {
                    map.put("first_launch", hashMap2);
                }
                this.afRDLog.AFInAppEventParameterName.AFInAppEventParameterName("first_launch");
            }
        } else {
            if (this.afErrorLog.getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
                aFa1pSDK.AFInAppEventType().put("wait_cid", Boolean.toString(true));
            }
            HashMap hashMap3 = new HashMap(this.afRDLog.values);
            this.afRDLog.AFInAppEventParameterName.AFInAppEventParameterName("ddl");
            if (!hashMap3.isEmpty()) {
                map.put("ddl", hashMap3);
            }
            HashMap hashMap4 = new HashMap(this.afRDLog.AFKeystoreWrapper);
            if (!hashMap4.isEmpty()) {
                map.put("first_launch", hashMap4);
            }
        }
        if (map.isEmpty()) {
            aFa1pSDK.AFInAppEventType().remove("meta");
        }
        if (i10 <= 2) {
            ArrayList arrayList = new ArrayList();
            for (AFi1bSDK aFi1bSDK : this.f7743w.valueOf()) {
                boolean z10 = aFi1bSDK instanceof AFi1lSDK;
                int i12 = AnonymousClass3.valueOf[aFi1bSDK.AFInAppEventType.ordinal()];
                if (i12 != 1) {
                    if (i12 == 2 && i10 == 2 && !z10) {
                        HashMap hashMap5 = new HashMap();
                        hashMap5.put("source", aFi1bSDK.AFInAppEventParameterName);
                        hashMap5.put("response", "TIMEOUT");
                        hashMap5.put("type", aFi1bSDK.f7805e);
                        arrayList.add(hashMap5);
                    }
                } else {
                    if (z10) {
                        aFa1pSDK.values("rfr", ((AFi1lSDK) aFi1bSDK).values);
                        this.f7742v.AFKeystoreWrapper(AppsFlyerProperties.NEW_REFERRER_SENT, true);
                    }
                    arrayList.add(aFi1bSDK.valueOf);
                }
            }
            if (!arrayList.isEmpty()) {
                aFa1pSDK.values("referrers", arrayList);
            }
            Object obj = this.f7741i;
            if (obj != null) {
                aFa1pSDK.values("fb_ddl", obj);
            }
        }
        ((AFf1gSDK) this).force.AFInAppEventType(aFa1pSDK);
    }
}
