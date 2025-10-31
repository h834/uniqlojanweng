package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.FirebaseMessagingServiceListener;
import com.appsflyer.internal.AFe1aSDK;
import com.google.firebase.messaging.FirebaseMessagingService;

/* loaded from: classes.dex */
public final class AFg1lSDK {
    public static String AFInAppEventType;
    public final AFd1pSDK valueOf;

    static {
        StringBuilder sb2 = new StringBuilder("https://%sregister.%s/api/v");
        sb2.append(AFb1rSDK.AFInAppEventParameterName);
        AFInAppEventType = sb2.toString();
    }

    public AFg1lSDK(@NonNull Context context) {
        this.valueOf = AFb1rSDK.AFInAppEventParameterName().AFInAppEventType(context);
    }

    public static boolean AFInAppEventType(Context context) {
        if (AppsFlyerLib.getInstance().isStopped()) {
            return false;
        }
        try {
            String str = FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT;
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1bSDK.UNINSTALL, "An error occurred while trying to verify manifest declarations: ", th2);
        }
        if (!AFb1vSDK.valueOf(context, new Intent("com.google.firebase.MESSAGING_EVENT", null, context, FirebaseMessagingServiceListener.class))) {
            return false;
        }
        return true;
    }

    public static boolean AFKeystoreWrapper(@NonNull AFd1pSDK aFd1pSDK) {
        return aFd1pSDK.AFKeystoreWrapper("sentRegisterRequestToAF");
    }

    public static void AFKeystoreWrapper(String str) {
        AFd1fSDK AFInAppEventType2 = AFb1rSDK.AFInAppEventParameterName().AFInAppEventType();
        AFf1cSDK aFf1cSDK = new AFf1cSDK(str, AFInAppEventType2);
        AFe1aSDK w10 = AFInAppEventType2.w();
        w10.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(aFf1cSDK));
    }

    public final AFg1jSDK AFKeystoreWrapper() {
        String string;
        String string2;
        String AFKeystoreWrapper = this.valueOf.AFKeystoreWrapper("afUninstallToken", (String) null);
        long AFInAppEventParameterName = this.valueOf.AFInAppEventParameterName("afUninstallToken_received_time", 0L);
        boolean AFKeystoreWrapper2 = this.valueOf.AFKeystoreWrapper("afUninstallToken_queued");
        this.valueOf.AFKeystoreWrapper("afUninstallToken_queued", false);
        if (AFKeystoreWrapper == null && (string2 = AppsFlyerProperties.getInstance().getString("afUninstallToken")) != null) {
            AFKeystoreWrapper = string2.split(",")[r0.length - 1];
        }
        if (AFInAppEventParameterName == 0 && (string = AppsFlyerProperties.getInstance().getString("afUninstallToken")) != null) {
            String[] split = string.split(",");
            if (split.length >= 2) {
                try {
                    AFInAppEventParameterName = Long.parseLong(split[split.length - 2]);
                } catch (NumberFormatException unused) {
                }
            }
        }
        if (AFKeystoreWrapper != null) {
            return new AFg1jSDK(AFKeystoreWrapper, AFInAppEventParameterName, AFKeystoreWrapper2);
        }
        return null;
    }
}
