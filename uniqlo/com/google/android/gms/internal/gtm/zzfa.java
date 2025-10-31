package com.google.android.gms.internal.gtm;

import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import sa.e;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
@Deprecated
/* loaded from: classes.dex */
public final class zzfa {
    private static volatile e zza = new zzcu();

    @VisibleForTesting
    public static e zza() {
        return zza;
    }

    public static void zzb(String str, Object obj) {
        String str2;
        zzfb zza2 = zzfb.zza();
        if (zza2 != null) {
            zza2.zzK(str, obj);
        } else if (zzf(3)) {
            if (obj != null) {
                String str3 = (String) obj;
                StringBuilder sb2 = new StringBuilder(str.length() + 1 + str3.length());
                sb2.append(str);
                sb2.append(":");
                sb2.append(str3);
                str2 = sb2.toString();
            } else {
                str2 = str;
            }
            Log.e(zzeu.zzc.zzb(), str2);
        }
        e eVar = zza;
        if (eVar != null) {
            eVar.error(str);
        }
    }

    @VisibleForTesting
    public static void zzc(e eVar) {
        zza = eVar;
    }

    public static void zzd(String str) {
        zzfb zza2 = zzfb.zza();
        if (zza2 != null) {
            zza2.zzO(str);
        } else if (zzf(0)) {
            Log.v(zzeu.zzc.zzb(), str);
        }
        e eVar = zza;
        if (eVar != null) {
            eVar.verbose(str);
        }
    }

    public static void zze(String str) {
        zzfb zza2 = zzfb.zza();
        if (zza2 != null) {
            zza2.zzR(str);
        } else if (zzf(2)) {
            Log.w(zzeu.zzc.zzb(), str);
        }
        e eVar = zza;
        if (eVar != null) {
            eVar.warn(str);
        }
    }

    public static boolean zzf(int i10) {
        if (zza == null || zza.getLogLevel() > i10) {
            return false;
        }
        return true;
    }
}
