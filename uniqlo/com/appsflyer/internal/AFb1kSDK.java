package com.appsflyer.internal;

import com.appsflyer.AFLogger;

/* loaded from: classes.dex */
public final class AFb1kSDK {
    private static String AFInAppEventType;
    private static String AFKeystoreWrapper;

    public static void AFInAppEventType(String str) {
        if (AFKeystoreWrapper == null) {
            values(AFb1rSDK.AFInAppEventParameterName().AFInAppEventType().v().AFLogger);
        }
        String str2 = AFKeystoreWrapper;
        if (str2 != null) {
            AFLogger.afInfoLog(str.replace(str2, AFInAppEventType));
        }
    }

    public static void values(String str) {
        AFKeystoreWrapper = str;
        if (str == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (i10 != 0 && i10 != str.length() - 1) {
                sb2.append("*");
            } else {
                sb2.append(str.charAt(i10));
            }
        }
        AFInAppEventType = sb2.toString();
    }
}
