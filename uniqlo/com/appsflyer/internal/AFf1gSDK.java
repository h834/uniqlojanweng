package com.appsflyer.internal;

import android.os.Process;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AFf1gSDK extends AFf1qSDK<String> {
    private static final AFf1ySDK[] afErrorLog = {AFf1ySDK.DLSDK, AFf1ySDK.ONELINK, AFf1ySDK.REGISTER};
    public final AFa1pSDK AFLogger;
    private final AFd1nSDK afDebugLog;
    protected final AFd1pSDK afInfoLog;
    private final AFg1uSDK afVerboseLog;
    protected final AFg1mSDK force;

    /* renamed from: i, reason: collision with root package name */
    private final AFg1ySDK f7744i;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    private final AFd1sSDK f7745v;

    /* renamed from: w, reason: collision with root package name */
    private final AFe1bSDK f7746w;

    public AFf1gSDK(@NonNull AFa1pSDK aFa1pSDK, @NonNull AFd1fSDK aFd1fSDK) {
        this(aFa1pSDK, aFd1fSDK, null);
    }

    @NonNull
    private static Map<String, Object> unregisterClient(AFa1pSDK aFa1pSDK) {
        Map<String, Object> map = (Map) aFa1pSDK.AFInAppEventType().get("meta");
        if (map == null) {
            HashMap hashMap = new HashMap();
            aFa1pSDK.AFInAppEventType().put("meta", hashMap);
            return hashMap;
        }
        return map;
    }

    public void AFInAppEventParameterName(AFa1pSDK aFa1pSDK) {
        this.force.values(aFa1pSDK.AFInAppEventType());
    }

    public void AFInAppEventType(AFa1pSDK aFa1pSDK) {
        this.force.AFInAppEventParameterName(aFa1pSDK);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0108  */
    @Override // com.appsflyer.internal.AFf1qSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AFe1uSDK<String> AFKeystoreWrapper(@NonNull String str) {
        double d5;
        String str2;
        String str3;
        String str4;
        String str5;
        AFKeystoreWrapper(this.AFLogger);
        if (this.AFLogger.AFInAppEventType().containsKey("meta")) {
            try {
                d5 = this.f7744i.AFInAppEventType.AFKeystoreWrapper.AFInAppEventParameterName.AFInAppEventType.AFKeystoreWrapper;
            } catch (NullPointerException unused) {
                d5 = 1.0d;
            }
            if (AFa1pSDK.AFKeystoreWrapper(d5)) {
                this.AFLogger.AFInAppEventType().remove("meta");
            }
        }
        AFa1pSDK aFa1pSDK = this.AFLogger;
        String str6 = aFa1pSDK.unregisterClient;
        Map<String, Object> AFInAppEventType = aFa1pSDK.AFInAppEventType();
        try {
            str3 = new JSONObject(AFInAppEventType).toString();
        } catch (NullPointerException e10) {
            e = e10;
            str3 = null;
        } catch (Throwable th2) {
            th = th2;
            str2 = null;
        }
        try {
        } catch (NullPointerException e11) {
            e = e11;
            AFLogger.afErrorLog("JSONObject return null String object. Trying to create AFJsonObject.", e, true);
            try {
                Object[] objArr = {AFInAppEventType};
                Map<Integer, Object> map = AFa1tSDK.afVerboseLog;
                Object obj = map.get(-1053038785);
                if (obj == null) {
                    obj = ((Class) AFa1tSDK.valueOf((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 74, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 36, (char) (15875 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))))).getMethod("AFInAppEventType", Map.class);
                    map.put(-1053038785, obj);
                }
                String str7 = (String) ((Method) obj).invoke(null, objArr);
                try {
                } catch (NullPointerException e12) {
                    e = e12;
                    str3 = str7;
                    AFLogger.afErrorLog("AFJsonObject return null String object.", e, true);
                    str4 = "";
                    if (str3 != null) {
                    }
                    if (str4.equals(str5)) {
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this);
                    sb2.append(": preparing data: ");
                    sb2.append(str4);
                    AFb1kSDK.AFInAppEventType(sb2.toString());
                    ((AFf1qSDK) this).registerClient.values(str6, str4);
                    return this.f7766e.values(this.AFLogger, str, this.afDebugLog);
                } catch (Exception e13) {
                    e = e13;
                    str3 = str7;
                    AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", e);
                    str4 = "";
                    if (str3 != null) {
                    }
                    if (str4.equals(str5)) {
                    }
                    StringBuilder sb22 = new StringBuilder();
                    sb22.append(this);
                    sb22.append(": preparing data: ");
                    sb22.append(str4);
                    AFb1kSDK.AFInAppEventType(sb22.toString());
                    ((AFf1qSDK) this).registerClient.values(str6, str4);
                    return this.f7766e.values(this.AFLogger, str, this.afDebugLog);
                } catch (Throwable th3) {
                    th = th3;
                    str3 = str7;
                    AFLogger.afErrorLog("Unexpected error", th, true);
                    str4 = "";
                    if (str3 != null) {
                    }
                    if (str4.equals(str5)) {
                    }
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append(this);
                    sb222.append(": preparing data: ");
                    sb222.append(str4);
                    AFb1kSDK.AFInAppEventType(sb222.toString());
                    ((AFf1qSDK) this).registerClient.values(str6, str4);
                    return this.f7766e.values(this.AFLogger, str, this.afDebugLog);
                }
                if (str7 != null) {
                    str4 = str7.replaceAll("\\p{C}", "*Non-printing character*");
                    str3 = str7;
                    if (str3 != null) {
                    }
                    if (str4.equals(str5)) {
                    }
                    StringBuilder sb2222 = new StringBuilder();
                    sb2222.append(this);
                    sb2222.append(": preparing data: ");
                    sb2222.append(str4);
                    AFb1kSDK.AFInAppEventType(sb2222.toString());
                    ((AFf1qSDK) this).registerClient.values(str6, str4);
                    return this.f7766e.values(this.AFLogger, str, this.afDebugLog);
                }
                throw new NullPointerException("JSON toString of eventParams map returns null");
            } catch (Throwable th4) {
                try {
                    Throwable cause = th4.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th4;
                } catch (NullPointerException e14) {
                    e = e14;
                    AFLogger.afErrorLog("AFJsonObject return null String object.", e, true);
                    str4 = "";
                    if (str3 != null) {
                    }
                    if (str4.equals(str5)) {
                    }
                    StringBuilder sb22222 = new StringBuilder();
                    sb22222.append(this);
                    sb22222.append(": preparing data: ");
                    sb22222.append(str4);
                    AFb1kSDK.AFInAppEventType(sb22222.toString());
                    ((AFf1qSDK) this).registerClient.values(str6, str4);
                    return this.f7766e.values(this.AFLogger, str, this.afDebugLog);
                } catch (Exception e15) {
                    e = e15;
                    AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", e);
                    str4 = "";
                    if (str3 != null) {
                    }
                    if (str4.equals(str5)) {
                    }
                    StringBuilder sb222222 = new StringBuilder();
                    sb222222.append(this);
                    sb222222.append(": preparing data: ");
                    sb222222.append(str4);
                    AFb1kSDK.AFInAppEventType(sb222222.toString());
                    ((AFf1qSDK) this).registerClient.values(str6, str4);
                    return this.f7766e.values(this.AFLogger, str, this.afDebugLog);
                } catch (Throwable th5) {
                    th = th5;
                    AFLogger.afErrorLog("Unexpected error", th, true);
                    str4 = "";
                    if (str3 != null) {
                    }
                    if (str4.equals(str5)) {
                    }
                    StringBuilder sb2222222 = new StringBuilder();
                    sb2222222.append(this);
                    sb2222222.append(": preparing data: ");
                    sb2222222.append(str4);
                    AFb1kSDK.AFInAppEventType(sb2222222.toString());
                    ((AFf1qSDK) this).registerClient.values(str6, str4);
                    return this.f7766e.values(this.AFLogger, str, this.afDebugLog);
                }
            }
        } catch (Throwable th6) {
            th = th6;
            str2 = str3;
            AFLogger.afErrorLog("Unexpected error", th, true);
            str4 = "";
            str3 = str2;
            if (str3 != null) {
            }
            if (str4.equals(str5)) {
            }
            StringBuilder sb22222222 = new StringBuilder();
            sb22222222.append(this);
            sb22222222.append(": preparing data: ");
            sb22222222.append(str4);
            AFb1kSDK.AFInAppEventType(sb22222222.toString());
            ((AFf1qSDK) this).registerClient.values(str6, str4);
            return this.f7766e.values(this.AFLogger, str, this.afDebugLog);
        }
        if (str3 != null) {
            str4 = str3.replaceAll("\\p{C}", "*Non-printing character*");
            str5 = str3 != null ? str3 : "";
            if (str4.equals(str5)) {
                str4 = str5;
            } else {
                AFLogger.afWarnLog("Payload contains non-printing characters");
            }
            StringBuilder sb222222222 = new StringBuilder();
            sb222222222.append(this);
            sb222222222.append(": preparing data: ");
            sb222222222.append(str4);
            AFb1kSDK.AFInAppEventType(sb222222222.toString());
            ((AFf1qSDK) this).registerClient.values(str6, str4);
            return this.f7766e.values(this.AFLogger, str, this.afDebugLog);
        }
        throw new NullPointerException("JSON toString of eventParams map returns null");
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final AppsFlyerRequestListener e() {
        return this.AFLogger.AFInAppEventParameterName;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public boolean force() {
        return true;
    }

    public void valueOf(AFa1pSDK aFa1pSDK) {
        this.force.AFKeystoreWrapper(aFa1pSDK);
    }

    public void values(AFa1pSDK aFa1pSDK) {
        this.force.values(aFa1pSDK);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1gSDK(@NonNull AFa1pSDK aFa1pSDK, @NonNull AFd1fSDK aFd1fSDK, String str) {
        super(aFa1pSDK.values(), new AFf1ySDK[]{AFf1ySDK.RC_CDN, AFf1ySDK.FETCH_ADVERTISING_ID}, aFd1fSDK, str);
        this.AFLogger = aFa1pSDK;
        this.f7746w = aFd1fSDK.afRDLog();
        this.afInfoLog = aFd1fSDK.AFInAppEventType();
        this.f7744i = aFd1fSDK.e();
        this.afDebugLog = aFd1fSDK.afInfoLog();
        this.f7745v = aFd1fSDK.valueOf();
        this.force = aFd1fSDK.AFLogger();
        this.afVerboseLog = aFd1fSDK.getCurrency();
        for (AFf1ySDK aFf1ySDK : afErrorLog) {
            if (this.AFKeystoreWrapper == aFf1ySDK) {
                return;
            }
        }
        int i10 = this.AFLogger.registerClient;
        AFf1ySDK aFf1ySDK2 = this.AFKeystoreWrapper;
        if (i10 <= 0) {
            AFf1ySDK aFf1ySDK3 = AFf1ySDK.CONVERSION;
            if (aFf1ySDK2 != aFf1ySDK3) {
                this.AFInAppEventParameterName.add(aFf1ySDK3);
                return;
            }
            return;
        }
        this.valueOf.add(AFf1ySDK.CONVERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[Catch: all -> 0x0107, TryCatch #1 {all -> 0x0107, blocks: (B:4:0x0015, B:6:0x001b, B:9:0x0044, B:12:0x004e, B:13:0x0053, B:15:0x0059, B:16:0x0062, B:18:0x006c, B:22:0x0078, B:25:0x0080, B:26:0x008b, B:28:0x0091, B:30:0x00a9, B:31:0x00ae, B:33:0x00c3, B:34:0x00ca, B:36:0x00ce, B:41:0x00da, B:42:0x00e1, B:44:0x00ac, B:45:0x00e4, B:47:0x00ee, B:48:0x00f9, B:58:0x0010, B:3:0x0002), top: B:2:0x0002, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00da A[Catch: all -> 0x0107, TryCatch #1 {all -> 0x0107, blocks: (B:4:0x0015, B:6:0x001b, B:9:0x0044, B:12:0x004e, B:13:0x0053, B:15:0x0059, B:16:0x0062, B:18:0x006c, B:22:0x0078, B:25:0x0080, B:26:0x008b, B:28:0x0091, B:30:0x00a9, B:31:0x00ae, B:33:0x00c3, B:34:0x00ca, B:36:0x00ce, B:41:0x00da, B:42:0x00e1, B:44:0x00ac, B:45:0x00e4, B:47:0x00ee, B:48:0x00f9, B:58:0x0010, B:3:0x0002), top: B:2:0x0002, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee A[Catch: all -> 0x0107, TryCatch #1 {all -> 0x0107, blocks: (B:4:0x0015, B:6:0x001b, B:9:0x0044, B:12:0x004e, B:13:0x0053, B:15:0x0059, B:16:0x0062, B:18:0x006c, B:22:0x0078, B:25:0x0080, B:26:0x008b, B:28:0x0091, B:30:0x00a9, B:31:0x00ae, B:33:0x00c3, B:34:0x00ca, B:36:0x00ce, B:41:0x00da, B:42:0x00e1, B:44:0x00ac, B:45:0x00e4, B:47:0x00ee, B:48:0x00f9, B:58:0x0010, B:3:0x0002), top: B:2:0x0002, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AFKeystoreWrapper(AFa1pSDK aFa1pSDK) {
        boolean z10;
        AFe1cSDK aFe1cSDK;
        boolean z11;
        try {
            try {
                AFInAppEventParameterName(aFa1pSDK);
                AFInAppEventType(aFa1pSDK);
                values(aFa1pSDK);
                valueOf(aFa1pSDK);
            } catch (Throwable th2) {
                AFLogger.afErrorLog("Error while collecting payload params", th2, true, false);
            }
            if (aFa1pSDK.registerClient()) {
                aFa1pSDK.AFInAppEventType(new AFd1mSDK(aFa1pSDK.AFInAppEventType(), ((AFf1qSDK) this).unregisterClient.valueOf.AFKeystoreWrapper));
                aFa1pSDK.AFInAppEventType((Map<String, ?>) ((AFf1qSDK) this).unregisterClient.AFInAppEventType(aFa1pSDK.AFInAppEventType()));
                if (this.f7745v.values("com.appsflyer.security.enable")) {
                    try {
                        new AFb1sSDK(aFa1pSDK).afInfoLog();
                    } catch (Exception e10) {
                        AFLogger.afErrorLogForExcManagerOnly("native: reflection init failed", e10);
                    }
                }
            }
            if (aFa1pSDK.e()) {
                aFa1pSDK.AFInAppEventType((Map<String, ?>) ((AFf1qSDK) this).unregisterClient.AFInAppEventParameterName());
            }
            Set<AFf1ySDK> set = this.AFInAppEventParameterName;
            if (!set.contains(AFf1ySDK.LAUNCH) && !set.contains(AFf1ySDK.CONVERSION)) {
                z10 = false;
                if (unregisterClient() && z10) {
                    aFa1pSDK.AFKeystoreWrapper(this.afInfoLog.valueOf("appsFlyerCount", 0));
                }
                if (aFa1pSDK.AFLogger()) {
                    Map<String, Object> unregisterClient = unregisterClient(aFa1pSDK);
                    AFe1bSDK aFe1bSDK = this.f7746w;
                    String AFInAppEventType = aFe1bSDK.AFInAppEventType();
                    String AFKeystoreWrapper = aFe1bSDK.AFKeystoreWrapper();
                    if (AFe1bSDK.valueOf()) {
                        aFe1cSDK = AFe1cSDK.DEFAULT;
                    } else {
                        aFe1cSDK = AFe1cSDK.API;
                    }
                    AFe1dSDK aFe1dSDK = new AFe1dSDK(AFInAppEventType, AFKeystoreWrapper, aFe1cSDK);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", aFe1dSDK.AFKeystoreWrapper);
                    AFe1cSDK aFe1cSDK2 = aFe1dSDK.AFInAppEventParameterName;
                    if (aFe1cSDK2 != AFe1cSDK.DEFAULT) {
                        jSONObject.put("method", aFe1cSDK2.AFInAppEventType);
                    }
                    String str = aFe1dSDK.values;
                    if (str != null && !kotlin.text.n.k(str)) {
                        z11 = false;
                        if (!z11) {
                            jSONObject.put("prefix", aFe1dSDK.values);
                        }
                        unregisterClient.put("host", jSONObject);
                    }
                    z11 = true;
                    if (!z11) {
                    }
                    unregisterClient.put("host", jSONObject);
                }
                if (this.f7745v.values("AF_PREINSTALL_DISABLED")) {
                    unregisterClient(aFa1pSDK).put("preinstall_disabled", Boolean.TRUE);
                }
                this.afVerboseLog.valueOf(aFa1pSDK.AFInAppEventType(), aFa1pSDK.values());
            }
            z10 = true;
            if (unregisterClient()) {
                aFa1pSDK.AFKeystoreWrapper(this.afInfoLog.valueOf("appsFlyerCount", 0));
            }
            if (aFa1pSDK.AFLogger()) {
            }
            if (this.f7745v.values("AF_PREINSTALL_DISABLED")) {
            }
            this.afVerboseLog.valueOf(aFa1pSDK.AFInAppEventType(), aFa1pSDK.values());
        } catch (Throwable th3) {
            AFLogger.afErrorLog("Error while preparing to send event", th3, true, false);
        }
    }
}
