package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.facebook.stetho.server.http.HttpHeaders;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFe1oSDK {
    private final int values;

    public AFe1oSDK(int i10) {
        this.values = i10;
    }

    @NonNull
    private static String AFKeystoreWrapper(HttpURLConnection httpURLConnection, boolean z10) {
        BufferedReader bufferedReader;
        InputStream errorStream;
        InputStreamReader inputStreamReader = null;
        try {
            if (z10) {
                errorStream = httpURLConnection.getInputStream();
            } else {
                errorStream = httpURLConnection.getErrorStream();
            }
            if (errorStream == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            InputStreamReader inputStreamReader2 = new InputStreamReader(errorStream, Charset.defaultCharset());
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader2);
                boolean z11 = true;
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine != null) {
                            if (!z11) {
                                sb2.append('\n');
                            }
                            sb2.append(readLine);
                            z11 = false;
                        } else {
                            String obj = sb2.toString();
                            inputStreamReader2.close();
                            bufferedReader2.close();
                            return obj;
                        }
                    } catch (Throwable th2) {
                        inputStreamReader = inputStreamReader2;
                        bufferedReader = bufferedReader2;
                        th = th2;
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                inputStreamReader = inputStreamReader2;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AFe1jSDK<String> values(AFe1hSDK aFe1hSDK) {
        HttpURLConnection httpURLConnection;
        String str;
        String str2;
        BufferedOutputStream bufferedOutputStream;
        String str3;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            byte[] values = aFe1hSDK.values();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aFe1hSDK.AFInAppEventType);
            sb2.append(":");
            sb2.append(aFe1hSDK.AFKeystoreWrapper);
            StringBuilder sb3 = new StringBuilder(sb2.toString());
            byte[] values2 = aFe1hSDK.values();
            if (aFe1hSDK.AFKeystoreWrapper() && values2 != null) {
                try {
                    if (aFe1hSDK.valueOf()) {
                        str3 = "<encrypted>";
                    } else {
                        str3 = new String(values2, Charset.defaultCharset());
                    }
                    sb3.append("\n payload: ");
                    sb3.append(str3);
                } catch (Exception e10) {
                    e = e10;
                    httpURLConnection = null;
                    try {
                        AFe1mSDK aFe1mSDK = new AFe1mSDK(System.currentTimeMillis() - currentTimeMillis);
                        StringBuilder sb4 = new StringBuilder("error: ");
                        sb4.append(e);
                        sb4.append("\n took ");
                        sb4.append(aFe1mSDK.AFInAppEventParameterName);
                        sb4.append("ms");
                        String obj = sb4.toString();
                        AFLogger aFLogger = AFLogger.INSTANCE;
                        AFg1bSDK aFg1bSDK = AFg1bSDK.HTTP_CLIENT;
                        StringBuilder sb5 = new StringBuilder("[");
                        sb5.append(aFe1hSDK.hashCode());
                        sb5.append("] ");
                        sb5.append(obj);
                        aFLogger.e(aFg1bSDK, sb5.toString(), e, false, false, false);
                        throw new HttpException(e, aFe1mSDK);
                    } catch (Throwable th2) {
                        th = th2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = null;
                    if (httpURLConnection != null) {
                    }
                    throw th;
                }
            }
            for (Map.Entry<String, String> entry : aFe1hSDK.valueOf.entrySet()) {
                sb3.append("\n ");
                sb3.append(entry.getKey());
                sb3.append(": ");
                sb3.append(entry.getValue());
            }
            StringBuilder sb6 = new StringBuilder("[");
            sb6.append(aFe1hSDK.hashCode());
            sb6.append("] ");
            sb6.append((Object) sb3);
            AFLogger.INSTANCE.d(AFg1bSDK.HTTP_CLIENT, sb6.toString());
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(aFe1hSDK.AFKeystoreWrapper).openConnection()));
            try {
                httpURLConnection2.setRequestMethod(aFe1hSDK.AFInAppEventType);
                boolean z10 = false;
                if (aFe1hSDK.AFInAppEventType()) {
                    httpURLConnection2.setUseCaches(false);
                }
                if (!aFe1hSDK.e()) {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                }
                try {
                    int i10 = this.values;
                    int i11 = aFe1hSDK.registerClient;
                    if (i11 != -1) {
                        i10 = i11;
                    }
                    httpURLConnection2.setConnectTimeout(i10);
                    httpURLConnection2.setReadTimeout(i10);
                    if (aFe1hSDK.valueOf()) {
                        str = "application/octet-stream";
                    } else {
                        str = "application/json";
                    }
                    httpURLConnection2.addRequestProperty(HttpHeaders.CONTENT_TYPE, str);
                    for (Map.Entry<String, String> entry2 : aFe1hSDK.valueOf.entrySet()) {
                        httpURLConnection2.setRequestProperty(entry2.getKey(), entry2.getValue());
                    }
                    if (values != null) {
                        httpURLConnection2.setDoOutput(true);
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(values.length);
                        httpURLConnection2.setRequestProperty(HttpHeaders.CONTENT_LENGTH, sb7.toString());
                        try {
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                            try {
                                bufferedOutputStream2.write(values);
                                bufferedOutputStream2.close();
                            } catch (Throwable th4) {
                                th = th4;
                                bufferedOutputStream = bufferedOutputStream2;
                                if (bufferedOutputStream != null) {
                                    bufferedOutputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedOutputStream = null;
                        }
                    }
                    if (httpURLConnection2.getResponseCode() / 100 == 2) {
                        z10 = true;
                    }
                    if (!aFe1hSDK.AFInAppEventParameterName()) {
                        str2 = "";
                    } else {
                        str2 = AFKeystoreWrapper(httpURLConnection2, z10);
                    }
                    AFe1mSDK aFe1mSDK2 = new AFe1mSDK(System.currentTimeMillis() - currentTimeMillis);
                    StringBuilder sb8 = new StringBuilder("response code:");
                    sb8.append(httpURLConnection2.getResponseCode());
                    sb8.append(" ");
                    sb8.append(httpURLConnection2.getResponseMessage());
                    sb8.append("\n body:");
                    sb8.append(str2);
                    sb8.append("\n took ");
                    sb8.append(aFe1mSDK2.AFInAppEventParameterName);
                    sb8.append("ms");
                    String obj2 = sb8.toString();
                    AFLogger aFLogger2 = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK2 = AFg1bSDK.HTTP_CLIENT;
                    StringBuilder sb9 = new StringBuilder("[");
                    sb9.append(aFe1hSDK.hashCode());
                    sb9.append("] ");
                    sb9.append(obj2);
                    aFLogger2.d(aFg1bSDK2, sb9.toString());
                    HashMap hashMap = new HashMap(httpURLConnection2.getHeaderFields());
                    hashMap.remove(null);
                    AFe1jSDK<String> aFe1jSDK = new AFe1jSDK<>(str2, httpURLConnection2.getResponseCode(), z10, hashMap, aFe1mSDK2);
                    httpURLConnection2.disconnect();
                    return aFe1jSDK;
                } catch (Exception e11) {
                    e = e11;
                    httpURLConnection = httpURLConnection2;
                    AFe1mSDK aFe1mSDK3 = new AFe1mSDK(System.currentTimeMillis() - currentTimeMillis);
                    StringBuilder sb42 = new StringBuilder("error: ");
                    sb42.append(e);
                    sb42.append("\n took ");
                    sb42.append(aFe1mSDK3.AFInAppEventParameterName);
                    sb42.append("ms");
                    String obj3 = sb42.toString();
                    AFLogger aFLogger3 = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK3 = AFg1bSDK.HTTP_CLIENT;
                    StringBuilder sb52 = new StringBuilder("[");
                    sb52.append(aFe1hSDK.hashCode());
                    sb52.append("] ");
                    sb52.append(obj3);
                    aFLogger3.e(aFg1bSDK3, sb52.toString(), e, false, false, false);
                    throw new HttpException(e, aFe1mSDK3);
                } catch (Throwable th6) {
                    th = th6;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                    }
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e13) {
            e = e13;
            httpURLConnection = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
        }
    }
}
