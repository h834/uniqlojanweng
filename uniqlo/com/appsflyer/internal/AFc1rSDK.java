package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFc1rSDK {
    public static JSONObject AFKeystoreWrapper(String str) {
        JSONObject valueOf = AFa1mSDK.valueOf(str);
        if (valueOf != null) {
            try {
                if (valueOf.has("ol_id")) {
                    String optString = valueOf.optString("ol_scheme", null);
                    String optString2 = valueOf.optString("ol_domain", null);
                    String optString3 = valueOf.optString("ol_ver", null);
                    if (optString != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_SCHEME, optString);
                    }
                    if (optString2 != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_DOMAIN, optString2);
                    }
                    if (optString3 != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_VERSION, optString3);
                    }
                }
            } catch (Throwable th2) {
                StringBuilder sb2 = new StringBuilder("Error in handleResponse: ");
                sb2.append(th2.getMessage());
                AFLogger.afErrorLogForExcManagerOnly(sb2.toString(), th2);
                AFb1rSDK.AFInAppEventParameterName().AFInAppEventType().i().valueOf();
                AFb1rSDK.AFInAppEventParameterName().AFInAppEventType().i().AFKeystoreWrapper();
            }
        }
        return valueOf;
    }
}
