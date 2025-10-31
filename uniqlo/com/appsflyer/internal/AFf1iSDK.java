package com.appsflyer.internal;

import android.net.Uri;
import android.os.Build;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFi1bSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import zr.l0;

/* loaded from: classes.dex */
public final class AFf1iSDK extends AFf1qSDK<AFc1jSDK> {

    @NotNull
    private final AFc1qSDK AFLogger;

    @NotNull
    private final List<AFi1bSDK> afDebugLog;
    private int afErrorLog;

    @NotNull
    private final AFi1cSDK afInfoLog;
    private int afRDLog;

    @NotNull
    private final CountDownLatch afVerboseLog;
    private int afWarnLog;

    @NotNull
    private final AFd1sSDK force;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private final AFh1wSDK f7750i;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final AFc1tSDK f7751v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final AFd1oSDK f7752w;

    /* loaded from: classes.dex */
    public /* synthetic */ class AFa1vSDK {
        public static final /* synthetic */ int[] AFInAppEventParameterName;
        public static final /* synthetic */ int[] values;

        static {
            int[] iArr = new int[AFe1fSDK.values().length];
            iArr[AFe1fSDK.SUCCESS.ordinal()] = 1;
            iArr[AFe1fSDK.FAILURE.ordinal()] = 2;
            values = iArr;
            int[] iArr2 = new int[AFi1bSDK.AFa1uSDK.values().length];
            iArr2[AFi1bSDK.AFa1uSDK.FINISHED.ordinal()] = 1;
            iArr2[AFi1bSDK.AFa1uSDK.STARTED.ordinal()] = 2;
            AFInAppEventParameterName = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1iSDK(@NotNull AFc1qSDK aFc1qSDK, @NotNull AFd1fSDK aFd1fSDK) {
        super(AFf1ySDK.DLSDK, new AFf1ySDK[]{AFf1ySDK.RC_CDN, AFf1ySDK.FETCH_ADVERTISING_ID}, aFd1fSDK, "DdlSdk");
        int i10;
        boolean z10;
        Intrinsics.checkNotNullParameter(aFc1qSDK, "");
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        this.AFLogger = aFc1qSDK;
        this.afVerboseLog = new CountDownLatch(1);
        this.afDebugLog = new ArrayList();
        AFd1sSDK valueOf = aFd1fSDK.valueOf();
        Intrinsics.checkNotNullExpressionValue(valueOf, "");
        this.force = valueOf;
        AFd1oSDK level = aFd1fSDK.getLevel();
        Intrinsics.checkNotNullExpressionValue(level, "");
        this.f7752w = level;
        AFc1tSDK afDebugLog = aFd1fSDK.afDebugLog();
        Intrinsics.checkNotNullExpressionValue(afDebugLog, "");
        this.f7751v = afDebugLog;
        AFh1wSDK registerClient = aFd1fSDK.registerClient();
        Intrinsics.checkNotNullExpressionValue(registerClient, "");
        this.f7750i = registerClient;
        AFi1cSDK force = aFd1fSDK.force();
        Intrinsics.checkNotNullExpressionValue(force, "");
        this.afInfoLog = force;
        AFi1bSDK[] valueOf2 = force.valueOf();
        Intrinsics.checkNotNullExpressionValue(valueOf2, "");
        ArrayList<AFi1bSDK> arrayList = new ArrayList();
        for (AFi1bSDK aFi1bSDK : valueOf2) {
            if (aFi1bSDK != null && aFi1bSDK.AFInAppEventType != AFi1bSDK.AFa1uSDK.NOT_STARTED) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(aFi1bSDK);
            }
        }
        this.afRDLog = arrayList.size();
        for (final AFi1bSDK aFi1bSDK2 : arrayList) {
            AFi1bSDK.AFa1uSDK aFa1uSDK = aFi1bSDK2.AFInAppEventType;
            if (aFa1uSDK == null) {
                i10 = -1;
            } else {
                i10 = AFa1vSDK.AFInAppEventParameterName[aFa1uSDK.ordinal()];
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    aFi1bSDK2.addObserver(new Observer() { // from class: com.appsflyer.internal.i
                        @Override // java.util.Observer
                        public final void update(Observable observable, Object obj) {
                            AFf1iSDK.valueOf(AFi1bSDK.this, this, observable, obj);
                        }
                    });
                }
            } else {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1bSDK aFg1bSDK = AFg1bSDK.DDL;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(aFi1bSDK2.valueOf.get("source"));
                sb2.append(" referrer collected earlier");
                AFg1cSDK.d$default(aFLogger, aFg1bSDK, sb2.toString(), false, 4, null);
                Intrinsics.checkNotNullExpressionValue(aFi1bSDK2, "");
                AFKeystoreWrapper(aFi1bSDK2);
            }
        }
    }

    private static boolean AFInAppEventType(AFi1bSDK aFi1bSDK) {
        Long l10;
        Object obj = aFi1bSDK.valueOf.get("click_ts");
        if (obj instanceof Long) {
            l10 = (Long) obj;
        } else {
            l10 = null;
        }
        if (l10 != null) {
            if (System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(l10.longValue()) < TimeUnit.DAYS.toMillis(1L)) {
                return true;
            }
        }
        return false;
    }

    private final void AFKeystoreWrapper(AFi1bSDK aFi1bSDK) {
        if (AFInAppEventType(aFi1bSDK)) {
            this.afDebugLog.add(aFi1bSDK);
            this.afVerboseLog.countDown();
            AFg1cSDK.d$default(AFLogger.INSTANCE, AFg1bSDK.DDL, "Added non-organic ".concat(aFi1bSDK.getClass().getSimpleName()), false, 4, null);
        } else {
            int i10 = this.afWarnLog + 1;
            this.afWarnLog = i10;
            if (i10 == this.afRDLog) {
                this.afVerboseLog.countDown();
            }
        }
    }

    private final boolean i() {
        List list;
        int i10;
        Object obj = this.AFLogger.AFInAppEventType().get("referrers");
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        if (list != null) {
            i10 = list.size();
        } else {
            i10 = 0;
        }
        if (i10 >= this.afRDLog || this.AFLogger.AFInAppEventType().containsKey("referrers")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void valueOf(AFi1bSDK aFi1bSDK, AFf1iSDK aFf1iSDK, Observable observable, Object obj) {
        Intrinsics.checkNotNullParameter(aFf1iSDK, "");
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1bSDK aFg1bSDK = AFg1bSDK.DDL;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(aFi1bSDK.valueOf.get("source"));
        sb2.append(" referrer collected via observer");
        AFg1cSDK.d$default(aFLogger, aFg1bSDK, sb2.toString(), false, 4, null);
        if (observable == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.appsflyer.internal.referrer.Referrer");
        }
        aFf1iSDK.AFKeystoreWrapper((AFi1bSDK) observable);
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    @NotNull
    public final AFe1fSDK AFInAppEventParameterName() {
        AFe1fSDK AFInAppEventParameterName;
        Integer num;
        AFe1fSDK aFe1fSDK = AFe1fSDK.FAILURE;
        boolean z10 = true;
        try {
            AFInAppEventParameterName = super.AFInAppEventParameterName();
            Intrinsics.checkNotNullExpressionValue(AFInAppEventParameterName, "");
        } catch (Exception e10) {
            e = e10;
        }
        try {
            AFh1wSDK aFh1wSDK = this.f7750i;
            int i10 = this.afErrorLog;
            if (i10 > 0 && i10 <= 2) {
                int i11 = i10 - 1;
                aFh1wSDK.f7803e[i11] = System.currentTimeMillis();
                long j10 = aFh1wSDK.unregisterClient[i11];
                if (j10 != 0) {
                    long[] jArr = aFh1wSDK.registerClient;
                    jArr[i11] = aFh1wSDK.f7803e[i11] - j10;
                    aFh1wSDK.values.put("net", jArr);
                    aFh1wSDK.AFInAppEventParameterName.AFInAppEventParameterName("ddl", new JSONObject(aFh1wSDK.values).toString());
                } else {
                    StringBuilder sb2 = new StringBuilder("Metrics: ddlStart[");
                    sb2.append(i11);
                    sb2.append("] ts is missing");
                    AFLogger.afInfoLog(sb2.toString());
                }
            } else {
                AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - end", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i10))));
            }
            int i12 = AFa1vSDK.values[AFInAppEventParameterName.ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK = AFg1bSDK.DDL;
                    StringBuilder sb3 = new StringBuilder("Error occurred. Server response code = ");
                    ResponseNetwork responseNetwork = ((AFf1qSDK) this).f7765d;
                    if (responseNetwork != null) {
                        num = Integer.valueOf(responseNetwork.getStatusCode());
                    } else {
                        num = null;
                    }
                    sb3.append(num);
                    AFg1cSDK.d$default(aFLogger, aFg1bSDK, sb3.toString(), false, 4, null);
                    DeepLinkResult deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.HTTP_STATUS_CODE);
                    this.f7750i.AFInAppEventType(deepLinkResult, this.f7751v.unregisterClient);
                    this.f7751v.AFInAppEventParameterName(deepLinkResult);
                    return AFInAppEventParameterName;
                }
                return AFInAppEventParameterName;
            }
            ResponseNetwork responseNetwork2 = ((AFf1qSDK) this).f7765d;
            Intrinsics.c(responseNetwork2);
            Object body = responseNetwork2.getBody();
            Intrinsics.checkNotNullExpressionValue(body, "");
            AFc1jSDK aFc1jSDK = (AFc1jSDK) body;
            DeepLink deepLink = aFc1jSDK.AFKeystoreWrapper;
            if (deepLink != null) {
                DeepLinkResult deepLinkResult2 = new DeepLinkResult(deepLink, null);
                this.f7750i.AFInAppEventType(deepLinkResult2, this.f7751v.unregisterClient);
                this.f7751v.AFInAppEventParameterName(deepLinkResult2);
                return AFInAppEventParameterName;
            }
            if (this.afErrorLog <= 1 && aFc1jSDK.AFInAppEventType() && i()) {
                AFg1cSDK.d$default(AFLogger.INSTANCE, AFg1bSDK.DDL, "Waiting for referrers...", false, 4, null);
                this.afVerboseLog.await();
                AFh1wSDK aFh1wSDK2 = this.f7750i;
                long currentTimeMillis = System.currentTimeMillis();
                long j11 = aFh1wSDK2.f7803e[0];
                if (j11 != 0) {
                    aFh1wSDK2.values.put("rfr_wait", Long.valueOf(currentTimeMillis - j11));
                    aFh1wSDK2.AFInAppEventParameterName.AFInAppEventParameterName("ddl", new JSONObject(aFh1wSDK2.values).toString());
                } else {
                    AFLogger.afInfoLog("Metrics: ddlEnd[0] ts is missing");
                }
                if (this.afWarnLog == this.afRDLog) {
                    DeepLinkResult deepLinkResult3 = new DeepLinkResult(null, null);
                    this.f7750i.AFInAppEventType(deepLinkResult3, this.f7751v.unregisterClient);
                    this.f7751v.AFInAppEventParameterName(deepLinkResult3);
                    return AFe1fSDK.SUCCESS;
                }
                return AFInAppEventParameterName();
            }
            DeepLinkResult deepLinkResult4 = new DeepLinkResult(null, null);
            this.f7750i.AFInAppEventType(deepLinkResult4, this.f7751v.unregisterClient);
            this.f7751v.AFInAppEventParameterName(deepLinkResult4);
            return AFInAppEventParameterName;
        } catch (Exception e11) {
            e = e11;
            aFe1fSDK = AFInAppEventParameterName;
            Throwable cause = e.getCause();
            if (!(cause instanceof InterruptedException)) {
                z10 = cause instanceof InterruptedIOException;
            }
            if (z10) {
                AFLogger.afErrorLogForExcManagerOnly("[DDL] Timeout", new TimeoutException());
                AFLogger aFLogger2 = AFLogger.INSTANCE;
                AFg1bSDK aFg1bSDK2 = AFg1bSDK.DDL;
                StringBuilder sb4 = new StringBuilder("Timeout, didn't manage to find deferred deeplink after ");
                sb4.append(this.afErrorLog);
                sb4.append(" attempt(s) within ");
                sb4.append(this.f7751v.unregisterClient);
                sb4.append(" milliseconds");
                AFg1cSDK.d$default(aFLogger2, aFg1bSDK2, sb4.toString(), false, 4, null);
                DeepLinkResult deepLinkResult5 = new DeepLinkResult(null, DeepLinkResult.Error.TIMEOUT);
                this.f7750i.AFInAppEventType(deepLinkResult5, this.f7751v.unregisterClient);
                this.f7751v.AFInAppEventParameterName(deepLinkResult5);
                return AFe1fSDK.TIMEOUT;
            }
            if (cause instanceof IOException) {
                AFg1cSDK.d$default(AFLogger.INSTANCE, AFg1bSDK.DDL, "Http Exception: the request was not sent to the server", false, 4, null);
                DeepLinkResult deepLinkResult6 = new DeepLinkResult(null, DeepLinkResult.Error.NETWORK);
                this.f7750i.AFInAppEventType(deepLinkResult6, this.f7751v.unregisterClient);
                this.f7751v.AFInAppEventParameterName(deepLinkResult6);
            } else {
                AFg1cSDK.d$default(AFLogger.INSTANCE, AFg1bSDK.DDL, "Unexpected Exception: ".concat(String.valueOf(e)), false, 4, null);
                DeepLinkResult deepLinkResult7 = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
                this.f7750i.AFInAppEventType(deepLinkResult7, this.f7751v.unregisterClient);
                this.f7751v.AFInAppEventParameterName(deepLinkResult7);
            }
            return aFe1fSDK;
        }
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final boolean a_() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final /* bridge */ /* synthetic */ AppsFlyerRequestListener e() {
        return null;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final boolean force() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final boolean values() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final long valueOf() {
        return this.f7751v.unregisterClient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0110 A[SYNTHETIC] */
    @Override // com.appsflyer.internal.AFf1qSDK
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AFe1uSDK<AFc1jSDK> AFKeystoreWrapper(@NotNull String str) {
        Map map;
        Object obj;
        Intrinsics.checkNotNullParameter(str, "");
        boolean z10 = true;
        this.afErrorLog++;
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1bSDK aFg1bSDK = AFg1bSDK.DDL;
        StringBuilder sb2 = new StringBuilder("Preparing request ");
        sb2.append(this.afErrorLog);
        AFg1cSDK.d$default(aFLogger, aFg1bSDK, sb2.toString(), false, 4, null);
        Map<String, Object> AFInAppEventType = this.AFLogger.AFInAppEventType();
        AFj1rSDK aFj1rSDK = null;
        Object[] objArr = 0;
        if (this.afErrorLog == 1) {
            AFInAppEventType.put("is_first", Boolean.valueOf(this.force.values.valueOf("appsFlyerCount", 0) == 0));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Locale.getDefault().getLanguage());
            sb3.append('-');
            sb3.append(Locale.getDefault().getCountry());
            AFInAppEventType.put("lang", sb3.toString());
            AFInAppEventType.put("os", Build.VERSION.RELEASE);
            AFInAppEventType.put("type", Build.MODEL);
            AFd1sSDK aFd1sSDK = this.force;
            AFInAppEventType.put("request_id", AFb1jSDK.AFInAppEventType(aFd1sSDK.valueOf, aFd1sSDK.values));
            AFd1vSDK aFd1vSDK = this.f7752w.AFInAppEventParameterName;
            if (aFd1vSDK != null && (obj = aFd1vSDK.AFKeystoreWrapper) != null) {
                Intrinsics.checkNotNullExpressionValue(obj, "");
                AFInAppEventType.put("sharing_filter", obj);
            }
            AFh1tSDK aFh1tSDK = this.force.AFInAppEventType.AFLogger;
            Object AFKeystoreWrapper = AFKeystoreWrapper(aFh1tSDK != null ? new AFa1cSDK(aFh1tSDK.valueOf, aFh1tSDK.values) : null);
            if (AFKeystoreWrapper != null) {
                AFInAppEventType.put("gaid", AFKeystoreWrapper);
            }
            Object AFKeystoreWrapper2 = AFKeystoreWrapper(AFb1uSDK.AFInAppEventType(this.force.valueOf.AFKeystoreWrapper));
            if (AFKeystoreWrapper2 != null) {
                AFInAppEventType.put("oaid", AFKeystoreWrapper2);
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        AFInAppEventType.put("timestamp", simpleDateFormat.format(new Date(currentTimeMillis)));
        AFInAppEventType.put("request_count", Integer.valueOf(this.afErrorLog));
        List<AFi1bSDK> list = this.afDebugLog;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            int i10 = 2;
            if (it.hasNext()) {
                AFi1bSDK aFi1bSDK = (AFi1bSDK) it.next();
                if (aFi1bSDK.AFInAppEventType == AFi1bSDK.AFa1uSDK.FINISHED) {
                    Object obj2 = aFi1bSDK.valueOf.get("referrer");
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 != null) {
                        Pair[] pairArr = new Pair[2];
                        Object obj3 = aFi1bSDK.valueOf.get("source");
                        if (obj3 != null) {
                            pairArr[0] = new Pair("source", (String) obj3);
                            pairArr[1] = new Pair("value", str2);
                            map = l0.f(pairArr);
                            if (map == null) {
                                arrayList.add(map);
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    }
                }
                map = null;
                if (map == null) {
                }
            } else {
                if (!arrayList.isEmpty()) {
                    AFInAppEventType.put("referrers", arrayList);
                }
                AFc1qSDK aFc1qSDK = this.AFLogger;
                AFj1uSDK aFj1uSDK = new AFj1uSDK(this.force, aFj1rSDK, i10, objArr == true ? 1 : 0);
                String str3 = ((AFf1qSDK) this).unregisterClient.AFLogger;
                Object obj4 = this.AFLogger.AFInAppEventType().get("timestamp");
                if (obj4 != null) {
                    String str4 = (String) obj4;
                    String packageName = aFj1uSDK.values.valueOf.AFKeystoreWrapper.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "");
                    String AFLogger = aFj1uSDK.values.AFLogger();
                    if (AFLogger != null && !kotlin.text.n.k(AFLogger)) {
                        z10 = false;
                    }
                    if (!z10) {
                        AFLogger = "-".concat(String.valueOf(r.S(AFLogger).toString()));
                    }
                    if (AFLogger == null) {
                        AFLogger = "";
                    }
                    String obj5 = r.S(AFLogger).toString();
                    Uri.Builder buildUpon = Uri.parse(aFj1uSDK.AFKeystoreWrapper.AFInAppEventParameterName("https://%sdlsdk.%s/v1.0/android/")).buildUpon();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(packageName);
                    sb4.append(obj5);
                    Uri.Builder appendPath = buildUpon.appendPath(sb4.toString());
                    Intrinsics.checkNotNullExpressionValue(appendPath, "");
                    String obj6 = AFj1uSDK.valueOf(appendPath, str3, str4).appendQueryParameter("sdk_version", AFb1rSDK.valueOf).build().toString();
                    Intrinsics.checkNotNullExpressionValue(obj6, "");
                    aFc1qSDK.AFInAppEventType(obj6);
                    AFh1wSDK aFh1wSDK = this.f7750i;
                    int i11 = this.afErrorLog;
                    if (i11 > 0 && i11 <= 2) {
                        int i12 = i11 - 1;
                        aFh1wSDK.unregisterClient[i12] = System.currentTimeMillis();
                        if (i12 == 0) {
                            long j10 = aFh1wSDK.AFLogger;
                            if (j10 != 0) {
                                aFh1wSDK.values.put("from_fg", Long.valueOf(aFh1wSDK.unregisterClient[i12] - j10));
                                aFh1wSDK.AFInAppEventParameterName.AFInAppEventParameterName("ddl", new JSONObject(aFh1wSDK.values).toString());
                            } else {
                                AFLogger.afInfoLog("Metrics: fg ts is missing");
                            }
                        }
                    } else {
                        AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - start", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i11))));
                    }
                    AFe1uSDK<AFc1jSDK> AFInAppEventParameterName = this.f7766e.AFInAppEventParameterName(this.AFLogger);
                    Intrinsics.checkNotNullExpressionValue(AFInAppEventParameterName, "");
                    return AFInAppEventParameterName;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        }
    }

    private static Map<String, String> AFKeystoreWrapper(AFa1cSDK aFa1cSDK) {
        String str;
        if (aFa1cSDK == null || (str = aFa1cSDK.valueOf) == null) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(str, "");
        Boolean bool = aFa1cSDK.values;
        if (bool == null || !bool.booleanValue()) {
            return l0.f(new Pair("type", "unhashed"), new Pair("value", str));
        }
        return null;
    }
}
