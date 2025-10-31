package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFb1gSDK implements AFb1aSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static final int AFKeystoreWrapper;

    /* renamed from: e, reason: collision with root package name */
    private static long f7700e = 0;
    private static int unregisterClient = 0;

    /* renamed from: v, reason: collision with root package name */
    private static int f7701v = 1;
    private final AFd1fSDK AFLogger;
    private List<String> values = new ArrayList();
    private boolean AFInAppEventParameterName = true;

    @NonNull
    private final Map<String, Object> AFInAppEventType = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private boolean f7702d = true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
    private int valueOf = 0;
    private boolean registerClient = false;

    static {
        AFLogger();
        AFKeystoreWrapper = 98166;
        int i10 = f7701v + 45;
        unregisterClient = i10 % 128;
        int i11 = i10 % 2;
    }

    public AFb1gSDK(AFd1fSDK aFd1fSDK) {
        this.AFLogger = aFd1fSDK;
    }

    public static void AFLogger() {
        f7700e = 6393963433167026020L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v7, types: [char[]] */
    private static void a(String str, int i10, Object[] objArr) {
        char c10;
        boolean z10;
        if (str != 0) {
            c10 = '_';
        } else {
            c10 = '6';
        }
        if (c10 != '6') {
            int i11 = $11 + 87;
            $10 = i11 % 128;
            int i12 = i11 % 2;
            str = str.toCharArray();
        }
        AFj1eSDK aFj1eSDK = new AFj1eSDK();
        char[] values = AFj1eSDK.values(f7700e ^ 5867573198490634018L, (char[]) str, i10);
        aFj1eSDK.AFInAppEventParameterName = 4;
        while (true) {
            int i13 = aFj1eSDK.AFInAppEventParameterName;
            if (i13 < values.length) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                String str2 = new String(values, 4, values.length - 4);
                int i14 = $11 + 113;
                $10 = i14 % 128;
                int i15 = i14 % 2;
                objArr[0] = str2;
                return;
            }
            int i16 = $11 + 59;
            int i17 = i16 % 128;
            $10 = i17;
            int i18 = i16 % 2;
            aFj1eSDK.values = i13 - 4;
            values[i13] = (char) ((values[i13] ^ values[i13 % 4]) ^ (r2 * (f7700e ^ 5867573198490634018L)));
            aFj1eSDK.AFInAppEventParameterName = i13 + 1;
            int i19 = i17 + 27;
            $11 = i19 % 128;
            int i20 = i19 % 2;
        }
    }

    private boolean afInfoLog() {
        boolean z10;
        int i10 = f7701v + 101;
        unregisterClient = i10 % 128;
        int i11 = i10 % 2;
        boolean AFKeystoreWrapper2 = this.AFLogger.AFInAppEventType().AFKeystoreWrapper("participantInProxy");
        int i12 = unregisterClient + 59;
        f7701v = i12 % 128;
        if (i12 % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return AFKeystoreWrapper2;
        }
        throw null;
    }

    private static float d() {
        float nextFloat = new Random().nextFloat();
        int i10 = f7701v + 29;
        unregisterClient = i10 % 128;
        int i11 = i10 % 2;
        return nextFloat;
    }

    private void force() {
        char c10;
        int i10 = unregisterClient + 121;
        f7701v = i10 % 128;
        int i11 = i10 % 2;
        this.AFLogger.AFInAppEventType().AFInAppEventParameterName("participantInProxy");
        int i12 = unregisterClient + 23;
        f7701v = i12 % 128;
        if (i12 % 2 == 0) {
            c10 = 'c';
        } else {
            c10 = '0';
        }
        if (c10 != '0') {
            int i13 = 0 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r5.registerClient != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean i() {
        boolean z10;
        char c10;
        char c11;
        boolean z11;
        if (this.f7702d) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i10 = unregisterClient + 53;
            int i11 = i10 % 128;
            f7701v = i11;
            if (i10 % 2 == 0) {
                c11 = 16;
            } else {
                c11 = 'Y';
            }
            if (c11 == 'Y') {
                if (!this.AFInAppEventParameterName) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    int i12 = i11 + 83;
                    unregisterClient = i12 % 128;
                    int i13 = i12 % 2;
                }
                return true;
            }
            throw null;
        }
        int i14 = unregisterClient + 59;
        f7701v = i14 % 128;
        if (i14 % 2 == 0) {
            c10 = '6';
        } else {
            c10 = '(';
        }
        if (c10 == '(') {
            return false;
        }
        int i15 = 18 / 0;
        return false;
    }

    private synchronized void registerClient() {
        char c10;
        char c11;
        int i10 = f7701v;
        int i11 = i10 + 117;
        unregisterClient = i11 % 128;
        if (i11 % 2 != 0) {
            c10 = ' ';
        } else {
            c10 = 'B';
        }
        if (c10 != ' ') {
            if (this.registerClient) {
                int i12 = i10 + 39;
                unregisterClient = i12 % 128;
                if (i12 % 2 != 0) {
                    c11 = 30;
                } else {
                    c11 = 'S';
                }
                if (c11 != 30) {
                    return;
                }
                int i13 = 72 / 0;
                return;
            }
            this.registerClient = true;
            try {
                AFKeystoreWrapper("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
                return;
            } catch (Throwable th2) {
                AFLogger.INSTANCE.e(AFg1bSDK.PROXY, "Error while starting remote debugger", th2, true, true, true);
                return;
            }
        }
        throw null;
    }

    private static String unregisterClient() {
        int i10 = unregisterClient + 97;
        int i11 = i10 % 128;
        f7701v = i11;
        int i12 = i10 % 2;
        int i13 = i11 + 109;
        unregisterClient = i13 % 128;
        int i14 = i13 % 2;
        return "6.14.2";
    }

    private synchronized void v() {
        char c10;
        this.values = new ArrayList();
        this.valueOf = 0;
        int i10 = unregisterClient + 31;
        f7701v = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 'C';
        } else {
            c10 = '.';
        }
        if (c10 == 'C') {
            throw null;
        }
    }

    @NonNull
    private synchronized Map<String, Object> w() {
        char c10;
        Map<String, Object> map;
        int i10 = unregisterClient + 65;
        f7701v = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 26;
        } else {
            c10 = '+';
        }
        if (c10 != 26) {
            this.AFInAppEventType.put("data", this.values);
            v();
            map = this.AFInAppEventType;
        } else {
            this.AFInAppEventType.put("data", this.values);
            v();
            map = this.AFInAppEventType;
            int i11 = 53 / 0;
        }
        return map;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final void AFInAppEventParameterName(String str, String... strArr) {
        int i10 = unregisterClient + 59;
        f7701v = i10 % 128;
        char c10 = i10 % 2 == 0 ? '\r' : 'I';
        AFKeystoreWrapper("public_api_call", str, strArr);
        if (c10 == 'I') {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final boolean AFInAppEventType() {
        boolean valueOf = valueOf(AFInAppEventType(this.AFLogger.e().AFInAppEventType.AFKeystoreWrapper), AFInAppEventType(this.AFLogger.e().AFInAppEventType.AFInAppEventParameterName));
        if ((valueOf ? '\f' : 'W') != '\f') {
            valueOf();
            AFKeystoreWrapper();
            int i10 = f7701v + 111;
            unregisterClient = i10 % 128;
            int i11 = i10 % 2;
        } else {
            int i12 = f7701v + 69;
            unregisterClient = i12 % 128;
            char c10 = i12 % 2 != 0 ? '?' : 'a';
            registerClient();
            if (c10 != 'a') {
                int i13 = 17 / 0;
            }
        }
        return valueOf;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized void AFKeystoreWrapper() {
        int i10 = f7701v + 11;
        int i11 = i10 % 128;
        unregisterClient = i11;
        int i12 = i10 % 2;
        if ((!this.registerClient ? (char) 30 : '!') == 30 && !this.AFInAppEventParameterName) {
            int i13 = i11 + 1;
            f7701v = i13 % 128;
            if ((i13 % 2 == 0 ? 'O' : (char) 24) == 24) {
                return;
            } else {
                throw null;
            }
        }
        this.registerClient = false;
        this.AFInAppEventParameterName = false;
        try {
            AFKeystoreWrapper("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1bSDK.PROXY, "Error while stopping remote debugger", th2, true, true, true);
        }
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final boolean e() {
        char c10;
        int i10 = unregisterClient + 97;
        f7701v = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = '.';
        } else {
            c10 = '6';
        }
        if (c10 != '.') {
            return this.registerClient;
        }
        int i11 = 72 / 0;
        return this.registerClient;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized void valueOf() {
        int i10 = unregisterClient + 57;
        f7701v = i10 % 128;
        if ((i10 % 2 == 0 ? 'B' : '\r') != 'B') {
            this.AFInAppEventParameterName = false;
            values();
        } else {
            this.AFInAppEventParameterName = false;
            values();
        }
        v();
        int i11 = unregisterClient + 25;
        f7701v = i11 % 128;
        int i12 = i11 % 2;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final synchronized void values() {
        int i10 = unregisterClient + 91;
        f7701v = i10 % 128;
        if (i10 % 2 == 0) {
            this.AFInAppEventType.clear();
            this.values.clear();
        } else {
            this.AFInAppEventType.clear();
            this.values.clear();
        }
        this.valueOf = 0;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final void AFInAppEventParameterName(String str, String str2) {
        int i10 = unregisterClient + 11;
        f7701v = i10 % 128;
        int i11 = i10 % 2;
        AFKeystoreWrapper((String) null, str, str2);
        int i12 = unregisterClient + 123;
        f7701v = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final void AFInAppEventParameterName() {
        int i10 = f7701v + 109;
        unregisterClient = i10 % 128;
        if (i10 % 2 != 0) {
        }
        this.f7702d = false;
    }

    private synchronized void AFInAppEventParameterName(String str, PackageManager packageManager, AFg1wSDK aFg1wSDK, AFd1oSDK aFd1oSDK) {
        int i10 = unregisterClient + 27;
        f7701v = i10 % 128;
        int i11 = i10 % 2;
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        String string = appsFlyerProperties.getString("remote_debug_static_data");
        this.AFInAppEventType.clear();
        if (string != null) {
            try {
                this.AFInAppEventType.putAll(AFa1mSDK.AFInAppEventParameterName(new JSONObject(string)));
            } catch (Throwable unused) {
            }
        } else {
            AFb1rSDK AFInAppEventParameterName = AFb1rSDK.AFInAppEventParameterName();
            AFh1tSDK aFh1tSDK = AFb1rSDK.AFInAppEventParameterName().AFInAppEventType().valueOf().AFInAppEventType.AFLogger;
            String str2 = null;
            AFa1cSDK aFa1cSDK = aFh1tSDK != null ? new AFa1cSDK(aFh1tSDK.valueOf, aFh1tSDK.values) : null;
            if (!(aFa1cSDK == null)) {
                int i12 = unregisterClient + 73;
                f7701v = i12 % 128;
                int i13 = i12 % 2;
                str2 = aFa1cSDK.valueOf;
            }
            valueOf(str2, aFg1wSDK.registerClient, aFd1oSDK.AFInAppEventType);
            StringBuilder sb2 = new StringBuilder("6.14.2.");
            sb2.append(AFb1rSDK.values);
            values(sb2.toString(), AFInAppEventParameterName.AFInAppEventType().v().AFLogger, appsFlyerProperties.getString("KSAppsFlyerId"), appsFlyerProperties.getString("uid"));
            try {
                AFInAppEventType(str, String.valueOf(packageManager.getPackageInfo(str, 0).versionCode), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
            } catch (Throwable unused2) {
            }
            appsFlyerProperties.set("remote_debug_static_data", new JSONObject(this.AFInAppEventType).toString());
            int i14 = unregisterClient + 43;
            f7701v = i14 % 128;
            if (i14 % 2 == 0) {
            }
        }
        this.AFInAppEventType.put("launch_counter", String.valueOf(this.AFLogger.valueOf().values.valueOf("appsFlyerCount", 0)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x005e, code lost:
    
        if ((r6.length() > 0 ? '9' : 11) != 11) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void valueOf(String str, String str2, String str3) {
        try {
            Map<String, Object> map = this.AFInAppEventType;
            Object[] objArr = new Object[1];
            a("ྦྷ࿅ꓫ哟齜\uf45b羱ⓧ컛", ViewConfiguration.getMaximumFlingVelocity() >> 16, objArr);
            map.put(((String) objArr[0]).intern(), Build.BRAND);
            this.AFInAppEventType.put("model", Build.MODEL);
            this.AFInAppEventType.put("platform", "Android");
            this.AFInAppEventType.put("platform_version", Build.VERSION.RELEASE);
            if (str != null) {
                try {
                    int i10 = unregisterClient + 117;
                    f7701v = i10 % 128;
                    if (i10 % 2 == 0) {
                        int i11 = 22 / 0;
                        if (str.length() > 0) {
                            this.AFInAppEventType.put("advertiserId", str);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if ((str2 != null ? '\r' : '^') != '^' && str2.length() > 0) {
                int i12 = unregisterClient + 121;
                f7701v = i12 % 128;
                if (i12 % 2 == 0) {
                    this.AFInAppEventType.put("imei", str2);
                    throw null;
                }
                this.AFInAppEventType.put("imei", str2);
            }
            if (str3 != null && str3.length() > 0) {
                int i13 = unregisterClient + 87;
                f7701v = i13 % 128;
                if (i13 % 2 == 0) {
                    this.AFInAppEventType.put("android_id", str3);
                    int i14 = 75 / 0;
                } else {
                    this.AFInAppEventType.put("android_id", str3);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final void AFKeystoreWrapper(Throwable th2) {
        String message;
        int i10 = f7701v + 109;
        unregisterClient = i10 % 128;
        if (i10 % 2 == 0) {
            Throwable cause = th2.getCause();
            String simpleName = th2.getClass().getSimpleName();
            if ((cause == null ? 'R' : (char) 28) != 28) {
                int i11 = f7701v + 105;
                unregisterClient = i11 % 128;
                if (!(i11 % 2 != 0)) {
                    message = th2.getMessage();
                } else {
                    th2.getMessage();
                    throw null;
                }
            } else {
                message = cause.getMessage();
                int i12 = unregisterClient + 35;
                f7701v = i12 % 128;
                int i13 = i12 % 2;
            }
            AFKeystoreWrapper("exception", simpleName, AFInAppEventParameterName(message, cause == null ? th2.getStackTrace() : cause.getStackTrace()));
            return;
        }
        th2.getCause();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0047, code lost:
    
        if (r4 == null) goto L14;
     */
    @Override // com.appsflyer.internal.AFb1aSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void values(String str, PackageManager packageManager) {
        AFe1vSDK valueOf;
        int i10 = unregisterClient + 23;
        f7701v = i10 % 128;
        try {
            if (!(i10 % 2 == 0)) {
                valueOf = this.AFLogger.values().valueOf(AFInAppEventType(str, packageManager), this.AFLogger.v().AFLogger);
                if (valueOf == null) {
                    AFLogger.afErrorLogForExcManagerOnly("could not send null proxy data", new NullPointerException("request was null"));
                    int i11 = f7701v + 3;
                    unregisterClient = i11 % 128;
                    if ((i11 % 2 != 0 ? '>' : 'Y') != 'Y') {
                        int i12 = 6 / 0;
                        return;
                    }
                    return;
                }
                this.AFLogger.AFKeystoreWrapper().execute(new f(valueOf, 1));
                return;
            }
            valueOf = this.AFLogger.values().valueOf(AFInAppEventType(str, packageManager), this.AFLogger.v().AFLogger);
            int i13 = 61 / 0;
        } catch (Throwable th2) {
            AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th2);
        }
    }

    private Map<String, Object> AFInAppEventType(String str, PackageManager packageManager) {
        int i10 = f7701v + 45;
        unregisterClient = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventParameterName(str, packageManager, this.AFLogger.v(), this.AFLogger.getLevel());
        Map<String, Object> w10 = w();
        int i12 = f7701v + 27;
        unregisterClient = i12 % 128;
        int i13 = i12 % 2;
        return w10;
    }

    private synchronized void AFInAppEventType(String str, String str2, String str3, String str4) {
        try {
            if (str != null) {
                int i10 = unregisterClient + 11;
                f7701v = i10 % 128;
                if (i10 % 2 != 0) {
                    if (str.length() > 0) {
                        this.AFInAppEventType.put("app_id", str);
                    }
                } else {
                    throw null;
                }
            }
            if ((str2 != null ? (char) 16 : '[') == 16) {
                int i11 = unregisterClient + 115;
                f7701v = i11 % 128;
                int i12 = i11 % 2;
                if (str2.length() > 0) {
                    int i13 = f7701v + 53;
                    unregisterClient = i13 % 128;
                    if (!(i13 % 2 == 0)) {
                        this.AFInAppEventType.put("app_version", str2);
                        throw null;
                    }
                    this.AFInAppEventType.put("app_version", str2);
                }
            }
            if (str3 != null) {
                int i14 = unregisterClient + 7;
                f7701v = i14 % 128;
                int i15 = i14 % 2;
                if (!(str3.length() <= 0)) {
                    int i16 = unregisterClient + 85;
                    f7701v = i16 % 128;
                    if (i16 % 2 == 0) {
                        this.AFInAppEventType.put(AppsFlyerProperties.CHANNEL, str3);
                        throw null;
                    }
                    this.AFInAppEventType.put(AppsFlyerProperties.CHANNEL, str3);
                }
            }
            if (str4 != null) {
                if (str4.length() > 0) {
                    this.AFInAppEventType.put("preInstall", str4);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private synchronized boolean valueOf(AFh1dSDK aFh1dSDK, AFh1dSDK aFh1dSDK2) {
        boolean z10;
        if (aFh1dSDK == null) {
            int i10 = f7701v + 111;
            unregisterClient = i10 % 128;
            int i11 = i10 % 2;
            force();
            return false;
        }
        if (!aFh1dSDK.AFInAppEventType()) {
            int i12 = f7701v + 107;
            unregisterClient = i12 % 128;
            return i12 % 2 != 0;
        }
        if (this.AFLogger.valueOf().values.valueOf("appsFlyerCount", 0) <= aFh1dSDK.valueOf) {
            int i13 = unregisterClient + 17;
            f7701v = i13 % 128;
            int i14 = i13 % 2;
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        if (!AFInAppEventParameterName(aFh1dSDK, aFh1dSDK2)) {
            return false;
        }
        if ((!AFKeystoreWrapper(aFh1dSDK.AFInAppEventType) ? 'L' : '\n') == 'L') {
            return false;
        }
        if ((!AFInAppEventParameterName(aFh1dSDK.unregisterClient) ? 'T' : 'E') == 'E') {
            return true;
        }
        int i15 = f7701v;
        int i16 = i15 + 41;
        unregisterClient = i16 % 128;
        int i17 = i16 % 2;
        int i18 = i15 + 35;
        unregisterClient = i18 % 128;
        int i19 = i18 % 2;
        return false;
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final void AFKeystoreWrapper(String str, int i10, String str2) {
        int i11 = f7701v + 61;
        unregisterClient = i11 % 128;
        if (!(i11 % 2 == 0)) {
            AFKeystoreWrapper("server_response", str, str2, String.valueOf(i10));
        } else {
            AFKeystoreWrapper("server_response", str, String.valueOf(i10), str2);
        }
        int i12 = unregisterClient + 67;
        f7701v = i12 % 128;
        if ((i12 % 2 == 0 ? '7' : '<') != '7') {
        } else {
            throw null;
        }
    }

    private synchronized void AFKeystoreWrapper(String str, String str2, String... strArr) {
        String obj;
        boolean z10;
        int i10 = f7701v + 113;
        unregisterClient = i10 % 128;
        if (i10 % 2 != 0) {
            i();
            throw null;
        }
        if (!i() || this.valueOf >= 98304) {
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            String join = TextUtils.join(", ", strArr);
            if (str != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(currentTimeMillis);
                sb2.append(" ");
                sb2.append(Thread.currentThread().getId());
                sb2.append(" _/AppsFlyer_6.14.2 [");
                sb2.append(str);
                sb2.append("] ");
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(join);
                obj = sb2.toString();
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(currentTimeMillis);
                sb3.append(" ");
                sb3.append(Thread.currentThread().getId());
                sb3.append(" ");
                sb3.append(str2);
                sb3.append("/AppsFlyer_6.14.2 ");
                sb3.append(join);
                obj = sb3.toString();
            }
            int length = this.valueOf + (obj.length() << 1);
            int i11 = AFKeystoreWrapper;
            if (length <= i11) {
                z10 = false;
            } else {
                int i12 = f7701v + 55;
                unregisterClient = i12 % 128;
                int i13 = i12 % 2;
                obj = obj.substring(0, (i11 - this.valueOf) / 2);
                z10 = true;
            }
            this.values.add(obj);
            this.valueOf += obj.length() << 1;
            if (z10) {
                int i14 = unregisterClient + 125;
                f7701v = i14 % 128;
                if (i14 % 2 == 0) {
                    this.values.add("+~+~ The limit has been exceeded, and no more data is available. +~+~");
                    this.valueOf %= 23327;
                } else {
                    this.values.add("+~+~ The limit has been exceeded, and no more data is available. +~+~");
                    this.valueOf += 138;
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.appsflyer.internal.AFb1aSDK
    public final void values(String str, String str2) {
        int i10 = unregisterClient + 95;
        f7701v = i10 % 128;
        int i11 = i10 % 2;
        AFKeystoreWrapper("server_request", str, str2);
        int i12 = unregisterClient + 49;
        f7701v = i12 % 128;
        int i13 = i12 % 2;
    }

    private synchronized void values(String str, String str2, String str3, String str4) {
        int i10 = f7701v + 95;
        unregisterClient = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                this.AFInAppEventType.put("sdk_version", str);
                if (!(str2 == null)) {
                    if ((str2.length() > 0 ? (char) 16 : 'N') == 16) {
                        this.AFInAppEventType.put("devkey", str2);
                    }
                }
                if (str3 != null && str3.length() > 0) {
                    int i11 = unregisterClient + 67;
                    f7701v = i11 % 128;
                    if ((i11 % 2 == 0 ? 'S' : '\"') != 'S') {
                        this.AFInAppEventType.put("originalAppsFlyerId", str3);
                    } else {
                        this.AFInAppEventType.put("originalAppsFlyerId", str3);
                        int i12 = 46 / 0;
                    }
                }
                if (str4 != null) {
                    int i13 = f7701v + 11;
                    unregisterClient = i13 % 128;
                    int i14 = i13 % 2;
                    if (str4.length() > 0) {
                        this.AFInAppEventType.put("uid", str4);
                    }
                }
            } else {
                this.AFInAppEventType.put("sdk_version", str);
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean AFInAppEventType(float f10) {
        double d5 = f10;
        if (d5 >= 1.0d) {
            return true;
        }
        if (d5 <= 0.0d) {
            int i10 = unregisterClient + 103;
            f7701v = i10 % 128;
            return i10 % 2 == 0;
        }
        if (!(d() <= f10)) {
            int i11 = f7701v + 47;
            unregisterClient = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        int i13 = f7701v + 37;
        unregisterClient = i13 % 128;
        int i14 = i13 % 2;
        return true;
    }

    private static String[] AFInAppEventParameterName(String str, StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            String[] strArr = {str};
            int i10 = f7701v + 37;
            unregisterClient = i10 % 128;
            if (i10 % 2 == 0) {
                return strArr;
            }
            int i11 = 40 / 0;
            return strArr;
        }
        String[] strArr2 = new String[stackTraceElementArr.length + 1];
        strArr2[0] = str;
        int i12 = unregisterClient + 49;
        f7701v = i12 % 128;
        int i13 = i12 % 2;
        int i14 = 1;
        while (true) {
            if (i14 >= stackTraceElementArr.length) {
                return strArr2;
            }
            int i15 = unregisterClient + 115;
            f7701v = i15 % 128;
            int i16 = i15 % 2;
            strArr2[i14] = stackTraceElementArr[i14].toString();
            i14++;
        }
    }

    private static AFh1dSDK AFInAppEventType(AFh1aSDK aFh1aSDK) {
        int i10 = f7701v;
        int i11 = i10 + 77;
        unregisterClient = i11 % 128;
        int i12 = i11 % 2;
        if ((aFh1aSDK != null ? 'K' : (char) 4) == 4) {
            return null;
        }
        int i13 = i10 + 17;
        unregisterClient = i13 % 128;
        int i14 = i13 % 2;
        AFh1hSDK aFh1hSDK = aFh1aSDK.AFInAppEventParameterName;
        if (!(aFh1hSDK != null)) {
            return null;
        }
        return aFh1hSDK.values;
    }

    private void values(boolean z10) {
        int i10 = unregisterClient + 81;
        f7701v = i10 % 128;
        int i11 = i10 % 2;
        this.AFLogger.AFInAppEventType().AFKeystoreWrapper("participantInProxy", z10);
        int i12 = f7701v + 39;
        unregisterClient = i12 % 128;
        if ((i12 % 2 != 0 ? 'P' : '1') == '1') {
        } else {
            throw null;
        }
    }

    private boolean AFKeystoreWrapper(String str) {
        int i10 = f7701v + 57;
        unregisterClient = i10 % 128;
        int i11 = i10 % 2;
        if (!(AFc1vSDK.AFInAppEventType(str))) {
            Context context = this.AFLogger.valueOf().valueOf.AFKeystoreWrapper;
            return str.equals(AFb1vSDK.values(context, context.getPackageName()));
        }
        int i12 = f7701v + 107;
        unregisterClient = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
        return true;
    }

    private boolean AFInAppEventParameterName(@NonNull AFh1dSDK aFh1dSDK, AFh1dSDK aFh1dSDK2) {
        boolean AFInAppEventType;
        int i10 = f7701v + 7;
        unregisterClient = i10 % 128;
        if (i10 % 2 != 0) {
            aFh1dSDK.equals(aFh1dSDK2);
            throw null;
        }
        if (!(aFh1dSDK.equals(aFh1dSDK2) ? false : true)) {
            AFInAppEventType = afInfoLog();
        } else {
            AFInAppEventType = AFInAppEventType(aFh1dSDK.AFInAppEventParameterName);
            values(AFInAppEventType);
        }
        int i11 = unregisterClient + 31;
        f7701v = i11 % 128;
        int i12 = i11 % 2;
        return AFInAppEventType;
    }

    private static boolean AFInAppEventParameterName(String str) {
        int i10 = unregisterClient + 71;
        f7701v = i10 % 128;
        if (i10 % 2 != 0) {
            if (AFc1vSDK.AFInAppEventType(str)) {
                return true;
            }
            new AFe1xSDK();
            boolean valueOf = AFe1xSDK.valueOf(unregisterClient(), str);
            int i11 = f7701v + 11;
            unregisterClient = i11 % 128;
            if (i11 % 2 == 0) {
                return valueOf;
            }
            int i12 = 2 / 0;
            return valueOf;
        }
        AFc1vSDK.AFInAppEventType(str);
        throw null;
    }
}
