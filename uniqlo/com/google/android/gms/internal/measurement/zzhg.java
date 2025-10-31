package com.google.android.gms.internal.measurement;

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
import wd.a;
import wd.i;
import wd.m;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class zzhg {

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
    /* loaded from: classes.dex */
    public static class zza {
        private static volatile i<zzhh> zza;

        private zza() {
        }

        public static i<zzhh> zza(Context context) {
            i<zzhh> zza2;
            i<zzhh> iVar = zza;
            if (iVar == null) {
                synchronized (zza.class) {
                    iVar = zza;
                    if (iVar == null) {
                        new zzhg();
                        if (!zzhk.zza(Build.TYPE, Build.TAGS)) {
                            zza2 = a.f34159a;
                        } else {
                            if (zzgs.zza() && !context.isDeviceProtectedStorage()) {
                                context = context.createDeviceProtectedStorageContext();
                            }
                            zza2 = zzhg.zza(context);
                        }
                        zza = zza2;
                        iVar = zza2;
                    }
                }
            }
            return iVar;
        }
    }

    private static zzhh zza(Context context, File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                h hVar = new h();
                HashMap hashMap = new HashMap();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        String[] split = readLine.split(" ", 3);
                        if (split.length != 3) {
                            Log.e("HermeticFileOverrides", "Invalid: " + readLine);
                        } else {
                            String zza2 = zza(split[0]);
                            String decode = Uri.decode(zza(split[1]));
                            String str = (String) hashMap.get(split[2]);
                            if (str == null) {
                                String zza3 = zza(split[2]);
                                str = Uri.decode(zza3);
                                if (str.length() < 1024 || str == zza3) {
                                    hashMap.put(zza3, str);
                                }
                            }
                            h hVar2 = (h) hVar.getOrDefault(zza2, null);
                            if (hVar2 == null) {
                                hVar2 = new h();
                                hVar.put(zza2, hVar2);
                            }
                            hVar2.put(decode, str);
                        }
                    } else {
                        Log.w("HermeticFileOverrides", "Parsed " + String.valueOf(file) + " for Android package " + context.getPackageName());
                        zzgy zzgyVar = new zzgy(hVar);
                        bufferedReader.close();
                        return zzgyVar;
                    }
                }
            } finally {
            }
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static i<File> zzb(Context context) {
        try {
            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
            if (file.exists()) {
                return new m(file);
            }
            return a.f34159a;
        } catch (RuntimeException e10) {
            Log.e("HermeticFileOverrides", "no data dir", e10);
            return a.f34159a;
        }
    }

    public static i<zzhh> zza(Context context) {
        i<zzhh> iVar;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            i<File> zzb = zzb(context);
            if (zzb.b()) {
                zzhh zza2 = zza(context, zzb.a());
                zza2.getClass();
                iVar = new m<>(zza2);
            } else {
                iVar = a.f34159a;
            }
            return iVar;
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    private static final String zza(String str) {
        return new String(str);
    }
}
