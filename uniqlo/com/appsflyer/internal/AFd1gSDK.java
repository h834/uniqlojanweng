package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.facebook.stetho.server.http.HttpHeaders;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import zr.z;

@Metadata
/* loaded from: classes.dex */
public abstract class AFd1gSDK {

    @NotNull
    public byte[] AFInAppEventParameterName;
    public int AFKeystoreWrapper;
    private final boolean valueOf;
    public Map<String, String> values;

    public AFd1gSDK(@NotNull byte[] bArr, Map<String, String> map, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "");
        this.AFInAppEventParameterName = bArr;
        this.values = map;
        this.AFKeystoreWrapper = i10;
        this.valueOf = true;
    }

    private final boolean valueOf(HttpURLConnection httpURLConnection, long j10) {
        BufferedOutputStream bufferedOutputStream;
        InputStream errorStream;
        String str = "";
        httpURLConnection.setRequestMethod("POST");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(httpURLConnection.getRequestMethod());
        sb2.append(':');
        sb2.append(httpURLConnection.getURL());
        StringBuilder sb3 = new StringBuilder(sb2.toString());
        sb3.append("\n length: ");
        sb3.append(new String(this.AFInAppEventParameterName, Charsets.UTF_8).length());
        Map<String, String> map = this.values;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb3.append("\n ");
                sb3.append(entry.getKey());
                sb3.append(": ");
                sb3.append(entry.getValue());
            }
        }
        StringBuilder sb4 = new StringBuilder("HTTP: [");
        sb4.append(httpURLConnection.hashCode());
        sb4.append("] ");
        sb4.append((Object) sb3);
        String AFInAppEventType = AFInAppEventType(sb4.toString());
        if (AFInAppEventParameterName()) {
            AFLogger.afRDLog(AFInAppEventType);
        } else {
            AFLogger.afVerboseLog(AFInAppEventType);
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setReadTimeout(this.AFKeystoreWrapper);
        httpURLConnection.setConnectTimeout(this.AFKeystoreWrapper);
        httpURLConnection.addRequestProperty(HttpHeaders.CONTENT_TYPE, AFInAppEventType().values);
        Map<String, String> map2 = this.values;
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                httpURLConnection.addRequestProperty(entry2.getKey(), entry2.getValue());
            }
        }
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_LENGTH, String.valueOf(this.AFInAppEventParameterName.length));
        OutputStream outputStream = httpURLConnection.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "");
        if (outputStream instanceof BufferedOutputStream) {
            bufferedOutputStream = (BufferedOutputStream) outputStream;
        } else {
            bufferedOutputStream = new BufferedOutputStream(outputStream, 8192);
        }
        bufferedOutputStream.write(this.AFInAppEventParameterName);
        bufferedOutputStream.close();
        if (AFe1zSDK.AFInAppEventType(httpURLConnection)) {
            errorStream = httpURLConnection.getInputStream();
        } else {
            errorStream = httpURLConnection.getErrorStream();
        }
        if (errorStream != null) {
            Intrinsics.checkNotNullExpressionValue(errorStream, "");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, Charsets.UTF_8), 8192);
            String z10 = z.z(js.j.a(bufferedReader), null, null, null, null, 63);
            bufferedReader.close();
            if (z10 != null) {
                str = z10;
            }
        }
        long currentTimeMillis = System.currentTimeMillis() - j10;
        StringBuilder sb5 = new StringBuilder("response code:");
        sb5.append(httpURLConnection.getResponseCode());
        sb5.append(' ');
        sb5.append(httpURLConnection.getResponseMessage());
        sb5.append("\n\tbody:");
        sb5.append(str);
        sb5.append("\n\ttook ");
        sb5.append(currentTimeMillis);
        sb5.append("ms");
        String obj = sb5.toString();
        StringBuilder sb6 = new StringBuilder("HTTP: [");
        sb6.append(httpURLConnection.hashCode());
        sb6.append("] ");
        sb6.append(obj);
        String AFInAppEventType2 = AFInAppEventType(sb6.toString());
        if (AFInAppEventParameterName()) {
            AFLogger.afRDLog(AFInAppEventType2);
        } else {
            AFLogger.afVerboseLog(AFInAppEventType2);
        }
        return AFe1zSDK.AFInAppEventType(httpURLConnection);
    }

    public boolean AFInAppEventParameterName() {
        return this.valueOf;
    }

    @NotNull
    public abstract AFe1sSDK AFInAppEventType();

    @NotNull
    public abstract String AFInAppEventType(@NotNull String str);

    @NotNull
    public abstract String AFKeystoreWrapper();

    public final boolean values() {
        HttpURLConnection httpURLConnection;
        Throwable th2;
        int i10;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            String AFKeystoreWrapper = AFKeystoreWrapper();
            Intrinsics.checkNotNullParameter(AFKeystoreWrapper, "");
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(AFKeystoreWrapper).openConnection());
            if (uRLConnection != null) {
                httpURLConnection = (HttpURLConnection) uRLConnection;
                try {
                    boolean valueOf = valueOf(httpURLConnection, currentTimeMillis);
                    httpURLConnection.disconnect();
                    return valueOf;
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                        StringBuilder sb2 = new StringBuilder("error: ");
                        sb2.append(th2);
                        sb2.append("\n\ttook ");
                        sb2.append(currentTimeMillis2);
                        sb2.append("ms\n\t");
                        sb2.append(th2.getMessage());
                        String obj = sb2.toString();
                        StringBuilder sb3 = new StringBuilder("HTTP: [");
                        if (httpURLConnection != null) {
                            i10 = httpURLConnection.hashCode();
                        } else {
                            i10 = 0;
                        }
                        sb3.append(i10);
                        sb3.append("] ");
                        sb3.append(obj);
                        String AFInAppEventType = AFInAppEventType(sb3.toString());
                        if (AFInAppEventParameterName()) {
                            AFLogger.afRDLog(AFInAppEventType);
                        } else {
                            AFLogger.afVerboseLog(AFInAppEventType);
                        }
                        return false;
                    } finally {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    }
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        } catch (Throwable th4) {
            httpURLConnection = null;
            th2 = th4;
        }
    }
}
