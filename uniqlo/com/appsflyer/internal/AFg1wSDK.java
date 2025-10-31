package com.appsflyer.internal;

import android.content.Context;
import android.media.AudioTrack;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFg1wSDK {
    Map<String, Object> AFInAppEventParameterName;

    @NonNull
    public final AFg1vSDK AFKeystoreWrapper;
    public volatile String AFLogger;
    public volatile String registerClient;

    @NonNull
    public final AFd1nSDK valueOf;
    public long values;
    public boolean AFInAppEventType = false;
    public volatile boolean unregisterClient = false;

    public AFg1wSDK(@NonNull AFd1nSDK aFd1nSDK, @NonNull AFg1vSDK aFg1vSDK) {
        this.valueOf = aFd1nSDK;
        this.AFKeystoreWrapper = aFg1vSDK;
    }

    private boolean AFKeystoreWrapper() {
        Map<String, Object> map = this.AFInAppEventParameterName;
        return (map == null || map.isEmpty()) ? false : true;
    }

    @NonNull
    public final Map<String, Object> AFInAppEventParameterName() {
        HashMap hashMap = new HashMap();
        if (AFKeystoreWrapper()) {
            hashMap.put("lvl", this.AFInAppEventParameterName);
        } else if (this.AFInAppEventType) {
            this.AFInAppEventParameterName = new HashMap();
            AFInAppEventType();
            this.AFInAppEventParameterName.put("error", "pending LVL response");
            hashMap.put("lvl", this.AFInAppEventParameterName);
        }
        return hashMap;
    }

    public final Map<String, Object> AFInAppEventType(Map<String, Object> map) {
        try {
            try {
                Object[] objArr = {map, this.valueOf.AFKeystoreWrapper};
                Map<Integer, Object> map2 = AFc1iSDK.afDebugLog;
                Object obj = map2.get(-2078882085);
                if (obj == null) {
                    obj = ((Class) AFc1iSDK.AFInAppEventParameterName(122 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (37616 - (Process.myTid() >> 22)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 35)).getDeclaredConstructor(Map.class, Context.class);
                    map2.put(-2078882085, obj);
                }
                return (Map) ((Constructor) obj).newInstance(objArr);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            AFLogger.afErrorLogForExcManagerOnly("AFCksmV3: reflection init failed", th3);
            return new HashMap();
        }
    }

    public final boolean valueOf() {
        return this.unregisterClient;
    }

    public final boolean values() {
        if (this.AFInAppEventType && !AFKeystoreWrapper()) {
            return true;
        }
        return false;
    }

    private static boolean AFKeystoreWrapper(Context context) {
        if (!(AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false) || AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false))) {
            AFb1rSDK.AFInAppEventParameterName();
            if (AFb1rSDK.AFKeystoreWrapper(context)) {
                return false;
            }
        }
        return true;
    }

    public final String valueOf(AFd1pSDK aFd1pSDK) {
        String str;
        boolean z10 = AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI, false);
        String AFKeystoreWrapper = aFd1pSDK.AFKeystoreWrapper("imeiCached", (String) null);
        if (z10 && AFc1vSDK.valueOf(this.registerClient)) {
            Context context = this.valueOf.AFKeystoreWrapper;
            if (context != null && AFKeystoreWrapper(context)) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    str = (String) telephonyManager.getClass().getMethod("getDeviceId", new Class[0]).invoke(telephonyManager, new Object[0]);
                } catch (InvocationTargetException e10) {
                    if (AFKeystoreWrapper != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(AFKeystoreWrapper));
                    } else {
                        AFKeystoreWrapper = null;
                    }
                    StringBuilder sb2 = new StringBuilder("WARNING: Can't collect IMEI because of missing permissions: ");
                    sb2.append(e10.getMessage());
                    AFLogger.afErrorLog(sb2.toString(), e10);
                } catch (Exception e11) {
                    if (AFKeystoreWrapper != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(AFKeystoreWrapper));
                    } else {
                        AFKeystoreWrapper = null;
                    }
                    StringBuilder sb3 = new StringBuilder("WARNING: Can't collect IMEI: other reason: ");
                    sb3.append(e11.getMessage());
                    AFLogger.afErrorLog(sb3.toString(), e11);
                }
                if (str == null) {
                    if (AFKeystoreWrapper != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(AFKeystoreWrapper));
                    } else {
                        AFKeystoreWrapper = null;
                    }
                    str = AFKeystoreWrapper;
                }
            }
            str = null;
        } else {
            if (this.registerClient != null) {
                str = this.registerClient;
            }
            str = null;
        }
        if (!AFc1vSDK.valueOf(str)) {
            aFd1pSDK.AFInAppEventParameterName("imeiCached", str);
            return str;
        }
        AFLogger.afInfoLog("IMEI was not collected.");
        return null;
    }

    public final void AFInAppEventType() {
        this.AFInAppEventParameterName.put("ttr", Long.valueOf(System.currentTimeMillis() - this.values));
        this.AFInAppEventParameterName.put("lvl_timestamp", Long.valueOf(this.values));
    }
}
