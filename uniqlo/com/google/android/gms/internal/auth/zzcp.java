package com.google.android.gms.internal.auth;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import w.h;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class zzcp {
    private static volatile zzdh zza;

    private zzcp() {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(3:10|11|12)|24|25|26|27|28|29|(1:31)(1:82)|32|(10:34|35|36|37|38|39|(2:40|(3:42|(3:57|58|59)(7:44|45|(2:47|(1:50))|51|(1:53)|54|55)|56)(1:60))|61|62|63)(1:81)|64|11|12) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0068, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0069, code lost:
    
        android.util.Log.e("HermeticFileOverrides", "no data dir", r3);
        r3 = com.google.android.gms.internal.auth.zzdh.zzc();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzdh zza(Context context) {
        zzdh zzdhVar;
        StrictMode.ThreadPolicy allowThreadDiskReads;
        zzdh zzc;
        zzdh zzc2;
        synchronized (zzcp.class) {
            zzdhVar = zza;
            if (zzdhVar == null) {
                String str = Build.TYPE;
                String str2 = Build.TAGS;
                try {
                    if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                        zzc2 = zzdh.zzc();
                        zzdhVar = zzc2;
                        zza = zzdhVar;
                    }
                    StrictMode.allowThreadDiskWrites();
                    File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                    if (file.exists()) {
                        zzc = zzdh.zzd(file);
                    } else {
                        zzc = zzdh.zzc();
                    }
                    if (zzc.zzb()) {
                        File file2 = (File) zzc.zza();
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                            try {
                                h hVar = new h();
                                HashMap hashMap = new HashMap();
                                while (true) {
                                    String readLine = bufferedReader.readLine();
                                    if (readLine == null) {
                                        break;
                                    }
                                    String[] split = readLine.split(" ", 3);
                                    if (split.length != 3) {
                                        Log.e("HermeticFileOverrides", "Invalid: " + readLine);
                                    } else {
                                        String str3 = new String(split[0]);
                                        String decode = Uri.decode(new String(split[1]));
                                        String str4 = (String) hashMap.get(split[2]);
                                        if (str4 == null) {
                                            String str5 = new String(split[2]);
                                            str4 = Uri.decode(str5);
                                            if (str4.length() < 1024 || str4 == str5) {
                                                hashMap.put(str5, str4);
                                            }
                                        }
                                        if (!hVar.containsKey(str3)) {
                                            hVar.put(str3, new h());
                                        }
                                        ((h) hVar.getOrDefault(str3, null)).put(decode, str4);
                                    }
                                }
                                Log.w("HermeticFileOverrides", "Parsed " + file2.toString() + " for Android package " + context.getPackageName());
                                zzci zzciVar = new zzci(hVar);
                                bufferedReader.close();
                                zzc2 = zzdh.zzd(zzciVar);
                            } catch (Throwable th2) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th3) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                    } catch (Exception unused) {
                                    }
                                }
                                throw th2;
                            }
                        } catch (IOException e10) {
                            throw new RuntimeException(e10);
                        }
                    } else {
                        zzc2 = zzdh.zzc();
                    }
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                    zzdhVar = zzc2;
                    zza = zzdhVar;
                } catch (Throwable th4) {
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                    throw th4;
                }
                if (zzcc.zzb() && !context.isDeviceProtectedStorage()) {
                    context = context.createDeviceProtectedStorageContext();
                }
                allowThreadDiskReads = StrictMode.allowThreadDiskReads();
            }
        }
        return zzdhVar;
    }
}
