package com.appsflyer.internal;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class AFf1hSDK extends AFf1xSDK<Map<String, Object>> {
    private static final int AFLogger = (int) TimeUnit.SECONDS.toMillis(2);

    /* renamed from: d, reason: collision with root package name */
    private final Context f7747d;

    /* renamed from: e, reason: collision with root package name */
    private final AFc1oSDK f7748e;
    private final Uri registerClient;
    private Map<String, Object> unregisterClient;

    /* renamed from: w, reason: collision with root package name */
    private final List<String> f7749w;

    public AFf1hSDK(@NonNull Context context, @NonNull AFc1oSDK aFc1oSDK, @NonNull Uri uri, @NonNull List<String> list) {
        super(AFf1ySDK.RESOLVE_ESP, new AFf1ySDK[]{AFf1ySDK.RC_CDN}, "ResolveEsp");
        this.f7747d = context;
        this.f7748e = aFc1oSDK;
        this.registerClient = uri;
        this.f7749w = list;
    }

    private boolean AFInAppEventType(String str) {
        if (str.contains("af_tranid=")) {
            return false;
        }
        StringBuilder o10 = a0.f.o("Validate if link ", str, " belongs to ESP domains: ");
        o10.append(this.f7749w);
        AFLogger.afRDLog(o10.toString());
        try {
            return this.f7749w.contains(new URL(str).getHost());
        } catch (MalformedURLException e10) {
            AFLogger.afErrorLogForExcManagerOnly("MalformedURLException ESP link", e10);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    @NonNull
    public final AFe1fSDK AFInAppEventParameterName() {
        Integer num = null;
        if (!AFInAppEventType(this.registerClient.toString())) {
            AFb1rSDK.AFInAppEventParameterName().valueOf(this.f7747d, this.f7748e, this.registerClient, null);
            return AFe1fSDK.SUCCESS;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String obj = this.registerClient.toString();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        String str = null;
        while (i10 < 5) {
            Map<String, Object> AFInAppEventParameterName = AFInAppEventParameterName(Uri.parse(obj));
            String str2 = (String) AFInAppEventParameterName.get("res");
            Integer num2 = (Integer) AFInAppEventParameterName.get("status");
            String str3 = (String) AFInAppEventParameterName.get("error");
            if (str2 == null || !AFInAppEventType(str2)) {
                str = str3;
                obj = str2;
                num = num2;
                break;
            }
            if (i10 < 4) {
                arrayList.add(str2);
            }
            i10++;
            str = str3;
            obj = str2;
            num = num2;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("res", obj != null ? obj : "");
        hashMap.put("status", Integer.valueOf(num != null ? num.intValue() : -1));
        if (str != null) {
            hashMap.put("error", str);
        }
        if (!arrayList.isEmpty()) {
            hashMap.put("redirects", arrayList);
        }
        hashMap.put("latency", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        synchronized (this.f7748e) {
            this.f7748e.values("af_deeplink_r", hashMap);
            this.f7748e.values("af_deeplink", this.registerClient.toString());
        }
        AFb1rSDK.AFInAppEventParameterName().valueOf(this.f7747d, this.f7748e, obj != null ? Uri.parse(obj) : this.registerClient, this.registerClient);
        this.unregisterClient = hashMap;
        return AFe1fSDK.SUCCESS;
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final long valueOf() {
        return 60000L;
    }

    @Override // com.appsflyer.internal.AFf1xSDK
    public final boolean values() {
        return false;
    }

    private static Map<String, Object> AFInAppEventParameterName(Uri uri) {
        HashMap hashMap = new HashMap();
        try {
            StringBuilder sb2 = new StringBuilder("ESP deeplink resolving is started: ");
            sb2.append(uri.toString());
            AFLogger.afDebugLog(sb2.toString());
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(uri.toString()).openConnection()));
            httpURLConnection.setInstanceFollowRedirects(false);
            int i10 = AFLogger;
            httpURLConnection.setReadTimeout(i10);
            httpURLConnection.setConnectTimeout(i10);
            httpURLConnection.setRequestProperty("User-agent", "Dalvik/2.1.0 (Linux; U; Android 6.0.1; Nexus 5 Build/M4B30Z)");
            httpURLConnection.setRequestProperty("af-esp", "6.14.2");
            int responseCode = httpURLConnection.getResponseCode();
            hashMap.put("status", Integer.valueOf(responseCode));
            if (300 <= responseCode && responseCode <= 305) {
                hashMap.put("res", httpURLConnection.getHeaderField("Location"));
            }
            httpURLConnection.disconnect();
            AFLogger.afDebugLog("ESP deeplink resolving is finished");
        } catch (Throwable th2) {
            hashMap.put("error", th2.getLocalizedMessage());
            AFLogger.afErrorLog(th2.getMessage(), th2);
        }
        return hashMap;
    }
}
