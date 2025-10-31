package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AFLogger;
import com.appsflyer.AFPurchaseDetails;
import com.appsflyer.AFVersionDeclaration;
import com.appsflyer.AppsFlyerConsent;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidationCallback;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFd1uSDK;
import com.appsflyer.internal.AFe1aSDK;
import com.appsflyer.internal.AFf1lSDK;
import com.appsflyer.internal.AFg1vSDK;
import com.appsflyer.internal.AFi1bSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.platform_extension.PluginInfo;
import h2.u0;
import java.net.URI;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFb1rSDK extends AppsFlyerLib {
    private static int $10 = 0;
    private static int $11 = 1;
    public static final String AFInAppEventParameterName;
    static AppsFlyerInAppPurchaseValidatorListener AFKeystoreWrapper = null;
    private static AFb1rSDK AFLogger = null;
    private static char[] afDebugLog = null;
    private static int afErrorLog = 0;
    private static char afVerboseLog = 0;
    private static int afWarnLog = 1;
    public static final String valueOf;
    static final String values;
    private AFf1aSDK afRDLog;

    @NonNull
    private final AFd1kSDK force;

    /* renamed from: i */
    private SharedPreferences f7705i;
    private Map<Long, String> registerClient;

    /* renamed from: v */
    private boolean f7706v;

    /* renamed from: w */
    private Application f7707w;
    public volatile AppsFlyerConversionListener AFInAppEventType = null;

    /* renamed from: e */
    private long f7704e = -1;
    private long unregisterClient = -1;

    /* renamed from: d */
    private long f7703d = TimeUnit.SECONDS.toMillis(5);
    private boolean afInfoLog = false;

    /* renamed from: com.appsflyer.internal.AFb1rSDK$2 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] values;

        static {
            int[] iArr = new int[AppsFlyerProperties.EmailsCryptType.values().length];
            values = iArr;
            try {
                iArr[AppsFlyerProperties.EmailsCryptType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                values[AppsFlyerProperties.EmailsCryptType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.appsflyer.internal.AFb1rSDK$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements AFf1lSDK.AFa1ySDK {
        private /* synthetic */ Map AFInAppEventParameterName;

        public AnonymousClass3(Map map) {
            r2 = map;
        }

        @Override // com.appsflyer.internal.AFf1lSDK.AFa1ySDK
        public final void AFInAppEventType(String str) {
            AFb1rSDK.this.AFInAppEventType().afDebugLog().AFInAppEventType(str, DeepLinkResult.Error.NETWORK);
        }

        @Override // com.appsflyer.internal.AFf1lSDK.AFa1ySDK
        public final void AFKeystoreWrapper(Map<String, String> map) {
            for (String str : map.keySet()) {
                r2.put(str, map.get(str));
            }
            AFb1rSDK.this.AFInAppEventType().afDebugLog().AFInAppEventParameterName(r2);
        }
    }

    /* renamed from: com.appsflyer.internal.AFb1rSDK$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 implements AFd1uSDK.AFa1vSDK {
        private /* synthetic */ AFh1wSDK AFInAppEventParameterName;
        private /* synthetic */ AppsFlyerRequestListener valueOf;

        public AnonymousClass4(AFh1wSDK aFh1wSDK, AppsFlyerRequestListener appsFlyerRequestListener) {
            r2 = aFh1wSDK;
            r3 = appsFlyerRequestListener;
        }

        @Override // com.appsflyer.internal.AFd1uSDK.AFa1vSDK
        public final void AFKeystoreWrapper() {
            Context context = AFb1rSDK.this.AFInAppEventType().afInfoLog().AFKeystoreWrapper;
            AFLogger.afInfoLog("onBecameBackground");
            AFh1wSDK aFh1wSDK = r2;
            long currentTimeMillis = System.currentTimeMillis();
            long j10 = aFh1wSDK.AFLogger;
            if (j10 != 0) {
                long j11 = currentTimeMillis - j10;
                if (j11 > 0 && j11 < 1000) {
                    j11 = 1000;
                }
                long seconds = TimeUnit.MILLISECONDS.toSeconds(j11);
                aFh1wSDK.f7804w = seconds;
                aFh1wSDK.AFInAppEventParameterName.values("prev_session_dur", seconds);
            } else {
                AFLogger.afInfoLog("Metrics: fg ts is missing");
            }
            AFLogger.afInfoLog("callStatsBackground background call");
            AFb1rSDK.this.AFInAppEventType().getPrice().AFInAppEventParameterName();
            AFb1aSDK i10 = AFb1rSDK.this.AFInAppEventType().i();
            if (i10.e()) {
                i10.AFKeystoreWrapper();
                if (context != null && !AppsFlyerLib.getInstance().isStopped()) {
                    i10.values(context.getPackageName(), context.getPackageManager());
                }
                i10.values();
            } else {
                AFLogger.afDebugLog("RD status is OFF");
            }
            AFb1rSDK.this.AFInAppEventType().unregisterClient().AFKeystoreWrapper();
            AFb1rSDK.this.AFInAppEventType().getPurchaseToken().AFInAppEventParameterName();
        }

        @Override // com.appsflyer.internal.AFd1uSDK.AFa1vSDK
        public final void values(@NonNull AFh1pSDK aFh1pSDK) {
            r2.AFInAppEventType();
            AFd1fSDK AFInAppEventType = AFb1rSDK.this.AFInAppEventType();
            AFInAppEventType.e().values(AFb1rSDK.AFKeystoreWrapper(AFb1rSDK.this));
            AFb1rSDK.AFInAppEventType(AFb1rSDK.this);
            int valueOf = AFInAppEventType.valueOf().values.valueOf("appsFlyerCount", 0);
            AFLogger.afInfoLog("onBecameForeground");
            if (valueOf < 2) {
                AFb1rSDK.this.AFInAppEventType().unregisterClient().AFInAppEventParameterName();
            }
            AFh1nSDK aFh1nSDK = new AFh1nSDK();
            if (aFh1pSDK != null) {
                AFb1rSDK.this.AFInAppEventType().afDebugLog().AFInAppEventParameterName(AFc1oSDK.AFKeystoreWrapper(aFh1nSDK), aFh1pSDK.AFInAppEventType, AFInAppEventType.afInfoLog().AFKeystoreWrapper);
            }
            AFb1rSDK aFb1rSDK = AFb1rSDK.this;
            aFh1nSDK.AFInAppEventParameterName = r3;
            aFb1rSDK.values(aFh1nSDK, aFh1pSDK);
        }
    }

    /* loaded from: classes.dex */
    public class AFa1tSDK implements Runnable {
        private final AFa1pSDK valueOf;

        public /* synthetic */ AFa1tSDK(AFb1rSDK aFb1rSDK, AFa1pSDK aFa1pSDK, byte b9) {
            this(aFa1pSDK);
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFb1rSDK.valueOf(AFb1rSDK.this, this.valueOf);
        }

        private AFa1tSDK(AFa1pSDK aFa1pSDK) {
            this.valueOf = aFa1pSDK;
        }
    }

    /* loaded from: classes.dex */
    public class AFa1uSDK implements AFe1eSDK {
        private AFa1uSDK() {
        }

        private boolean AFInAppEventParameterName() {
            if (AFb1rSDK.this.AFInAppEventType != null) {
                return true;
            }
            return false;
        }

        @Override // com.appsflyer.internal.AFe1eSDK
        public final void AFKeystoreWrapper(AFf1xSDK<?> aFf1xSDK) {
            if (aFf1xSDK instanceof AFf1fSDK) {
                AFb1rSDK.this.AFInAppEventType().registerClient().AFKeystoreWrapper(((AFf1gSDK) aFf1xSDK).AFLogger.registerClient);
            }
        }

        public /* synthetic */ AFa1uSDK(AFb1rSDK aFb1rSDK, byte b9) {
            this();
        }

        @Override // com.appsflyer.internal.AFe1eSDK
        public final void AFKeystoreWrapper(AFf1xSDK<?> aFf1xSDK, AFe1fSDK aFe1fSDK) {
            JSONObject AFKeystoreWrapper;
            AFg1jSDK AFKeystoreWrapper2;
            if (aFf1xSDK instanceof AFf1gSDK) {
                AFf1gSDK aFf1gSDK = (AFf1gSDK) aFf1xSDK;
                boolean z10 = aFf1xSDK instanceof AFf1fSDK;
                if (z10 && AFInAppEventParameterName()) {
                    AFf1fSDK aFf1fSDK = (AFf1fSDK) aFf1xSDK;
                    boolean z11 = true;
                    if (aFf1fSDK.values != AFe1fSDK.SUCCESS && aFf1fSDK.AFInAppEventType != 1) {
                        z11 = false;
                    }
                    if (z11) {
                        AFg1hSDK aFg1hSDK = new AFg1hSDK(aFf1fSDK, AFb1rSDK.this.AFInAppEventType().AFInAppEventType());
                        AFe1aSDK w10 = AFb1rSDK.this.AFInAppEventType().w();
                        w10.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(aFg1hSDK));
                    }
                }
                if (aFe1fSDK == AFe1fSDK.SUCCESS) {
                    AFb1rSDK aFb1rSDK = AFb1rSDK.this;
                    aFb1rSDK.AFInAppEventType(AFb1rSDK.AFInAppEventParameterName(aFb1rSDK)).AFInAppEventParameterName("sentSuccessfully", "true");
                    if (!(aFf1xSDK instanceof AFf1cSDK) && (AFKeystoreWrapper2 = new AFg1lSDK(AFb1rSDK.AFInAppEventParameterName(AFb1rSDK.this)).AFKeystoreWrapper()) != null && AFKeystoreWrapper2.values()) {
                        String str = AFKeystoreWrapper2.AFKeystoreWrapper;
                        AFLogger.INSTANCE.d(AFg1bSDK.UNINSTALL, "Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                        AFg1lSDK.AFKeystoreWrapper(str);
                    }
                    ResponseNetwork responseNetwork = ((AFf1qSDK) aFf1gSDK).f7765d;
                    if (responseNetwork != null && (AFKeystoreWrapper = AFc1rSDK.AFKeystoreWrapper((String) responseNetwork.getBody())) != null) {
                        AFb1rSDK.values(AFb1rSDK.this, AFKeystoreWrapper.optBoolean("send_background", false));
                    }
                    if (z10) {
                        AFb1rSDK.AFInAppEventParameterName(AFb1rSDK.this, System.currentTimeMillis());
                        return;
                    }
                    return;
                }
                return;
            }
            if (!(aFf1xSDK instanceof AFg1hSDK) || aFe1fSDK == AFe1fSDK.SUCCESS) {
                return;
            }
            AFg1eSDK aFg1eSDK = new AFg1eSDK(AFb1rSDK.this.AFInAppEventType());
            AFe1aSDK w11 = AFb1rSDK.this.AFInAppEventType().w();
            w11.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(aFg1eSDK));
        }

        @Override // com.appsflyer.internal.AFe1eSDK
        public final void values(AFf1xSDK<?> aFf1xSDK) {
        }
    }

    static {
        AFKeystoreWrapper();
        values = "292";
        valueOf = "6.14";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("6.14");
        sb2.append("/androidevent?buildnumber=6.14.2&app_id=");
        AFInAppEventParameterName = sb2.toString();
        AFKeystoreWrapper = null;
        AFLogger = new AFb1rSDK();
        int i10 = afErrorLog + 81;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
    }

    public AFb1rSDK() {
        AFVersionDeclaration.init();
        this.force = new AFd1kSDK();
        AFInAppEventType().AFLogger$LogLevel().valueOf();
        AFInAppEventType().AFLogger$LogLevel().values();
        AFe1aSDK w10 = AFInAppEventType().w();
        w10.values.add(new AFa1uSDK(this, (byte) 0));
    }

    public static /* synthetic */ long AFInAppEventParameterName(AFb1rSDK aFb1rSDK, long j10) {
        int i10 = afWarnLog;
        int i11 = i10 + 31;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        aFb1rSDK.unregisterClient = j10;
        int i13 = i10 + 79;
        afErrorLog = i13 % 128;
        int i14 = i13 % 2;
        return j10;
    }

    public static /* synthetic */ void AFInAppEventType(AFb1rSDK aFb1rSDK) {
        int i10 = afWarnLog + 21;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        aFb1rSDK.AFLogger();
        int i12 = afWarnLog + 67;
        afErrorLog = i12 % 128;
        if (i12 % 2 == 0) {
        } else {
            throw null;
        }
    }

    public static void AFKeystoreWrapper() {
        afDebugLog = new char[]{50047, 50018, 50000, 50022, 50030, 50044, 50026, 50025, 50043};
        afVerboseLog = (char) 63126;
    }

    private void AFLogger() {
        int i10 = afErrorLog + 51;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        if (AFf1mSDK.AFLogger()) {
            return;
        }
        AFd1fSDK AFInAppEventType = AFInAppEventType();
        AFe1aSDK w10 = AFInAppEventType.w();
        w10.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(new AFf1mSDK(AFInAppEventType)));
        int i12 = afErrorLog + 33;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
    }

    public /* synthetic */ void registerClient() {
        AFInAppEventType(new AFh1oSDK());
        int i10 = afErrorLog + 33;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
    }

    @NonNull
    private AFi1bSDK[] unregisterClient() {
        boolean z10;
        AFi1bSDK[] valueOf2;
        int i10 = afErrorLog + 13;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            valueOf2 = AFInAppEventType().force().valueOf();
            int i11 = 51 / 0;
        } else {
            valueOf2 = AFInAppEventType().force().valueOf();
        }
        int i12 = afWarnLog + 115;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
        return valueOf2;
    }

    public static /* synthetic */ void valueOf(AFb1rSDK aFb1rSDK, AFa1pSDK aFa1pSDK) {
        int i10 = afErrorLog + 111;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        aFb1rSDK.AFInAppEventType(aFa1pSDK);
        int i12 = afErrorLog + 75;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
    }

    public static /* synthetic */ boolean values(AFb1rSDK aFb1rSDK, boolean z10) {
        int i10 = afErrorLog;
        int i11 = i10 + 57;
        afWarnLog = i11 % 128;
        char c10 = i11 % 2 == 0 ? '9' : (char) 16;
        aFb1rSDK.afInfoLog = z10;
        if (c10 == '9') {
            throw null;
        }
        int i12 = i10 + 9;
        afWarnLog = i12 % 128;
        if (i12 % 2 != 0) {
            return z10;
        }
        int i13 = 98 / 0;
        return z10;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void addPushNotificationDeepLinkPath(String... strArr) {
        char c10;
        int i10 = afWarnLog + 67;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        List<String> asList = Arrays.asList(strArr);
        List<List<String>> list = AFInAppEventType().afDebugLog().values;
        boolean z10 = true;
        if (!list.contains(asList)) {
            c10 = 'J';
        } else {
            c10 = 1;
        }
        if (c10 != 1) {
            int i12 = afWarnLog + 1;
            afErrorLog = i12 % 128;
            if (i12 % 2 == 0) {
                z10 = false;
            }
            list.add(asList);
            if (z10) {
                throw null;
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void anonymizeUser(boolean z10) {
        boolean z11;
        char c10;
        int i10 = afWarnLog + 119;
        afErrorLog = i10 % 128;
        if (i10 % 2 != 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            AFInAppEventType().i().AFInAppEventParameterName("anonymizeUser", String.valueOf(z10));
        } else {
            AFb1aSDK i11 = AFInAppEventType().i();
            String[] strArr = new String[0];
            strArr[0] = String.valueOf(z10);
            i11.AFInAppEventParameterName("anonymizeUser", strArr);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z10);
        int i12 = afErrorLog + 109;
        afWarnLog = i12 % 128;
        if (i12 % 2 == 0) {
            c10 = '\f';
        } else {
            c10 = 24;
        }
        if (c10 != '\f') {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void appendParametersToDeepLinkingURL(String str, Map<String, String> map) {
        char c10;
        int i10 = afErrorLog + 113;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 15;
        } else {
            c10 = 'I';
        }
        if (c10 != 'I') {
            AFc1tSDK afDebugLog2 = AFInAppEventType().afDebugLog();
            afDebugLog2.AFInAppEventParameterName = str;
            afDebugLog2.AFKeystoreWrapper = map;
            int i11 = 95 / 0;
        } else {
            AFc1tSDK afDebugLog3 = AFInAppEventType().afDebugLog();
            afDebugLog3.AFInAppEventParameterName = str;
            afDebugLog3.AFKeystoreWrapper = map;
        }
        int i12 = afWarnLog + 111;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableFacebookDeferredApplinks(boolean z10) {
        char c10;
        int i10 = afWarnLog + 119;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType().afErrorLog().AFInAppEventParameterName(z10);
        int i12 = afWarnLog + 49;
        afErrorLog = i12 % 128;
        if (i12 % 2 != 0) {
            c10 = 22;
        } else {
            c10 = '/';
        }
        if (c10 != 22) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableTCFDataCollection(boolean z10) {
        char c10;
        int i10 = afErrorLog + 101;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventParameterName(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, Boolean.toString(z10));
        int i12 = afWarnLog + 29;
        afErrorLog = i12 % 128;
        if (i12 % 2 != 0) {
            c10 = '%';
        } else {
            c10 = 'L';
        }
        if (c10 != 'L') {
            int i13 = 18 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAppsFlyerUID(@NonNull Context context) {
        boolean z10;
        char c10;
        int i10 = afWarnLog + 69;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        boolean z11 = false;
        AFInAppEventType().i().AFInAppEventParameterName("getAppsFlyerUID", new String[0]);
        if (context == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i12 = afWarnLog + 49;
            afErrorLog = i12 % 128;
            if (i12 % 2 != 0) {
                c10 = 'Q';
            } else {
                c10 = '6';
            }
            if (c10 != 'Q') {
                return null;
            }
            throw null;
        }
        valueOf(context);
        AFd1sSDK valueOf2 = AFInAppEventType().valueOf();
        String AFInAppEventType = AFb1jSDK.AFInAppEventType(valueOf2.valueOf, valueOf2.values);
        int i13 = afWarnLog + 125;
        afErrorLog = i13 % 128;
        if (i13 % 2 == 0) {
            z11 = true;
        }
        if (z11) {
            return AFInAppEventType;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAttributionId(Context context) {
        char c10;
        try {
            String AFInAppEventType = new AFb1lSDK(context, AFInAppEventType()).AFInAppEventType();
            int i10 = afWarnLog + 109;
            afErrorLog = i10 % 128;
            if (i10 % 2 != 0) {
                c10 = '=';
            } else {
                c10 = '$';
            }
            if (c10 != '=') {
                return AFInAppEventType;
            }
            int i11 = 49 / 0;
            return AFInAppEventType;
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Could not collect facebook attribution id. ", th2);
            return null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostName() {
        char c10;
        String AFInAppEventType;
        int i10 = afWarnLog + 59;
        afErrorLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = 'I';
        } else {
            c10 = 'Y';
        }
        if (c10 != 'I') {
            AFInAppEventType = AFInAppEventType().afRDLog().AFInAppEventType();
        } else {
            AFInAppEventType = AFInAppEventType().afRDLog().AFInAppEventType();
            int i11 = 91 / 0;
        }
        int i12 = afWarnLog + 97;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
        return AFInAppEventType;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostPrefix() {
        boolean z10;
        int i10 = afErrorLog + 65;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            String AFKeystoreWrapper2 = AFInAppEventType().afRDLog().AFKeystoreWrapper();
            int i11 = afWarnLog + 109;
            afErrorLog = i11 % 128;
            int i12 = i11 % 2;
            return AFKeystoreWrapper2;
        }
        AFInAppEventType().afRDLog().AFKeystoreWrapper();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getOutOfStore(Context context) {
        char c10;
        char c11;
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (string != null) {
            c10 = '[';
        } else {
            c10 = 'V';
        }
        if (c10 != '[') {
            String AFKeystoreWrapper2 = AFKeystoreWrapper(context, "AF_STORE");
            if (AFKeystoreWrapper2 != null) {
                int i10 = afErrorLog + 15;
                afWarnLog = i10 % 128;
                if (i10 % 2 == 0) {
                    c11 = '6';
                } else {
                    c11 = 'C';
                }
                if (c11 == 'C') {
                    return AFKeystoreWrapper2;
                }
                throw null;
            }
            AFLogger.afInfoLog("No out-of-store value set");
            return null;
        }
        int i11 = afWarnLog + 21;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        return string;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getSdkVersion() {
        char c10;
        int i10 = afWarnLog + 85;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType().i().AFInAppEventParameterName("getSdkVersion", new String[0]);
        String registerClient = AFd1sSDK.registerClient();
        int i12 = afWarnLog + 17;
        afErrorLog = i12 % 128;
        if (i12 % 2 != 0) {
            c10 = 20;
        } else {
            c10 = 'F';
        }
        if (c10 != 20) {
            return registerClient;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final AppsFlyerLib init(@NonNull String str, AppsFlyerConversionListener appsFlyerConversionListener, @NonNull Context context) {
        String str2;
        char c10;
        boolean z10;
        AFi1xSDK aFi1wSDK;
        boolean z11;
        long j10;
        char c11;
        char c12;
        if (this.f7706v) {
            int i10 = afErrorLog + 63;
            afWarnLog = i10 % 128;
            int i11 = i10 % 2;
            return this;
        }
        this.f7706v = true;
        AFInAppEventType().v().AFLogger = str;
        AFb1kSDK.values(str);
        if (context != null) {
            valueOf(context);
            Application values2 = AFb1vSDK.values(context);
            if (values2 != null) {
                c10 = '1';
            } else {
                c10 = '\\';
            }
            if (c10 != '1') {
                return this;
            }
            int i12 = afWarnLog + 123;
            afErrorLog = i12 % 128;
            if (i12 % 2 != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                this.f7707w = values2;
                AFInAppEventType().afWarnLog().AFInAppEventType();
                AFInAppEventType().registerClient().AFInAppEventType = System.currentTimeMillis();
                AFe1aSDK w10 = AFInAppEventType().w();
                w10.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(new AFf1pSDK(AFInAppEventType())));
                AFi1vSDK AFPurchaseDetails = AFInAppEventType().AFPurchaseDetails();
                if (Build.VERSION.SDK_INT >= 31) {
                    aFi1wSDK = new AFi1tSDK(AFPurchaseDetails.valueOf);
                } else {
                    aFi1wSDK = new AFi1wSDK(AFPurchaseDetails.valueOf);
                }
                AFPurchaseDetails.AFInAppEventType = aFi1wSDK;
                AFInAppEventType().getPrice().AFKeystoreWrapper(new a(this));
                AFInAppEventType().e().values(e());
                AFi1cSDK force = AFInAppEventType().force();
                h hVar = new h(this, 1);
                AFi1lSDK valueOf2 = force.valueOf(hVar);
                Runnable AFInAppEventType = force.AFInAppEventType(valueOf2, hVar);
                force.AFInAppEventParameterName(valueOf2);
                force.AFInAppEventParameterName(new AFi1eSDK(force.AFInAppEventType.valueOf(), AFInAppEventType));
                force.AFInAppEventParameterName(new AFi1hSDK(AFInAppEventType, force.AFInAppEventType, new AFi1jSDK()));
                force.AFInAppEventParameterName(new AFi1aSDK(AFInAppEventType, force.AFInAppEventType));
                force.AFInAppEventType(AFInAppEventType);
                if (!force.AFKeystoreWrapper()) {
                    Context context2 = force.AFInAppEventType.afInfoLog().AFKeystoreWrapper;
                    AFd1fSDK aFd1fSDK = force.AFInAppEventType;
                    List<ResolveInfo> queryIntentContentProviders = context2.getPackageManager().queryIntentContentProviders(new Intent("com.appsflyer.referrer.INSTALL_PROVIDER"), 0);
                    if (queryIntentContentProviders != null) {
                        c12 = '=';
                    } else {
                        c12 = 'J';
                    }
                    if (c12 != 'J' && !queryIntentContentProviders.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<ResolveInfo> it = queryIntentContentProviders.iterator();
                        while (it.hasNext()) {
                            ProviderInfo providerInfo = it.next().providerInfo;
                            if (providerInfo != null) {
                                arrayList.add(new AFi1dSDK(providerInfo, AFInAppEventType, aFd1fSDK));
                            } else {
                                AFLogger.INSTANCE.w(AFg1bSDK.PREINSTALL, "com.appsflyer.referrer.INSTALL_PROVIDER Action is set for non ContentProvider component");
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            force.AFKeystoreWrapper.addAll(arrayList);
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFg1bSDK aFg1bSDK = AFg1bSDK.PREINSTALL;
                            StringBuilder sb2 = new StringBuilder("Detected ");
                            sb2.append(arrayList.size());
                            sb2.append(" valid preinstall provider(s)");
                            aFLogger.d(aFg1bSDK, sb2.toString());
                        }
                    }
                }
                AFi1bSDK[] valueOf3 = force.valueOf();
                int length = valueOf3.length;
                int i13 = 0;
                while (true) {
                    if (i13 < length) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        break;
                    }
                    valueOf3[i13].values(force.AFInAppEventType.afInfoLog().AFKeystoreWrapper);
                    i13++;
                }
                AFg1wSDK v4 = this.force.v();
                AFd1sSDK valueOf4 = AFInAppEventType().valueOf();
                v4.values = System.currentTimeMillis();
                AFg1vSDK aFg1vSDK = v4.AFKeystoreWrapper;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(AFb1jSDK.AFInAppEventType(valueOf4.valueOf, valueOf4.values));
                sb3.append(v4.values);
                byte[] valueOf5 = AFb1mSDK.valueOf(sb3.toString());
                if (valueOf5 != null) {
                    if (valueOf5.length > 0) {
                        c11 = ' ';
                    } else {
                        c11 = ']';
                    }
                    if (c11 != ']') {
                        if (valueOf5.length > 8) {
                            int i14 = afWarnLog + 67;
                            afErrorLog = i14 % 128;
                            if (i14 % 2 != 0) {
                                valueOf5 = Arrays.copyOfRange(valueOf5, 1, 112);
                            } else {
                                valueOf5 = Arrays.copyOfRange(valueOf5, 0, 8);
                            }
                        }
                        ByteBuffer allocate = ByteBuffer.allocate(8);
                        allocate.put(valueOf5);
                        allocate.flip();
                        j10 = allocate.getLong();
                        int i15 = afErrorLog + 95;
                        afWarnLog = i15 % 128;
                        int i16 = i15 % 2;
                        v4.AFInAppEventType = aFg1vSDK.AFInAppEventType(j10, v4.valueOf.AFKeystoreWrapper, new AFg1vSDK.AFa1tSDK() { // from class: com.appsflyer.internal.AFg1wSDK.4
                            public AnonymousClass4() {
                            }

                            @Override // com.appsflyer.internal.AFg1vSDK.AFa1tSDK
                            public final void AFInAppEventType(String str3, Exception exc) {
                                AFg1wSDK.this.AFInAppEventParameterName = new ConcurrentHashMap();
                                String message = exc.getMessage();
                                if (message == null) {
                                    message = "unknown";
                                }
                                AFg1wSDK.this.AFInAppEventType();
                                AFg1wSDK.this.AFInAppEventParameterName.put("error", message);
                                AFLogger.afErrorLog(str3, exc, true, true, false);
                            }

                            @Override // com.appsflyer.internal.AFg1vSDK.AFa1tSDK
                            public final void values(@NonNull String str3, @NonNull String str4) {
                                AFg1wSDK.this.AFInAppEventParameterName = new ConcurrentHashMap();
                                AFg1wSDK.this.AFInAppEventParameterName.put("signedData", str3);
                                AFg1wSDK.this.AFInAppEventParameterName.put("signature", str4);
                                AFg1wSDK.this.AFInAppEventType();
                                AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
                            }
                        });
                    }
                }
                j10 = -1;
                v4.AFInAppEventType = aFg1vSDK.AFInAppEventType(j10, v4.valueOf.AFKeystoreWrapper, new AFg1vSDK.AFa1tSDK() { // from class: com.appsflyer.internal.AFg1wSDK.4
                    public AnonymousClass4() {
                    }

                    @Override // com.appsflyer.internal.AFg1vSDK.AFa1tSDK
                    public final void AFInAppEventType(String str3, Exception exc) {
                        AFg1wSDK.this.AFInAppEventParameterName = new ConcurrentHashMap();
                        String message = exc.getMessage();
                        if (message == null) {
                            message = "unknown";
                        }
                        AFg1wSDK.this.AFInAppEventType();
                        AFg1wSDK.this.AFInAppEventParameterName.put("error", message);
                        AFLogger.afErrorLog(str3, exc, true, true, false);
                    }

                    @Override // com.appsflyer.internal.AFg1vSDK.AFa1tSDK
                    public final void values(@NonNull String str3, @NonNull String str4) {
                        AFg1wSDK.this.AFInAppEventParameterName = new ConcurrentHashMap();
                        AFg1wSDK.this.AFInAppEventParameterName.put("signedData", str3);
                        AFg1wSDK.this.AFInAppEventParameterName.put("signature", str4);
                        AFg1wSDK.this.AFInAppEventType();
                        AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
                    }
                });
            } else {
                this.f7707w = values2;
                throw null;
            }
        } else {
            AFLogger.INSTANCE.w(AFg1bSDK.REFERRER, "context is null, Google Install Referrer will be not initialized");
        }
        AFb1aSDK i17 = AFInAppEventType().i();
        String[] strArr = new String[2];
        strArr[0] = str;
        if (appsFlyerConversionListener == null) {
            str2 = "null";
        } else {
            str2 = "conversionDataListener";
        }
        strArr[1] = str2;
        i17.AFInAppEventParameterName("init", strArr);
        AFLogger.INSTANCE.force(AFg1bSDK.GENERAL, String.format("Initializing AppsFlyer SDK: (v%s.%s)", "6.14.2", values));
        this.AFInAppEventType = appsFlyerConversionListener;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r5 != true) goto L40;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isPreInstalledApp(Context context) {
        char c10;
        boolean z10;
        int i10 = afErrorLog + 121;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = '^';
        } else {
            c10 = 'E';
        }
        try {
        } catch (PackageManager.NameNotFoundException e10) {
            AFLogger.afErrorLog("Could not check if app is pre installed", e10);
        }
        if (c10 != 'E') {
            if ((context.getPackageManager().getApplicationInfo(context.getPackageName(), 1).flags & 1) != 0) {
                return true;
            }
            int i11 = afErrorLog + 27;
            afWarnLog = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if ((context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 1) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final boolean isStopped() {
        boolean z10;
        int i10 = afErrorLog + 63;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i11 = 49 / 0;
            return AFInAppEventType().v().valueOf();
        }
        return AFInAppEventType().v().valueOf();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map) {
        int i10 = afErrorLog + 57;
        afWarnLog = i10 % 128;
        boolean z10 = i10 % 2 == 0;
        logEvent(context, str, map, null);
        if (!z10) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logLocation(Context context, double d5, double d10) {
        char c10;
        AFInAppEventType().i().AFInAppEventParameterName("logLocation", String.valueOf(d5), String.valueOf(d10));
        HashMap hashMap = new HashMap();
        hashMap.put(AFInAppEventParameterName.LONGITUDE, Double.toString(d10));
        hashMap.put(AFInAppEventParameterName.LATITUDE, Double.toString(d5));
        values(context, AFInAppEventType.LOCATION_COORDINATES, hashMap);
        int i10 = afWarnLog + 63;
        afErrorLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = '7';
        } else {
            c10 = '0';
        }
        if (c10 != '0') {
            int i11 = 46 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logSession(Context context) {
        int i10 = afWarnLog + 19;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = false;
        AFInAppEventType().i().AFInAppEventParameterName("logSession", new String[0]);
        AFInAppEventType().i().AFInAppEventParameterName();
        AFInAppEventParameterName(context, AFh1xSDK.logSession);
        values(context, null, null);
        int i12 = afErrorLog + 35;
        afWarnLog = i12 % 128;
        if (i12 % 2 == 0) {
            z10 = true;
        }
        if (!z10) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void onPause(Context context) {
        char c10;
        int i10 = afErrorLog + 81;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 'B';
        } else {
            c10 = '#';
        }
        if (c10 == '#') {
            AFInAppEventType().afErrorLogForExcManagerOnly().AFKeystoreWrapper();
        } else {
            AFInAppEventType().afErrorLogForExcManagerOnly().AFKeystoreWrapper();
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void performOnAppAttribution(@NonNull Context context, @NonNull URI uri) {
        boolean z10;
        char c10;
        char c11;
        int i10 = afWarnLog + 71;
        afErrorLog = i10 % 128;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (uri != null) {
                c10 = 28;
            } else {
                c10 = 2;
            }
            if (c10 != 28 || uri.toString().isEmpty()) {
                AFc1tSDK afDebugLog2 = AFInAppEventType().afDebugLog();
                StringBuilder sb2 = new StringBuilder("Link is \"");
                sb2.append(uri);
                sb2.append("\"");
                afDebugLog2.AFInAppEventType(sb2.toString(), DeepLinkResult.Error.NETWORK);
                int i11 = afWarnLog + 117;
                afErrorLog = i11 % 128;
                if (i11 % 2 != 0) {
                    c11 = 'S';
                } else {
                    c11 = 15;
                }
                if (c11 != 15) {
                    int i12 = 19 / 0;
                    return;
                }
                return;
            }
            if (context == null) {
                AFc1tSDK afDebugLog3 = AFInAppEventType().afDebugLog();
                StringBuilder sb3 = new StringBuilder("Context is \"");
                sb3.append(context);
                sb3.append("\"");
                afDebugLog3.AFInAppEventType(sb3.toString(), DeepLinkResult.Error.NETWORK);
                return;
            }
            valueOf(context);
            AFInAppEventType().afDebugLog().AFKeystoreWrapper(context, AFc1oSDK.AFInAppEventType(AFInAppEventType().getPurchaseToken()), Uri.parse(uri.toString()));
            return;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void performOnDeepLinking(@NonNull Intent intent, @NonNull Context context) {
        boolean z10;
        char c10;
        boolean z11 = false;
        if (intent == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (context != null) {
                z11 = true;
            }
            if (z11) {
                Context applicationContext = context.getApplicationContext();
                valueOf(applicationContext);
                AFInAppEventType().AFKeystoreWrapper().execute(new u0(3, this, applicationContext, intent));
                return;
            }
            int i10 = afWarnLog + 41;
            afErrorLog = i10 % 128;
            if (i10 % 2 != 0) {
                c10 = ':';
            } else {
                c10 = '\r';
            }
            if (c10 == '\r') {
                AFInAppEventType().afDebugLog().AFInAppEventType("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
                return;
            } else {
                AFInAppEventType().afDebugLog().AFInAppEventType("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
                throw null;
            }
        }
        int i11 = afWarnLog + 125;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        AFInAppEventType().afDebugLog().AFInAppEventType("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerConversionListener(Context context, AppsFlyerConversionListener appsFlyerConversionListener) {
        int i10 = afWarnLog + 91;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = false;
        AFInAppEventType().i().AFInAppEventParameterName("registerConversionListener", new String[0]);
        values(appsFlyerConversionListener);
        int i12 = afWarnLog + 73;
        afErrorLog = i12 % 128;
        if (i12 % 2 != 0) {
            z10 = true;
        }
        if (!z10) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerValidatorListener(Context context, AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener) {
        char c10;
        int i10 = afWarnLog + 33;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = false;
        AFInAppEventType().i().AFInAppEventParameterName("registerValidatorListener", new String[0]);
        AFLogger.afDebugLog("registerValidatorListener called");
        if (appsFlyerInAppPurchaseValidatorListener == null) {
            z10 = true;
        }
        if (!z10) {
            AFKeystoreWrapper = appsFlyerInAppPurchaseValidatorListener;
            return;
        }
        int i12 = afWarnLog + 53;
        afErrorLog = i12 % 128;
        if (i12 % 2 != 0) {
            c10 = 5;
        } else {
            c10 = 'P';
        }
        AFLogger.afDebugLog("registerValidatorListener null listener");
        if (c10 != 5) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendAdImpression(Context context, Map<String, Object> map) {
        int values2 = values(AFInAppEventType(context));
        HashMap hashMap = new HashMap();
        hashMap.put("ad_network", map);
        hashMap.put("adimpression_counter", Integer.valueOf(values2));
        AFInAppEventParameterName(context, hashMap, new AFh1qSDK());
        int i10 = afWarnLog + 117;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendAdRevenue(Context context, Map<String, Object> map) {
        int AFKeystoreWrapper2 = AFKeystoreWrapper(AFInAppEventType(context));
        HashMap hashMap = new HashMap();
        hashMap.put("ad_network", map);
        hashMap.put("adrevenue_counter", Integer.valueOf(AFKeystoreWrapper2));
        AFInAppEventParameterName(context, hashMap, new AFh1sSDK());
        int i10 = afErrorLog + 15;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendInAppPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        char c10;
        int i10 = afErrorLog + 71;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        valueOf(context);
        PurchaseHandler d5 = AFInAppEventType().d();
        if (d5.AFInAppEventType(map, purchaseValidationCallback, "purchases")) {
            AFf1nSDK aFf1nSDK = new AFf1nSDK(map, purchaseValidationCallback, d5.AFKeystoreWrapper);
            AFe1aSDK aFe1aSDK = d5.valueOf;
            aFe1aSDK.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(aFf1nSDK));
        }
        int i12 = afErrorLog + 123;
        afWarnLog = i12 % 128;
        if (i12 % 2 == 0) {
            c10 = 24;
        } else {
            c10 = '%';
        }
        if (c10 == '%') {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        char c10;
        int i10 = afErrorLog + 71;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        valueOf(context);
        PurchaseHandler d5 = AFInAppEventType().d();
        if (d5.AFInAppEventType(map, purchaseValidationCallback, "subscriptions")) {
            AFf1rSDK aFf1rSDK = new AFf1rSDK(map, purchaseValidationCallback, d5.AFKeystoreWrapper);
            AFe1aSDK aFe1aSDK = d5.valueOf;
            aFe1aSDK.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(aFf1rSDK));
        }
        int i12 = afWarnLog + 37;
        afErrorLog = i12 % 128;
        if (i12 % 2 != 0) {
            c10 = 2;
        } else {
            c10 = 'H';
        }
        if (c10 != 2) {
            return;
        }
        int i13 = 4 / 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sendPushNotificationData(Activity activity) {
        char c10;
        String AFKeystoreWrapper2;
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (activity != null) {
            c10 = '\f';
        } else {
            c10 = ':';
        }
        if (c10 == '\f') {
            int i10 = afErrorLog + 97;
            afWarnLog = i10 % 128;
            int i11 = i10 % 2;
            if (activity.getIntent() != null) {
                AFb1aSDK i12 = AFInAppEventType().i();
                StringBuilder sb2 = new StringBuilder("activity_intent_");
                sb2.append(activity.getIntent().toString());
                i12.AFInAppEventParameterName("sendPushNotificationData", activity.getLocalClassName(), sb2.toString());
                AFd1oSDK level = AFInAppEventType().getLevel();
                AFKeystoreWrapper2 = AFKeystoreWrapper(activity);
                level.valueOf = AFKeystoreWrapper2;
                if (AFKeystoreWrapper2 == null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (this.registerClient == null) {
                        AFLogger.afInfoLog("pushes: initializing pushes history..");
                        this.registerClient = new ConcurrentHashMap();
                        j10 = currentTimeMillis;
                    } else {
                        try {
                            long j11 = AppsFlyerProperties.getInstance().getLong("pushPayloadMaxAging", 1800000L);
                            j10 = currentTimeMillis;
                            for (Long l10 : this.registerClient.keySet()) {
                                try {
                                    JSONObject jSONObject = new JSONObject(level.valueOf);
                                    JSONObject jSONObject2 = new JSONObject(this.registerClient.get(l10));
                                    if (jSONObject.opt("pid").equals(jSONObject2.opt("pid"))) {
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        int i13 = afErrorLog + 45;
                                        afWarnLog = i13 % 128;
                                        if (i13 % 2 == 0) {
                                            z13 = false;
                                        } else {
                                            z13 = true;
                                        }
                                        if (z13) {
                                            if (jSONObject.opt("c").equals(jSONObject2.opt("c"))) {
                                                StringBuilder sb3 = new StringBuilder("PushNotificationMeasurement: A previous payload with same PID and campaign was already acknowledged! (old: ");
                                                sb3.append(jSONObject2);
                                                sb3.append(", new: ");
                                                sb3.append(jSONObject);
                                                sb3.append(")");
                                                AFLogger.afInfoLog(sb3.toString());
                                                level.valueOf = null;
                                                return;
                                            }
                                        } else {
                                            jSONObject.opt("c").equals(jSONObject2.opt("c"));
                                            throw null;
                                        }
                                    }
                                    if (currentTimeMillis - l10.longValue() > j11) {
                                        this.registerClient.remove(l10);
                                    }
                                    if (l10.longValue() <= j10) {
                                        z11 = true;
                                        z12 = true;
                                    } else {
                                        z11 = true;
                                        z12 = false;
                                    }
                                    if (z12 == z11) {
                                        j10 = l10.longValue();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    AFLogger.afErrorLog("Error while handling push notification measurement: ".concat(th.getClass().getSimpleName()), th);
                                    if (this.registerClient.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) {
                                    }
                                    this.registerClient.put(Long.valueOf(currentTimeMillis), level.valueOf);
                                    start(activity);
                                    int i14 = afWarnLog + 33;
                                    afErrorLog = i14 % 128;
                                    int i15 = i14 % 2;
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            j10 = currentTimeMillis;
                        }
                    }
                    if (this.registerClient.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) {
                        StringBuilder sb4 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
                        sb4.append(j10);
                        sb4.append(")");
                        AFLogger.afInfoLog(sb4.toString());
                        this.registerClient.remove(Long.valueOf(j10));
                        int i16 = afErrorLog + 125;
                        afWarnLog = i16 % 128;
                        int i17 = i16 % 2;
                    }
                    this.registerClient.put(Long.valueOf(currentTimeMillis), level.valueOf);
                    start(activity);
                    int i142 = afWarnLog + 33;
                    afErrorLog = i142 % 128;
                    int i152 = i142 % 2;
                    return;
                }
                return;
            }
        }
        if (activity != null) {
            int i18 = afWarnLog + 111;
            afErrorLog = i18 % 128;
            if (i18 % 2 != 0) {
                AFb1aSDK i19 = AFInAppEventType().i();
                String[] strArr = new String[3];
                strArr[1] = activity.getLocalClassName();
                strArr[0] = "activity_intent_null";
                i19.AFInAppEventParameterName("sendPushNotificationData", strArr);
            } else {
                AFInAppEventType().i().AFInAppEventParameterName("sendPushNotificationData", activity.getLocalClassName(), "activity_intent_null");
            }
        } else {
            AFInAppEventType().i().AFInAppEventParameterName("sendPushNotificationData", "activity_null");
        }
        AFd1oSDK level2 = AFInAppEventType().getLevel();
        AFKeystoreWrapper2 = AFKeystoreWrapper(activity);
        level2.valueOf = AFKeystoreWrapper2;
        if (AFKeystoreWrapper2 == null) {
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAdditionalData(Map<String, Object> map) {
        int i10 = afWarnLog + 75;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        if (map != null) {
            AFInAppEventType().i().AFInAppEventParameterName("setAdditionalData", map.toString());
            AppsFlyerProperties.getInstance().setCustomData(new JSONObject(map).toString());
        }
        int i12 = afWarnLog + 29;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAndroidIdData(String str) {
        boolean z10;
        int i10 = afErrorLog + 35;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            AFInAppEventType().i().AFInAppEventParameterName("setAndroidIdData", str);
        } else {
            AFb1aSDK i11 = AFInAppEventType().i();
            String[] strArr = new String[1];
            strArr[1] = str;
            i11.AFInAppEventParameterName("setAndroidIdData", strArr);
        }
        AFInAppEventType().getLevel().AFInAppEventType = str;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppId(String str) {
        boolean z10;
        int i10 = afErrorLog + 89;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            AFb1aSDK i11 = AFInAppEventType().i();
            String[] strArr = new String[1];
            strArr[1] = str;
            i11.AFInAppEventParameterName("setAppId", strArr);
        } else {
            AFInAppEventType().i().AFInAppEventParameterName("setAppId", str);
        }
        AFInAppEventParameterName(AppsFlyerProperties.APP_ID, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0040, code lost:
    
        if (r1 != false) goto L37;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setAppInviteOneLink(String str) {
        boolean z10 = true;
        AFInAppEventType().i().AFInAppEventParameterName("setAppInviteOneLink", str);
        AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(str)));
        if (str != null) {
            int i10 = afWarnLog + 91;
            afErrorLog = i10 % 128;
            if (i10 % 2 == 0) {
                if (str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID))) {
                    z10 = false;
                }
            } else {
                str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID));
                throw null;
            }
        }
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_DOMAIN);
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_VERSION);
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_SCHEME);
        int i11 = afWarnLog + 17;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        AFInAppEventParameterName(AppsFlyerProperties.ONELINK_ID, str);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectAndroidID(boolean z10) {
        boolean z11;
        int i10 = afWarnLog + 89;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType().i().AFInAppEventParameterName("setCollectAndroidID", String.valueOf(z10));
        AFInAppEventParameterName(AppsFlyerProperties.COLLECT_ANDROID_ID, Boolean.toString(z10));
        AFInAppEventParameterName(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, Boolean.toString(z10));
        int i12 = afWarnLog + 71;
        afErrorLog = i12 % 128;
        if (i12 % 2 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            return;
        }
        int i13 = 74 / 0;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectIMEI(boolean z10) {
        int i10 = afWarnLog + 91;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType().i().AFInAppEventParameterName("setCollectIMEI", String.valueOf(z10));
        AFInAppEventParameterName(AppsFlyerProperties.COLLECT_IMEI, Boolean.toString(z10));
        AFInAppEventParameterName(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, Boolean.toString(z10));
        int i12 = afWarnLog + 73;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setCollectOaid(boolean z10) {
        int i10 = afErrorLog + 119;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType().i().AFInAppEventParameterName("setCollectOaid", String.valueOf(z10));
        AFInAppEventParameterName(AppsFlyerProperties.COLLECT_OAID, Boolean.toString(z10));
        int i12 = afErrorLog + 15;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setConsentData(@NonNull AppsFlyerConsent appsFlyerConsent) {
        boolean z10;
        int i10 = afErrorLog + 99;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            Objects.requireNonNull(appsFlyerConsent);
            AFInAppEventType().getLevel().f7721e = appsFlyerConsent;
            int i11 = afWarnLog + 25;
            afErrorLog = i11 % 128;
            int i12 = i11 % 2;
            return;
        }
        Objects.requireNonNull(appsFlyerConsent);
        AFInAppEventType().getLevel().f7721e = appsFlyerConsent;
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCurrencyCode(String str) {
        char c10;
        int i10 = afErrorLog + 99;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 'H';
        } else {
            c10 = 3;
        }
        if (c10 != 3) {
            AFb1aSDK i11 = AFInAppEventType().i();
            String[] strArr = new String[0];
            strArr[0] = str;
            i11.AFInAppEventParameterName("setCurrencyCode", strArr);
        } else {
            AFInAppEventType().i().AFInAppEventParameterName("setCurrencyCode", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.CURRENCY_CODE, str);
        int i12 = afWarnLog + 91;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerIdAndLogSession(String str, @NonNull Context context) {
        char c10;
        char c11;
        if (context != null) {
            c10 = 'a';
        } else {
            c10 = 19;
        }
        if (c10 != 19) {
            if (valueOf()) {
                setCustomerUserId(str);
                StringBuilder sb2 = new StringBuilder("CustomerUserId set: ");
                sb2.append(str);
                sb2.append(" - Initializing AppsFlyer Tacking");
                AFLogger.afInfoLog(sb2.toString(), true);
                String referrer = AppsFlyerProperties.getInstance().getReferrer(AFInAppEventType().AFInAppEventType());
                AFInAppEventParameterName(context, AFh1xSDK.setCustomerIdAndLogSession);
                String str2 = AFInAppEventType().v().AFLogger;
                if (referrer == null) {
                    c11 = '\t';
                } else {
                    c11 = 'S';
                }
                if (c11 != 'S') {
                    int i10 = afErrorLog + 51;
                    afWarnLog = i10 % 128;
                    if (i10 % 2 != 0) {
                        referrer = "";
                    } else {
                        throw null;
                    }
                }
                if (context instanceof Activity) {
                    ((Activity) context).getIntent();
                    int i11 = afErrorLog + 107;
                    afWarnLog = i11 % 128;
                    int i12 = i11 % 2;
                }
                values(context, referrer);
                return;
            }
            setCustomerUserId(str);
            AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(String.valueOf(str)), true);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerUserId(String str) {
        char c10;
        int i10 = afWarnLog + 97;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType().i().AFInAppEventParameterName("setCustomerUserId", str);
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(str)));
        AFInAppEventParameterName(AppsFlyerProperties.APP_USER_ID, str);
        AFKeystoreWrapper(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false);
        int i12 = afWarnLog + 23;
        afErrorLog = i12 % 128;
        if (i12 % 2 != 0) {
            c10 = ';';
        } else {
            c10 = 7;
        }
        if (c10 == 7) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDebugLog(boolean z10) {
        char c10;
        AFLogger.LogLevel logLevel;
        int i10;
        if (z10) {
            c10 = 1;
        } else {
            c10 = 'P';
        }
        if (c10 != 'P') {
            logLevel = AFLogger.LogLevel.DEBUG;
            i10 = afErrorLog + 93;
            afWarnLog = i10 % 128;
        } else {
            logLevel = AFLogger.LogLevel.NONE;
            i10 = afWarnLog + 27;
            afErrorLog = i10 % 128;
        }
        int i11 = i10 % 2;
        setLogLevel(logLevel);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableAdvertisingIdentifiers(boolean z10) {
        boolean z11;
        char c10;
        AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z10)));
        boolean z12 = false;
        if (!z10) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            int i10 = afWarnLog + 57;
            afErrorLog = i10 % 128;
            int i11 = i10 % 2;
            z12 = true;
        }
        AFb1uSDK.AFInAppEventParameterName = Boolean.valueOf(z12);
        AFd1fSDK AFInAppEventType = AFInAppEventType();
        AFInAppEventType.getLevel().f7720d = z10;
        if (z10) {
            c10 = 'K';
        } else {
            c10 = 'G';
        }
        if (c10 != 'G') {
            AFInAppEventType.getLevel().AFLogger = null;
            int i12 = afErrorLog + 37;
            afWarnLog = i12 % 128;
            int i13 = i12 % 2;
            return;
        }
        AFe1aSDK w10 = AFInAppEventType.w();
        w10.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(new AFf1pSDK(AFInAppEventType())));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableNetworkData(boolean z10) {
        int i10 = afWarnLog + 81;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z10)));
        AFKeystoreWrapper(AppsFlyerProperties.DISABLE_NETWORK_DATA, z10);
        int i12 = afWarnLog + 65;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setExtension(String str) {
        char c10;
        int i10 = afWarnLog + 49;
        afErrorLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = 24;
        } else {
            c10 = '0';
        }
        boolean z10 = false;
        if (c10 != '0') {
            AFInAppEventType().i().AFInAppEventParameterName("setExtension", str);
        } else {
            AFInAppEventType().i().AFInAppEventParameterName("setExtension", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EXTENSION, str);
        int i11 = afErrorLog + 83;
        afWarnLog = i11 % 128;
        if (i11 % 2 == 0) {
            z10 = true;
        }
        if (!z10) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setHost(String str, @NonNull String str2) {
        boolean z10;
        String str3;
        if (!AFc1vSDK.AFInAppEventType(str2)) {
            int i10 = afErrorLog;
            int i11 = i10 + 111;
            afWarnLog = i11 % 128;
            int i12 = i11 % 2;
            if (str != null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                str3 = str.trim();
            } else {
                int i13 = i10 + 109;
                afWarnLog = i13 % 128;
                int i14 = i13 % 2;
                str3 = "";
            }
            AFe1bSDK.valueOf(new AFe1kSDK(str3, str2.trim()));
            return;
        }
        AFLogger.afWarnLog("hostname was empty or null - call for setHost is skipped");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setImeiData(String str) {
        boolean z10;
        int i10 = afErrorLog + 25;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            AFb1aSDK i11 = AFInAppEventType().i();
            String[] strArr = new String[0];
            strArr[1] = str;
            i11.AFInAppEventParameterName("setImeiData", strArr);
        } else {
            AFInAppEventType().i().AFInAppEventParameterName("setImeiData", str);
        }
        AFInAppEventType().v().registerClient = str;
        int i12 = afWarnLog + 87;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setIsUpdate(boolean z10) {
        char c10;
        int i10 = afWarnLog + 111;
        afErrorLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = 'D';
        } else {
            c10 = '?';
        }
        if (c10 != 'D') {
            AFInAppEventType().i().AFInAppEventParameterName("setIsUpdate", String.valueOf(z10));
        } else {
            AFInAppEventType().i().AFInAppEventParameterName("setIsUpdate", String.valueOf(z10));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z10);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setLogLevel(@NonNull AFLogger.LogLevel logLevel) {
        char c10;
        boolean z10;
        boolean z11;
        int i10 = afWarnLog + 97;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        if (logLevel.getLevel() > AFLogger.LogLevel.NONE.getLevel()) {
            c10 = 'b';
        } else {
            c10 = 28;
        }
        if (c10 != 28) {
            z10 = true;
        } else {
            z10 = false;
        }
        AFInAppEventType().i().AFInAppEventParameterName("log", String.valueOf(z10));
        AppsFlyerProperties.getInstance().set("logLevel", logLevel.getLevel());
        if (!z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            AFInAppEventType().AFLogger$LogLevel().AFLogger();
            return;
        }
        int i12 = afWarnLog + 109;
        afErrorLog = i12 % 128;
        if (i12 % 2 != 0) {
            AFInAppEventType().AFLogger$LogLevel().values();
            int i13 = 89 / 0;
        } else {
            AFInAppEventType().AFLogger$LogLevel().values();
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setMinTimeBetweenSessions(int i10) {
        boolean z10;
        int i11 = afWarnLog + 113;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        this.f7703d = TimeUnit.SECONDS.toMillis(i10);
        int i13 = afWarnLog + 19;
        afErrorLog = i13 % 128;
        if (i13 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOaidData(String str) {
        char c10;
        int i10 = afWarnLog + 55;
        afErrorLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = 'a';
        } else {
            c10 = 'P';
        }
        if (c10 != 'P') {
            AFInAppEventType().i().AFInAppEventParameterName("setOaidData", str);
        } else {
            AFInAppEventType().i().AFInAppEventParameterName("setOaidData", str);
        }
        AFb1uSDK.values = str;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOneLinkCustomDomain(String... strArr) {
        int i10 = afWarnLog + 121;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = true;
        AFLogger.afDebugLog(String.format("setOneLinkCustomDomain %s", Arrays.toString(strArr)));
        AFInAppEventType().afDebugLog().AFLogger = strArr;
        int i12 = afWarnLog + 99;
        afErrorLog = i12 % 128;
        if (i12 % 2 == 0) {
            z10 = false;
        }
        if (!z10) {
        } else {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0073, code lost:
    
        com.appsflyer.AFLogger.afWarnLog("Cannot set setOutOfStore with null", true);
        r7 = com.appsflyer.internal.AFb1rSDK.afErrorLog + 123;
        com.appsflyer.internal.AFb1rSDK.afWarnLog = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0084, code lost:
    
        if ((r7 % 2) != 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0086, code lost:
    
        r7 = 'M';
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x008a, code lost:
    
        if (r7 == '!') goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x008e, code lost:
    
        r7 = 29 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0092, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        r7 = '!';
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0027, code lost:
    
        r1 = r1 + 17;
        com.appsflyer.internal.AFb1rSDK.afErrorLog = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0031, code lost:
    
        if ((r1 % 2) == 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0033, code lost:
    
        r1 = '\"';
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003b, code lost:
    
        if (r1 == 'A') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x003d, code lost:
    
        r7 = r7.toLowerCase(java.util.Locale.getDefault());
        com.appsflyer.AppsFlyerProperties.getInstance().set(com.appsflyer.AppsFlyerProperties.AF_STORE_FROM_API, r7);
        com.appsflyer.AFLogger.afInfoLog("Store API set with value: ".concat(java.lang.String.valueOf(r7)), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
    
        r7 = r7.toLowerCase(java.util.Locale.getDefault());
        com.appsflyer.AppsFlyerProperties.getInstance().set(com.appsflyer.AppsFlyerProperties.AF_STORE_FROM_API, r7);
        com.appsflyer.AFLogger.afInfoLog("Store API set with value: ".concat(java.lang.String.valueOf(r7)), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0036, code lost:
    
        r1 = 'A';
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0025, code lost:
    
        if (r4 != 3) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r4 != 14) goto L63;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setOutOfStore(String str) {
        char c10;
        char c11;
        int i10 = afErrorLog + 75;
        int i11 = i10 % 128;
        afWarnLog = i11;
        if (i10 % 2 == 0) {
            int i12 = 59 / 0;
            if (str != null) {
                c11 = 'Y';
            } else {
                c11 = 14;
            }
        } else if (str != null) {
            c10 = 27;
        } else {
            c10 = 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x002a, code lost:
    
        r0.AFKeystoreWrapper = new com.appsflyer.internal.AFc1cSDK();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0028, code lost:
    
        if (r0.AFKeystoreWrapper == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (r0.AFKeystoreWrapper == null) goto L71;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setPartnerData(@NonNull String str, Map<String, Object> map) {
        AFd1oSDK level;
        char c10;
        char c11;
        String concat;
        int i10 = afWarnLog + 87;
        afErrorLog = i10 % 128;
        if (i10 % 2 != 0) {
            level = AFInAppEventType().getLevel();
            int i11 = 3 / 0;
        } else {
            level = AFInAppEventType().getLevel();
        }
        AFc1cSDK aFc1cSDK = level.AFKeystoreWrapper;
        if (str != null) {
            c10 = 31;
        } else {
            c10 = 2;
        }
        if (c10 != 2) {
            int i12 = afErrorLog + 99;
            afWarnLog = i12 % 128;
            if (i12 % 2 != 0) {
                if (!str.isEmpty()) {
                    if (map != null && !map.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder("Setting partner data for ");
                        sb2.append(str);
                        sb2.append(": ");
                        sb2.append(map);
                        AFLogger.afDebugLog(sb2.toString());
                        int length = new JSONObject(map).toString().length();
                        if (length > 1000) {
                            AFLogger.afWarnLog("Partner data 1000 characters limit exceeded");
                            HashMap hashMap = new HashMap();
                            hashMap.put("error", "limit exceeded: ".concat(String.valueOf(length)));
                            aFc1cSDK.AFInAppEventType.put(str, hashMap);
                            return;
                        }
                        aFc1cSDK.valueOf.put(str, map);
                        aFc1cSDK.AFInAppEventType.remove(str);
                        return;
                    }
                    if (aFc1cSDK.valueOf.remove(str) == null) {
                        c11 = 30;
                    } else {
                        c11 = 'P';
                    }
                    if (c11 != 'P') {
                        concat = "Partner data is missing or `null`";
                    } else {
                        concat = "Cleared partner data for ".concat(String.valueOf(str));
                    }
                    AFLogger.afWarnLog(concat);
                    return;
                }
            } else {
                str.isEmpty();
                throw null;
            }
        }
        AFLogger.afWarnLog("Partner ID is missing or `null`");
        int i13 = afErrorLog + 103;
        afWarnLog = i13 % 128;
        if (i13 % 2 != 0) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPhoneNumber(String str) {
        boolean z10;
        int i10 = afWarnLog + 17;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType().getLevel().values = AFb1mSDK.AFInAppEventType(str);
        int i12 = afErrorLog + 49;
        afWarnLog = i12 % 128;
        if (i12 % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPluginInfo(@NonNull PluginInfo pluginInfo) {
        int i10 = afWarnLog + 89;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        Objects.requireNonNull(pluginInfo);
        AFInAppEventType().afVerboseLog().values(pluginInfo);
        int i12 = afWarnLog + 63;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPreinstallAttribution(String str, String str2, String str3) {
        char c10;
        char c11;
        char c12;
        AFLogger.afDebugLog("setPreinstallAttribution API called");
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            c10 = 'C';
        } else {
            c10 = 20;
        }
        if (c10 != 20) {
            int i10 = afWarnLog + 75;
            afErrorLog = i10 % 128;
            int i11 = i10 % 2;
            try {
                jSONObject.put("pid", str);
            } catch (JSONException e10) {
                AFLogger.afErrorLog(e10.getMessage(), e10);
            }
        }
        if (str2 != null) {
            c11 = 29;
        } else {
            c11 = ']';
        }
        if (c11 != ']') {
            jSONObject.put("c", str2);
        }
        if (str3 != null) {
            c12 = '\n';
        } else {
            c12 = 'S';
        }
        if (c12 == '\n') {
            int i12 = afWarnLog + 95;
            afErrorLog = i12 % 128;
            if (i12 % 2 == 0) {
                jSONObject.put("af_siteid", str3);
            } else {
                jSONObject.put("af_siteid", str3);
                throw null;
            }
        }
        int i13 = afErrorLog + 67;
        afWarnLog = i13 % 128;
        int i14 = i13 % 2;
        if (jSONObject.has("pid")) {
            AFInAppEventParameterName("preInstallName", jSONObject.toString());
            return;
        }
        AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
        int i15 = afWarnLog + 39;
        afErrorLog = i15 % 128;
        int i16 = i15 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setResolveDeepLinkURLs(String... strArr) {
        int i10 = afErrorLog + 97;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        AFLogger.afDebugLog(String.format("setResolveDeepLinkURLs %s", Arrays.toString(strArr)));
        AFc1tSDK afDebugLog2 = AFInAppEventType().afDebugLog();
        afDebugLog2.f7709e.clear();
        afDebugLog2.f7709e.addAll(Arrays.asList(strArr));
        int i12 = afWarnLog + 23;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilter(@NonNull String... strArr) {
        char c10;
        char c11;
        int i10 = afErrorLog + 95;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = '@';
        } else {
            c10 = '\n';
        }
        setSharingFilterForPartners(strArr);
        if (c10 != '@') {
            int i11 = afWarnLog + 45;
            afErrorLog = i11 % 128;
            if (i11 % 2 != 0) {
                c11 = 0;
            } else {
                c11 = '&';
            }
            if (c11 != 0) {
                return;
            }
            int i12 = 93 / 0;
            return;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilterForAllPartners() {
        int i10 = afErrorLog + 101;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        setSharingFilterForPartners("all");
        int i12 = afWarnLog + 123;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setSharingFilterForPartners(String... strArr) {
        AFInAppEventType().getLevel().AFInAppEventParameterName = new AFd1vSDK(strArr);
        int i10 = afWarnLog + 23;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(String... strArr) {
        int i10 = afWarnLog + 11;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType().i().AFInAppEventParameterName("setUserEmails", strArr);
        setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
        int i12 = afErrorLog + 57;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context context) {
        int i10 = afWarnLog + 25;
        afErrorLog = i10 % 128;
        boolean z10 = i10 % 2 == 0;
        start(context, null);
        if (z10) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void stop(boolean z10, Context context) {
        char c10;
        int i10 = afErrorLog + 55;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        valueOf(context);
        AFd1fSDK AFInAppEventType = AFInAppEventType();
        AFInAppEventType.v().unregisterClient = z10;
        AFInAppEventType.AFKeystoreWrapper().submit(new androidx.activity.n(AFInAppEventType, 6));
        if (z10) {
            c10 = '\t';
        } else {
            c10 = '\b';
        }
        if (c10 != '\b') {
            int i12 = afErrorLog + 1;
            afWarnLog = i12 % 128;
            int i13 = i12 % 2;
            AFInAppEventType.AFInAppEventType().AFKeystoreWrapper("is_stop_tracking_used", true);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(@NonNull DeepLinkListener deepLinkListener) {
        int i10 = afErrorLog + 79;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3L));
        int i12 = afWarnLog + 81;
        afErrorLog = i12 % 128;
        if (!(i12 % 2 != 0)) {
            return;
        }
        int i13 = 44 / 0;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void unregisterConversionListener() {
        char c10;
        int i10 = afWarnLog + 125;
        afErrorLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = '\f';
        } else {
            c10 = '\b';
        }
        boolean z10 = false;
        if (c10 != '\f') {
            AFInAppEventType().i().AFInAppEventParameterName("unregisterConversionListener", new String[0]);
        } else {
            AFInAppEventType().i().AFInAppEventParameterName("unregisterConversionListener", new String[1]);
        }
        this.AFInAppEventType = null;
        int i11 = afWarnLog + 125;
        afErrorLog = i11 % 128;
        if (i11 % 2 == 0) {
            z10 = true;
        }
        if (z10) {
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void updateServerUninstallToken(Context context, String str) {
        boolean z10;
        valueOf(context);
        AFg1lSDK aFg1lSDK = new AFg1lSDK(context);
        if (str != null && !str.trim().isEmpty()) {
            AFLogger.INSTANCE.i(AFg1bSDK.UNINSTALL, "Firebase Refreshed Token = ".concat(str));
            AFg1jSDK AFKeystoreWrapper2 = aFg1lSDK.AFKeystoreWrapper();
            if (AFKeystoreWrapper2 == null || !str.equals(AFKeystoreWrapper2.AFKeystoreWrapper)) {
                long currentTimeMillis = System.currentTimeMillis();
                if (AFKeystoreWrapper2 != null && currentTimeMillis - AFKeystoreWrapper2.valueOf <= TimeUnit.SECONDS.toMillis(2L)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                AFg1jSDK aFg1jSDK = new AFg1jSDK(str, currentTimeMillis, !z10);
                aFg1lSDK.valueOf.AFInAppEventParameterName("afUninstallToken", aFg1jSDK.AFKeystoreWrapper);
                aFg1lSDK.valueOf.values("afUninstallToken_received_time", aFg1jSDK.valueOf);
                aFg1lSDK.valueOf.AFKeystoreWrapper("afUninstallToken_queued", aFg1jSDK.values());
                if (z10) {
                    AFg1lSDK.AFKeystoreWrapper(str);
                    return;
                }
                return;
            }
            return;
        }
        AFLogger.INSTANCE.w(AFg1bSDK.UNINSTALL, "Firebase Token is either empty or null and was not registered.");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void validateAndLogInAppPurchase(Context context, String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        String obj;
        int i10;
        AFb1aSDK i11 = AFInAppEventType().i();
        String[] strArr = new String[6];
        strArr[0] = str;
        strArr[1] = str2;
        strArr[2] = str3;
        strArr[3] = str4;
        strArr[4] = str5;
        if (map == null) {
            int i12 = afWarnLog;
            int i13 = i12 + 79;
            afErrorLog = i13 % 128;
            int i14 = i13 % 2;
            int i15 = i12 + 97;
            afErrorLog = i15 % 128;
            int i16 = i15 % 2;
            obj = "";
        } else {
            obj = map.toString();
        }
        strArr[5] = obj;
        i11.AFInAppEventParameterName("validateAndTrackInAppPurchase", strArr);
        if (!isStopped()) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1bSDK aFg1bSDK = AFg1bSDK.PURCHASE_VALIDATION;
            StringBuilder n10 = a2.p.n("Validate in app called with parameters: ", str3, " ", str4, " ");
            n10.append(str5);
            aFLogger.i(aFg1bSDK, n10.toString());
        }
        if (str != null) {
            if (!(str4 == null)) {
                int i17 = afWarnLog + 9;
                afErrorLog = i17 % 128;
                if (i17 % 2 != 0) {
                    throw null;
                }
                if (str2 != null && str5 != null) {
                    if ((str3 == null ? 'b' : (char) 28) == 28) {
                        new Thread(new AFa1bSDK(context.getApplicationContext(), AFInAppEventType().v().AFLogger, AFInAppEventType().valueOf(), str, str2, str3, str4, str5, map)).start();
                        i10 = afErrorLog + 93;
                        afWarnLog = i10 % 128;
                        if (i10 % 2 == 0) {
                            return;
                        } else {
                            throw null;
                        }
                    }
                }
            }
        }
        AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = AFKeystoreWrapper;
        if (appsFlyerInAppPurchaseValidatorListener != null) {
            appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
            return;
        }
        i10 = afErrorLog + 93;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void waitForCustomerUserId(boolean z10) {
        int i10 = afErrorLog + 33;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
        }
        AFLogger.afInfoLog("initAfterCustomerUserID: ".concat(String.valueOf(z10)), true);
        AFKeystoreWrapper(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, z10);
        int i11 = afWarnLog + 117;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
    }

    public static /* synthetic */ Application AFInAppEventParameterName(AFb1rSDK aFb1rSDK) {
        int i10 = afWarnLog;
        int i11 = i10 + 27;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        Application application = aFb1rSDK.f7707w;
        int i13 = i10 + 75;
        afErrorLog = i13 % 128;
        int i14 = i13 % 2;
        return application;
    }

    public static boolean AFKeystoreWrapper(Context context) {
        try {
            if ((fb.e.f13684d.b(context) == 0 ? (char) 7 : '>') != '>') {
                int i10 = afWarnLog + 35;
                afErrorLog = i10 % 128;
                return i10 % 2 == 0;
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLog("WARNING:  Google play services is unavailable. ", th2);
        }
        try {
            context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            int i11 = afWarnLog + 89;
            afErrorLog = i11 % 128;
            if (!(i11 % 2 != 0)) {
                return true;
            }
            int i12 = 66 / 0;
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            AFLogger.INSTANCE.e(AFg1bSDK.GENERAL, "WARNING:  Google Play Services is unavailable. ", e10);
            return false;
        }
    }

    private static void a(String str, byte b9, int i10, Object[] objArr) {
        char[] cArr;
        int i11;
        int i12;
        int length;
        char[] cArr2;
        int i13 = $11;
        int i14 = i13 + 55;
        $10 = i14 % 128;
        if ((i14 % 2 != 0 ? '#' : '3') == '3') {
            if (str != null) {
                int i15 = i13 + 15;
                $10 = i15 % 128;
                if ((i15 % 2 != 0 ? '0' : (char) 22) != '0') {
                    cArr = str.toCharArray();
                } else {
                    cArr = str.toCharArray();
                    int i16 = 48 / 0;
                }
            } else {
                cArr = str;
            }
            char[] cArr3 = cArr;
            AFk1zSDK aFk1zSDK = new AFk1zSDK();
            char[] cArr4 = afDebugLog;
            if ((cArr4 != null ? '>' : ',') == '>') {
                int i17 = $11 + 23;
                $10 = i17 % 128;
                if (i17 % 2 != 0) {
                    length = cArr4.length;
                    cArr2 = new char[length];
                } else {
                    length = cArr4.length;
                    cArr2 = new char[length];
                }
                for (int i18 = 0; i18 < length; i18++) {
                    cArr2[i18] = (char) (cArr4[i18] ^ 1822166676708980373L);
                }
                cArr4 = cArr2;
            }
            char c10 = (char) (afVerboseLog ^ 1822166676708980373L);
            char[] cArr5 = new char[i10];
            if (i10 % 2 != 0) {
                i11 = i10 - 1;
                cArr5[i11] = (char) (cArr3[i11] - b9);
            } else {
                i11 = i10;
            }
            if (i11 > 1) {
                aFk1zSDK.valueOf = 0;
                while (true) {
                    int i19 = aFk1zSDK.valueOf;
                    if ((i19 < i11 ? (char) 1 : '.') != 1) {
                        break;
                    }
                    char c11 = cArr3[i19];
                    aFk1zSDK.AFInAppEventParameterName = c11;
                    char c12 = cArr3[i19 + 1];
                    aFk1zSDK.values = c12;
                    if (c11 == c12) {
                        cArr5[i19] = (char) (c11 - b9);
                        cArr5[i19 + 1] = (char) (c12 - b9);
                    } else {
                        int i20 = c11 / c10;
                        aFk1zSDK.AFInAppEventType = i20;
                        int i21 = c11 % c10;
                        aFk1zSDK.unregisterClient = i21;
                        int i22 = c12 / c10;
                        aFk1zSDK.AFKeystoreWrapper = i22;
                        int i23 = c12 % c10;
                        aFk1zSDK.registerClient = i23;
                        if (i21 == i23) {
                            int i24 = ((i20 + c10) - 1) % c10;
                            aFk1zSDK.AFInAppEventType = i24;
                            int i25 = ((i22 + c10) - 1) % c10;
                            aFk1zSDK.AFKeystoreWrapper = i25;
                            cArr5[i19] = cArr4[(i24 * c10) + i21];
                            cArr5[i19 + 1] = cArr4[(i25 * c10) + i23];
                        } else {
                            if (!(i20 == i22)) {
                                cArr5[i19] = cArr4[(i20 * c10) + i23];
                                cArr5[i19 + 1] = cArr4[(i22 * c10) + i21];
                                i12 = $10 + 19;
                            } else {
                                int i26 = ((i21 + c10) - 1) % c10;
                                aFk1zSDK.unregisterClient = i26;
                                int i27 = ((i23 + c10) - 1) % c10;
                                aFk1zSDK.registerClient = i27;
                                cArr5[i19] = cArr4[(i20 * c10) + i26];
                                cArr5[i19 + 1] = cArr4[(i22 * c10) + i27];
                                i12 = $10 + 123;
                            }
                            $11 = i12 % 128;
                            int i28 = i12 % 2;
                        }
                    }
                    aFk1zSDK.valueOf = i19 + 2;
                }
            }
            int i29 = 0;
            while (true) {
                if ((i29 < i10 ? '9' : '\r') != '9') {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i29] = (char) (cArr5[i29] ^ 13722);
                    i29++;
                }
            }
        } else {
            throw null;
        }
    }

    private boolean d() {
        String format;
        if (this.f7704e > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f7704e;
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS Z", locale);
            String AFInAppEventType = AFInAppEventType(simpleDateFormat, this.f7704e);
            String AFInAppEventType2 = AFInAppEventType(simpleDateFormat, this.unregisterClient);
            if (currentTimeMillis < this.f7703d) {
                if ((!isStopped() ? 'P' : 'V') != 'V') {
                    AFLogger.afInfoLog(String.format(locale, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms", AFInAppEventType, AFInAppEventType2, Long.valueOf(currentTimeMillis), Long.valueOf(this.f7703d)));
                    return true;
                }
            }
            if (!isStopped()) {
                int i10 = afErrorLog + 23;
                afWarnLog = i10 % 128;
                if ((i10 % 2 == 0 ? 'B' : 'H') != 'B') {
                    format = String.format(locale, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nSending launch (+%s ms)", AFInAppEventType, AFInAppEventType2, Long.valueOf(currentTimeMillis));
                } else {
                    Object[] objArr = new Object[3];
                    objArr[1] = AFInAppEventType;
                    objArr[1] = AFInAppEventType2;
                    objArr[4] = Long.valueOf(currentTimeMillis);
                    format = String.format(locale, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nSending launch (+%s ms)", objArr);
                }
                AFLogger.afInfoLog(format);
                int i11 = afErrorLog + 99;
                afWarnLog = i11 % 128;
                int i12 = i11 % 2;
            }
        } else {
            if ((!isStopped() ? (char) 26 : '`') != '`') {
                AFLogger.afInfoLog("Sending first launch for this session!");
            }
        }
        return false;
    }

    private synchronized AFf1aSDK e() {
        AFf1aSDK aFf1aSDK;
        if ((this.afRDLog == null ? (char) 23 : '9') != '9') {
            int i10 = afWarnLog + 81;
            afErrorLog = i10 % 128;
            if (i10 % 2 != 0) {
                this.afRDLog = new AFf1aSDK() { // from class: com.appsflyer.internal.c
                    @Override // com.appsflyer.internal.AFf1aSDK
                    public final void onRemoteConfigUpdateFinished(AFg1zSDK aFg1zSDK) {
                        AFb1rSDK.this.AFInAppEventParameterName(aFg1zSDK);
                    }
                };
                throw null;
            }
            this.afRDLog = new a(this);
        }
        aFf1aSDK = this.afRDLog;
        int i11 = afErrorLog + 97;
        afWarnLog = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        return aFf1aSDK;
    }

    private static void registerClient(Context context) {
        try {
            List asList = Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions);
            if (!(asList.contains("android.permission.INTERNET"))) {
                AFLogger.INSTANCE.w(AFg1bSDK.GENERAL, "Permission android.permission.INTERNET is missing in the AndroidManifest.xml");
            }
            if (!asList.contains("android.permission.ACCESS_NETWORK_STATE")) {
                AFLogger.INSTANCE.w(AFg1bSDK.GENERAL, "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
            }
            if ((Build.VERSION.SDK_INT > 32 ? (char) 18 : (char) 11) == 18) {
                int i10 = afErrorLog + 93;
                afWarnLog = i10 % 128;
                if (i10 % 2 == 0) {
                    asList.contains("com.google.android.gms.permission.AD_ID");
                    throw null;
                }
                if ((!asList.contains("com.google.android.gms.permission.AD_ID") ? '[' : (char) 19) != 19) {
                    AFLogger.INSTANCE.w(AFg1bSDK.GENERAL, "Permission com.google.android.gms.permission.AD_ID is missing in the AndroidManifest.xml");
                }
            }
            int i11 = afErrorLog + 37;
            afWarnLog = i11 % 128;
            int i12 = i11 % 2;
        } catch (Exception e10) {
            AFLogger.INSTANCE.e(AFg1bSDK.GENERAL, "Exception while validation permissions. ", e10);
        }
    }

    private static String values(String str) {
        int i10 = afWarnLog + 107;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        String string = AppsFlyerProperties.getInstance().getString(str);
        int i12 = afErrorLog + 61;
        afWarnLog = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
        return string;
    }

    public final AFd1fSDK AFInAppEventType() {
        int i10 = afWarnLog;
        int i11 = i10 + 65;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        AFd1kSDK aFd1kSDK = this.force;
        int i13 = i10 + 117;
        afErrorLog = i13 % 128;
        if ((i13 % 2 != 0 ? 'R' : (char) 16) == 16) {
            return aFd1kSDK;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(@NonNull Context context, String str, Map<String, Object> map, AppsFlyerRequestListener appsFlyerRequestListener) {
        HashMap hashMap = map == null ? null : new HashMap(map);
        valueOf(context);
        AFh1kSDK aFh1kSDK = new AFh1kSDK();
        aFh1kSDK.f7693e = str;
        aFh1kSDK.AFInAppEventParameterName = appsFlyerRequestListener;
        if (hashMap != null && hashMap.containsKey(AFInAppEventParameterName.TOUCH_OBJ)) {
            HashMap hashMap2 = new HashMap();
            Object obj = hashMap.get(AFInAppEventParameterName.TOUCH_OBJ);
            if (obj instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) obj;
                HashMap hashMap3 = new HashMap();
                hashMap3.put("x", Float.valueOf(motionEvent.getX()));
                hashMap3.put("y", Float.valueOf(motionEvent.getY()));
                hashMap2.put("loc", hashMap3);
                hashMap2.put("pf", Float.valueOf(motionEvent.getPressure()));
                hashMap2.put("rad", Float.valueOf(motionEvent.getTouchMajor() / 2.0f));
            } else {
                hashMap2.put("error", "Parsing failed due to invalid input in 'af_touch_obj'.");
                AFLogger.INSTANCE.w(AFg1bSDK.PREDICT, "Parsing failed due to invalid input in 'af_touch_obj'.", true);
            }
            Map<String, ?> singletonMap = Collections.singletonMap("tch_data", hashMap2);
            hashMap.remove(AFInAppEventParameterName.TOUCH_OBJ);
            aFh1kSDK.AFInAppEventType(singletonMap);
        }
        aFh1kSDK.valueOf = hashMap;
        AFb1aSDK i10 = AFInAppEventType().i();
        String[] strArr = new String[2];
        strArr[0] = str;
        Map map2 = aFh1kSDK.valueOf;
        if (map2 == null) {
            map2 = new HashMap();
        }
        strArr[1] = new JSONObject(map2).toString();
        i10.AFInAppEventParameterName("logEvent", strArr);
        if (str == null) {
            AFInAppEventParameterName(context, AFh1xSDK.logEvent);
        }
        values(aFh1kSDK, e(context));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context context, String str) {
        int i10 = afErrorLog + 9;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        start(context, str, null);
        int i12 = afWarnLog + 31;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(@NonNull DeepLinkListener deepLinkListener, long j10) {
        int i10 = afWarnLog + 53;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        AFInAppEventType().afDebugLog().valueOf = deepLinkListener;
        AFInAppEventType().afDebugLog().unregisterClient = j10;
        int i12 = afWarnLog + 15;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    public final void valueOf(@NonNull Context context) {
        AFd1kSDK aFd1kSDK = this.force;
        if (!(context == null)) {
            AFd1nSDK aFd1nSDK = aFd1kSDK.values;
            if (context == null) {
                return;
            }
            int i10 = afWarnLog + 39;
            afErrorLog = i10 % 128;
            char c10 = i10 % 2 != 0 ? 'L' : (char) 31;
            aFd1nSDK.AFKeystoreWrapper = context.getApplicationContext();
            if (c10 != 31) {
                int i11 = 2 / 0;
            }
            int i12 = afWarnLog + 93;
            afErrorLog = i12 % 128;
            int i13 = i12 % 2;
        }
    }

    public /* synthetic */ void AFInAppEventParameterName(AFg1zSDK aFg1zSDK) {
        int i10 = afWarnLog + 17;
        afErrorLog = i10 % 128;
        if (i10 % 2 == 0) {
            AFd1fSDK AFInAppEventType = AFInAppEventType();
            if (aFg1zSDK == AFg1zSDK.SUCCESS) {
                AFInAppEventType.getPrice().AFInAppEventType();
                int i11 = afWarnLog + 63;
                afErrorLog = i11 % 128;
                int i12 = i11 % 2;
            }
            if (!AFInAppEventType.i().AFInAppEventType()) {
                AFInAppEventType.AFLogger$LogLevel().AFInAppEventParameterName();
                return;
            } else {
                AFInAppEventType.AFLogger$LogLevel().valueOf();
                return;
            }
        }
        AFInAppEventType();
        AFg1zSDK aFg1zSDK2 = AFg1zSDK.SUCCESS;
        throw null;
    }

    public static /* synthetic */ void AFInAppEventType(AFd1fSDK aFd1fSDK) {
        int i10 = afWarnLog + 117;
        afErrorLog = i10 % 128;
        boolean z10 = i10 % 2 != 0;
        aFd1fSDK.afWarnLog().AFKeystoreWrapper();
        if (z10) {
            throw null;
        }
        int i11 = afErrorLog + 81;
        afWarnLog = i11 % 128;
        int i12 = i11 % 2;
    }

    public static String values() {
        int i10 = afWarnLog + 43;
        afErrorLog = i10 % 128;
        if (!(i10 % 2 != 0)) {
            return values(AppsFlyerProperties.APP_USER_ID);
        }
        values(AppsFlyerProperties.APP_USER_ID);
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(@NonNull Context context, String str, AppsFlyerRequestListener appsFlyerRequestListener) {
        int i10 = afErrorLog + 97;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        if (AFInAppEventType().afErrorLogForExcManagerOnly().values()) {
            return;
        }
        if (!this.f7706v) {
            AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! The API call 'start()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
            if (str == null) {
                if ((appsFlyerRequestListener != null ? 'X' : ')') != 'X') {
                    return;
                }
                appsFlyerRequestListener.onError(41, "No dev key");
                return;
            }
        }
        valueOf(context);
        AFh1wSDK registerClient = AFInAppEventType().registerClient();
        registerClient.AFInAppEventType(AFa1mSDK.valueOf(context));
        if (this.f7707w == null) {
            Application values2 = AFb1vSDK.values(context);
            if (values2 == null) {
                return;
            }
            int i12 = afErrorLog + 73;
            afWarnLog = i12 % 128;
            if (i12 % 2 == 0) {
                this.f7707w = values2;
                int i13 = 23 / 0;
            } else {
                this.f7707w = values2;
            }
        }
        AFInAppEventType().i().AFInAppEventParameterName("start", str);
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1bSDK aFg1bSDK = AFg1bSDK.GENERAL;
        String str2 = values;
        aFLogger.i(aFg1bSDK, String.format("Starting AppsFlyer: (v%s.%s)", "6.14.2", str2));
        StringBuilder sb2 = new StringBuilder("Build Number: ");
        sb2.append(str2);
        aFLogger.i(aFg1bSDK, sb2.toString());
        AppsFlyerProperties.getInstance().loadProperties(AFInAppEventType().AFInAppEventType());
        if (!TextUtils.isEmpty(str)) {
            AFInAppEventType().v().AFLogger = str;
            AFb1kSDK.values(str);
        } else {
            if ((TextUtils.isEmpty(AFInAppEventType().v().AFLogger) ? ' ' : ')') == ' ') {
                int i14 = afErrorLog + 83;
                afWarnLog = i14 % 128;
                if (i14 % 2 != 0) {
                    AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
                    if (appsFlyerRequestListener == null) {
                        return;
                    }
                    appsFlyerRequestListener.onError(41, "No dev key");
                    return;
                }
                AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
                throw null;
            }
        }
        AFInAppEventType().e().values(e());
        AFLogger();
        AFInAppEventParameterName(this.f7707w.getBaseContext());
        AFInAppEventType().afErrorLog().AFInAppEventParameterName();
        this.force.afErrorLogForExcManagerOnly().AFKeystoreWrapper(context, new AFd1uSDK.AFa1vSDK() { // from class: com.appsflyer.internal.AFb1rSDK.4
            private /* synthetic */ AFh1wSDK AFInAppEventParameterName;
            private /* synthetic */ AppsFlyerRequestListener valueOf;

            public AnonymousClass4(AFh1wSDK registerClient2, AppsFlyerRequestListener appsFlyerRequestListener2) {
                r2 = registerClient2;
                r3 = appsFlyerRequestListener2;
            }

            @Override // com.appsflyer.internal.AFd1uSDK.AFa1vSDK
            public final void AFKeystoreWrapper() {
                Context context2 = AFb1rSDK.this.AFInAppEventType().afInfoLog().AFKeystoreWrapper;
                AFLogger.afInfoLog("onBecameBackground");
                AFh1wSDK aFh1wSDK = r2;
                long currentTimeMillis = System.currentTimeMillis();
                long j10 = aFh1wSDK.AFLogger;
                if (j10 != 0) {
                    long j11 = currentTimeMillis - j10;
                    if (j11 > 0 && j11 < 1000) {
                        j11 = 1000;
                    }
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(j11);
                    aFh1wSDK.f7804w = seconds;
                    aFh1wSDK.AFInAppEventParameterName.values("prev_session_dur", seconds);
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
                AFLogger.afInfoLog("callStatsBackground background call");
                AFb1rSDK.this.AFInAppEventType().getPrice().AFInAppEventParameterName();
                AFb1aSDK i102 = AFb1rSDK.this.AFInAppEventType().i();
                if (i102.e()) {
                    i102.AFKeystoreWrapper();
                    if (context2 != null && !AppsFlyerLib.getInstance().isStopped()) {
                        i102.values(context2.getPackageName(), context2.getPackageManager());
                    }
                    i102.values();
                } else {
                    AFLogger.afDebugLog("RD status is OFF");
                }
                AFb1rSDK.this.AFInAppEventType().unregisterClient().AFKeystoreWrapper();
                AFb1rSDK.this.AFInAppEventType().getPurchaseToken().AFInAppEventParameterName();
            }

            @Override // com.appsflyer.internal.AFd1uSDK.AFa1vSDK
            public final void values(@NonNull AFh1pSDK aFh1pSDK) {
                r2.AFInAppEventType();
                AFd1fSDK AFInAppEventType = AFb1rSDK.this.AFInAppEventType();
                AFInAppEventType.e().values(AFb1rSDK.AFKeystoreWrapper(AFb1rSDK.this));
                AFb1rSDK.AFInAppEventType(AFb1rSDK.this);
                int valueOf2 = AFInAppEventType.valueOf().values.valueOf("appsFlyerCount", 0);
                AFLogger.afInfoLog("onBecameForeground");
                if (valueOf2 < 2) {
                    AFb1rSDK.this.AFInAppEventType().unregisterClient().AFInAppEventParameterName();
                }
                AFh1nSDK aFh1nSDK = new AFh1nSDK();
                if (aFh1pSDK != null) {
                    AFb1rSDK.this.AFInAppEventType().afDebugLog().AFInAppEventParameterName(AFc1oSDK.AFKeystoreWrapper(aFh1nSDK), aFh1pSDK.AFInAppEventType, AFInAppEventType.afInfoLog().AFKeystoreWrapper);
                }
                AFb1rSDK aFb1rSDK = AFb1rSDK.this;
                aFh1nSDK.AFInAppEventParameterName = r3;
                aFb1rSDK.values(aFh1nSDK, aFh1pSDK);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        r0 = r0 + 39;
        com.appsflyer.internal.AFb1rSDK.afErrorLog = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if ((r0 % 2) == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        r0 = ']';
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (r0 != 'Z') goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        AFInAppEventType().AFLogger$LogLevel().AFInAppEventType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
    
        AFInAppEventType().AFLogger$LogLevel().AFInAppEventType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        r0 = 'Z';
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0019, code lost:
    
        if ((r4) != true) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
    
        if (r4 != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        AFInAppEventType().AFLogger$LogLevel().AFKeystoreWrapper();
        r4 = com.appsflyer.internal.AFb1rSDK.afWarnLog + 65;
        com.appsflyer.internal.AFb1rSDK.afErrorLog = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0030, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void AFInAppEventType(boolean z10) {
        int i10 = afWarnLog;
        int i11 = i10 + 101;
        afErrorLog = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 66 / 0;
        }
    }

    private void values(Context context, String str, Map<String, Object> map) {
        AFh1kSDK aFh1kSDK = new AFh1kSDK();
        aFh1kSDK.f7693e = str;
        aFh1kSDK.valueOf = map;
        values(aFh1kSDK, e(context));
        int i10 = afErrorLog + 33;
        afWarnLog = i10 % 128;
        if (!(i10 % 2 == 0)) {
            return;
        }
        int i11 = 0 / 0;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType emailsCryptType, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length + 1);
        arrayList.add(emailsCryptType.toString());
        arrayList.addAll(Arrays.asList(strArr));
        AFInAppEventType().i().AFInAppEventParameterName("setUserEmails", (String[]) arrayList.toArray(new String[strArr.length + 1]));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EMAIL_CRYPT_TYPE, emailsCryptType.getValue());
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int length = strArr.length;
        int i10 = afErrorLog + 93;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        String str = null;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                hashMap.put(str, arrayList2);
                AppsFlyerProperties.getInstance().setUserEmails(new JSONObject(hashMap).toString());
                return;
            }
            String str2 = strArr[i12];
            if (AnonymousClass2.values[emailsCryptType.ordinal()] != 2) {
                arrayList2.add(AFb1mSDK.AFInAppEventType(str2));
                int i13 = afErrorLog + 95;
                afWarnLog = i13 % 128;
                int i14 = i13 % 2;
                str = "sha256_el_arr";
            } else {
                arrayList2.add(str2);
                str = "plain_el_arr";
            }
            i12++;
            int i15 = afWarnLog + 81;
            afErrorLog = i15 % 128;
            int i16 = i15 % 2;
        }
    }

    public final void valueOf(Context context, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
        try {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String AFKeystoreWrapper2 = AFInAppEventType(context).AFKeystoreWrapper("extraReferrers", (String) null);
                if (AFKeystoreWrapper2 == null) {
                    jSONObject = new JSONObject();
                    jSONArray2 = new JSONArray();
                } else {
                    JSONObject jSONObject2 = new JSONObject(AFKeystoreWrapper2);
                    if (jSONObject2.has(str)) {
                        jSONArray = new JSONArray((String) jSONObject2.get(str));
                    } else {
                        jSONArray = new JSONArray();
                    }
                    jSONArray2 = jSONArray;
                    jSONObject = jSONObject2;
                }
                if (jSONArray2.length() < 5) {
                    int i10 = afWarnLog + 43;
                    afErrorLog = i10 % 128;
                    if (i10 % 2 != 0) {
                        jSONArray2.put(currentTimeMillis);
                        throw null;
                    }
                    jSONArray2.put(currentTimeMillis);
                }
                if ((((long) jSONObject.length()) >= 4 ? 'N' : '8') != '8') {
                    int i11 = afWarnLog + 9;
                    afErrorLog = i11 % 128;
                    if (i11 % 2 != 0) {
                        AFKeystoreWrapper(jSONObject);
                        throw null;
                    }
                    AFKeystoreWrapper(jSONObject);
                }
                jSONObject.put(str, jSONArray2.toString());
                AFInAppEventType(context).AFInAppEventParameterName("extraReferrers", jSONObject.toString());
            } catch (Throwable th2) {
                StringBuilder sb2 = new StringBuilder("Couldn't save referrer - ");
                sb2.append(str);
                sb2.append(": ");
                AFLogger.afErrorLog(sb2.toString(), th2);
            }
        } catch (JSONException e10) {
            AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e10);
        }
    }

    public static /* synthetic */ AFf1aSDK AFKeystoreWrapper(AFb1rSDK aFb1rSDK) {
        int i10 = afWarnLog + 65;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        AFf1aSDK e10 = aFb1rSDK.e();
        int i12 = afErrorLog + 101;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
        return e10;
    }

    private AFh1pSDK e(Context context) {
        int i10 = afErrorLog + 3;
        afWarnLog = i10 % 128;
        if ((i10 % 2 == 0 ? 'c' : '9') != '9') {
            boolean z10 = context instanceof Activity;
            throw null;
        }
        if (!(context instanceof Activity)) {
            return null;
        }
        AFh1pSDK aFh1pSDK = new AFh1pSDK((Activity) context, AFInAppEventType().afLogForce());
        int i11 = afErrorLog + 95;
        afWarnLog = i11 % 128;
        int i12 = i11 % 2;
        return aFh1pSDK;
    }

    public final void values(@NonNull AFa1pSDK aFa1pSDK, AFh1pSDK aFh1pSDK) {
        valueOf(aFa1pSDK, aFh1pSDK);
        if ((AFInAppEventType().v().AFLogger == null ? 'T' : (char) 21) != 'T') {
            String referrer = AppsFlyerProperties.getInstance().getReferrer(AFInAppEventType().AFInAppEventType());
            if (referrer == null) {
                int i10 = afErrorLog + 81;
                afWarnLog = i10 % 128;
                int i11 = i10 % 2;
                referrer = "";
            }
            aFa1pSDK.f7692d = referrer;
            AFInAppEventParameterName(aFa1pSDK);
            return;
        }
        int i12 = afErrorLog + 11;
        afWarnLog = i12 % 128;
        if (i12 % 2 != 0) {
            AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
            AppsFlyerRequestListener appsFlyerRequestListener = aFa1pSDK.AFInAppEventParameterName;
            if (appsFlyerRequestListener != null) {
                appsFlyerRequestListener.onError(41, "No dev key");
                return;
            }
            return;
        }
        AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
        AppsFlyerRequestListener appsFlyerRequestListener2 = aFa1pSDK.AFInAppEventParameterName;
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x004f, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d9, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void AFKeystoreWrapper(JSONObject jSONObject) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = jSONObject.keys();
        while (true) {
            if (!keys.hasNext()) {
                break;
            }
            try {
                JSONArray jSONArray = new JSONArray((String) jSONObject.get(keys.next()));
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    int i11 = afErrorLog + 79;
                    afWarnLog = i11 % 128;
                    int i12 = i11 % 2;
                    arrayList.add(Long.valueOf(jSONArray.getLong(i10)));
                }
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("error at timeStampArr", e10);
            }
        }
        Collections.sort(arrayList);
        Iterator<String> keys2 = jSONObject.keys();
        loop2: while (true) {
            str = null;
            while (true) {
                if (!keys2.hasNext()) {
                    break loop2;
                }
                int i13 = afErrorLog + 79;
                afWarnLog = i13 % 128;
                if (i13 % 2 == 0) {
                    break loop2;
                }
                if (str != null) {
                    break loop2;
                }
                String next = keys2.next();
                try {
                    JSONArray jSONArray2 = new JSONArray((String) jSONObject.get(next));
                    int i14 = 0;
                    while (true) {
                        if (!(i14 >= jSONArray2.length())) {
                            if (!(jSONArray2.getLong(i14) == ((Long) arrayList.get(0)).longValue())) {
                                if (!(jSONArray2.getLong(i14) == ((Long) arrayList.get(1)).longValue()) && jSONArray2.getLong(i14) != ((Long) arrayList.get(arrayList.size() - 1)).longValue()) {
                                    i14++;
                                    str = next;
                                }
                            }
                        }
                    }
                } catch (JSONException e11) {
                    AFLogger.afErrorLogForExcManagerOnly("error at manageExtraReferrers", e11);
                }
            }
        }
        if (str != null) {
            int i15 = afWarnLog + 11;
            afErrorLog = i15 % 128;
            int i16 = i15 % 2;
            jSONObject.remove(str);
        }
    }

    public static String AFInAppEventType(SimpleDateFormat simpleDateFormat, long j10) {
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String format = simpleDateFormat.format(new Date(j10));
        int i10 = afWarnLog + 125;
        afErrorLog = i10 % 128;
        if (i10 % 2 == 0) {
            return format;
        }
        throw null;
    }

    public static AFb1rSDK AFInAppEventParameterName() {
        int i10 = afErrorLog;
        int i11 = i10 + 25;
        afWarnLog = i11 % 128;
        int i12 = i11 % 2;
        AFb1rSDK aFb1rSDK = AFLogger;
        int i13 = i10 + 97;
        afWarnLog = i13 % 128;
        int i14 = i13 % 2;
        return aFb1rSDK;
    }

    private void AFInAppEventType(String str) {
        AFa1pSDK AFKeystoreWrapper2 = new AFh1lSDK().AFKeystoreWrapper(AFInAppEventType().valueOf().values.valueOf("appsFlyerCount", 0));
        AFKeystoreWrapper2.f7692d = str;
        if (str != null) {
            int i10 = afErrorLog + 47;
            afWarnLog = i10 % 128;
            int i11 = i10 % 2;
            if ((str.length() > 5 ? 'S' : ':') != 'S') {
                return;
            }
            int i12 = afErrorLog + 53;
            afWarnLog = i12 % 128;
            if (!(i12 % 2 == 0)) {
                if (AFInAppEventType().force().AFInAppEventType(AFKeystoreWrapper2)) {
                    AFj1qSDK.AFInAppEventParameterName(AFInAppEventType().AFInAppEventParameterName(), new AFa1tSDK(this, AFKeystoreWrapper2, (byte) 0), 5L, TimeUnit.MILLISECONDS);
                    return;
                }
                return;
            }
            AFInAppEventType().force().AFInAppEventType(AFKeystoreWrapper2);
            throw null;
        }
    }

    private static void e(String str) {
        try {
            if (!new JSONObject(str).has("pid")) {
                AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
                return;
            }
            int i10 = afWarnLog + 93;
            afErrorLog = i10 % 128;
            if ((i10 % 2 != 0 ? '.' : 'I') != '.') {
                AFInAppEventParameterName("preInstallName", str);
            } else {
                AFInAppEventParameterName("preInstallName", str);
                throw null;
            }
        } catch (JSONException e10) {
            AFLogger.afErrorLog("Error parsing JSON for preinstall", e10);
        }
    }

    public final void AFInAppEventParameterName(Context context, Intent intent) {
        AFj1xSDK aFj1xSDK = new AFj1xSDK(intent);
        if (aFj1xSDK.valueOf("appsflyer_preinstall") != null) {
            int i10 = afWarnLog + 71;
            afErrorLog = i10 % 128;
            if ((i10 % 2 != 0 ? '.' : '\n') == '.') {
                e(aFj1xSDK.valueOf("appsflyer_preinstall"));
                throw null;
            }
            e(aFj1xSDK.valueOf("appsflyer_preinstall"));
        }
        AFLogger.afInfoLog("****** onReceive called *******");
        AppsFlyerProperties.getInstance();
        String valueOf2 = aFj1xSDK.valueOf("referrer");
        AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(valueOf2)));
        if (valueOf2 != null) {
            int i11 = afWarnLog + 53;
            afErrorLog = i11 % 128;
            if (i11 % 2 == 0) {
                AFInAppEventType(context).AFInAppEventParameterName("referrer", valueOf2);
                AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
                appsFlyerProperties.set("AF_REFERRER", valueOf2);
                appsFlyerProperties.AFKeystoreWrapper = valueOf2;
                if (AppsFlyerProperties.getInstance().valueOf()) {
                    AFLogger.afInfoLog("onReceive: isLaunchCalled");
                    AFInAppEventParameterName(context, AFh1xSDK.onReceive);
                    AFInAppEventType(valueOf2);
                }
            } else {
                AFInAppEventType(context).AFInAppEventParameterName("referrer", valueOf2);
                AppsFlyerProperties appsFlyerProperties2 = AppsFlyerProperties.getInstance();
                appsFlyerProperties2.set("AF_REFERRER", valueOf2);
                appsFlyerProperties2.AFKeystoreWrapper = valueOf2;
                AppsFlyerProperties.getInstance().valueOf();
                throw null;
            }
        }
        int i12 = afWarnLog + 107;
        afErrorLog = i12 % 128;
        if (i12 % 2 == 0) {
        } else {
            throw null;
        }
    }

    public /* synthetic */ String d(Context context) {
        int i10 = afWarnLog + 53;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        String attributionId = getAttributionId(context);
        int i12 = afWarnLog + 65;
        afErrorLog = i12 % 128;
        if (!(i12 % 2 != 0)) {
            return attributionId;
        }
        throw null;
    }

    private void values(AppsFlyerConversionListener appsFlyerConversionListener) {
        int i10 = afErrorLog + 81;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        if (appsFlyerConversionListener == null) {
            return;
        }
        this.AFInAppEventType = appsFlyerConversionListener;
        int i12 = afWarnLog + 63;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    private void values(Context context, String str) {
        AFh1nSDK aFh1nSDK = new AFh1nSDK();
        valueOf(context);
        aFh1nSDK.f7693e = null;
        aFh1nSDK.valueOf = null;
        aFh1nSDK.f7692d = str;
        aFh1nSDK.values = null;
        AFInAppEventParameterName(aFh1nSDK);
        int i10 = afWarnLog + 89;
        afErrorLog = i10 % 128;
        if (!(i10 % 2 != 0)) {
            return;
        }
        int i11 = 94 / 0;
    }

    private static boolean valueOf(String str) {
        int i10 = afErrorLog + 77;
        afWarnLog = i10 % 128;
        return i10 % 2 == 0 ? AppsFlyerProperties.getInstance().getBoolean(str, true) : AppsFlyerProperties.getInstance().getBoolean(str, false);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(@NonNull AFPurchaseDetails aFPurchaseDetails, Map<String, String> map, AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback) {
        AFe1aSDK w10 = this.force.w();
        w10.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(new AFf1kSDK(this.force, AppsFlyerProperties.getInstance(), aFPurchaseDetails, map, appsFlyerInAppPurchaseValidationCallback)));
        int i10 = afErrorLog + 107;
        afWarnLog = i10 % 128;
        if (i10 % 2 != 0) {
        } else {
            throw null;
        }
    }

    public final boolean valueOf() {
        if ((valueOf(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID) ? (char) 22 : (char) 25) == 22) {
            int i10 = afErrorLog + 23;
            afWarnLog = i10 % 128;
            int i11 = i10 % 2;
            if (!(values() != null)) {
                int i12 = afErrorLog;
                int i13 = i12 + 111;
                afWarnLog = i13 % 128;
                int i14 = i13 % 2;
                int i15 = i12 + 51;
                afWarnLog = i15 % 128;
                int i16 = i15 % 2;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00dd, code lost:
    
        if (r0 == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x00df, code lost:
    
        r1 = com.appsflyer.internal.AFb1rSDK.afErrorLog + 91;
        com.appsflyer.internal.AFb1rSDK.afWarnLog = r1 % 128;
        r1 = r1 % 2;
        r0.AFInAppEventParameterName(r11.valueOf);
        r0 = com.appsflyer.internal.AFb1rSDK.afErrorLog + 21;
        com.appsflyer.internal.AFb1rSDK.afWarnLog = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00f9, code lost:
    
        r0 = com.appsflyer.internal.AFb1rSDK.afErrorLog + 89;
        com.appsflyer.internal.AFb1rSDK.afWarnLog = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r4.AFKeystoreWrapper == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        if (r1.contains(r4.AFInAppEventParameterName) == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
    
        r1 = android.net.Uri.parse(r1).buildUpon();
        r5 = android.net.Uri.EMPTY.buildUpon();
        r4 = r4.AFKeystoreWrapper.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (r4.hasNext() == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
    
        r6 = com.appsflyer.internal.AFb1rSDK.afErrorLog + 81;
        com.appsflyer.internal.AFb1rSDK.afWarnLog = r6 % 128;
        r6 = r6 % 2;
        r6 = r4.next();
        r1.appendQueryParameter(r6.getKey(), r6.getValue());
        r5.appendQueryParameter(r6.getKey(), r6.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a1, code lost:
    
        r1 = r1.build().toString();
        r4 = r5.build().getEncodedQuery();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("appended_query_params", "");
        r11.valueOf.put("appended_query_params", r4);
        r4 = r11.AFInAppEventParameterName;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00be, code lost:
    
        if (r4 == null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c0, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c1, code lost:
    
        if (r3 == true) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c3, code lost:
    
        r3 = com.appsflyer.internal.AFb1rSDK.afErrorLog + 79;
        com.appsflyer.internal.AFb1rSDK.afWarnLog = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ce, code lost:
    
        r4.AFInAppEventParameterName(r11.valueOf);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0046, code lost:
    
        if (r4.AFInAppEventParameterName != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
    
        if (r4.AFInAppEventParameterName != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00d3, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("af_deeplink", "");
        r11.valueOf.put("af_deeplink", r1);
        r0 = r11.AFInAppEventParameterName;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void valueOf(Context context, AFc1oSDK aFc1oSDK, Uri uri, Uri uri2) {
        String AFKeystoreWrapper2;
        AFc1tSDK afDebugLog2;
        valueOf(context);
        if (!aFc1oSDK.values("af_deeplink")) {
            int i10 = afErrorLog + 59;
            afWarnLog = i10 % 128;
            boolean z10 = false;
            if (i10 % 2 == 0) {
                AFKeystoreWrapper2 = AFKeystoreWrapper(uri.toString());
                afDebugLog2 = AFInAppEventType().afDebugLog();
                int i11 = 33 / 0;
            } else {
                AFKeystoreWrapper2 = AFKeystoreWrapper(uri.toString());
                afDebugLog2 = AFInAppEventType().afDebugLog();
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("link", uri.toString());
        if ((uri2 != null ? '#' : ',') == '#') {
            hashMap.put("original_link", uri2.toString());
        }
        AFb1vSDK.AFInAppEventType(context, hashMap, uri);
        AFf1lSDK aFf1lSDK = new AFf1lSDK(AFInAppEventType(), UUID.randomUUID(), uri);
        if (aFf1lSDK.afInfoLog()) {
            Boolean bool = Boolean.TRUE;
            Intrinsics.checkNotNullParameter("isBrandedDomain", "");
            aFc1oSDK.valueOf.put("isBrandedDomain", bool);
            AFc1pSDK aFc1pSDK = aFc1oSDK.AFInAppEventParameterName;
            if ((aFc1pSDK != null ? (char) 31 : (char) 11) != 11) {
                int i12 = afWarnLog + 75;
                afErrorLog = i12 % 128;
                if (i12 % 2 == 0) {
                    aFc1pSDK.AFInAppEventParameterName(aFc1oSDK.valueOf);
                } else {
                    aFc1pSDK.AFInAppEventParameterName(aFc1oSDK.valueOf);
                    throw null;
                }
            }
        }
        if (aFf1lSDK.v()) {
            aFf1lSDK.AFLogger = values(hashMap);
            AFe1aSDK w10 = AFInAppEventType().w();
            w10.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(aFf1lSDK));
            return;
        }
        AFInAppEventType().afDebugLog().AFInAppEventParameterName(hashMap);
    }

    private void AFInAppEventType(AFa1pSDK aFa1pSDK) {
        String AFInAppEventParameterName2;
        Context context = AFInAppEventType().afInfoLog().AFKeystoreWrapper;
        if (context == null) {
            AFLogger.afDebugLog("sendWithEvent - got null context. skipping event/launch.");
            return;
        }
        String str = AFInAppEventType().v().AFLogger;
        AppsFlyerRequestListener appsFlyerRequestListener = aFa1pSDK.AFInAppEventParameterName;
        int i10 = 0;
        if (!(str == null) && str.length() != 0) {
            AFd1pSDK AFInAppEventType = AFInAppEventType(context);
            AppsFlyerProperties.getInstance().saveProperties(AFInAppEventType);
            if (!AFInAppEventType().v().valueOf()) {
                AFLogger.afInfoLog("sendWithEvent from activity: ".concat(context.getClass().getName()));
            }
            boolean AFInAppEventParameterName3 = aFa1pSDK.AFInAppEventParameterName();
            Map<String, ?> values2 = values(aFa1pSDK);
            if (!isStopped()) {
                AFLogger.afInfoLog("AppsFlyerLib.sendWithEvent");
                int i11 = afErrorLog + 7;
                afWarnLog = i11 % 128;
                int i12 = i11 % 2;
            }
            int AFInAppEventType2 = AFInAppEventType(AFInAppEventType, false);
            AFj1uSDK aFj1uSDK = new AFj1uSDK(AFInAppEventType().valueOf());
            Intrinsics.checkNotNullParameter(aFa1pSDK, "");
            boolean AFInAppEventParameterName4 = aFa1pSDK.AFInAppEventParameterName();
            boolean z10 = aFa1pSDK instanceof AFh1sSDK;
            boolean z11 = aFa1pSDK instanceof AFh1qSDK;
            boolean z12 = aFa1pSDK instanceof AFh1lSDK;
            if ((aFa1pSDK instanceof AFh1oSDK) || z12) {
                AFInAppEventParameterName2 = aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName(AFj1uSDK.AFInAppEventParameterName);
            } else if (z11) {
                AFInAppEventParameterName2 = aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName(AFj1uSDK.valueOf);
            } else if (z10) {
                int i13 = afWarnLog + 103;
                afErrorLog = i13 % 128;
                int i14 = i13 % 2;
                AFInAppEventParameterName2 = aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName(AFj1uSDK.AFInAppEventType);
            } else {
                if ((AFInAppEventParameterName4 ? '$' : '/') != '$') {
                    AFInAppEventParameterName2 = aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName(AFj1uSDK.f7820d);
                } else {
                    int i15 = afWarnLog + 91;
                    afErrorLog = i15 % 128;
                    int i16 = i15 % 2;
                    if (aFj1uSDK.values.values.valueOf("appsFlyerCount", 0) < 2) {
                        AFInAppEventParameterName2 = aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName(AFj1uSDK.f7821e);
                    } else {
                        AFInAppEventParameterName2 = aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName(AFj1uSDK.registerClient);
                    }
                }
            }
            StringBuilder o10 = a0.a.o(AFInAppEventParameterName2);
            o10.append(aFj1uSDK.values.valueOf.AFKeystoreWrapper.getPackageName());
            String values3 = aFj1uSDK.values(AFj1uSDK.AFInAppEventType(o10.toString(), z10));
            AFInAppEventParameterName(values2);
            AFc1uSDK aFc1uSDK = new AFc1uSDK(AFInAppEventType(), aFa1pSDK.AFInAppEventType(values3).AFInAppEventType(values2).AFKeystoreWrapper(AFInAppEventType2), AFInAppEventType().afErrorLog().AFInAppEventType());
            if (AFInAppEventParameterName3) {
                AFi1bSDK[] unregisterClient = unregisterClient();
                int length = unregisterClient.length;
                int i17 = 0;
                while (i10 < length) {
                    int i18 = afWarnLog + 25;
                    afErrorLog = i18 % 128;
                    if ((i18 % 2 != 0 ? (char) 29 : '[') == '[') {
                        AFi1bSDK aFi1bSDK = unregisterClient[i10];
                        if (aFi1bSDK.AFInAppEventType == AFi1bSDK.AFa1uSDK.STARTED) {
                            StringBuilder sb2 = new StringBuilder("Failed to get ");
                            sb2.append(aFi1bSDK.AFInAppEventParameterName);
                            sb2.append(" referrer, wait ...");
                            AFLogger.afDebugLog(sb2.toString());
                            int i19 = afErrorLog + 9;
                            afWarnLog = i19 % 128;
                            int i20 = i19 % 2;
                            i17 = 1;
                        }
                        i10++;
                    } else {
                        AFi1bSDK.AFa1uSDK aFa1uSDK = unregisterClient[i10].AFInAppEventType;
                        AFi1bSDK.AFa1uSDK aFa1uSDK2 = AFi1bSDK.AFa1uSDK.NOT_STARTED;
                        throw null;
                    }
                }
                if (AFInAppEventType().afErrorLog().values()) {
                    AFLogger.afDebugLog("fetching Facebook deferred AppLink data, wait ...");
                    i10 = 1;
                } else {
                    i10 = i17;
                }
                if ((AFInAppEventType().v().values() ? '`' : '[') != '[') {
                    i10 = 1;
                }
            }
            AFj1qSDK.AFInAppEventParameterName(AFInAppEventType().AFInAppEventParameterName(), aFc1uSDK, (i10 ^ 1) != 0 ? 0L : 500L, TimeUnit.MILLISECONDS);
            return;
        }
        AFLogger.afInfoLog("AppsFlyer dev key is missing!!! Please use  AppsFlyerLib.getInstance().setAppsFlyerKey(...) to set it. ");
        AFLogger.afInfoLog("AppsFlyer will not track this event.");
        if (appsFlyerRequestListener != null) {
            int i21 = afErrorLog + 73;
            afWarnLog = i21 % 128;
            int i22 = i21 % 2;
            appsFlyerRequestListener.onError(41, "No dev key");
        }
    }

    private static void AFKeystoreWrapper(String str, boolean z10) {
        int i10 = afErrorLog + 125;
        afWarnLog = i10 % 128;
        if (!(i10 % 2 != 0)) {
            AppsFlyerProperties.getInstance().set(str, z10);
            throw null;
        }
        AppsFlyerProperties.getInstance().set(str, z10);
        int i11 = afWarnLog + 87;
        afErrorLog = i11 % 128;
        if ((i11 % 2 != 0 ? '!' : '*') != '*') {
            int i12 = 67 / 0;
        }
    }

    @NonNull
    public final Map<String, Object> values(AFa1pSDK aFa1pSDK) {
        final Context context = AFInAppEventType().afInfoLog().AFKeystoreWrapper;
        AFd1pSDK AFInAppEventType = AFInAppEventType(context);
        AFg1mSDK AFLogger2 = AFInAppEventType().AFLogger();
        boolean AFInAppEventParameterName2 = aFa1pSDK.AFInAppEventParameterName();
        Map<String, Object> map = aFa1pSDK.AFKeystoreWrapper;
        long time = new Date().getTime();
        boolean z10 = false;
        Object[] objArr = new Object[1];
        a("\u0007\u0001\u0005\u0002\u0004\u0000\b\u0003\u0007\u0005\u0002\u0001", (byte) (47 - TextUtils.lastIndexOf("", '0', 0)), KeyEvent.keyCodeFromString("") + 12, objArr);
        map.put(((String) objArr[0]).intern(), Long.toString(time));
        try {
            if (!isStopped()) {
                StringBuilder sb2 = new StringBuilder("******* sendTrackingWithEvent: ");
                sb2.append((AFInAppEventParameterName2 ? '?' : (char) 20) != '?' ? aFa1pSDK.f7693e : "Launch");
                AFLogger.afInfoLog(sb2.toString());
            } else {
                AFLogger.afInfoLog("Reporting has been stopped");
            }
            registerClient(context);
            AFLogger2.values(map, isPreInstalledApp(context), new Function0() { // from class: com.appsflyer.internal.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String d5;
                    d5 = AFb1rSDK.this.d(context);
                    return d5;
                }
            });
            int AFInAppEventType2 = AFInAppEventType(AFInAppEventType, AFInAppEventParameterName2);
            if (!(aFa1pSDK.f7693e == null)) {
                int i10 = afWarnLog;
                int i11 = i10 + 15;
                afErrorLog = i11 % 128;
                int i12 = i11 % 2;
                int i13 = i10 + 47;
                afErrorLog = i13 % 128;
                int i14 = i13 % 2;
                z10 = true;
            } else {
                int i15 = afWarnLog + 75;
                afErrorLog = i15 % 128;
                int i16 = i15 % 2;
            }
            int valueOf2 = valueOf(AFInAppEventType, z10);
            if ((AFInAppEventParameterName2 ? (char) 25 : '=') == 25 && AFInAppEventType2 == 1) {
                AppsFlyerProperties.getInstance().valueOf = true;
            }
            AFLogger2.valueOf(map, AFInAppEventType2, valueOf2);
        } catch (Throwable th2) {
            AFLogger.afErrorLog(th2.getLocalizedMessage(), th2, true);
        }
        return map;
    }

    public static Map<String, Object> AFKeystoreWrapper(Map<String, Object> map) {
        int i10 = afErrorLog + 87;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        if ((map.containsKey("meta") ? (char) 5 : '\'') != '\'') {
            int i12 = afErrorLog + 57;
            afWarnLog = i12 % 128;
            boolean z10 = i12 % 2 == 0;
            Map<String, Object> map2 = (Map) map.get("meta");
            if (!z10) {
                return map2;
            }
            throw null;
        }
        HashMap hashMap = new HashMap();
        map.put("meta", hashMap);
        return hashMap;
    }

    private static String AFKeystoreWrapper(Activity activity) {
        Intent intent;
        Bundle extras;
        int i10 = afErrorLog + 9;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        String str = null;
        if (activity == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        try {
            extras = intent.getExtras();
        } catch (Throwable th2) {
            th = th2;
        }
        if ((extras != null ? (char) 27 : '$') == '$') {
            return null;
        }
        int i12 = afErrorLog + 91;
        afWarnLog = i12 % 128;
        if ((i12 % 2 == 0 ? '*' : 'B') != '*') {
            String string = extras.getString("af");
            if (!(string == null)) {
                int i13 = afErrorLog + 31;
                afWarnLog = i13 % 128;
                try {
                    if (i13 % 2 != 0) {
                        AFLogger.INSTANCE.w(AFg1bSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(String.valueOf(string)));
                        extras.remove("af");
                        activity.setIntent(intent.putExtras(extras));
                    } else {
                        AFLogger.INSTANCE.w(AFg1bSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(String.valueOf(string)));
                        extras.remove("af");
                        activity.setIntent(intent.putExtras(extras));
                        throw null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = string;
                }
            }
            return string;
        }
        String string2 = extras.getString("af");
        try {
            throw null;
        } catch (Throwable th4) {
            str = string2;
            th = th4;
        }
        AFLogger.INSTANCE.e(AFg1bSDK.ENGAGEMENT, th.getMessage(), th);
        return str;
    }

    private static void AFInAppEventParameterName(String str, String str2) {
        int i10 = afErrorLog + 125;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        AppsFlyerProperties.getInstance().set(str, str2);
        int i12 = afErrorLog + 73;
        afWarnLog = i12 % 128;
        if ((i12 % 2 == 0 ? '(' : 'N') != '(') {
        } else {
            throw null;
        }
    }

    private static void AFInAppEventParameterName(Context context) {
        int i10 = afErrorLog + 1;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        try {
            if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.flags & 32768) != 0) {
                int i12 = afErrorLog + 69;
                afWarnLog = i12 % 128;
                if ((i12 % 2 == 0 ? 'R' : 'V') != 'R') {
                    if ((context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName()) != 0 ? 'N' : '%') != 'N') {
                        AFLogger.INSTANCE.w(AFg1bSDK.GENERAL, "'allowBackup' is set to true; appsflyer_backup_rules.xml not detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <full-backup-content> rules", true);
                        return;
                    } else {
                        AFLogger.INSTANCE.i(AFg1bSDK.GENERAL, "appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);
                        return;
                    }
                }
                context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName());
                throw null;
            }
        } catch (Exception e10) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1bSDK aFg1bSDK = AFg1bSDK.GENERAL;
            aFLogger.e(aFg1bSDK, "checkBackupRules Exception", e10, false, false);
            aFLogger.v(aFg1bSDK, "checkBackupRules Exception: ".concat(String.valueOf(e10)));
        }
    }

    private void AFInAppEventParameterName(Context context, AFh1xSDK aFh1xSDK) {
        valueOf(context);
        AFh1wSDK registerClient = AFInAppEventType().registerClient();
        AFh1uSDK valueOf2 = AFa1mSDK.valueOf(context);
        if ((registerClient.values() ? '\f' : (char) 18) == '\f') {
            registerClient.AFKeystoreWrapper.put("api_name", aFh1xSDK.toString());
            registerClient.AFInAppEventType(valueOf2);
            int i10 = afErrorLog + 55;
            afWarnLog = i10 % 128;
            int i11 = i10 % 2;
        }
        registerClient.AFInAppEventType();
        int i12 = afErrorLog + 123;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
    }

    private static int AFKeystoreWrapper(AFd1pSDK aFd1pSDK) {
        int i10 = afErrorLog + 53;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        int AFInAppEventType = AFInAppEventType(aFd1pSDK, "appsFlyerAdRevenueCount", true);
        int i12 = afErrorLog + 105;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
        return AFInAppEventType;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a4, code lost:
    
        if (r6.length() == 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a6, code lost:
    
        r8 = 'W';
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a9, code lost:
    
        if (r8 == 'T') goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ab, code lost:
    
        r6.append("&");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b7, code lost:
    
        if (r7.startsWith("?") != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b9, code lost:
    
        r9 = '$';
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bd, code lost:
    
        if (r9 == '$') goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c0, code lost:
    
        r9 = com.appsflyer.internal.AFb1rSDK.afWarnLog + 83;
        com.appsflyer.internal.AFb1rSDK.afErrorLog = r9 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ca, code lost:
    
        if ((r9 % 2) != 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cc, code lost:
    
        r6.append("?");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00db, code lost:
    
        r6.append("?");
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00de, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00cf, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00bb, code lost:
    
        r9 = '\"';
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a8, code lost:
    
        r8 = 'T';
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String AFKeystoreWrapper(String str) {
        String str2;
        if (str == null) {
            int i10 = afWarnLog;
            int i11 = i10 + 97;
            afErrorLog = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
            int i12 = i10 + 87;
            afErrorLog = i12 % 128;
            if (i12 % 2 == 0) {
                return null;
            }
            throw null;
        }
        if (!str.matches("fb\\d*?://authorize.*") || !str.contains("access_token")) {
            return str;
        }
        int i13 = afWarnLog + 61;
        afErrorLog = i13 % 128;
        int i14 = i13 % 2;
        String AFInAppEventParameterName2 = AFInAppEventParameterName(str);
        if (AFInAppEventParameterName2.length() == 0) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        if (AFInAppEventParameterName2.contains("&")) {
            arrayList = new ArrayList(Arrays.asList(AFInAppEventParameterName2.split("&")));
        } else {
            arrayList.add(AFInAppEventParameterName2);
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        int i15 = afWarnLog + 85;
        afErrorLog = i15 % 128;
        while (true) {
            int i16 = i15 % 2;
            while (true) {
                if ((it.hasNext() ? (char) 26 : '%') != 26) {
                    return str.replace(AFInAppEventParameterName2, sb2.toString());
                }
                str2 = (String) it.next();
                if (!str2.contains("access_token")) {
                    break;
                }
                it.remove();
            }
            sb2.append(str2);
            i15 = afErrorLog + 121;
            afWarnLog = i15 % 128;
        }
    }

    private static int values(AFd1pSDK aFd1pSDK) {
        int i10 = afErrorLog + 75;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        int AFInAppEventType = AFInAppEventType(aFd1pSDK, "appsFlyerAdImpressionCount", true);
        int i12 = afWarnLog + 97;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
        return AFInAppEventType;
    }

    private AFf1lSDK.AFa1ySDK values(Map<String, String> map) {
        AnonymousClass3 anonymousClass3 = new AFf1lSDK.AFa1ySDK() { // from class: com.appsflyer.internal.AFb1rSDK.3
            private /* synthetic */ Map AFInAppEventParameterName;

            public AnonymousClass3(Map map2) {
                r2 = map2;
            }

            @Override // com.appsflyer.internal.AFf1lSDK.AFa1ySDK
            public final void AFInAppEventType(String str) {
                AFb1rSDK.this.AFInAppEventType().afDebugLog().AFInAppEventType(str, DeepLinkResult.Error.NETWORK);
            }

            @Override // com.appsflyer.internal.AFf1lSDK.AFa1ySDK
            public final void AFKeystoreWrapper(Map<String, String> map2) {
                for (String str : map2.keySet()) {
                    r2.put(str, map2.get(str));
                }
                AFb1rSDK.this.AFInAppEventType().afDebugLog().AFInAppEventParameterName(r2);
            }
        };
        int i10 = afErrorLog + 69;
        afWarnLog = i10 % 128;
        if (i10 % 2 != 0) {
            return anonymousClass3;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r1v14, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    public static synchronized SharedPreferences values(Context context) {
        synchronized (AFb1rSDK.class) {
            if ((AFInAppEventParameterName().f7705i == null ? '>' : (char) 24) != 24) {
                int i10 = afWarnLog + 11;
                afErrorLog = i10 % 128;
                ?? r1 = i10 % 2 != 0 ? 1 : 11;
                try {
                    if (r1 != 1) {
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        AFInAppEventParameterName().f7705i = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                        r1 = allowThreadDiskReads;
                    } else {
                        StrictMode.ThreadPolicy allowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                        AFInAppEventParameterName().f7705i = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                        r1 = allowThreadDiskReads2;
                    }
                    StrictMode.setThreadPolicy(r1);
                } catch (Throwable th2) {
                    StrictMode.setThreadPolicy(r1);
                    throw th2;
                }
            }
            SharedPreferences sharedPreferences = AFInAppEventParameterName().f7705i;
            int i11 = afWarnLog + 23;
            afErrorLog = i11 % 128;
            if (!(i11 % 2 != 0)) {
                return sharedPreferences;
            }
            int i12 = 11 / 0;
            return sharedPreferences;
        }
    }

    private void AFInAppEventParameterName(Context context, Map<String, Object> map, AFa1pSDK aFa1pSDK) {
        int i10 = afErrorLog + 77;
        afWarnLog = i10 % 128;
        if (i10 % 2 != 0) {
            valueOf(context);
            aFa1pSDK.AFInAppEventType((Map<String, ?>) map);
            values(aFa1pSDK, e(context));
            int i11 = afWarnLog + 117;
            afErrorLog = i11 % 128;
            int i12 = i11 % 2;
            return;
        }
        valueOf(context);
        aFa1pSDK.AFInAppEventType((Map<String, ?>) map);
        values(aFa1pSDK, e(context));
        throw null;
    }

    private void AFInAppEventParameterName(AFa1pSDK aFa1pSDK) {
        int i10 = afErrorLog + 87;
        afWarnLog = i10 % 128;
        if ((i10 % 2 == 0 ? 'F' : (char) 4) != 'F') {
            boolean z10 = aFa1pSDK.f7693e == null;
            if (valueOf()) {
                AFLogger.afInfoLog("CustomerUserId not set, reporting is disabled", true);
                return;
            }
            if ((z10 ? 'S' : '%') != '%') {
                if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.LAUNCH_PROTECT_ENABLED, true)) {
                    int i11 = afErrorLog + 31;
                    afWarnLog = i11 % 128;
                    int i12 = i11 % 2;
                    if (d()) {
                        AppsFlyerRequestListener appsFlyerRequestListener = aFa1pSDK.AFInAppEventParameterName;
                        if ((appsFlyerRequestListener != null ? 'C' : (char) 31) != 31) {
                            int i13 = afErrorLog + 39;
                            afWarnLog = i13 % 128;
                            appsFlyerRequestListener.onError((i13 % 2 == 0 ? 'M' : 'S') != 'M' ? 10 : 84, "Event timeout. Check 'minTimeBetweenSessions' param");
                            int i14 = afErrorLog + 57;
                            afWarnLog = i14 % 128;
                            int i15 = i14 % 2;
                            return;
                        }
                        return;
                    }
                } else {
                    AFLogger.afInfoLog("Allowing multiple launches within a 5 second time window.");
                }
                this.f7704e = System.currentTimeMillis();
                int i16 = afErrorLog + 49;
                afWarnLog = i16 % 128;
                int i17 = i16 % 2;
            }
            AFj1qSDK.AFInAppEventParameterName(AFInAppEventType().AFInAppEventParameterName(), new AFa1tSDK(this, aFa1pSDK, (byte) 0), 0L, TimeUnit.MILLISECONDS);
            return;
        }
        String str = aFa1pSDK.f7693e;
        throw null;
    }

    private static int valueOf(AFd1pSDK aFd1pSDK, boolean z10) {
        int i10 = afWarnLog + 17;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        int AFInAppEventType = AFInAppEventType(aFd1pSDK, "appsFlyerInAppEventCount", z10);
        int i12 = afWarnLog + 95;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
        return AFInAppEventType;
    }

    private static void valueOf(@NonNull AFa1pSDK aFa1pSDK, AFh1pSDK aFh1pSDK) {
        int i10 = afWarnLog;
        int i11 = i10 + 121;
        afErrorLog = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        if (aFh1pSDK != null) {
            aFa1pSDK.values = aFh1pSDK.AFKeystoreWrapper;
            aFa1pSDK.AFLogger = aFh1pSDK.valueOf;
        }
        int i12 = i10 + 91;
        afErrorLog = i12 % 128;
        if (i12 % 2 == 0) {
        } else {
            throw null;
        }
    }

    private String AFKeystoreWrapper(Context context, String str) {
        int i10 = afWarnLog;
        int i11 = i10 + 61;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        if ((context == null ? 'E' : '\'') != 'E') {
            valueOf(context);
            return AFInAppEventType().valueOf().AFInAppEventType(str);
        }
        int i13 = i10 + 93;
        afErrorLog = i13 % 128;
        if (!(i13 % 2 != 0)) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (com.appsflyer.internal.AFc1vSDK.valueOf(AFInAppEventType().getLevel().AFInAppEventType) != false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0084, code lost:
    
        if (r6.remove("android_id") == null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0086, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0089, code lost:
    
        if (r0 == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008c, code lost:
    
        com.appsflyer.AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0088, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x007c, code lost:
    
        if (com.appsflyer.internal.AFc1vSDK.valueOf(AFInAppEventType().getLevel().AFInAppEventType) != false) goto L100;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void AFInAppEventParameterName(Map<String, Object> map) {
        boolean z10;
        boolean z11 = false;
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            int i10 = afWarnLog + 81;
            afErrorLog = i10 % 128;
            int i11 = i10 % 2;
            if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                int i12 = afWarnLog + 103;
                afErrorLog = i12 % 128;
                int i13 = i12 % 2;
                z10 = false;
                if (z10) {
                    if ((map.get("advertiserId") != null ? (char) 30 : (char) 25) != 30) {
                        return;
                    }
                    int i14 = afErrorLog + 103;
                    afWarnLog = i14 % 128;
                    try {
                        if (i14 % 2 == 0) {
                            int i15 = 28 / 0;
                        }
                        if (!AFc1vSDK.valueOf(AFInAppEventType().v().registerClient)) {
                            z11 = true;
                        }
                        if (z11 || map.remove("imei") == null) {
                            return;
                        }
                        int i16 = afWarnLog + 25;
                        afErrorLog = i16 % 128;
                        if ((i16 % 2 != 0 ? ']' : (char) 16) == 16) {
                            AFLogger.afInfoLog("validateGaidAndIMEI :: removing: imei");
                            return;
                        } else {
                            AFLogger.afInfoLog("validateGaidAndIMEI :: removing: imei");
                            throw null;
                        }
                    } catch (Exception e10) {
                        AFLogger.afErrorLog("failed to remove IMEI or AndroidID key from params; ", e10);
                        return;
                    }
                }
                return;
            }
        }
        z10 = true;
        if (z10) {
        }
    }

    public static String AFInAppEventType(AFd1pSDK aFd1pSDK, String str) {
        int i10 = afErrorLog + 41;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        String AFKeystoreWrapper2 = aFd1pSDK.AFKeystoreWrapper("CACHED_CHANNEL", (String) null);
        if (!(AFKeystoreWrapper2 == null)) {
            int i12 = afWarnLog + 11;
            afErrorLog = i12 % 128;
            int i13 = i12 % 2;
            return AFKeystoreWrapper2;
        }
        aFd1pSDK.AFInAppEventParameterName("CACHED_CHANNEL", str);
        int i14 = afErrorLog + 111;
        afWarnLog = i14 % 128;
        if (!(i14 % 2 == 0)) {
            return str;
        }
        int i15 = 32 / 0;
        return str;
    }

    public final AFd1pSDK AFInAppEventType(Context context) {
        int i10 = afErrorLog + 121;
        afWarnLog = i10 % 128;
        if (!(i10 % 2 == 0)) {
            valueOf(context);
            AFd1pSDK AFInAppEventType = AFInAppEventType().AFInAppEventType();
            int i11 = afErrorLog + 55;
            afWarnLog = i11 % 128;
            int i12 = i11 % 2;
            return AFInAppEventType;
        }
        valueOf(context);
        AFInAppEventType().AFInAppEventType();
        throw null;
    }

    private static String AFInAppEventParameterName(String str) {
        int indexOf = str.indexOf(63);
        if ((indexOf == -1 ? (char) 15 : ';') != 15) {
            return str.substring(indexOf);
        }
        int i10 = afErrorLog;
        int i11 = i10 + 1;
        afWarnLog = i11 % 128;
        int i12 = i11 % 2;
        int i13 = i10 + 29;
        afWarnLog = i13 % 128;
        int i14 = i13 % 2;
        return "";
    }

    public static int AFInAppEventType(AFd1pSDK aFd1pSDK, boolean z10) {
        int i10 = afWarnLog + 107;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        int AFInAppEventType = AFInAppEventType(aFd1pSDK, "appsFlyerCount", z10);
        int i12 = afWarnLog + 81;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
        return AFInAppEventType;
    }

    private static int AFInAppEventType(AFd1pSDK aFd1pSDK, String str, boolean z10) {
        int valueOf2 = aFd1pSDK.valueOf(str, 0);
        if ((z10 ? 'C' : '6') == 'C') {
            int i10 = afWarnLog + 87;
            afErrorLog = i10 % 128;
            valueOf2 = (i10 % 2 != 0 ? '\r' : (char) 31) != 31 ? valueOf2 + 57 : valueOf2 + 1;
            aFd1pSDK.AFInAppEventParameterName(str, valueOf2);
        }
        int i11 = afWarnLog + 69;
        afErrorLog = i11 % 128;
        if ((i11 % 2 != 0 ? '3' : 'H') != '3') {
            return valueOf2;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        if ((!r3.toString().isEmpty() ? '0' : '_') != '_') goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void AFInAppEventType(Context context, Intent intent) {
        Uri uri;
        int i10 = afWarnLog + 111;
        afErrorLog = i10 % 128;
        if (i10 % 2 == 0) {
            valueOf(context);
            AFc1tSDK afDebugLog2 = AFInAppEventType().afDebugLog();
            AFd1pSDK AFInAppEventType = AFInAppEventType().AFInAppEventType();
            if (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) {
                uri = null;
            } else {
                uri = intent.getData();
                int i11 = afErrorLog + 105;
                afWarnLog = i11 % 128;
                int i12 = i11 % 2;
            }
            boolean z10 = true;
            if (uri != null) {
            }
            z10 = false;
            if (AFInAppEventType.AFKeystoreWrapper("ddl_sent")) {
                int i13 = afErrorLog + 49;
                afWarnLog = i13 % 128;
                int i14 = i13 % 2;
                if ((!z10 ? 'R' : '_') != '_') {
                    afDebugLog2.AFInAppEventType("No direct deep link", null);
                    return;
                }
            }
            afDebugLog2.AFInAppEventParameterName(AFc1oSDK.AFInAppEventType(afDebugLog2.f7708d.getPurchaseToken()), intent, context);
            return;
        }
        valueOf(context);
        AFInAppEventType().afDebugLog();
        AFInAppEventType().AFInAppEventType();
        throw null;
    }
}
