package com.appsflyer.internal;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFd1xSDK;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import zr.l0;

/* loaded from: classes.dex */
public final class AFg1iSDK implements AFg1mSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int afDebugLog = 0;
    private static int afVerboseLog = -538585038;
    private static int afWarnLog = 1;

    @NotNull
    private final AFi1pSDK AFInAppEventParameterName;

    @NotNull
    private final AFd1xSDK AFInAppEventType;

    @NotNull
    private final AFj1zSDK AFKeystoreWrapper;

    @NotNull
    private final AFd1sSDK AFLogger;

    @NotNull
    private final AFg1qSDK afInfoLog;

    @NotNull
    private final yr.d afRDLog;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final AFg1wSDK f7791d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private final AFd1pSDK f7792e;

    @NotNull
    private final AFd1nSDK force;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private final yr.d f7793i;

    @NotNull
    private final AFi1vSDK registerClient;

    @NotNull
    private final AFh1wSDK unregisterClient;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final AFd1oSDK f7794v;

    @NotNull
    private final AFb1ySDK valueOf;

    @NotNull
    private final Context values;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final AFb1cSDK f7795w;

    @Metadata
    /* renamed from: com.appsflyer.internal.AFg1iSDK$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass2 extends ms.j implements Function0<SimpleDateFormat> {
        public static final AnonymousClass2 AFKeystoreWrapper = new AnonymousClass2();

        public AnonymousClass2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFg1iSDK$4, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass4 extends ms.j implements Function0<AppsFlyerProperties> {
        public static final AnonymousClass4 valueOf = new AnonymousClass4();

        public AnonymousClass4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
        public final AppsFlyerProperties invoke() {
            return AppsFlyerProperties.getInstance();
        }
    }

    public AFg1iSDK(@NotNull Context context, @NotNull AFi1pSDK aFi1pSDK, @NotNull AFd1xSDK aFd1xSDK, @NotNull AFj1zSDK aFj1zSDK, @NotNull AFb1ySDK aFb1ySDK, @NotNull AFh1wSDK aFh1wSDK, @NotNull AFd1pSDK aFd1pSDK, @NotNull AFd1sSDK aFd1sSDK, @NotNull AFi1vSDK aFi1vSDK, @NotNull AFg1wSDK aFg1wSDK, @NotNull AFb1cSDK aFb1cSDK, @NotNull AFd1nSDK aFd1nSDK, @NotNull AFg1qSDK aFg1qSDK, @NotNull AFd1oSDK aFd1oSDK) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(aFi1pSDK, "");
        Intrinsics.checkNotNullParameter(aFd1xSDK, "");
        Intrinsics.checkNotNullParameter(aFj1zSDK, "");
        Intrinsics.checkNotNullParameter(aFb1ySDK, "");
        Intrinsics.checkNotNullParameter(aFh1wSDK, "");
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
        Intrinsics.checkNotNullParameter(aFd1sSDK, "");
        Intrinsics.checkNotNullParameter(aFi1vSDK, "");
        Intrinsics.checkNotNullParameter(aFg1wSDK, "");
        Intrinsics.checkNotNullParameter(aFb1cSDK, "");
        Intrinsics.checkNotNullParameter(aFd1nSDK, "");
        Intrinsics.checkNotNullParameter(aFg1qSDK, "");
        Intrinsics.checkNotNullParameter(aFd1oSDK, "");
        this.values = context;
        this.AFInAppEventParameterName = aFi1pSDK;
        this.AFInAppEventType = aFd1xSDK;
        this.AFKeystoreWrapper = aFj1zSDK;
        this.valueOf = aFb1ySDK;
        this.unregisterClient = aFh1wSDK;
        this.f7792e = aFd1pSDK;
        this.AFLogger = aFd1sSDK;
        this.registerClient = aFi1vSDK;
        this.f7791d = aFg1wSDK;
        this.f7795w = aFb1cSDK;
        this.force = aFd1nSDK;
        this.afInfoLog = aFg1qSDK;
        this.f7794v = aFd1oSDK;
        this.f7793i = yr.e.a(AnonymousClass4.valueOf);
        this.afRDLog = yr.e.a(AnonymousClass2.AFKeystoreWrapper);
    }

    private final void AFInAppEventType(Map<String, Object> map) {
        try {
            long j10 = this.values.getPackageManager().getPackageInfo(this.values.getPackageName(), 0).firstInstallTime;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            map.put("installDate", simpleDateFormat.format(new Date(j10)));
            int i10 = afWarnLog + 45;
            afDebugLog = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e10);
        }
    }

    private final AppsFlyerProperties AFKeystoreWrapper() {
        int i10 = afDebugLog + 31;
        afWarnLog = i10 % 128;
        if (!(i10 % 2 == 0)) {
            return (AppsFlyerProperties) this.f7793i.getValue();
        }
        int i11 = 8 / 0;
        return (AppsFlyerProperties) this.f7793i.getValue();
    }

    private void AFLogger(@NotNull Map<String, Object> map) {
        int i10 = afWarnLog + 65;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        String string = AFKeystoreWrapper().getString(AppsFlyerProperties.ONELINK_ID);
        String string2 = AFKeystoreWrapper().getString(AppsFlyerProperties.ONELINK_VERSION);
        if ((string != null ? '\'' : '2') != '2') {
            map.put("onelink_id", string);
            int i12 = afDebugLog + 89;
            afWarnLog = i12 % 128;
            int i13 = i12 % 2;
        }
        if ((string2 != null ? '!' : 'Q') != '!') {
            return;
        }
        map.put("onelink_ver", string2);
    }

    private void AFLogger$LogLevel(@NotNull Map<String, Object> map) {
        boolean z10;
        char c10;
        int i10 = afDebugLog + 79;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        AFa1cSDK AFInAppEventType = AFb1uSDK.AFInAppEventType(this.values.getContentResolver());
        if (AFInAppEventType != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return;
        }
        int i12 = afDebugLog + 15;
        afWarnLog = i12 % 128;
        if (i12 % 2 == 0) {
            c10 = '1';
        } else {
            c10 = 16;
        }
        if (c10 != '1') {
            map.put("amazon_aid", AFInAppEventType.valueOf);
            map.put("amazon_aid_limit", String.valueOf(AFInAppEventType.values));
        } else {
            map.put("amazon_aid", AFInAppEventType.valueOf);
            map.put("amazon_aid_limit", String.valueOf(AFInAppEventType.values));
            int i13 = 91 / 0;
        }
    }

    private void AFPurchaseDetails(@NotNull Map<String, Object> map) {
        char c10;
        Intrinsics.checkNotNullParameter(map, "");
        boolean AFInAppEventType = AFg1lSDK.AFInAppEventType(this.values);
        AFLogger.afDebugLog("didConfigureTokenRefreshService=".concat(String.valueOf(AFInAppEventType)));
        if (!AFInAppEventType) {
            c10 = 'D';
        } else {
            c10 = 20;
        }
        if (c10 != 20) {
            int i10 = afWarnLog + 7;
            afDebugLog = i10 % 128;
            int i11 = i10 % 2;
            map.put("tokenRefreshConfigured", Boolean.FALSE);
            int i12 = afWarnLog + 99;
            afDebugLog = i12 % 128;
            int i13 = i12 % 2;
        }
        map.put("registeredUninstall", Boolean.valueOf(AFg1lSDK.AFKeystoreWrapper(this.f7792e)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
    
        r13 = r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void a(int i10, int i11, int i12, boolean z10, String str, Object[] objArr) {
        char[] cArr;
        boolean z11;
        char c10;
        boolean z12;
        if (str != null) {
            cArr = str.toCharArray();
        }
        char[] cArr2 = cArr;
        AFj1fSDK aFj1fSDK = new AFj1fSDK();
        char[] cArr3 = new char[i11];
        aFj1fSDK.AFKeystoreWrapper = 0;
        while (true) {
            int i13 = aFj1fSDK.AFKeystoreWrapper;
            if (i13 < i11) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                break;
            }
            char c11 = cArr2[i13];
            aFj1fSDK.valueOf = c11;
            char c12 = (char) (c11 + i10);
            cArr3[i13] = c12;
            cArr3[i13] = (char) (c12 - ((int) (afVerboseLog ^ (-8746108755996452782L))));
            aFj1fSDK.AFKeystoreWrapper = i13 + 1;
        }
        if (i12 > 0) {
            int i14 = $11 + 117;
            $10 = i14 % 128;
            int i15 = i14 % 2;
            aFj1fSDK.values = i12;
            char[] cArr4 = new char[i11];
            System.arraycopy(cArr3, 0, cArr4, 0, i11);
            int i16 = aFj1fSDK.values;
            System.arraycopy(cArr4, 0, cArr3, i11 - i16, i16);
            int i17 = aFj1fSDK.values;
            System.arraycopy(cArr4, i17, cArr3, 0, i11 - i17);
            int i18 = $10 + 27;
            $11 = i18 % 128;
            int i19 = i18 % 2;
        }
        if (z10) {
            c10 = 5;
        } else {
            c10 = 'S';
        }
        if (c10 == 5) {
            int i20 = $10 + 35;
            $11 = i20 % 128;
            int i21 = i20 % 2;
            char[] cArr5 = new char[i11];
            aFj1fSDK.AFKeystoreWrapper = 0;
            while (true) {
                int i22 = aFj1fSDK.AFKeystoreWrapper;
                if (i22 < i11) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    break;
                }
                cArr5[i22] = cArr3[(i11 - i22) - 1];
                aFj1fSDK.AFKeystoreWrapper = i22 + 1;
            }
            cArr3 = cArr5;
        }
        objArr[0] = new String(cArr3);
    }

    private void afDebugLog(@NotNull Map<String, Object> map) {
        boolean z10;
        boolean z11;
        int i10 = afDebugLog + 95;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        String string = AFKeystoreWrapper().getString(AppsFlyerProperties.EXTENSION);
        boolean z12 = false;
        if (string != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || string.length() == 0) {
            z11 = true;
        } else {
            int i12 = afDebugLog + 17;
            afWarnLog = i12 % 128;
            int i13 = i12 % 2;
            z11 = false;
        }
        if (!z11) {
            z12 = true;
        }
        if (z12) {
            int i14 = afDebugLog + 23;
            afWarnLog = i14 % 128;
            int i15 = i14 % 2;
            map.put(AppsFlyerProperties.EXTENSION, string);
        }
    }

    private static void afErrorLog(@NotNull Map<String, Object> map) {
        char c10;
        int i10 = afWarnLog + 51;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        try {
            map.put("lang", Locale.getDefault().getDisplayLanguage());
        } catch (Exception e10) {
            AFLogger.afErrorLog("Exception while collecting display language name. ", e10);
        }
        try {
            map.put("lang_code", Locale.getDefault().getLanguage());
        } catch (Exception e11) {
            AFLogger.afErrorLog("Exception while collecting display language code. ", e11);
        }
        try {
            map.put("country", Locale.getDefault().getCountry());
            int i12 = afDebugLog + 117;
            afWarnLog = i12 % 128;
            if (i12 % 2 == 0) {
                c10 = 25;
            } else {
                c10 = 0;
            }
            if (c10 != 25) {
                return;
            }
            int i13 = 43 / 0;
        } catch (Exception e12) {
            AFLogger.afErrorLog("Exception while collecting country name. ", e12);
        }
    }

    private void afErrorLogForExcManagerOnly(@NotNull Map<String, Object> map) {
        boolean z10;
        int i10 = afWarnLog + 55;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        boolean z11 = false;
        if (this.f7792e.valueOf("is_stop_tracking_used")) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            map.put("istu", String.valueOf(this.f7792e.AFKeystoreWrapper("is_stop_tracking_used")));
        }
        int i12 = afWarnLog + 75;
        afDebugLog = i12 % 128;
        if (i12 % 2 != 0) {
            z11 = true;
        }
        if (!z11) {
        } else {
            throw null;
        }
    }

    private final void afInfoLog(Map<String, Object> map) {
        int i10 = afWarnLog + 87;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        UiModeManager uiModeManager = (UiModeManager) this.values.getSystemService(UiModeManager.class);
        int i12 = afWarnLog + 5;
        afDebugLog = i12 % 128;
        int i13 = i12 % 2;
        if (uiModeManager != null) {
            int i14 = afDebugLog + 57;
            afWarnLog = i14 % 128;
            if (i14 % 2 != 0) {
                if (!(uiModeManager.getCurrentModeType() == 4)) {
                    return;
                }
            } else if (uiModeManager.getCurrentModeType() != 3) {
                return;
            }
            map.put("tv", Boolean.TRUE);
        }
    }

    private void afLogForce(@NotNull Map<String, Object> map) {
        boolean z10;
        Intrinsics.checkNotNullParameter(map, "");
        boolean z11 = false;
        try {
            String AFInAppEventType = AFb1jSDK.AFInAppEventType(this.force, this.f7792e);
            if (AFInAppEventType != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i10 = afWarnLog + 73;
                afDebugLog = i10 % 128;
                if (i10 % 2 == 0) {
                    map.put("uid", AFInAppEventType);
                    return;
                } else {
                    map.put("uid", AFInAppEventType);
                    throw null;
                }
            }
        } catch (Throwable th2) {
            StringBuilder sb2 = new StringBuilder("ERROR: could not get uid ");
            sb2.append(th2.getMessage());
            String obj = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(obj, "");
            AFLogger.afErrorLog(obj, th2);
        }
        int i11 = afDebugLog + 73;
        afWarnLog = i11 % 128;
        if (i11 % 2 == 0) {
            z11 = true;
        }
        if (!z11) {
        } else {
            throw null;
        }
    }

    private static void afRDLog(@NotNull Map<String, Object> map) {
        char c10;
        boolean z10;
        int i10 = afDebugLog + 75;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 'X';
        } else {
            c10 = '_';
        }
        if (c10 == '_') {
            Intrinsics.checkNotNullParameter(map, "");
            Object AFInAppEventType = AFb1hSDK.AFInAppEventType();
            String values = AFb1hSDK.values();
            boolean z11 = false;
            if (AFInAppEventType != null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10 && values != null) {
                int i11 = afWarnLog + 77;
                afDebugLog = i11 % 128;
                int i12 = i11 % 2;
                if (Integer.parseInt(values) > 0) {
                    z11 = true;
                }
                if (z11) {
                    map.put("reinstallCounter", values);
                    map.put("originalAppsflyerId", AFInAppEventType);
                    int i13 = afDebugLog + 121;
                    afWarnLog = i13 % 128;
                    int i14 = i13 % 2;
                    return;
                }
                return;
            }
            return;
        }
        Intrinsics.checkNotNullParameter(map, "");
        AFb1hSDK.AFInAppEventType();
        AFb1hSDK.values();
        throw null;
    }

    private void afVerboseLog(@NotNull Map<String, Object> map) {
        boolean z10;
        int i10 = afDebugLog + 105;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(this.afInfoLog.AFInAppEventParameterName());
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(this.afInfoLog.AFInAppEventParameterName());
            throw null;
        }
    }

    private void afWarnLog(@NotNull Map<String, Object> map) {
        boolean z10;
        boolean z11;
        char c10;
        int i10 = afDebugLog + 113;
        afWarnLog = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            String AFLogger = this.AFLogger.AFLogger();
            String values = values(this.f7792e, AFLogger);
            boolean z12 = false;
            if (values != null && !Intrinsics.a(values, AFLogger)) {
                int i11 = afWarnLog + 67;
                afDebugLog = i11 % 128;
                int i12 = i11 % 2;
                z10 = true;
            } else {
                z10 = false;
            }
            if (values == null && AFLogger != null) {
                int i13 = afDebugLog + 67;
                afWarnLog = i13 % 128;
                int i14 = i13 % 2;
                z11 = true;
            } else {
                int i15 = afWarnLog + 123;
                afDebugLog = i15 % 128;
                int i16 = i15 % 2;
                z11 = false;
            }
            if (!z10) {
                c10 = 1;
            } else {
                c10 = 15;
            }
            if (c10 != 1 || z11) {
                map.put("af_latestchannel", AFLogger);
            }
            String d5 = d();
            if (d5 != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "");
                Object lowerCase = d5.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                map.put("af_installstore", lowerCase);
            }
            String w10 = w();
            if (w10 != null) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "");
                Object lowerCase2 = w10.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                map.put("af_preinstall_name", lowerCase2);
            }
            String AFLogger2 = AFLogger();
            if (AFLogger2 != null) {
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "");
                Object lowerCase3 = AFLogger2.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "");
                map.put("af_currentstore", lowerCase3);
                int i17 = afWarnLog + 103;
                afDebugLog = i17 % 128;
                if (i17 % 2 != 0) {
                    z12 = true;
                }
                if (!z12) {
                    return;
                } else {
                    throw null;
                }
            }
            return;
        }
        Intrinsics.checkNotNullParameter(map, "");
        values(this.f7792e, this.AFLogger.AFLogger());
        throw null;
    }

    private final void d(Map<String, Object> map) {
        int i10 = afDebugLog + 1;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        AFd1xSDK.AFa1ySDK values = this.AFInAppEventType.values(this.values);
        float f10 = values.valueOf;
        String str = values.AFInAppEventType;
        map.put("btl", String.valueOf(f10));
        if (!(str == null)) {
            map.put("btch", str);
        }
        int i12 = afWarnLog + 93;
        afDebugLog = i12 % 128;
        int i13 = i12 % 2;
    }

    private void e(@NotNull Map<String, ? extends Object> map) {
        boolean z10;
        Intrinsics.checkNotNullParameter(map, "");
        AFh1wSDK aFh1wSDK = this.unregisterClient;
        HashMap hashMap = new HashMap(aFh1wSDK.valueOf);
        aFh1wSDK.valueOf.clear();
        this.unregisterClient.AFInAppEventParameterName.AFInAppEventParameterName("gcd");
        Intrinsics.checkNotNullExpressionValue(hashMap, "");
        if ((!hashMap.isEmpty() ? '-' : '(') != '-') {
            int i10 = afWarnLog + 5;
            afDebugLog = i10 % 128;
            int i11 = i10 % 2;
            z10 = false;
        } else {
            int i12 = afDebugLog + 95;
            afWarnLog = i12 % 128;
            int i13 = i12 % 2;
            z10 = true;
        }
        if ((z10 ? 'P' : '@') != '@') {
            Map<String, Object> AFKeystoreWrapper = AFb1rSDK.AFKeystoreWrapper(map);
            Intrinsics.checkNotNullExpressionValue(AFKeystoreWrapper, "");
            AFKeystoreWrapper.put("gcd", hashMap);
            int i14 = afWarnLog + 3;
            afDebugLog = i14 % 128;
            int i15 = i14 % 2;
        }
    }

    private final String force() {
        String AFKeystoreWrapper = this.f7792e.AFKeystoreWrapper("androidIdCached", (String) null);
        try {
            String string = Settings.Secure.getString(this.values.getContentResolver(), "android_id");
            if (!(string == null)) {
                int i10 = afDebugLog + 113;
                afWarnLog = i10 % 128;
                if (i10 % 2 != 0) {
                    return string;
                }
                throw null;
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog(e10.getMessage(), e10);
        }
        if (AFKeystoreWrapper != null) {
            int i11 = afWarnLog + 107;
            afDebugLog = i11 % 128;
            int i12 = i11 % 2;
            AFLogger.afDebugLog("use cached AndroidId: ".concat(AFKeystoreWrapper));
            return AFKeystoreWrapper;
        }
        int i13 = afDebugLog + 19;
        afWarnLog = i13 % 128;
        if ((i13 % 2 != 0 ? 'M' : (char) 1) == 'M') {
            return null;
        }
        throw null;
    }

    private void getLevel(@NotNull Map<String, Object> map) {
        boolean z10;
        boolean z11;
        int i10 = afDebugLog + 25;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        String str = this.f7791d.AFLogger;
        boolean z12 = false;
        if (str != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || str.length() == 0) {
            z11 = true;
        } else {
            int i12 = afDebugLog + 117;
            afWarnLog = i12 % 128;
            int i13 = i12 % 2;
            z11 = false;
        }
        if (z11) {
            z12 = true;
        }
        if (!z12) {
            map.put("appsflyerKey", str);
        }
    }

    private void i(@NotNull Map<String, Object> map) {
        long j10;
        int i10 = afDebugLog + 61;
        afWarnLog = i10 % 128;
        if ((i10 % 2 == 0 ? 'E' : (char) 23) != 'E') {
            Intrinsics.checkNotNullParameter(map, "");
            j10 = this.unregisterClient.f7804w;
            if (j10 == 0) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            j10 = this.unregisterClient.f7804w;
            if (j10 == 1) {
                return;
            }
        }
        int i11 = afDebugLog + 87;
        afWarnLog = i11 % 128;
        int i12 = i11 % 2;
        map.put("prev_session_dur", Long.valueOf(j10));
        int i13 = afDebugLog + 41;
        afWarnLog = i13 % 128;
        int i14 = i13 % 2;
    }

    private static long registerClient() {
        int i10 = afDebugLog + 65;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        int i12 = afWarnLog + 75;
        afDebugLog = i12 % 128;
        int i13 = i12 % 2;
        return currentTimeMillis;
    }

    @NotNull
    private static String unregisterClient() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
        long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
        double pow = Math.pow(2.0d, 20.0d);
        StringBuilder sb2 = new StringBuilder();
        sb2.append((long) (availableBlocksLong / pow));
        sb2.append('/');
        sb2.append((long) (blockCountLong / pow));
        String obj = sb2.toString();
        int i10 = afWarnLog + 5;
        afDebugLog = i10 % 128;
        if (i10 % 2 == 0) {
            return obj;
        }
        int i11 = 7 / 0;
        return obj;
    }

    private boolean v() {
        int i10 = afWarnLog + 27;
        afDebugLog = i10 % 128;
        if ((i10 % 2 != 0 ? '&' : 'c') != '&') {
            return Boolean.parseBoolean(this.f7792e.AFKeystoreWrapper("sentSuccessfully", (String) null));
        }
        int i11 = 29 / 0;
        return Boolean.parseBoolean(this.f7792e.AFKeystoreWrapper("sentSuccessfully", (String) null));
    }

    private final SimpleDateFormat valueOf() {
        int i10 = afWarnLog + 71;
        afDebugLog = i10 % 128;
        if ((i10 % 2 != 0 ? '0' : '<') != '0') {
            return (SimpleDateFormat) this.afRDLog.getValue();
        }
        throw null;
    }

    private String w() {
        int i10 = afWarnLog + 71;
        afDebugLog = i10 % 128;
        if (i10 % 2 == 0) {
            String string = AFKeystoreWrapper().getString("preInstallName");
            if (string != null) {
                int i11 = afWarnLog + 31;
                afDebugLog = i11 % 128;
                if (i11 % 2 == 0) {
                    return string;
                }
                throw null;
            }
            if (!(!this.f7792e.valueOf("preInstallName"))) {
                string = this.f7792e.AFKeystoreWrapper("preInstallName", (String) null);
            } else {
                if ((e() ? (char) 4 : (char) 23) == 4) {
                    string = afInfoLog();
                    if (string == null) {
                        string = AFKeystoreWrapper("AF_PRE_INSTALL_NAME");
                    }
                }
                if (string != null) {
                    int i12 = afWarnLog + 71;
                    afDebugLog = i12 % 128;
                    if (i12 % 2 != 0) {
                        this.f7792e.AFInAppEventParameterName("preInstallName", string);
                        int i13 = 30 / 0;
                    } else {
                        this.f7792e.AFInAppEventParameterName("preInstallName", string);
                    }
                }
            }
            if (!(string == null)) {
                int i14 = afDebugLog + 11;
                afWarnLog = i14 % 128;
                if ((i14 % 2 == 0 ? (char) 19 : 'D') != 19) {
                    AFKeystoreWrapper().set("preInstallName", string);
                } else {
                    AFKeystoreWrapper().set("preInstallName", string);
                    int i15 = 11 / 0;
                }
            }
            return string;
        }
        AFKeystoreWrapper().getString("preInstallName");
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1mSDK
    public final void AFInAppEventParameterName(@NotNull AFa1pSDK aFa1pSDK) {
        Intrinsics.checkNotNullParameter(aFa1pSDK, "");
        Map<String, Object> AFInAppEventType = aFa1pSDK.AFInAppEventType();
        if (aFa1pSDK.AFInAppEventParameterName()) {
            String str = aFa1pSDK.f7692d;
            AFd1oSDK aFd1oSDK = this.f7794v;
            AFKeystoreWrapper(aFa1pSDK, str, aFd1oSDK.values, aFd1oSDK.AFKeystoreWrapper);
        } else {
            if (!(aFa1pSDK instanceof AFh1jSDK)) {
                int i10 = afWarnLog + 23;
                afDebugLog = i10 % 128;
                char c10 = i10 % 2 != 0 ? '#' : '[';
                Intrinsics.checkNotNullExpressionValue(AFInAppEventType, "");
                if (c10 == '[') {
                    String str2 = aFa1pSDK.f7693e;
                    Intrinsics.checkNotNullExpressionValue(str2, "");
                    AFInAppEventType(AFInAppEventType, str2);
                    int i11 = afWarnLog + 95;
                    afDebugLog = i11 % 128;
                    int i12 = i11 % 2;
                } else {
                    String str3 = aFa1pSDK.f7693e;
                    Intrinsics.checkNotNullExpressionValue(str3, "");
                    AFInAppEventType(AFInAppEventType, str3);
                    throw null;
                }
            }
        }
        if (zr.p.e(AFf1ySDK.CONVERSION, AFf1ySDK.LAUNCH, AFf1ySDK.INAPP).contains(aFa1pSDK.values())) {
            Intrinsics.checkNotNullExpressionValue(AFInAppEventType, "");
            w(AFInAppEventType);
        }
        Intrinsics.checkNotNullExpressionValue(AFInAppEventType, "");
        getLevel(AFInAppEventType);
        afRDLog(AFInAppEventType);
        afVerboseLog(AFInAppEventType);
        afDebugLog(AFInAppEventType);
        afLogForce(AFInAppEventType);
        AFInAppEventType(AFInAppEventType, aFa1pSDK.AFInAppEventParameterName());
        AFPurchaseDetails(AFInAppEventType);
        afErrorLogForExcManagerOnly(AFInAppEventType);
        AFKeystoreWrapper(AFInAppEventType, aFa1pSDK);
        AFInAppEventType.put("af_events_api", "1");
    }

    @Override // com.appsflyer.internal.AFg1mSDK
    public final void values(@NotNull Map<String, Object> map, boolean z10, @NotNull Function0<String> function0) {
        int i10 = afWarnLog + 105;
        afDebugLog = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            Intrinsics.checkNotNullParameter(function0, "");
            AFInAppEventType(map);
            valueOf(map);
            afWarnLog(map);
            values(map, z10);
            AFInAppEventType(map, function0);
            int i11 = 48 / 0;
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            Intrinsics.checkNotNullParameter(function0, "");
            AFInAppEventType(map);
            valueOf(map);
            afWarnLog(map);
            values(map, z10);
            AFInAppEventType(map, function0);
        }
        int i12 = afWarnLog + 101;
        afDebugLog = i12 % 128;
        if (i12 % 2 == 0) {
        } else {
            throw null;
        }
    }

    private final void registerClient(Map<String, Object> map) {
        int i10 = afDebugLog + 95;
        afWarnLog = i10 % 128;
        if (i10 % 2 != 0) {
            if (!AFKeystoreWrapper().isOtherSdkStringDisabled() ? 2 : false) {
                map.put("batteryLevel", String.valueOf(this.AFInAppEventType.values(this.values).valueOf));
                int i11 = afWarnLog + 51;
                afDebugLog = i11 % 128;
                int i12 = i11 % 2;
                return;
            }
            return;
        }
        AFKeystoreWrapper().isOtherSdkStringDisabled();
        throw null;
    }

    private void v(@NotNull Map<String, Object> map) {
        long j10;
        int i10 = afWarnLog + 29;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        long AFInAppEventParameterName = this.f7792e.AFInAppEventParameterName("AppsFlyerTimePassedSincePrevLaunch", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        this.f7792e.values("AppsFlyerTimePassedSincePrevLaunch", currentTimeMillis);
        if (AFInAppEventParameterName > 0) {
            j10 = TimeUnit.MILLISECONDS.toSeconds(currentTimeMillis - AFInAppEventParameterName);
            int i12 = afDebugLog + 113;
            afWarnLog = i12 % 128;
            int i13 = i12 % 2;
        } else {
            j10 = -1;
        }
        map.put("timepassedsincelastlaunch", String.valueOf(j10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if ((r0.versionCode > r11.f7792e.valueOf("versionCode", 1) ? 0 : 'N') != 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void valueOf(Map<String, Object> map) {
        PackageInfo packageInfo;
        int i10 = afWarnLog + 89;
        afDebugLog = i10 % 128;
        try {
            if ((i10 % 2 != 0 ? (char) 25 : '!') != 25) {
                packageInfo = this.values.getPackageManager().getPackageInfo(this.values.getPackageName(), 0);
                if (packageInfo.versionCode > this.f7792e.valueOf("versionCode", 0)) {
                    int i11 = afDebugLog + 69;
                    afWarnLog = i11 % 128;
                    int i12 = i11 % 2;
                    this.f7792e.AFInAppEventParameterName("versionCode", packageInfo.versionCode);
                }
                map.put("app_version_code", String.valueOf(packageInfo.versionCode));
                Context context = this.AFLogger.valueOf.AFKeystoreWrapper;
                map.put("app_version_name", AFb1vSDK.values(context, context.getPackageName()));
                map.put("targetSDKver", Integer.valueOf(this.AFLogger.valueOf.AFKeystoreWrapper.getApplicationInfo().targetSdkVersion));
                long j10 = packageInfo.firstInstallTime;
                long j11 = packageInfo.lastUpdateTime;
                map.put("date1", valueOf().format(new Date(j10)));
                map.put("date2", valueOf().format(new Date(j11)));
                Object[] objArr = new Object[1];
                a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 198, Color.green(0) + 15, 13 - ExpandableListView.getPackedPositionGroup(0L), false, "\f\r\u000e￦\ufffb\u000f\b�\u0002\uffde\ufffb\u000e\uffff\u0000\u0003", objArr);
                String intern = ((String) objArr[0]).intern();
                SimpleDateFormat valueOf = valueOf();
                Intrinsics.checkNotNullExpressionValue(valueOf, "");
                map.put(intern, AFKeystoreWrapper(valueOf));
                return;
            }
            packageInfo = this.values.getPackageManager().getPackageInfo(this.values.getPackageName(), 0);
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th2, true);
        }
        AFLogger.afErrorLog("Exception while collecting app version data ", th2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0050, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
    
        r5 = r0.AFLogger;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        if (r5 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
    
        if (r5.length() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
    
        r5 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        if (r5 == 15) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        if (r5 != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if (r5 == true) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        r8.values("gaidError", r0.AFLogger);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        r5 = r0.valueOf;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (r5 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r0.AFKeystoreWrapper == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        r8.values("advertiserId", r5);
        r8.values("advertiserIdEnabled", java.lang.String.valueOf(r0.AFKeystoreWrapper));
        r8.values("isGaidWithGps", java.lang.String.valueOf(r0.AFInAppEventParameterName));
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x006a, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x005f, code lost:
    
        r5 = 22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0065, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x002c, code lost:
    
        r0 = com.appsflyer.internal.AFb1rSDK.AFKeystoreWrapper(r8.AFInAppEventType());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        r0.put("ad_ids_disabled", java.lang.Boolean.TRUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x002a, code lost:
    
        if (r7.AFLogger.unregisterClient() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (r7.AFLogger.unregisterClient() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003f, code lost:
    
        r0 = r7.AFLogger.AFInAppEventType.AFLogger;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0045, code lost:
    
        if (r0 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0047, code lost:
    
        r8 = com.appsflyer.internal.AFg1iSDK.afWarnLog + 99;
        com.appsflyer.internal.AFg1iSDK.afDebugLog = r8 % 128;
        r8 = r8 % 2;
     */
    @Override // com.appsflyer.internal.AFg1mSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AFKeystoreWrapper(@NotNull AFa1pSDK aFa1pSDK) {
        boolean a10;
        int i10 = afWarnLog + 85;
        afDebugLog = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(aFa1pSDK, "");
            int i11 = 25 / 0;
        } else {
            Intrinsics.checkNotNullParameter(aFa1pSDK, "");
        }
        AFh1tSDK aFh1tSDK = this.AFLogger.AFInAppEventType.AFLogger;
        if (!(aFh1tSDK != null)) {
            a10 = false;
        } else {
            int i12 = afWarnLog + 45;
            afDebugLog = i12 % 128;
            int i13 = i12 % 2;
            a10 = Intrinsics.a(aFh1tSDK.registerClient, Boolean.TRUE);
        }
        aFa1pSDK.values("GAID_retry", String.valueOf(a10));
        if (!(zr.p.e(AFf1ySDK.CONVERSION, AFf1ySDK.LAUNCH).contains(aFa1pSDK.values()) ? false : true)) {
            AFe1mSDK aFe1mSDK = this.f7794v.unregisterClient;
            if (aFe1mSDK == null) {
                int i14 = afWarnLog + 107;
                afDebugLog = i14 % 128;
                int i15 = i14 % 2;
                return;
            }
            Map<String, Object> AFKeystoreWrapper = AFb1rSDK.AFKeystoreWrapper(aFa1pSDK.AFInAppEventType());
            Intrinsics.checkNotNullExpressionValue(AFKeystoreWrapper, "");
            AFKeystoreWrapper.put("fetchAdIdLatency", Long.valueOf(aFe1mSDK.AFInAppEventParameterName));
            int i16 = afWarnLog + 69;
            afDebugLog = i16 % 128;
            if (i16 % 2 == 0) {
            } else {
                throw null;
            }
        }
    }

    private final String afInfoLog() {
        File AFInAppEventType = AFInAppEventType(valueOf("ro.appsflyer.preinstall.path"));
        if (AFInAppEventParameterName(AFInAppEventType)) {
            AFInAppEventType = AFInAppEventType(AFKeystoreWrapper("AF_PRE_INSTALL_PATH"));
        }
        if (AFInAppEventParameterName(AFInAppEventType)) {
            int i10 = afDebugLog + 63;
            afWarnLog = i10 % 128;
            int i11 = i10 % 2;
            AFInAppEventType = AFInAppEventType("/data/local/tmp/pre_install.appsflyer");
        }
        if (AFInAppEventParameterName(AFInAppEventType)) {
            int i12 = afDebugLog + 91;
            afWarnLog = i12 % 128;
            if (i12 % 2 == 0) {
                AFInAppEventType("/etc/pre_install.appsflyer");
                throw null;
            }
            AFInAppEventType = AFInAppEventType("/etc/pre_install.appsflyer");
        }
        if (!AFInAppEventParameterName(AFInAppEventType)) {
            String packageName = this.values.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "");
            return values(AFInAppEventType, packageName);
        }
        int i13 = afDebugLog + 95;
        afWarnLog = i13 % 128;
        if ((i13 % 2 == 0 ? (char) 4 : 'W') != 4) {
            return null;
        }
        throw null;
    }

    private String AFLogger() {
        int i10 = afDebugLog + 37;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        String string = AFKeystoreWrapper().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if ((string == null ? '(' : '\"') != '(') {
            return string;
        }
        int i12 = afWarnLog + 21;
        afDebugLog = i12 % 128;
        int i13 = i12 % 2;
        String AFKeystoreWrapper = AFKeystoreWrapper("AF_STORE");
        int i14 = afWarnLog + 105;
        afDebugLog = i14 % 128;
        int i15 = i14 % 2;
        return AFKeystoreWrapper;
    }

    private String d() {
        int i10 = afDebugLog + 7;
        afWarnLog = i10 % 128;
        String str = null;
        if (i10 % 2 == 0) {
            this.f7792e.valueOf("INSTALL_STORE");
            throw null;
        }
        if (this.f7792e.valueOf("INSTALL_STORE")) {
            return this.f7792e.AFKeystoreWrapper("INSTALL_STORE", (String) null);
        }
        if (!(e() ? false : true)) {
            int i11 = afWarnLog + 71;
            afDebugLog = i11 % 128;
            if (i11 % 2 == 0) {
                str = AFLogger();
            } else {
                AFLogger();
                throw null;
            }
        }
        this.f7792e.AFInAppEventParameterName("INSTALL_STORE", str);
        return str;
    }

    private static void unregisterClient(@NotNull Map<String, Object> map) {
        int i10 = afDebugLog + 35;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        Object[] objArr = new Object[1];
        a((ViewConfiguration.getTapTimeout() >> 16) + 199, 5 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.getTrimmedLength("") + 5, false, "\ufffb\u000b\ufffa\u0007�", objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put("device", Build.DEVICE);
        map.put("product", Build.PRODUCT);
        map.put("sdk", String.valueOf(Build.VERSION.SDK_INT));
        map.put("model", Build.MODEL);
        map.put("deviceType", Build.TYPE);
        int i12 = afWarnLog + 125;
        afDebugLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.internal.AFg1mSDK
    public final long AFInAppEventType() {
        int i10 = afDebugLog + 63;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        long currentTimeMillis = System.currentTimeMillis();
        int i12 = afDebugLog + 107;
        afWarnLog = i12 % 128;
        if ((i12 % 2 == 0 ? 'X' : 'B') == 'B') {
            return currentTimeMillis;
        }
        throw null;
    }

    private void AFInAppEventType(@NotNull Map<String, Object> map, boolean z10) {
        int i10 = afDebugLog + 125;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("platformextension", this.f7795w.AFKeystoreWrapper());
        if (!(!z10)) {
            map.put("platform_extension_v2", this.AFInAppEventParameterName.AFInAppEventParameterName());
        }
        int i12 = afDebugLog + 109;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
    }

    private boolean e() {
        if ((!this.f7792e.valueOf("appsFlyerCount") ? (char) 16 : (char) 19) != 19) {
            int i10 = afDebugLog + 73;
            afWarnLog = i10 % 128;
            int i11 = i10 % 2;
            return true;
        }
        int i12 = afWarnLog + 67;
        afDebugLog = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    private final void force(Map<String, Object> map) {
        int i10 = afDebugLog + 51;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        if (AFg1fSDK.AFKeystoreWrapper(this.values)) {
            map.put("inst_app", Boolean.TRUE);
            int i12 = afWarnLog + 37;
            afDebugLog = i12 % 128;
            int i13 = i12 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean i() {
        boolean z10;
        if ((!AFKeystoreWrapper().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false) ? ' ' : (char) 2) != 2) {
            int i10 = afWarnLog + 69;
            afDebugLog = i10 % 128;
            int i11 = i10 % 2;
            if (!AFKeystoreWrapper().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                z10 = false;
                if (!z10) {
                    AFb1rSDK.AFInAppEventParameterName();
                    if (!(!AFb1rSDK.AFKeystoreWrapper(this.values))) {
                        return false;
                    }
                }
                return true;
            }
        }
        int i12 = afDebugLog + 15;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
        z10 = true;
        if (!z10) {
        }
        return true;
    }

    @Override // com.appsflyer.internal.AFg1mSDK
    public final void AFInAppEventType(@NotNull AFa1pSDK aFa1pSDK) {
        int i10 = afWarnLog + 125;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(aFa1pSDK, "");
        Map<String, Object> AFInAppEventType = aFa1pSDK.AFInAppEventType();
        Intrinsics.checkNotNullExpressionValue(AFInAppEventType, "");
        AFInAppEventType.put("open_referrer", aFa1pSDK.values);
        String str = aFa1pSDK.AFLogger;
        boolean z10 = true;
        if ((str != null ? '\t' : '\\') == '\t') {
            int i12 = afDebugLog + 21;
            afWarnLog = i12 % 128;
            if (!(i12 % 2 != 0)) {
                kotlin.text.n.k(str);
                throw null;
            }
            if (!kotlin.text.n.k(str)) {
                z10 = false;
            }
        }
        if ((z10 ? (char) 2 : '!') != '!') {
            return;
        }
        AFInAppEventType.put("af_web_referrer", aFa1pSDK.AFLogger);
    }

    @Override // com.appsflyer.internal.AFg1mSDK
    public final void values(@NotNull AFa1pSDK aFa1pSDK) {
        int i10 = afDebugLog + 95;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(aFa1pSDK, "");
        Map<String, Object> AFInAppEventType = aFa1pSDK.AFInAppEventType();
        Intrinsics.checkNotNullExpressionValue(AFInAppEventType, "");
        AFKeystoreWrapper(AFInAppEventType, aFa1pSDK.AFInAppEventParameterName());
        unregisterClient(AFInAppEventType);
        afErrorLog(AFInAppEventType);
        AFInAppEventParameterName(AFInAppEventType);
        valueOf(AFInAppEventType, this.f7794v.AFInAppEventType);
        AFLogger$LogLevel(AFInAppEventType);
        AFInAppEventType.put("cell", l0.f(new Pair("mcc", Integer.valueOf(this.values.getResources().getConfiguration().mcc)), new Pair("mnc", Integer.valueOf(this.values.getResources().getConfiguration().mnc))));
        AFInAppEventType.put("sig", AFInAppEventParameterName());
        AFInAppEventType.put("last_boot_time", Long.valueOf(registerClient()));
        AFInAppEventType.put("disk", unregisterClient());
        int i12 = afDebugLog + 23;
        afWarnLog = i12 % 128;
        if ((i12 % 2 == 0 ? ';' : 'a') != ';') {
        } else {
            throw null;
        }
    }

    private void w(@NotNull Map<String, Object> map) {
        int i10 = afWarnLog + 13;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("is_pc", Boolean.valueOf(this.values.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
        int i12 = afDebugLog + 71;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
    }

    private void AFInAppEventType(@NotNull Map<String, Object> map, @NotNull String str) {
        int i10 = afDebugLog + 117;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            String AFKeystoreWrapper = this.f7792e.AFKeystoreWrapper("prev_event_name", (String) null);
            if (AFKeystoreWrapper != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("prev_event_timestamp", this.f7792e.AFInAppEventParameterName("prev_event_timestamp", -1L));
                jSONObject.put("prev_event_name", AFKeystoreWrapper);
                map.put("prev_event", jSONObject);
            }
            this.f7792e.AFInAppEventParameterName("prev_event_name", str);
            this.f7792e.values("prev_event_timestamp", System.currentTimeMillis());
            int i12 = afDebugLog + 83;
            afWarnLog = i12 % 128;
            int i13 = i12 % 2;
        } catch (Exception e10) {
            AFLogger.afErrorLog("Error while processing previous event.", e10);
        }
    }

    private String AFInAppEventParameterName() {
        int i10 = afDebugLog + 9;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        String AFInAppEventParameterName = AFb1vSDK.AFInAppEventParameterName(this.values.getApplicationContext().getPackageManager(), this.values.getApplicationContext().getPackageName());
        int i12 = afDebugLog + 125;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
        return AFInAppEventParameterName;
    }

    @Override // com.appsflyer.internal.AFg1mSDK
    public final void valueOf(@NotNull Map<String, Object> map, int i10, int i11) {
        Intrinsics.checkNotNullParameter(map, "");
        map.put("counter", String.valueOf(i10));
        map.put("iaecounter", String.valueOf(i11));
        if ((!v() ? (char) 17 : 'Y') == 17) {
            int i12 = afWarnLog;
            int i13 = i12 + 19;
            afDebugLog = i13 % 128;
            r0 = i13 % 2 == 0;
            int i14 = i12 + 63;
            afDebugLog = i14 % 128;
            int i15 = i14 % 2;
        }
        map.put("isFirstCall", String.valueOf(r0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005c, code lost:
    
        if (AFKeystoreWrapper().getBoolean(com.appsflyer.AppsFlyerProperties.DISABLE_NETWORK_DATA, false) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0085, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
    
        r2 = com.appsflyer.internal.AFg1iSDK.afDebugLog + 13;
        com.appsflyer.internal.AFg1iSDK.afWarnLog = r2 % 128;
        r2 = r2 % 2;
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (AFKeystoreWrapper().getBoolean(com.appsflyer.AppsFlyerProperties.DISABLE_NETWORK_DATA, false) == false) goto L20;
     */
    @Override // com.appsflyer.internal.AFg1mSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AFInAppEventParameterName(@NotNull Map<String, Object> map) {
        AFi1uSDK aFi1uSDK;
        boolean z10;
        Intrinsics.checkNotNullParameter(map, "");
        AFi1xSDK aFi1xSDK = this.registerClient.AFInAppEventType;
        if (aFi1xSDK != null) {
            int i10 = afDebugLog + 113;
            afWarnLog = i10 % 128;
            if (i10 % 2 != 0) {
                aFi1uSDK = aFi1xSDK.AFInAppEventType();
            } else {
                aFi1xSDK.AFInAppEventType();
                throw null;
            }
        } else {
            int i11 = afWarnLog + 107;
            afDebugLog = i11 % 128;
            int i12 = i11 % 2;
            aFi1uSDK = null;
        }
        if (aFi1uSDK != null) {
            int i13 = afWarnLog + 53;
            afDebugLog = i13 % 128;
            if (i13 % 2 != 0) {
                map.put("network", aFi1uSDK.AFKeystoreWrapper);
                map.put("ivc", Boolean.valueOf(aFi1uSDK.valueOf()));
            } else {
                map.put("network", aFi1uSDK.AFKeystoreWrapper);
                map.put("ivc", Boolean.valueOf(aFi1uSDK.valueOf()));
            }
            if (z10) {
                int i14 = afDebugLog + 91;
                afWarnLog = i14 % 128;
                if (!(i14 % 2 == 0)) {
                    String str = aFi1uSDK.AFInAppEventType;
                    if (str != null) {
                        map.put("operator", str);
                    }
                    String str2 = aFi1uSDK.values;
                    if (str2 != null) {
                        map.put("carrier", str2);
                        return;
                    }
                    return;
                }
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void valueOf(@NotNull Map<String, Object> map, String str) {
        String AFInAppEventParameterName;
        AFa1cSDK AFInAppEventType;
        Intrinsics.checkNotNullParameter(map, "");
        boolean z10 = false;
        if (AFKeystoreWrapper().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i10 = afWarnLog + 19;
            afDebugLog = i10 % 128;
            int i11 = i10 % 2;
            map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            return;
        }
        String valueOf = this.f7791d.valueOf(this.f7792e);
        if (valueOf != null) {
            if (!(valueOf.length() == 0)) {
                int i12 = afWarnLog + 101;
                afDebugLog = i12 % 128;
                int i13 = i12 % 2;
                if ((z10 ? (char) 3 : (char) 6) != 6) {
                    map.put("imei", valueOf);
                }
                AFInAppEventParameterName = AFInAppEventParameterName(str);
                if ((AFInAppEventParameterName == null ? 'c' : '\r') == 'c') {
                    AFLogger.afInfoLog("Android ID was not collected.");
                } else {
                    this.f7792e.AFInAppEventParameterName("androidIdCached", AFInAppEventParameterName);
                    map.put("android_id", AFInAppEventParameterName);
                }
                AFInAppEventType = AFb1uSDK.AFInAppEventType(this.values);
                if (AFInAppEventType == null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Boolean bool = AFInAppEventType.AFKeystoreWrapper;
                    Intrinsics.checkNotNullExpressionValue(bool, "");
                    linkedHashMap.put("isManual", bool);
                    String str2 = AFInAppEventType.valueOf;
                    Intrinsics.checkNotNullExpressionValue(str2, "");
                    linkedHashMap.put("val", str2);
                    Boolean bool2 = AFInAppEventType.values;
                    if ((bool2 != null ? '1' : (char) 31) == '1') {
                        linkedHashMap.put("isLat", bool2);
                    }
                    map.put("oaid", linkedHashMap);
                    int i14 = afDebugLog + 23;
                    afWarnLog = i14 % 128;
                    int i15 = i14 % 2;
                    return;
                }
                return;
            }
        }
        z10 = true;
        if ((z10 ? (char) 3 : (char) 6) != 6) {
        }
        AFInAppEventParameterName = AFInAppEventParameterName(str);
        if ((AFInAppEventParameterName == null ? 'c' : '\r') == 'c') {
        }
        AFInAppEventType = AFb1uSDK.AFInAppEventType(this.values);
        if (AFInAppEventType == null) {
        }
    }

    private void AFInAppEventType(@NotNull Map<String, Object> map, @NotNull Function0<String> function0) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(function0, "");
        if ((AFKeystoreWrapper().getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true) ? ' ' : (char) 2) != ' ') {
            return;
        }
        int i10 = afWarnLog + 93;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        String str = null;
        try {
            this.values.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
            str = function0.invoke();
        } catch (PackageManager.NameNotFoundException e10) {
            AFLogger.afErrorLogForExcManagerOnly("com.facebook.katana not found", e10, true);
            AFLogger.afWarnLog("Exception while collecting facebook's attribution ID. ");
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Exception while collecting facebook's attribution ID. ", th2);
        }
        if ((str != null ? '\b' : (char) 29) != 29) {
            int i12 = afDebugLog + 69;
            afWarnLog = i12 % 128;
            boolean z10 = i12 % 2 != 0;
            map.put("fb", str);
            if (!z10) {
                int i13 = 60 / 0;
            }
        }
    }

    @Override // com.appsflyer.internal.AFg1mSDK
    public final void values(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        String string = AFKeystoreWrapper().getString(AppsFlyerProperties.APP_ID);
        if (string != null) {
            map.put(AppsFlyerProperties.APP_ID, string);
        }
        String string2 = AFKeystoreWrapper().getString(AppsFlyerProperties.CURRENCY_CODE);
        if (string2 != null) {
            if (string2.length() != 3) {
                StringBuilder sb2 = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                sb2.append(string2);
                sb2.append("' is not a legal value.");
                String obj = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(obj, "");
                AFLogger.afWarnLog(obj);
            }
            map.put("currency", string2);
        }
        String string3 = AFKeystoreWrapper().getString(AppsFlyerProperties.IS_UPDATE);
        if (string3 != null) {
            map.put("isUpdate", string3);
        }
        String string4 = AFKeystoreWrapper().getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
        if (string4 != null) {
            map.put("customData", string4);
        }
        String string5 = AFKeystoreWrapper().getString(AppsFlyerProperties.APP_USER_ID);
        if ((string5 != null ? 'X' : (char) 19) != 19) {
            map.put("appUserId", string5);
        }
        String string6 = AFKeystoreWrapper().getString(AppsFlyerProperties.USER_EMAILS);
        if (string6 != null) {
            int i10 = afWarnLog + 123;
            afDebugLog = i10 % 128;
            int i11 = i10 % 2;
            map.put("user_emails", string6);
        }
        AFd1vSDK aFd1vSDK = this.f7794v.AFInAppEventParameterName;
        if (aFd1vSDK != null) {
            int i12 = afWarnLog + 13;
            afDebugLog = i12 % 128;
            int i13 = i12 % 2;
            String[] strArr = aFd1vSDK.AFKeystoreWrapper;
            if ((strArr == null ? ')' : (char) 19) != ')') {
                map.put("sharing_filter", strArr);
                int i14 = afDebugLog + 41;
                afWarnLog = i14 % 128;
                int i15 = i14 % 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        r0 = com.appsflyer.internal.AFg1iSDK.afWarnLog + 119;
        com.appsflyer.internal.AFg1iSDK.afDebugLog = r0 % 128;
        r0 = r0 % 2;
        r5 = r5.getPackageInfo(r6, android.content.pm.PackageManager.PackageInfoFlags.of(0));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0042, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        r5 = r5.getPackageInfo(r6, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0029, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT >= 33) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT >= 126) != true) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static PackageInfo AFKeystoreWrapper(PackageManager packageManager, String str) {
        int i10 = afWarnLog + 111;
        afDebugLog = i10 % 128;
        if (!(i10 % 2 == 0)) {
        }
    }

    private static File AFInAppEventType(String str) {
        boolean z10;
        int i10 = afDebugLog + 69;
        afWarnLog = i10 % 128;
        try {
        } catch (Throwable th2) {
            AFLogger.afErrorLog(th2.getMessage(), th2);
        }
        if ((i10 % 2 == 0 ? '\\' : 'Z') != 'Z') {
            throw null;
        }
        if (str != null) {
            if (r.S(str).toString().length() > 0) {
                int i11 = afWarnLog + 9;
                afDebugLog = i11 % 128;
                int i12 = i11 % 2;
                z10 = true;
            } else {
                int i13 = afDebugLog + 85;
                afWarnLog = i13 % 128;
                int i14 = i13 % 2;
                z10 = false;
            }
            if (z10) {
                return new File(r.S(str).toString());
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0067, code lost:
    
        if ((r5.AFLogger.values.valueOf("appsFlyerCount", 0) > 2) != true) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0077, code lost:
    
        r0.putAll(r5.AFKeystoreWrapper.values());
        r7 = com.appsflyer.internal.AFg1iSDK.afDebugLog + 13;
        com.appsflyer.internal.AFg1iSDK.afWarnLog = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0075, code lost:
    
        if (r5.AFLogger.values.valueOf("appsFlyerCount", 0) <= 2) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void AFKeystoreWrapper(@NotNull Map<String, Object> map, boolean z10) {
        Intrinsics.checkNotNullParameter(map, "");
        HashMap hashMap = new HashMap();
        hashMap.put("cpu_abi", valueOf("ro.product.cpu.abi"));
        hashMap.put("cpu_abi2", valueOf("ro.product.cpu.abi2"));
        hashMap.put("arch", valueOf("os.arch"));
        hashMap.put("build_display_id", valueOf("ro.build.display.id"));
        if ((z10 ? '^' : 'T') != 'T') {
            int i10 = afWarnLog + 39;
            afDebugLog = i10 % 128;
            if ((i10 % 2 != 0 ? '$' : '/') != '/') {
                d(hashMap);
            } else {
                d(hashMap);
            }
        }
        hashMap.put("dim", this.valueOf.valueOf(this.values));
        map.put("deviceData", hashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String AFInAppEventParameterName(String str) {
        boolean z10;
        if ((AFKeystoreWrapper().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID, false) ? (char) 24 : '!') == 24) {
            if (str != null) {
                int i10 = afWarnLog + 105;
                afDebugLog = i10 % 128;
                if (i10 % 2 == 0) {
                    if (str.length() != 0) {
                        z10 = false;
                        if ((z10 ? '(' : (char) 24) == '(') {
                            if (i()) {
                                int i11 = afWarnLog + 21;
                                afDebugLog = i11 % 128;
                                int i12 = i11 % 2;
                                return force();
                            }
                            return null;
                        }
                    }
                } else {
                    throw null;
                }
            }
            z10 = true;
            if ((z10 ? '(' : (char) 24) == '(') {
            }
        }
        if (str != null) {
            int i13 = afDebugLog + 63;
            afWarnLog = i13 % 128;
            if (!(i13 % 2 == 0)) {
                return str;
            }
            throw null;
        }
        return null;
    }

    private static String valueOf(String str) {
        int i10 = afWarnLog + 119;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        try {
            Object invoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (invoke != null) {
                String str2 = (String) invoke;
                int i12 = afDebugLog + 57;
                afWarnLog = i12 % 128;
                if ((i12 % 2 == 0 ? (char) 31 : (char) 25) != 31) {
                    return str2;
                }
                int i13 = 97 / 0;
                return str2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th2) {
            AFLogger.afErrorLog(th2.getMessage(), th2);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFg1mSDK
    public final Long values() {
        int i10 = afDebugLog;
        int i11 = i10 + 59;
        afWarnLog = i11 % 128;
        int i12 = i11 % 2;
        Context context = this.force.AFKeystoreWrapper;
        if (!(context == null)) {
            int i13 = i10 + 69;
            afWarnLog = i13 % 128;
            int i14 = i13 % 2;
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                int i15 = afWarnLog + 107;
                afDebugLog = i15 % 128;
                if (i15 % 2 == 0) {
                    String packageName = context.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "");
                    PackageInfo AFKeystoreWrapper = AFKeystoreWrapper(packageManager, packageName);
                    if (AFKeystoreWrapper != null) {
                        return Long.valueOf(AFKeystoreWrapper.firstInstallTime);
                    }
                } else {
                    String packageName2 = context.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName2, "");
                    AFKeystoreWrapper(packageManager, packageName2);
                    throw null;
                }
            }
        }
        return null;
    }

    @NotNull
    private String AFKeystoreWrapper(@NotNull SimpleDateFormat simpleDateFormat) {
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        String AFKeystoreWrapper = this.f7792e.AFKeystoreWrapper("appsFlyerFirstInstall", (String) null);
        if ((AFKeystoreWrapper == null ? '8' : (char) 21) == '8') {
            int i10 = afWarnLog + 13;
            afDebugLog = i10 % 128;
            int i11 = i10 % 2;
            if (e()) {
                AFLogger.afDebugLog("AppsFlyer: first launch detected");
                AFKeystoreWrapper = simpleDateFormat.format(new Date());
            } else {
                int i12 = afWarnLog + 23;
                afDebugLog = i12 % 128;
                int i13 = i12 % 2;
                AFKeystoreWrapper = "";
            }
            this.f7792e.AFInAppEventParameterName("appsFlyerFirstInstall", AFKeystoreWrapper);
            int i14 = afWarnLog + 31;
            afDebugLog = i14 % 128;
            int i15 = i14 % 2;
        }
        AFg1cSDK.i$default(AFLogger.INSTANCE, AFg1bSDK.GENERAL, "AppsFlyer: first launch date: ".concat(String.valueOf(AFKeystoreWrapper)), false, 4, null);
        Intrinsics.checkNotNullExpressionValue(AFKeystoreWrapper, "");
        int i16 = afWarnLog + 79;
        afDebugLog = i16 % 128;
        int i17 = i16 % 2;
        return AFKeystoreWrapper;
    }

    private static void AFInAppEventParameterName(@NotNull Map<String, Object> map, String str) {
        Intrinsics.checkNotNullParameter(map, "");
        if ((str != null ? '=' : '\r') != '=') {
            return;
        }
        int i10 = afWarnLog + 93;
        afDebugLog = i10 % 128;
        boolean z10 = i10 % 2 != 0;
        map.put("phone", str);
        if (z10) {
            throw null;
        }
        int i11 = afWarnLog + 41;
        afDebugLog = i11 % 128;
        int i12 = i11 % 2;
    }

    private static boolean AFInAppEventParameterName(File file) {
        int i10 = afDebugLog;
        int i11 = i10 + 55;
        afWarnLog = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        if (!(file == null)) {
            int i12 = i10 + 7;
            afWarnLog = i12 % 128;
            int i13 = i12 % 2;
            if (file.exists()) {
                return false;
            }
        }
        int i14 = afWarnLog + 7;
        afDebugLog = i14 % 128;
        if (i14 % 2 == 0) {
            return true;
        }
        throw null;
    }

    private static void values(@NotNull Map<String, Object> map, boolean z10) {
        int i10 = afWarnLog + 5;
        afDebugLog = i10 % 128;
        if ((i10 % 2 != 0 ? '8' : (char) 31) == '8') {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("af_preinstalled", String.valueOf(z10));
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        map.put("af_preinstalled", String.valueOf(z10));
        int i11 = afWarnLog + 95;
        afDebugLog = i11 % 128;
        if ((i11 % 2 != 0 ? (char) 27 : '+') != 27) {
        } else {
            throw null;
        }
    }

    private void AFKeystoreWrapper(@NotNull AFa1pSDK aFa1pSDK, String str, String str2, AFc1cSDK aFc1cSDK) {
        Intrinsics.checkNotNullParameter(aFa1pSDK, "");
        Map<String, Object> AFInAppEventType = aFa1pSDK.AFInAppEventType();
        if (aFa1pSDK.values() == AFf1ySDK.CONVERSION) {
            int i10 = afDebugLog + 61;
            afWarnLog = i10 % 128;
            if (i10 % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(AFInAppEventType, "");
                registerClient(AFInAppEventType);
                afInfoLog(AFInAppEventType);
                force(AFInAppEventType);
                AFb1hSDK.AFInAppEventParameterName(this.force, this.f7792e);
                int i11 = afDebugLog + 71;
                afWarnLog = i11 % 128;
                int i12 = i11 % 2;
            } else {
                Intrinsics.checkNotNullExpressionValue(AFInAppEventType, "");
                registerClient(AFInAppEventType);
                afInfoLog(AFInAppEventType);
                force(AFInAppEventType);
                AFb1hSDK.AFInAppEventParameterName(this.force, this.f7792e);
                throw null;
            }
        }
        Intrinsics.checkNotNullExpressionValue(AFInAppEventType, "");
        v(AFInAppEventType);
        AFLogger(AFInAppEventType);
        e(AFInAppEventType);
        AFInAppEventParameterName(AFInAppEventType, str2);
        AFKeystoreWrapper(AFInAppEventType, str);
        i(AFInAppEventType);
        if ((aFc1cSDK != null ? (char) 17 : '\'') != 17) {
            return;
        }
        int i13 = afWarnLog + 91;
        afDebugLog = i13 % 128;
        int i14 = i13 % 2;
        aFc1cSDK.AFInAppEventType(AFInAppEventType);
        if (i14 == 0) {
        } else {
            throw null;
        }
    }

    private static String values(AFd1pSDK aFd1pSDK, String str) {
        int i10 = afWarnLog + 71;
        afDebugLog = i10 % 128;
        if (i10 % 2 == 0) {
            String AFKeystoreWrapper = aFd1pSDK.AFKeystoreWrapper("CACHED_CHANNEL", (String) null);
            if (AFKeystoreWrapper != null) {
                int i11 = afWarnLog + 13;
                afDebugLog = i11 % 128;
                int i12 = i11 % 2;
                return AFKeystoreWrapper;
            }
            aFd1pSDK.AFInAppEventParameterName("CACHED_CHANNEL", str);
            return str;
        }
        aFd1pSDK.AFKeystoreWrapper("CACHED_CHANNEL", (String) null);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Reader, java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r1v9 */
    private static String values(File file, String str) {
        ?? properties;
        int i10 = afWarnLog;
        int i11 = i10 + 57;
        afDebugLog = i11 % 128;
        int i12 = i11 % 2;
        ?? r1 = 60;
        r1 = 60;
        try {
            try {
                if ((file == null ? '4' : '<') != '<') {
                    int i13 = i10 + 85;
                    afDebugLog = i13 % 128;
                    int i14 = i13 % 2;
                    return null;
                }
                try {
                    properties = new Properties();
                    r1 = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
                } catch (FileNotFoundException unused) {
                    r1 = 0;
                } catch (Throwable th2) {
                    th = th2;
                    r1 = 0;
                }
                try {
                    properties.load(r1);
                    AFLogger.afInfoLog("Found PreInstall property!");
                    String property = properties.getProperty(str);
                    try {
                        r1.close();
                    } catch (Throwable th3) {
                        AFLogger.afErrorLog(th3.getMessage(), th3);
                    }
                    return property;
                } catch (FileNotFoundException unused2) {
                    StringBuilder sb2 = new StringBuilder("PreInstall file wasn't found: ");
                    sb2.append(file.getAbsolutePath());
                    AFLogger.afDebugLog(sb2.toString());
                    if (r1 != 0) {
                        r1.close();
                        int i15 = afWarnLog + 109;
                        afDebugLog = i15 % 128;
                        int i16 = i15 % 2;
                        r1 = r1;
                    }
                    int i17 = afDebugLog + 59;
                    afWarnLog = i17 % 128;
                    int i18 = i17 % 2;
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                    AFLogger.afErrorLog(th.getMessage(), th);
                    if (r1 != 0) {
                        r1.close();
                        r1 = r1;
                    }
                    int i172 = afDebugLog + 59;
                    afWarnLog = i172 % 128;
                    int i182 = i172 % 2;
                    return null;
                }
            } catch (Throwable th5) {
                if (r1 != 0) {
                    try {
                        r1.close();
                    } catch (Throwable th6) {
                        AFLogger.afErrorLog(th6.getMessage(), th6);
                    }
                }
                throw th5;
            }
        } catch (Throwable th7) {
            AFLogger.afErrorLog(th7.getMessage(), th7);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0044, code lost:
    
        if (r0 != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        r0 = com.appsflyer.internal.AFg1iSDK.afDebugLog + 89;
        com.appsflyer.internal.AFg1iSDK.afWarnLog = r0 % 128;
        r0 = r0 % 2;
        r7.put("referrer", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0052, code lost:
    
        r8 = r6.f7792e.AFKeystoreWrapper("extraReferrers", (java.lang.String) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        if (r8 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005d, code lost:
    
        r7.put("extraReferrers", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        r8 = AFKeystoreWrapper().getReferrer(r6.f7792e);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        if (r8 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (r8.length() != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
    
        r0 = com.appsflyer.internal.AFg1iSDK.afDebugLog + 11;
        com.appsflyer.internal.AFg1iSDK.afWarnLog = r0 % 128;
        r0 = r0 % 2;
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
    
        if (r2 != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        r2 = '-';
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
    
        if (r2 == '-') goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0087, code lost:
    
        r0 = com.appsflyer.internal.AFg1iSDK.afDebugLog + 37;
        com.appsflyer.internal.AFg1iSDK.afWarnLog = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
    
        if (r7.get("referrer") != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        r7.put("referrer", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0099, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x002a, code lost:
    
        if (r8.length() != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x002d, code lost:
    
        r0 = com.appsflyer.internal.AFg1iSDK.afDebugLog + 9;
        com.appsflyer.internal.AFg1iSDK.afWarnLog = r0 % 128;
        r0 = r0 % 2;
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0024, code lost:
    
        if (r8 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if ((r8 != null ? 'J' : 0) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        r0 = com.appsflyer.internal.AFg1iSDK.afWarnLog + 33;
        com.appsflyer.internal.AFg1iSDK.afDebugLog = r0 % 128;
        r0 = r0 % 2;
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void AFKeystoreWrapper(@NotNull Map<String, Object> map, String str) {
        int i10 = afWarnLog + 47;
        afDebugLog = i10 % 128;
        boolean z10 = true;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            int i11 = 75 / 0;
        } else {
            Intrinsics.checkNotNullParameter(map, "");
        }
    }

    private final String AFKeystoreWrapper(String str) {
        int i10 = afWarnLog + 87;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        String AFInAppEventType = this.AFLogger.AFInAppEventType(str);
        int i12 = afWarnLog + 35;
        afDebugLog = i12 % 128;
        int i13 = i12 % 2;
        return AFInAppEventType;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if ((r0 != null) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        r11 = com.appsflyer.internal.AFg1iSDK.afDebugLog + 119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r11.get("af_deeplink") == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        r5 = 31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r5 == 31) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ab, code lost:
    
        com.appsflyer.AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        r5 = yr.h.f37737b;
        r5 = new org.json.JSONObject(r0);
        r5.put("isPush", "true");
        r11.put("af_deeplink", r5.toString());
        r11 = kotlin.Unit.f21786a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        r0 = yr.h.f37737b;
        r11 = yr.i.a(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        r5 = '$';
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x003a, code lost:
    
        if ((r0 != null ? 'b' : 'Y') != 'b') goto L22;
     */
    @Override // com.appsflyer.internal.AFg1mSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AFKeystoreWrapper(@NotNull Map<String, Object> map) {
        String str;
        Object a10;
        AFLogger aFLogger;
        AFg1bSDK aFg1bSDK;
        boolean z10;
        boolean z11;
        int i10;
        boolean z12;
        int i11 = afDebugLog + 17;
        afWarnLog = i11 % 128;
        if (i11 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            str = this.f7794v.valueOf;
            int i12 = 62 / 0;
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            str = this.f7794v.valueOf;
        }
        Throwable a11 = yr.h.a(a10);
        if (a11 != null) {
            int i13 = afWarnLog + 21;
            afDebugLog = i13 % 128;
            if (i13 % 2 != 0) {
                aFLogger = AFLogger.INSTANCE;
                z10 = true;
                z11 = true;
                i10 = 93;
                z12 = true;
                aFg1bSDK = AFg1bSDK.GENERAL;
            } else {
                aFLogger = AFLogger.INSTANCE;
                aFg1bSDK = AFg1bSDK.GENERAL;
                z10 = false;
                z11 = false;
                i10 = 120;
                z12 = false;
            }
            AFg1cSDK.e$default(aFLogger, aFg1bSDK, "Exception while trying to create JSONObject from pushPayload", a11, z12, z10, false, z11, i10, null);
            this.f7794v.valueOf = null;
        }
        int i14 = afDebugLog + 11;
        afWarnLog = i14 % 128;
        int i15 = i14 % 2;
        this.f7794v.valueOf = null;
    }

    private static void AFKeystoreWrapper(@NotNull Map<String, Object> map, @NotNull AFa1pSDK aFa1pSDK) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(aFa1pSDK, "");
        String str = aFa1pSDK.f7693e;
        if (str != null) {
            map.put("eventName", str);
            Map map2 = aFa1pSDK.valueOf;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map.put("eventValue", new JSONObject(map2).toString());
        }
    }
}
