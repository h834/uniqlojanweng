package com.appsflyer.internal;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class AFf1eSDK extends AFf1xSDK<AFg1zSDK> {
    private final AFd1sSDK AFLogger;
    private final String afInfoLog;

    /* renamed from: d, reason: collision with root package name */
    public final AFf1aSDK f7736d;

    /* renamed from: e, reason: collision with root package name */
    private final AFg1xSDK f7737e;
    private final AFg1wSDK force;

    /* renamed from: i, reason: collision with root package name */
    private final AFg1tSDK f7738i;
    public AFg1zSDK registerClient;
    public AFi1zSDK unregisterClient;

    /* renamed from: v, reason: collision with root package name */
    private final AFg1sSDK f7739v;

    /* renamed from: w, reason: collision with root package name */
    private final AFe1rSDK f7740w;

    public AFf1eSDK(@NonNull AFg1xSDK aFg1xSDK, @NonNull AFd1sSDK aFd1sSDK, @NonNull AFg1wSDK aFg1wSDK, @NonNull AFg1sSDK aFg1sSDK, @NonNull AFe1rSDK aFe1rSDK, @NonNull AFg1tSDK aFg1tSDK, @NonNull String str, AFf1aSDK aFf1aSDK) {
        super(AFf1ySDK.RC_CDN, new AFf1ySDK[0], "UpdateRemoteConfiguration");
        this.registerClient = null;
        this.f7737e = aFg1xSDK;
        this.AFLogger = aFd1sSDK;
        this.force = aFg1wSDK;
        this.f7739v = aFg1sSDK;
        this.f7740w = aFe1rSDK;
        this.f7738i = aFg1tSDK;
        this.afInfoLog = str;
        this.f7736d = aFf1aSDK;
    }

    private void AFInAppEventType(String str, long j10, AFh1cSDK aFh1cSDK, String str2, AFe1jSDK<AFh1aSDK> aFe1jSDK) {
        AFh1aSDK aFh1aSDK;
        String str3;
        if (aFe1jSDK != null) {
            aFh1aSDK = aFe1jSDK.getBody();
        } else {
            aFh1aSDK = null;
        }
        if (str2 != null) {
            str3 = str2;
        } else {
            str3 = null;
        }
        values(str, j10, aFe1jSDK, aFh1aSDK, aFh1cSDK, str3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AFg1zSDK e() {
        String str;
        AFe1jSDK<String> aFe1jSDK;
        AFh1hSDK aFh1hSDK;
        long currentTimeMillis = System.currentTimeMillis();
        String str2 = this.afInfoLog;
        String str3 = this.force.AFLogger;
        if (str3 != null && str3.trim().length() != 0) {
            if (str2 == null) {
                AFLogger.INSTANCE.w(AFg1bSDK.REMOTE_CONTROL, "Can't create CDN token, domain or version is not provided.");
            } else {
                str = AFb1mSDK.AFInAppEventParameterName(TextUtils.join("\u2063", new String[]{"appsflyersdk.com", str2, this.AFLogger.valueOf.AFKeystoreWrapper.getPackageName()}), str3);
                if (str != null) {
                    AFLogger.INSTANCE.v(AFg1bSDK.REMOTE_CONTROL, "can't create CDN token, skipping fetch config");
                    return AFg1zSDK.FAILURE;
                }
                try {
                    if (this.f7738i.valueOf()) {
                        AFLogger aFLogger = AFLogger.INSTANCE;
                        AFg1bSDK aFg1bSDK = AFg1bSDK.REMOTE_CONTROL;
                        aFLogger.i(aFg1bSDK, "Cached config is expired, updating...");
                        AFe1jSDK<AFh1aSDK> AFKeystoreWrapper = this.f7740w.AFInAppEventType(this.f7738i.AFKeystoreWrapper(), this.f7738i.AFInAppEventParameterName(), str, 1500).AFKeystoreWrapper();
                        if (AFKeystoreWrapper.isSuccessful()) {
                            AFh1aSDK body = AFKeystoreWrapper.getBody();
                            String AFInAppEventParameterName = AFKeystoreWrapper.AFInAppEventParameterName("x-amz-meta-af-auth-v1");
                            String AFInAppEventParameterName2 = AFKeystoreWrapper.AFInAppEventParameterName("X-Af-Date");
                            String AFInAppEventParameterName3 = AFKeystoreWrapper.AFInAppEventParameterName("CF-Cache-Status");
                            String str4 = this.force.AFLogger;
                            boolean AFKeystoreWrapper2 = new AFf1bSDK().AFKeystoreWrapper(AFInAppEventParameterName2);
                            if (str4 != null && str4.trim().length() != 0) {
                                AFi1ySDK valueOf = this.f7737e.valueOf(body, AFInAppEventParameterName, str, str4);
                                if (valueOf.values()) {
                                    if ((!AFKeystoreWrapper2) && (aFh1hSDK = body.AFInAppEventParameterName) != null) {
                                        aFh1hSDK.values = null;
                                    }
                                    long values = this.f7738i.values();
                                    StringBuilder sb2 = new StringBuilder("using max-age fallback: ");
                                    sb2.append(values);
                                    sb2.append(" seconds");
                                    aFLogger.v(aFg1bSDK, sb2.toString());
                                    long currentTimeMillis2 = System.currentTimeMillis();
                                    AFg1sSDK aFg1sSDK = this.f7739v;
                                    aFg1sSDK.AFInAppEventType.AFInAppEventParameterName("af_remote_config", Base64.encodeToString(body.AFInAppEventType.getBytes(Charset.defaultCharset()), 2));
                                    aFg1sSDK.AFInAppEventParameterName = aFg1sSDK.AFKeystoreWrapper;
                                    aFg1sSDK.AFInAppEventType.values("af_rc_timestamp", currentTimeMillis2);
                                    aFg1sSDK.AFInAppEventType.values("af_rc_max_age", values);
                                    aFg1sSDK.AFKeystoreWrapper = body;
                                    aFg1sSDK.valueOf = currentTimeMillis2;
                                    aFg1sSDK.values = values;
                                    StringBuilder sb3 = new StringBuilder("Config successfully updated, timeToLive: ");
                                    sb3.append(values);
                                    sb3.append(" seconds");
                                    aFLogger.d(aFg1bSDK, sb3.toString());
                                    AFInAppEventType(str, currentTimeMillis, valueOf.valueOf, AFInAppEventParameterName3, AFKeystoreWrapper);
                                    return AFg1zSDK.SUCCESS;
                                }
                                AFInAppEventType(str, currentTimeMillis, valueOf.valueOf, AFInAppEventParameterName3, AFKeystoreWrapper);
                                aFLogger.w(aFg1bSDK, "fetched config is not valid (MITM?) refuse to use it.");
                                return AFg1zSDK.FAILURE;
                            }
                            aFLogger.w(aFg1bSDK, "Dev key is not set, SDK is not started.");
                            return AFg1zSDK.FAILURE;
                        }
                        AFInAppEventType(str, currentTimeMillis, null, null, AFKeystoreWrapper);
                        StringBuilder sb4 = new StringBuilder("failed to fetch remote config from CDN with status code: ");
                        sb4.append(AFKeystoreWrapper.getStatusCode());
                        aFLogger.w(aFg1bSDK, sb4.toString());
                        return AFg1zSDK.FAILURE;
                    }
                    AFLogger.INSTANCE.d(AFg1bSDK.REMOTE_CONTROL, "active config is valid, skipping fetch");
                    return AFg1zSDK.USE_CACHED;
                } catch (IOException e10) {
                    AFLogger aFLogger2 = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK2 = AFg1bSDK.REMOTE_CONTROL;
                    StringBuilder sb5 = new StringBuilder("failed to fetch remote config: ");
                    sb5.append(e10.getMessage());
                    aFLogger2.e(aFg1bSDK2, sb5.toString(), e10, true, false, false);
                    if (e10 instanceof ParsingException) {
                        aFe1jSDK = ((ParsingException) e10).getRawResponse();
                    } else {
                        aFe1jSDK = null;
                    }
                    values(str, currentTimeMillis, aFe1jSDK, null, null, null, e10);
                    if (!(e10.getCause() instanceof InterruptedIOException)) {
                        return AFg1zSDK.FAILURE;
                    }
                    throw ((InterruptedIOException) e10.getCause());
                } catch (Throwable th2) {
                    AFLogger aFLogger3 = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK3 = AFg1bSDK.REMOTE_CONTROL;
                    StringBuilder sb6 = new StringBuilder("failed to update remote config: ");
                    sb6.append(th2.getMessage());
                    aFLogger3.e(aFg1bSDK3, sb6.toString(), th2, true, false, false);
                    values(str, currentTimeMillis, null, null, null, null, th2);
                    if (!(th2.getCause() instanceof InterruptedException)) {
                        return AFg1zSDK.FAILURE;
                    }
                    throw ((InterruptedException) th2.getCause());
                }
            }
        } else {
            AFLogger.INSTANCE.w(AFg1bSDK.REMOTE_CONTROL, "Dev key is not set, SDK is not started.");
        }
        str = null;
        if (str != null) {
        }
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    @NonNull
    public final AFe1fSDK AFInAppEventParameterName() {
        try {
            AFg1zSDK e10 = e();
            this.registerClient = e10;
            if (e10 == AFg1zSDK.FAILURE) {
                return AFe1fSDK.FAILURE;
            }
            return AFe1fSDK.SUCCESS;
        } catch (InterruptedException e11) {
            e = e11;
            AFLogger.afErrorLogForExcManagerOnly("RC update config failed", e);
            this.registerClient = AFg1zSDK.FAILURE;
            return AFe1fSDK.TIMEOUT;
        } catch (SocketTimeoutException unused) {
            this.registerClient = AFg1zSDK.FAILURE;
            return AFe1fSDK.TIMEOUT;
        } catch (InterruptedIOException e12) {
            e = e12;
            AFLogger.afErrorLogForExcManagerOnly("RC update config failed", e);
            this.registerClient = AFg1zSDK.FAILURE;
            return AFe1fSDK.TIMEOUT;
        }
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final long valueOf() {
        return 1500L;
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final boolean values() {
        return false;
    }

    private void values(String str, long j10, AFe1jSDK<?> aFe1jSDK, AFh1aSDK aFh1aSDK, AFh1cSDK aFh1cSDK, String str2, Throwable th2) {
        long j11;
        int i10;
        Throwable th3;
        long j12;
        if (aFe1jSDK != null) {
            j11 = aFe1jSDK.AFInAppEventParameterName.AFInAppEventParameterName;
            i10 = aFe1jSDK.getStatusCode();
        } else {
            j11 = 0;
            i10 = 0;
        }
        int i11 = i10;
        if (th2 instanceof HttpException) {
            th3 = th2.getCause();
            j12 = ((HttpException) th2).getMetrics().AFInAppEventParameterName;
        } else {
            th3 = th2;
            j12 = j11;
        }
        this.unregisterClient = new AFi1zSDK(aFh1aSDK != null ? aFh1aSDK.valueOf : null, str, j12, System.currentTimeMillis() - j10, i11, aFh1cSDK, str2, th3);
    }
}
