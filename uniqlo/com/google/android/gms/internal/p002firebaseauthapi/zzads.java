package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.internal.j;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.common.internal.r;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzads {
    private final int zza;

    private zzads(String str) {
        this.zza = zza(str);
    }

    private static int zza(String str) {
        try {
            List<String> zza = zzx.zza("[.-]").zza((CharSequence) str);
            if (zza.size() == 1) {
                return Integer.parseInt(str);
            }
            if (zza.size() >= 3) {
                return (Integer.parseInt(zza.get(1)) * CloseCodes.NORMAL_CLOSURE) + (Integer.parseInt(zza.get(0)) * 1000000) + Integer.parseInt(zza.get(2));
            }
            return -1;
        } catch (IllegalArgumentException e10) {
            if (!Log.isLoggable("LibraryVersionContainer", 3)) {
                return -1;
            }
            Log.d("LibraryVersionContainer", String.format("Version code parsing failed for: %s with exception %s.", str, e10));
            return -1;
        }
    }

    public final String zzb() {
        return String.format("X%s", Integer.toString(this.zza));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzads zza() {
        String str;
        InputStream inputStream;
        String str2;
        String str3 = "Failed to get app version for libraryName: firebase-auth";
        n nVar = n.f8766c;
        nVar.getClass();
        j jVar = n.f8765b;
        r.g("Please provide a valid libraryName", "firebase-auth");
        ConcurrentHashMap concurrentHashMap = nVar.f8767a;
        if (concurrentHashMap.containsKey("firebase-auth")) {
            str2 = (String) concurrentHashMap.get("firebase-auth");
        } else {
            Properties properties = new Properties();
            String str4 = null;
            try {
                try {
                    inputStream = n.class.getResourceAsStream(String.format("/%s.properties", "firebase-auth"));
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = null;
                }
            } catch (IOException e10) {
                e = e10;
                str = null;
            }
            try {
                if (inputStream != null) {
                    properties.load(inputStream);
                    str4 = properties.getProperty("version", null);
                    String str5 = "firebase-auth version is " + str4;
                    if (Log.isLoggable(jVar.f8743a, 2)) {
                        String str6 = jVar.f8744b;
                        if (str6 != null) {
                            str5 = str6.concat(str5);
                        }
                        Log.v("LibraryVersion", str5);
                    }
                } else if (Log.isLoggable(jVar.f8743a, 5)) {
                    String str7 = jVar.f8744b;
                    Log.w("LibraryVersion", str7 == null ? "Failed to get app version for libraryName: firebase-auth" : str7.concat("Failed to get app version for libraryName: firebase-auth"));
                }
            } catch (IOException e11) {
                e = e11;
                str = null;
                str4 = inputStream;
                if (Log.isLoggable(jVar.f8743a, 6)) {
                    String str8 = jVar.f8744b;
                    if (str8 != null) {
                        str3 = str8.concat("Failed to get app version for libraryName: firebase-auth");
                    }
                    Log.e("LibraryVersion", str3, e);
                }
                inputStream = str4;
                str4 = str;
                if (inputStream != null) {
                }
                if (str4 != null) {
                }
                concurrentHashMap.put("firebase-auth", str2);
                if (!TextUtils.isEmpty(str2)) {
                }
                str2 = "-1";
                return new zzads(str2);
            } catch (Throwable th3) {
                th = th3;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            if (str4 != null) {
                if (Log.isLoggable(jVar.f8743a, 3)) {
                    String str9 = jVar.f8744b;
                    Log.d("LibraryVersion", str9 != null ? str9.concat(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used") : ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
                }
                str2 = "UNKNOWN";
            } else {
                str2 = str4;
            }
            concurrentHashMap.put("firebase-auth", str2);
        }
        if (!TextUtils.isEmpty(str2) || str2.equals("UNKNOWN")) {
            str2 = "-1";
        }
        return new zzads(str2);
    }
}
