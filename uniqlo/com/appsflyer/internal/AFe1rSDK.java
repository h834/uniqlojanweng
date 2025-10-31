package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes.dex */
public final class AFe1rSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static String AFKeystoreWrapper = null;
    private static boolean AFLogger = false;
    private static int afInfoLog = 0;

    /* renamed from: d, reason: collision with root package name */
    private static int f7728d = 0;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f7729e = false;
    private static char[] unregisterClient = null;
    public static String valueOf = null;

    /* renamed from: w, reason: collision with root package name */
    private static int f7730w = 1;
    private final AppsFlyerProperties AFInAppEventParameterName;
    private final AFe1tSDK AFInAppEventType;
    private final AFe1bSDK registerClient;
    private final AFd1sSDK values;

    static {
        char c10;
        AFKeystoreWrapper();
        valueOf = "https://%sgcdsdk.%s/install_data/v5.0/";
        AFKeystoreWrapper = "https://%sonelink.%s/shortlink-sdk/v2";
        int i10 = f7730w + 97;
        afInfoLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = ',';
        } else {
            c10 = 30;
        }
        if (c10 != ',') {
        } else {
            throw null;
        }
    }

    public AFe1rSDK(AFe1tSDK aFe1tSDK, AFd1sSDK aFd1sSDK, AppsFlyerProperties appsFlyerProperties, AFe1bSDK aFe1bSDK) {
        this.AFInAppEventType = aFe1tSDK;
        this.values = aFd1sSDK;
        this.AFInAppEventParameterName = appsFlyerProperties;
        this.registerClient = aFe1bSDK;
    }

    public static void AFKeystoreWrapper() {
        AFLogger = true;
        f7729e = true;
        f7728d = 1875983374;
        unregisterClient = new char[]{15437, 15456, 15417, 15443, 15461, 15463, 15480, 15469, 15474, 15473, 15484, 15457, 15468, 15458};
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0026, code lost:
    
        r13 = r13.toCharArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0023, code lost:
    
        if (r1 != 'A') goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r13 != 0) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1, types: [char[]] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void a(String str, int[] iArr, String str2, int i10, Object[] objArr) {
        char c10;
        char c11;
        char c12;
        boolean z10;
        int i11;
        boolean z11;
        int i12 = $11 + 39;
        $10 = i12 % 128;
        if (i12 % 2 != 0) {
            c10 = '?';
        } else {
            c10 = 30;
        }
        if (c10 == '?') {
            int i13 = 61 / 0;
            if (str2 != 0) {
                c11 = 'A';
            } else {
                c11 = 19;
            }
        }
        char[] cArr = (char[]) str2;
        byte[] bArr = str;
        if (str != null) {
            int i14 = $10 + 111;
            $11 = i14 % 128;
            int i15 = i14 % 2;
            bArr = str.getBytes("ISO-8859-1");
        }
        byte[] bArr2 = bArr;
        AFk1wSDK aFk1wSDK = new AFk1wSDK();
        char[] cArr2 = unregisterClient;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i16 = 0;
            while (true) {
                if (i16 < length) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    break;
                }
                cArr3[i16] = (char) (cArr2[i16] ^ 7803990084475239563L);
                i16++;
            }
            cArr2 = cArr3;
        }
        int i17 = (int) (7803990084475239563L ^ f7728d);
        if (f7729e) {
            int length2 = bArr2.length;
            aFk1wSDK.values = length2;
            char[] cArr4 = new char[length2];
            aFk1wSDK.AFInAppEventParameterName = 0;
            while (true) {
                int i18 = aFk1wSDK.AFInAppEventParameterName;
                int i19 = aFk1wSDK.values;
                if (i18 < i19) {
                    cArr4[i18] = (char) (cArr2[bArr2[(i19 - 1) - i18] + i10] - i17);
                    aFk1wSDK.AFInAppEventParameterName = i18 + 1;
                    int i20 = $11 + 67;
                    $10 = i20 % 128;
                    int i21 = i20 % 2;
                } else {
                    objArr[0] = new String(cArr4);
                    return;
                }
            }
        } else {
            if (AFLogger) {
                c12 = 16;
            } else {
                c12 = '3';
            }
            if (c12 != '3') {
                int length3 = cArr.length;
                aFk1wSDK.values = length3;
                char[] cArr5 = new char[length3];
                aFk1wSDK.AFInAppEventParameterName = 0;
                while (true) {
                    int i22 = aFk1wSDK.AFInAppEventParameterName;
                    int i23 = aFk1wSDK.values;
                    if (i22 < i23) {
                        int i24 = $10 + 61;
                        $11 = i24 % 128;
                        if (i24 % 2 == 0) {
                            cArr5[i22] = (char) (cArr2[cArr[(i23 * 0) % i22] >> i10] * i17);
                            i11 = i22 % 0;
                        } else {
                            cArr5[i22] = (char) (cArr2[cArr[(i23 - 1) - i22] - i10] - i17);
                            i11 = i22 + 1;
                        }
                        aFk1wSDK.AFInAppEventParameterName = i11;
                    } else {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                }
            } else {
                int length4 = iArr.length;
                aFk1wSDK.values = length4;
                char[] cArr6 = new char[length4];
                aFk1wSDK.AFInAppEventParameterName = 0;
                while (true) {
                    int i25 = aFk1wSDK.AFInAppEventParameterName;
                    int i26 = aFk1wSDK.values;
                    if (i25 < i26) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z10) {
                        cArr6[i25] = (char) (cArr2[iArr[(i26 - 1) - i25] - i10] - i17);
                        aFk1wSDK.AFInAppEventParameterName = i25 + 1;
                    } else {
                        String str3 = new String(cArr6);
                        int i27 = $10 + 121;
                        $11 = i27 % 128;
                        int i28 = i27 % 2;
                        objArr[0] = str3;
                        return;
                    }
                }
            }
        }
    }

    @NonNull
    public final AFe1uSDK<AFc1jSDK> AFInAppEventParameterName(AFc1qSDK aFc1qSDK) {
        AFe1uSDK<AFc1jSDK> values = values(new AFe1hSDK(aFc1qSDK.unregisterClient, AFa1mSDK.valueOf((Map<String, ?>) aFc1qSDK.AFInAppEventType()).toString().getBytes(Charset.defaultCharset()), "POST", Collections.emptyMap(), aFc1qSDK.valueOf()), new AFc1kSDK());
        int i10 = f7730w + 115;
        afInfoLog = i10 % 128;
        if ((i10 % 2 != 0 ? 'F' : '(') == '(') {
            return values;
        }
        throw null;
    }

    public final AFe1uSDK<String> AFInAppEventType(Map<String, Object> map, String str, String str2) {
        String AFInAppEventParameterName;
        try {
            boolean z10 = true;
            Object[] objArr = {map, str};
            Map<Integer, Object> map2 = AFa1tSDK.afVerboseLog;
            Object obj = map2.get(-606898412);
            if (obj == null) {
                obj = ((Class) AFa1tSDK.valueOf(ExpandableListView.getPackedPositionType(0L) + 74, 38 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (15874 - (ViewConfiguration.getPressedStateDuration() >> 16)))).getMethod("AFKeystoreWrapper", Map.class, String.class);
                map2.put(-606898412, obj);
            }
            byte[] bArr = (byte[]) ((Method) obj).invoke(null, objArr);
            AFj1uSDK aFj1uSDK = new AFj1uSDK(this.values);
            if (!((str2 != null ? '+' : (char) 20) != '+' || str2.length() == 0) && !new Regex("4.?(\\d+)?.?(\\d+)").c(str2) && !new Regex("3.?(\\d+)?.?(\\d+)").c(str2)) {
                z10 = false;
            }
            if (z10) {
                int i10 = f7730w + 89;
                afInfoLog = i10 % 128;
                int i11 = i10 % 2;
                AFInAppEventParameterName = aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName("https://%sviap.%s/api/v1/android/validate_purchase?app_id=");
                int i12 = afInfoLog + 27;
                f7730w = i12 % 128;
                int i13 = i12 % 2;
            } else {
                AFInAppEventParameterName = aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName("https://%sviap.%s/api/v1/android/validate_purchase_v2?app_id=");
            }
            StringBuilder o10 = a0.a.o(AFInAppEventParameterName);
            o10.append(aFj1uSDK.values.valueOf.AFKeystoreWrapper.getPackageName());
            return values(new AFe1hSDK(aFj1uSDK.values(o10.toString()), bArr, "POST", Collections.emptyMap(), true), new AFe1nSDK());
        } catch (Throwable th2) {
            try {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            } catch (Exception e10) {
                AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", e10);
                return null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00c9, code lost:
    
        if (r0 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00cb, code lost:
    
        com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: failed to create bytes", new java.lang.IllegalArgumentException("failed to create bytes from proxyData"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00d7, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00d8, code lost:
    
        r2 = com.appsflyer.internal.AFe1rSDK.f7730w + 49;
        com.appsflyer.internal.AFe1rSDK.afInfoLog = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ea, code lost:
    
        return new com.appsflyer.internal.AFe1vSDK(r16.values, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006e, code lost:
    
        if (r0 == null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AFe1vSDK valueOf(Map<String, Object> map, String str) {
        char c10;
        byte[] bArr;
        int i10 = f7730w + 81;
        afInfoLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = 5;
        } else {
            c10 = 'P';
        }
        try {
            if (c10 != 5) {
                try {
                    Object[] objArr = {map, str};
                    Map<Integer, Object> map2 = AFa1tSDK.afVerboseLog;
                    Object obj = map2.get(-606898412);
                    if (obj == null) {
                        obj = ((Class) AFa1tSDK.valueOf(TextUtils.lastIndexOf("", '0') + 75, 38 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (15874 - (ViewConfiguration.getEdgeSlop() >> 16)))).getMethod("AFKeystoreWrapper", Map.class, String.class);
                        map2.put(-606898412, obj);
                    }
                    bArr = (byte[]) ((Method) obj).invoke(null, objArr);
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            } else {
                try {
                    Object[] objArr2 = {map, str};
                    Map<Integer, Object> map3 = AFa1tSDK.afVerboseLog;
                    Object obj2 = map3.get(-606898412);
                    if (obj2 == null) {
                        obj2 = ((Class) AFa1tSDK.valueOf(TextUtils.indexOf((CharSequence) "", '0', 0) + 75, 37 - TextUtils.getCapsMode("", 0, 0), (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 15874))).getMethod("AFKeystoreWrapper", Map.class, String.class);
                        map3.put(-606898412, obj2);
                    }
                    bArr = (byte[]) ((Method) obj2).invoke(null, objArr2);
                    int i11 = 31 / 0;
                } catch (Throwable th3) {
                    try {
                        Throwable cause2 = th3.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th3;
                    } catch (Exception e10) {
                        e = e10;
                        AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", e);
                        return null;
                    }
                }
            }
        } catch (Exception e11) {
            e = e11;
            AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AFe1uSDK<String> values(Map<String, Object> map, String str, String str2) {
        boolean z10;
        String AFInAppEventParameterName;
        int i10 = afInfoLog + 73;
        f7730w = i10 % 128;
        int i11 = i10 % 2;
        try {
            boolean z11 = true;
            Object[] objArr = {map, str};
            Map<Integer, Object> map2 = AFa1tSDK.afVerboseLog;
            Object obj = map2.get(-606898412);
            if (obj == null) {
                obj = ((Class) AFa1tSDK.valueOf(74 - View.resolveSize(0, 0), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 37, (char) (15874 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)))).getMethod("AFKeystoreWrapper", Map.class, String.class);
                map2.put(-606898412, obj);
            }
            byte[] bArr = (byte[]) ((Method) obj).invoke(null, objArr);
            AFj1uSDK aFj1uSDK = new AFj1uSDK(this.values);
            if (str2 != null) {
                int i12 = f7730w + 79;
                afInfoLog = i12 % 128;
                int i13 = i12 % 2;
                if (str2.length() != 0) {
                    z10 = false;
                    if (!z10 && !new Regex("4.?(\\d+)?.?(\\d+)").c(str2) && (!new Regex("3.?(\\d+)?.?(\\d+)").c(str2))) {
                        z11 = false;
                    }
                    if ((!z11 ? 'A' : 'H') == 'H') {
                        AFInAppEventParameterName = aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName("https://%sars.%s/api/v2/android/validate_subscription?app_id=");
                    } else {
                        AFInAppEventParameterName = aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName("https://%sars.%s/api/v2/android/validate_subscription_v2?app_id=");
                    }
                    StringBuilder o10 = a0.a.o(AFInAppEventParameterName);
                    o10.append(aFj1uSDK.values.valueOf.AFKeystoreWrapper.getPackageName());
                    return values(new AFe1hSDK(aFj1uSDK.values(o10.toString()), bArr, "POST", Collections.emptyMap(), true), new AFe1nSDK());
                }
            }
            int i14 = afInfoLog + 115;
            f7730w = i14 % 128;
            int i15 = i14 % 2;
            z10 = true;
            if (!z10) {
                z11 = false;
            }
            if ((!z11 ? 'A' : 'H') == 'H') {
            }
            StringBuilder o102 = a0.a.o(AFInAppEventParameterName);
            o102.append(aFj1uSDK.values.valueOf.AFKeystoreWrapper.getPackageName());
            return values(new AFe1hSDK(aFj1uSDK.values(o102.toString()), bArr, "POST", Collections.emptyMap(), true), new AFe1nSDK());
        } catch (Throwable th2) {
            try {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            } catch (Exception e10) {
                AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", e10);
                return null;
            }
        }
    }

    public final AFe1uSDK<String> AFKeystoreWrapper(AFh1mSDK aFh1mSDK) {
        AFe1uSDK<String> values = values(new AFe1hSDK(aFh1mSDK.unregisterClient, aFh1mSDK.AFKeystoreWrapper(), "POST", Collections.emptyMap(), true), new AFe1nSDK());
        int i10 = f7730w + 109;
        afInfoLog = i10 % 128;
        int i11 = i10 % 2;
        return values;
    }

    public final AFe1uSDK<String> AFKeystoreWrapper(@NonNull String str, @NonNull Map<String, String> map, String str2, @NonNull UUID uuid, @NonNull String str3) {
        String obj = uuid.toString();
        HashMap hashMap = new HashMap();
        hashMap.put("ttl", "-1");
        hashMap.put("uuid", obj);
        hashMap.put("data", map);
        hashMap.put("meta", AFInAppEventParameterName());
        if (!(str2 == null)) {
            int i10 = f7730w + 51;
            afInfoLog = i10 % 128;
            int i11 = i10 % 2;
            hashMap.put("brand_domain", str2);
        }
        String jSONObject = AFa1mSDK.valueOf((Map<String, ?>) hashMap).toString();
        HashMap hashMap2 = new HashMap();
        Object[] objArr = new Object[1];
        a("\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", null, null, (ViewConfiguration.getJumpTapTimeout() >> 16) + ModuleDescriptor.MODULE_VERSION, objArr);
        hashMap2.put(((String) objArr[0]).intern(), AFInAppEventType(str3, obj, "POST", jSONObject));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(AFKeystoreWrapper, AppsFlyerLib.getInstance().getHostPrefix(), AFb1rSDK.AFInAppEventParameterName().getHostName()));
        sb2.append("/");
        sb2.append(str);
        AFe1uSDK<String> AFInAppEventParameterName = AFInAppEventParameterName(new AFe1hSDK(sb2.toString(), jSONObject.getBytes(Charset.defaultCharset()), "POST", hashMap2, false), new AFe1nSDK(), true);
        int i12 = f7730w + 121;
        afInfoLog = i12 % 128;
        if (!(i12 % 2 != 0)) {
            return AFInAppEventParameterName;
        }
        throw null;
    }

    public final AFe1uSDK<Map<String, String>> AFInAppEventParameterName(@NonNull String str, @NonNull String str2, @NonNull UUID uuid, @NonNull String str3) {
        String obj = uuid.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(AFKeystoreWrapper, AppsFlyerLib.getInstance().getHostPrefix(), AFb1rSDK.AFInAppEventParameterName().getHostName()));
        sb2.append("/");
        sb2.append(str);
        sb2.append("?id=");
        sb2.append(str2);
        String obj2 = sb2.toString();
        Map<String, Object> AFInAppEventParameterName = AFInAppEventParameterName();
        String valueOf2 = String.valueOf(AFInAppEventParameterName.get("build_number"));
        HashMap hashMap = new HashMap();
        hashMap.put("Af-UUID", uuid.toString());
        hashMap.put("Af-Meta-Sdk-Ver", valueOf2);
        hashMap.put("Af-Meta-Counter", String.valueOf(AFInAppEventParameterName.get("counter")));
        hashMap.put("Af-Meta-Model", String.valueOf(AFInAppEventParameterName.get("model")));
        hashMap.put("Af-Meta-Platform", String.valueOf(AFInAppEventParameterName.get("platformextension")));
        hashMap.put("Af-Meta-System-Version", String.valueOf(AFInAppEventParameterName.get("sdk")));
        Object[] objArr = new Object[1];
        a("\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", null, null, 127 - Color.argb(0, 0, 0, 0), objArr);
        hashMap.put(((String) objArr[0]).intern(), AFInAppEventType(str3, obj, "GET", obj, str, str2, valueOf2));
        AFe1uSDK<Map<String, String>> values = values(new AFe1hSDK(obj2, null, "GET", hashMap, false), new AFe1gSDK());
        int i10 = f7730w + 107;
        afInfoLog = i10 % 128;
        int i11 = i10 % 2;
        return values;
    }

    public final AFe1uSDK<String> AFKeystoreWrapper(@NonNull String str) {
        AFe1hSDK aFe1hSDK = new AFe1hSDK(str, null, "GET", Collections.emptyMap(), false);
        aFe1hSDK.registerClient = 10000;
        aFe1hSDK.values = false;
        AFe1uSDK<String> values = values(aFe1hSDK, new AFe1nSDK());
        int i10 = afInfoLog + 47;
        f7730w = i10 % 128;
        int i11 = i10 % 2;
        return values;
    }

    private Map<String, Object> AFInAppEventParameterName() {
        HashMap hashMap = new HashMap();
        hashMap.put("build_number", "6.14.2");
        hashMap.put("counter", Integer.valueOf(this.values.values.valueOf("appsFlyerCount", 0)));
        hashMap.put("model", Build.MODEL);
        Object[] objArr = new Object[1];
        a("\u008e\u0087\u0088\u008b\u008d", null, null, (ViewConfiguration.getDoubleTapTimeout() >> 16) + ModuleDescriptor.MODULE_VERSION, objArr);
        hashMap.put(((String) objArr[0]).intern(), Build.BRAND);
        hashMap.put("sdk", Integer.toString(Build.VERSION.SDK_INT));
        Context context = this.values.valueOf.AFKeystoreWrapper;
        hashMap.put("app_version_name", AFb1vSDK.values(context, context.getPackageName()));
        hashMap.put("app_id", this.values.valueOf.AFKeystoreWrapper.getPackageName());
        hashMap.put("platformextension", new AFb1cSDK().AFKeystoreWrapper());
        int i10 = afInfoLog + 121;
        f7730w = i10 % 128;
        if (i10 % 2 != 0) {
            return hashMap;
        }
        int i11 = 43 / 0;
        return hashMap;
    }

    public final AFe1uSDK<String> AFInAppEventType(Map<String, Object> map, String str) {
        int i10 = afInfoLog + 45;
        f7730w = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                try {
                    Object[] objArr = {map, str};
                    Map<Integer, Object> map2 = AFa1tSDK.afVerboseLog;
                    Object obj = map2.get(-606898412);
                    if (obj == null) {
                        obj = ((Class) AFa1tSDK.valueOf(74 - KeyEvent.keyCodeFromString(""), ExpandableListView.getPackedPositionGroup(0L) + 37, (char) (View.combineMeasuredStates(0, 0) + 15874))).getMethod("AFKeystoreWrapper", Map.class, String.class);
                        map2.put(-606898412, obj);
                    }
                    throw null;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            }
            try {
                Object[] objArr2 = {map, str};
                Map<Integer, Object> map3 = AFa1tSDK.afVerboseLog;
                Object obj2 = map3.get(-606898412);
                if (obj2 == null) {
                    obj2 = ((Class) AFa1tSDK.valueOf(75 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 37 - (Process.myPid() >> 22), (char) (AndroidCharacter.getMirror('0') + 15826))).getMethod("AFKeystoreWrapper", Map.class, String.class);
                    map3.put(-606898412, obj2);
                }
                byte[] bArr = (byte[]) ((Method) obj2).invoke(null, objArr2);
                AFj1uSDK aFj1uSDK = new AFj1uSDK(this.values);
                StringBuilder o10 = a0.a.o(aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName("https://%svalidate-and-log.%s/api/v1.0/android/validateAndLog?app_id="));
                o10.append(aFj1uSDK.values.valueOf.AFKeystoreWrapper.getPackageName());
                return values(new AFe1hSDK(o10.toString(), bArr, "POST", Collections.emptyMap(), true), new AFe1nSDK());
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        } catch (Throwable th4) {
            AFLogger.INSTANCE.e(AFg1bSDK.PURCHASE_VALIDATION, "AFFinalizer: reflection init failed", th4, false, false);
            return null;
        }
        AFLogger.INSTANCE.e(AFg1bSDK.PURCHASE_VALIDATION, "AFFinalizer: reflection init failed", th4, false, false);
        return null;
    }

    public final AFe1uSDK<String> values(AFa1pSDK aFa1pSDK, String str, AFd1nSDK aFd1nSDK) {
        int i10 = f7730w + 119;
        afInfoLog = i10 % 128;
        int i11 = i10 % 2;
        try {
            Object[] objArr = {aFa1pSDK, str, aFd1nSDK};
            Map<Integer, Object> map = AFa1tSDK.afVerboseLog;
            Object obj = map.get(1431570785);
            if (obj == null) {
                obj = ((Class) AFa1tSDK.valueOf(74 - Color.blue(0), 37 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getTouchSlop() >> 8) + 15874))).getMethod("AFInAppEventType", AFa1pSDK.class, String.class, AFd1nSDK.class);
                map.put(1431570785, obj);
            }
            AFe1uSDK<String> values = values(new AFe1hSDK(aFa1pSDK.unregisterClient, (byte[]) ((Method) obj).invoke(null, objArr), "POST", Collections.emptyMap(), aFa1pSDK.valueOf()), new AFe1nSDK());
            int i12 = afInfoLog + 29;
            f7730w = i12 % 128;
            int i13 = i12 % 2;
            return values;
        } catch (Throwable th2) {
            try {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            } catch (Throwable th3) {
                AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", th3);
                return null;
            }
        }
    }

    public final AFe1uSDK<Map<String, Object>> values(String str, String str2) {
        String packageName = this.values.valueOf.AFKeystoreWrapper.getPackageName();
        AFd1sSDK aFd1sSDK = this.values;
        AFe1uSDK<Map<String, Object>> values = values(AFe1qSDK.AFInAppEventParameterName(packageName, AFb1jSDK.AFInAppEventType(aFd1sSDK.valueOf, aFd1sSDK.values), str, str2), new AFe1lSDK());
        int i10 = f7730w + 111;
        afInfoLog = i10 % 128;
        if ((i10 % 2 != 0 ? ']' : '?') != ']') {
            return values;
        }
        throw null;
    }

    private <T> AFe1uSDK<T> values(AFe1hSDK aFe1hSDK, AFe1iSDK<T> aFe1iSDK) {
        int i10 = afInfoLog + 51;
        f7730w = i10 % 128;
        if (i10 % 2 != 0) {
            return AFInAppEventParameterName(aFe1hSDK, aFe1iSDK, values());
        }
        AFe1uSDK<T> AFInAppEventParameterName = AFInAppEventParameterName(aFe1hSDK, aFe1iSDK, values());
        int i11 = 99 / 0;
        return AFInAppEventParameterName;
    }

    @NonNull
    public final AFe1uSDK<AFh1aSDK> AFInAppEventType(boolean z10, boolean z11, @NonNull String str, int i10) {
        String str2;
        String str3;
        AFe1bSDK aFe1bSDK = this.registerClient;
        Intrinsics.checkNotNullParameter(str, "");
        String str4 = (z10 ? '1' : '[') != '1' ? AFe1bSDK.AFInAppEventParameterName : AFe1bSDK.AFInAppEventType;
        if ((z11 ? 'E' : '8') != 'E') {
            str2 = "";
        } else {
            int i11 = f7730w + 99;
            afInfoLog = i11 % 128;
            int i12 = i11 % 2;
            str2 = "stg";
        }
        Object[] objArr = new Object[4];
        if ((AFe1bSDK.valueOf() ? 'H' : (char) 4) != 'H') {
            int i13 = f7730w + 57;
            afInfoLog = i13 % 128;
            int i14 = i13 % 2;
            str3 = "";
        } else {
            int i15 = f7730w + 27;
            afInfoLog = i15 % 128;
            int i16 = i15 % 2;
            str3 = (String) aFe1bSDK.values.getValue();
        }
        objArr[0] = str3;
        objArr[1] = str2;
        objArr[2] = aFe1bSDK.AFInAppEventType();
        objArr[3] = str;
        AFe1hSDK aFe1hSDK = new AFe1hSDK(a0.f.n(objArr, 4, str4, ""), "GET");
        aFe1hSDK.registerClient = 1500;
        return values(aFe1hSDK, new AFe1pSDK());
    }

    private <T> AFe1uSDK<T> AFInAppEventParameterName(AFe1hSDK aFe1hSDK, AFe1iSDK<T> aFe1iSDK, boolean z10) {
        aFe1hSDK.AFInAppEventParameterName = z10;
        AFe1tSDK aFe1tSDK = this.AFInAppEventType;
        AFe1uSDK<T> aFe1uSDK = new AFe1uSDK<>(aFe1hSDK, aFe1tSDK.AFKeystoreWrapper, aFe1tSDK.valueOf, aFe1iSDK);
        int i10 = afInfoLog + 59;
        f7730w = i10 % 128;
        if ((i10 % 2 == 0 ? (char) 21 : '!') != 21) {
            return aFe1uSDK;
        }
        int i11 = 69 / 0;
        return aFe1uSDK;
    }

    private boolean values() {
        int i10 = afInfoLog + 25;
        f7730w = i10 % 128;
        int i11 = i10 % 2;
        if ((!this.AFInAppEventParameterName.getBoolean(AppsFlyerProperties.HTTP_CACHE, true) ? (char) 27 : '\b') != 27) {
            int i12 = f7730w + 31;
            afInfoLog = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        int i14 = f7730w + 79;
        afInfoLog = i14 % 128;
        if (i14 % 2 == 0) {
            return true;
        }
        throw null;
    }

    private static String AFInAppEventType(String str, String str2, String... strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        arrayList.add(1, "v2");
        String join = TextUtils.join("\u2063", (String[]) arrayList.toArray(new String[0]));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        sb2.append("v2");
        String AFInAppEventParameterName = AFb1mSDK.AFInAppEventParameterName(join, sb2.toString());
        int i10 = afInfoLog + 45;
        f7730w = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        return AFInAppEventParameterName;
    }
}
