package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.AFe1aSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFa1bSDK implements Runnable {
    final String AFInAppEventParameterName;
    private final String AFInAppEventType;
    final String AFKeystoreWrapper;
    private final String AFLogger;

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, String> f7690d;

    /* renamed from: e, reason: collision with root package name */
    private final String f7691e;
    private final AFd1sSDK registerClient;
    final String valueOf;
    private final WeakReference<Context> values;

    public AFa1bSDK(Context context, String str, AFd1sSDK aFd1sSDK, String str2, String str3, String str4, String str5, String str6, Map<String, String> map) {
        this.values = new WeakReference<>(context);
        this.AFInAppEventType = str;
        this.f7691e = str2;
        this.valueOf = str4;
        this.AFKeystoreWrapper = str5;
        this.AFInAppEventParameterName = str6;
        this.f7690d = map;
        this.AFLogger = str3;
        this.registerClient = aFd1sSDK;
    }

    private static AFf1gSDK AFInAppEventParameterName(Context context, @NonNull AFh1jSDK aFh1jSDK) {
        AFb1rSDK.AFInAppEventParameterName().valueOf(context);
        AFd1fSDK AFInAppEventType = AFb1rSDK.AFInAppEventParameterName().AFInAppEventType();
        aFh1jSDK.AFKeystoreWrapper(AFInAppEventType.valueOf().values.valueOf("appsFlyerCount", 0));
        AFf1gSDK aFf1gSDK = new AFf1gSDK(aFh1jSDK, AFInAppEventType);
        AFe1aSDK w10 = AFInAppEventType.w();
        w10.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(aFf1gSDK));
        return aFf1gSDK;
    }

    public static void AFInAppEventType(boolean z10, String str, String str2, String str3, String str4) {
        if (AFb1rSDK.AFKeystoreWrapper != null) {
            StringBuilder n10 = a2.p.n("Validate callback parameters: ", str, " ", str2, " ");
            n10.append(str3);
            AFLogger.afDebugLog(n10.toString());
            if (z10) {
                AFLogger.afDebugLog("Validate in app purchase success: ".concat(String.valueOf(str4)));
                AFb1rSDK.AFKeystoreWrapper.onValidateInApp();
                return;
            }
            AFLogger.afDebugLog("Validate in app purchase failed: ".concat(String.valueOf(str4)));
            AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = AFb1rSDK.AFKeystoreWrapper;
            if (str4 == null) {
                str4 = "Failed validating";
            }
            appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure(str4);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        AFa1cSDK aFa1cSDK;
        String str = this.AFInAppEventType;
        if (str == null || str.length() == 0 || AppsFlyerLib.getInstance().isStopped()) {
            return;
        }
        try {
            Context context = this.values.get();
            if (context == null) {
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("public-key", this.f7691e);
            hashMap.put("sig-data", this.valueOf);
            hashMap.put("signature", this.AFLogger);
            Object hashMap2 = new HashMap(hashMap);
            Object obj = this.f7690d;
            String AFKeystoreWrapper = AFb1rSDK.AFInAppEventParameterName().AFInAppEventType().AFInAppEventType().AFKeystoreWrapper("referrer", "");
            AFh1iSDK aFh1iSDK = new AFh1iSDK();
            aFh1iSDK.f7692d = AFKeystoreWrapper;
            AFb1rSDK AFInAppEventParameterName = AFb1rSDK.AFInAppEventParameterName();
            Map<String, Object> values = AFInAppEventParameterName.values(aFh1iSDK);
            values.put("price", this.AFKeystoreWrapper);
            values.put("currency", this.AFInAppEventParameterName);
            values.put("receipt_data", hashMap2);
            if (obj != null) {
                values.put("extra_prms", obj);
            }
            values.putAll(AFInAppEventParameterName.AFInAppEventType().v().AFInAppEventParameterName());
            aFh1iSDK.AFInAppEventType((Map<String, ?>) values);
            aFh1iSDK.AFInAppEventType(new AFj1uSDK(this.registerClient).AFKeystoreWrapper(aFh1iSDK));
            AFInAppEventParameterName(context, aFh1iSDK);
            hashMap.put("dev_key", this.AFInAppEventType);
            hashMap.put("app_id", context.getPackageName());
            hashMap.put("uid", AppsFlyerLib.getInstance().getAppsFlyerUID(context));
            AFh1tSDK aFh1tSDK = AFb1rSDK.AFInAppEventParameterName().AFInAppEventType().valueOf().AFInAppEventType.AFLogger;
            String str2 = null;
            if (aFh1tSDK != null) {
                aFa1cSDK = new AFa1cSDK(aFh1tSDK.valueOf, aFh1tSDK.values);
            } else {
                aFa1cSDK = null;
            }
            if (aFa1cSDK != null) {
                str2 = aFa1cSDK.valueOf;
            }
            if (str2 != null) {
                hashMap.put("advertiserId", str2);
            }
            AFh1fSDK aFh1fSDK = (AFh1fSDK) new AFh1fSDK().AFInAppEventType(hashMap);
            aFh1fSDK.AFInAppEventType(new AFj1uSDK(this.registerClient).AFKeystoreWrapper(aFh1fSDK));
            final AFf1gSDK AFInAppEventParameterName2 = AFInAppEventParameterName(context, aFh1fSDK);
            aFh1fSDK.AFInAppEventParameterName = new AppsFlyerRequestListener() { // from class: com.appsflyer.internal.AFa1bSDK.3
                @Override // com.appsflyer.attribution.AppsFlyerRequestListener
                public final void onError(int i10, @NonNull String str3) {
                    ResponseNetwork responseNetwork;
                    if (i10 == 50 && (responseNetwork = ((AFf1qSDK) AFInAppEventParameterName2).f7765d) != null) {
                        str3 = responseNetwork.toString();
                    }
                    AFa1bSDK aFa1bSDK = AFa1bSDK.this;
                    AFa1bSDK.AFInAppEventType(false, aFa1bSDK.valueOf, aFa1bSDK.AFKeystoreWrapper, aFa1bSDK.AFInAppEventParameterName, str3);
                }

                @Override // com.appsflyer.attribution.AppsFlyerRequestListener
                public final void onSuccess() {
                    try {
                        JSONObject jSONObject = new JSONObject((String) ((AFf1qSDK) AFInAppEventParameterName2).f7765d.getBody());
                        AFLogger.afInfoLog("Validate response ok: ".concat(String.valueOf(jSONObject)));
                        boolean optBoolean = jSONObject.optBoolean("result");
                        AFa1bSDK aFa1bSDK = AFa1bSDK.this;
                        AFa1bSDK.AFInAppEventType(optBoolean, aFa1bSDK.valueOf, aFa1bSDK.AFKeystoreWrapper, aFa1bSDK.AFInAppEventParameterName, jSONObject.toString());
                    } catch (Exception e10) {
                        AFLogger.afErrorLog("Failed Validate request: ".concat(String.valueOf(e10)), e10);
                        AFa1bSDK aFa1bSDK2 = AFa1bSDK.this;
                        AFa1bSDK.AFInAppEventType(false, aFa1bSDK2.valueOf, aFa1bSDK2.AFKeystoreWrapper, aFa1bSDK2.AFInAppEventParameterName, e10.getMessage());
                    }
                }
            };
        } catch (Throwable th2) {
            if (AFb1rSDK.AFKeystoreWrapper != null) {
                AFLogger.afErrorLog("Failed Validate request + ex", th2);
                AFInAppEventType(false, this.valueOf, this.AFKeystoreWrapper, this.AFInAppEventParameterName, th2.getMessage());
            }
            AFLogger.afErrorLog(th2.getMessage(), th2);
        }
    }
}
