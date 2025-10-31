package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import com.facebook.stetho.server.http.HttpHeaders;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.b;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mb.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ConfigFetchHttpClient {
    public static final Pattern h = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* renamed from: a, reason: collision with root package name */
    public final Context f10125a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10126b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10127c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10128d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10129e;

    /* renamed from: f, reason: collision with root package name */
    public final long f10130f;

    /* renamed from: g, reason: collision with root package name */
    public final long f10131g;

    public ConfigFetchHttpClient(Context context, String str, String str2, String str3, long j10, long j11) {
        String str4;
        this.f10125a = context;
        this.f10126b = str;
        this.f10127c = str2;
        Matcher matcher = h.matcher(str);
        if (matcher.matches()) {
            str4 = matcher.group(1);
        } else {
            str4 = null;
        }
        this.f10128d = str4;
        this.f10129e = str3;
        this.f10130f = j10;
        this.f10131g = j11;
    }

    public static JSONObject c(URLConnection uRLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream(), "utf-8"));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int read = bufferedReader.read();
            if (read != -1) {
                sb2.append((char) read);
            } else {
                return new JSONObject(sb2.toString());
            }
        }
    }

    public static void d(HttpURLConnection httpURLConnection, byte[] bArr) {
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bArr);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public final JSONObject a(String str, String str2, Map<String, String> map, Long l10) {
        HashMap hashMap = new HashMap();
        if (str != null) {
            hashMap.put("appInstanceId", str);
            hashMap.put("appInstanceIdToken", str2);
            hashMap.put("appId", this.f10126b);
            Context context = this.f10125a;
            Locale locale = context.getResources().getConfiguration().locale;
            hashMap.put("countryCode", locale.getCountry());
            int i10 = Build.VERSION.SDK_INT;
            hashMap.put("languageCode", locale.toLanguageTag());
            hashMap.put("platformVersion", Integer.toString(i10));
            hashMap.put("timeZone", TimeZone.getDefault().getID());
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null) {
                    hashMap.put("appVersion", packageInfo.versionName);
                    hashMap.put("appBuild", Long.toString(k0.a.b(packageInfo)));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            hashMap.put("packageName", context.getPackageName());
            hashMap.put("sdkVersion", "22.0.1");
            hashMap.put("analyticsUserProperties", new JSONObject(map));
            if (l10 != null) {
                long longValue = l10.longValue();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                hashMap.put("firstOpenTime", simpleDateFormat.format(Long.valueOf(longValue)));
            }
            return new JSONObject(hashMap);
        }
        throw new FirebaseRemoteConfigClientException("Fetch failed: Firebase installation id is null.");
    }

    public final HttpURLConnection b() {
        try {
            return (HttpURLConnection) new URL(String.format("https://firebaseremoteconfig.googleapis.com/v1/projects/%s/namespaces/%s:fetch", this.f10128d, this.f10129e)).openConnection();
        } catch (IOException e10) {
            throw new FirebaseRemoteConfigException(e10.getMessage());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:16|17|(2:18|19)|20|21|22|(2:23|24)|(24:81|82|83|27|28|(20:74|75|76|31|32|(16:67|68|69|35|(1:37)(1:66)|(1:39)(1:65)|40|41|42|(8:58|59|60|45|47|48|49|(2:51|52)(2:54|55))|44|45|47|48|49|(0)(0))|34|35|(0)(0)|(0)(0)|40|41|42|(0)|44|45|47|48|49|(0)(0))|30|31|32|(0)|34|35|(0)(0)|(0)(0)|40|41|42|(0)|44|45|47|48|49|(0)(0))|26|27|28|(0)|30|31|32|(0)|34|35|(0)(0)|(0)(0)|40|41|42|(0)|44|45|47|48|49|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(31:16|17|18|19|20|21|22|(2:23|24)|(24:81|82|83|27|28|(20:74|75|76|31|32|(16:67|68|69|35|(1:37)(1:66)|(1:39)(1:65)|40|41|42|(8:58|59|60|45|47|48|49|(2:51|52)(2:54|55))|44|45|47|48|49|(0)(0))|34|35|(0)(0)|(0)(0)|40|41|42|(0)|44|45|47|48|49|(0)(0))|30|31|32|(0)|34|35|(0)(0)|(0)(0)|40|41|42|(0)|44|45|47|48|49|(0)(0))|26|27|28|(0)|30|31|32|(0)|34|35|(0)(0)|(0)(0)|40|41|42|(0)|44|45|47|48|49|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0192, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016b, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013c, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0126, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00a3 A[LOOP:0: B:8:0x009d->B:10:0x00a3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00db A[Catch: JSONException -> 0x01b5, IOException | JSONException -> 0x01b7, all -> 0x01c0, TRY_LEAVE, TryCatch #0 {all -> 0x01c0, blocks: (B:14:0x00bf, B:16:0x00db, B:93:0x01ab, B:94:0x01b4, B:103:0x01b8, B:104:0x01bf), top: B:13:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0153 A[Catch: JSONException -> 0x01a2, TryCatch #1 {JSONException -> 0x01a2, blocks: (B:22:0x00f1, B:35:0x014d, B:37:0x0153, B:39:0x015b, B:45:0x017c), top: B:21:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x015b A[Catch: JSONException -> 0x01a2, TRY_LEAVE, TryCatch #1 {JSONException -> 0x01a2, blocks: (B:22:0x00f1, B:35:0x014d, B:37:0x0153, B:39:0x015b, B:45:0x017c), top: B:21:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ab A[Catch: JSONException -> 0x01b5, IOException | JSONException -> 0x01b7, all -> 0x01c0, TRY_ENTER, TryCatch #0 {all -> 0x01c0, blocks: (B:14:0x00bf, B:16:0x00db, B:93:0x01ab, B:94:0x01b4, B:103:0x01b8, B:104:0x01bf), top: B:13:0x00bf }] */
    @Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b.a fetch(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Long l10, Date date) {
        String str4;
        int responseCode;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str5;
        long j10;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        boolean z10;
        byte[] a10;
        httpURLConnection.setDoOutput(true);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(this.f10130f));
        httpURLConnection.setReadTimeout((int) timeUnit.toMillis(this.f10131g));
        httpURLConnection.setRequestProperty("If-None-Match", str3);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f10127c);
        Context context = this.f10125a;
        httpURLConnection.setRequestProperty("X-Android-Package", context.getPackageName());
        try {
            a10 = mb.a.a(context, context.getPackageName());
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("FirebaseRemoteConfig", "No such package: " + context.getPackageName(), e10);
        }
        if (a10 == null) {
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + context.getPackageName());
            str4 = null;
            httpURLConnection.setRequestProperty("X-Android-Cert", str4);
            httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
            httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str2);
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
            httpURLConnection.setRequestProperty("Accept", "application/json");
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            try {
                try {
                    d(httpURLConnection, a(str, str2, map, l10).toString().getBytes("utf-8"));
                    httpURLConnection.connect();
                    responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        String headerField = httpURLConnection.getHeaderField("ETag");
                        JSONObject c10 = c(httpURLConnection);
                        try {
                            httpURLConnection.getInputStream().close();
                        } catch (IOException unused) {
                        }
                        try {
                            Date date2 = bh.c.h;
                            JSONObject jSONObject5 = new JSONObject();
                            Date date3 = bh.c.h;
                            JSONArray jSONArray5 = new JSONArray();
                            JSONObject jSONObject6 = new JSONObject();
                            JSONArray jSONArray6 = new JSONArray();
                            try {
                                jSONObject = c10.getJSONObject("entries");
                            } catch (JSONException unused2) {
                                jSONObject = null;
                            }
                            if (jSONObject != null) {
                                try {
                                    jSONObject2 = new JSONObject(jSONObject.toString());
                                } catch (JSONException unused3) {
                                }
                                jSONArray = c10.getJSONArray("experimentDescriptions");
                                if (jSONArray != null) {
                                    try {
                                        jSONArray2 = new JSONArray(jSONArray.toString());
                                    } catch (JSONException unused4) {
                                    }
                                    jSONObject3 = c10.getJSONObject("personalizationMetadata");
                                    if (jSONObject3 != null) {
                                        try {
                                            jSONObject4 = new JSONObject(jSONObject3.toString());
                                        } catch (JSONException unused5) {
                                        }
                                        if (!c10.has("templateVersion")) {
                                            str5 = c10.getString("templateVersion");
                                        } else {
                                            str5 = null;
                                        }
                                        if (str5 == null) {
                                            j10 = Long.parseLong(str5);
                                        } else {
                                            j10 = 0;
                                        }
                                        long j11 = j10;
                                        jSONArray3 = c10.getJSONArray("rolloutMetadata");
                                        if (jSONArray3 != null) {
                                            try {
                                                jSONArray4 = new JSONArray(jSONArray3.toString());
                                            } catch (JSONException unused6) {
                                            }
                                            bh.c cVar = new bh.c(jSONObject2, date, jSONArray2, jSONObject4, j11, jSONArray4);
                                            z10 = !c10.get("state").equals("NO_CHANGE");
                                            if (!z10) {
                                                return new b.a(1, cVar, null);
                                            }
                                            return new b.a(0, cVar, headerField);
                                        }
                                        jSONArray4 = jSONArray6;
                                        bh.c cVar2 = new bh.c(jSONObject2, date, jSONArray2, jSONObject4, j11, jSONArray4);
                                        z10 = !c10.get("state").equals("NO_CHANGE");
                                        if (!z10) {
                                        }
                                    }
                                    jSONObject4 = jSONObject6;
                                    if (!c10.has("templateVersion")) {
                                    }
                                    if (str5 == null) {
                                    }
                                    long j112 = j10;
                                    jSONArray3 = c10.getJSONArray("rolloutMetadata");
                                    if (jSONArray3 != null) {
                                    }
                                    jSONArray4 = jSONArray6;
                                    bh.c cVar22 = new bh.c(jSONObject2, date, jSONArray2, jSONObject4, j112, jSONArray4);
                                    z10 = !c10.get("state").equals("NO_CHANGE");
                                    if (!z10) {
                                    }
                                }
                                jSONArray2 = jSONArray5;
                                jSONObject3 = c10.getJSONObject("personalizationMetadata");
                                if (jSONObject3 != null) {
                                }
                                jSONObject4 = jSONObject6;
                                if (!c10.has("templateVersion")) {
                                }
                                if (str5 == null) {
                                }
                                long j1122 = j10;
                                jSONArray3 = c10.getJSONArray("rolloutMetadata");
                                if (jSONArray3 != null) {
                                }
                                jSONArray4 = jSONArray6;
                                bh.c cVar222 = new bh.c(jSONObject2, date, jSONArray2, jSONObject4, j1122, jSONArray4);
                                z10 = !c10.get("state").equals("NO_CHANGE");
                                if (!z10) {
                                }
                            }
                            jSONObject2 = jSONObject5;
                            jSONArray = c10.getJSONArray("experimentDescriptions");
                            if (jSONArray != null) {
                            }
                            jSONArray2 = jSONArray5;
                            jSONObject3 = c10.getJSONObject("personalizationMetadata");
                            if (jSONObject3 != null) {
                            }
                            jSONObject4 = jSONObject6;
                            if (!c10.has("templateVersion")) {
                            }
                            if (str5 == null) {
                            }
                            long j11222 = j10;
                            jSONArray3 = c10.getJSONArray("rolloutMetadata");
                            if (jSONArray3 != null) {
                            }
                            jSONArray4 = jSONArray6;
                            bh.c cVar2222 = new bh.c(jSONObject2, date, jSONArray2, jSONObject4, j11222, jSONArray4);
                            z10 = !c10.get("state").equals("NO_CHANGE");
                            if (!z10) {
                            }
                        } catch (JSONException e11) {
                            throw new FirebaseRemoteConfigClientException("Fetch failed: fetch response could not be parsed.", e11);
                        }
                    } else {
                        throw new FirebaseRemoteConfigServerException(responseCode, httpURLConnection.getResponseMessage());
                    }
                } finally {
                    httpURLConnection.disconnect();
                    try {
                        httpURLConnection.getInputStream().close();
                    } catch (IOException unused7) {
                    }
                }
            } catch (IOException | JSONException e12) {
                throw new FirebaseRemoteConfigClientException("The client had an error while calling the backend!", e12);
            }
        } else {
            str4 = e.a(a10);
            httpURLConnection.setRequestProperty("X-Android-Cert", str4);
            httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
            httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str2);
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
            httpURLConnection.setRequestProperty("Accept", "application/json");
            while (r0.hasNext()) {
            }
            d(httpURLConnection, a(str, str2, map, l10).toString().getBytes("utf-8"));
            httpURLConnection.connect();
            responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
            }
        }
    }
}
