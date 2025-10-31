package com.google.android.recaptcha.internal;

import com.facebook.stetho.websocket.CloseCodes;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zznr {
    private static final ThreadLocal zza;

    static {
        zzmy zzi = zzmz.zzi();
        zzi.zze(-62135596800L);
        zzi.zzd(0);
        zzmy zzi2 = zzmz.zzi();
        zzi2.zze(253402300799L);
        zzi2.zzd(999999999);
        zzmy zzi3 = zzmz.zzi();
        zzi3.zze(0L);
        zzi3.zzd(0);
        zza = new zznq();
        zzd("now");
        zzd("getEpochSecond");
        zzd("getNano");
    }

    public static zzmz zza(zzmz zzmzVar) {
        long zzg = zzmzVar.zzg();
        boolean zze = zze(zzg);
        int zzf = zzmzVar.zzf();
        if (zze && zzf >= 0 && zzf < 1000000000) {
            return zzmzVar;
        }
        throw new IllegalArgumentException(String.format("Timestamp is not valid. See proto definition for valid values. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. Nanos (%s) must be in range [0, +999,999,999].", Long.valueOf(zzg), Integer.valueOf(zzf)));
    }

    public static zzmz zzb(long j10) {
        long j11 = j10 / 1000;
        if (zze(j11)) {
            int i10 = (int) ((j10 % 1000) * 1000000);
            if (i10 <= -1000000000 || i10 >= 1000000000) {
                j11 = zzic.zza(j11, i10 / 1000000000);
                i10 %= 1000000000;
            }
            if (i10 < 0) {
                i10 += 1000000000;
                j11 = zzic.zzb(j11, 1L);
            }
            zzmy zzi = zzmz.zzi();
            zzi.zze(j11);
            zzi.zzd(i10);
            zzmz zzmzVar = (zzmz) zzi.zzj();
            zza(zzmzVar);
            return zzmzVar;
        }
        throw new IllegalArgumentException(String.format("Timestamp is not valid. Input seconds is too large. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. ", Long.valueOf(j11)));
    }

    public static String zzc(zzmz zzmzVar) {
        String format;
        zza(zzmzVar);
        long zzg = zzmzVar.zzg();
        int zzf = zzmzVar.zzf();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((SimpleDateFormat) zza.get()).format(new Date(zzg * 1000)));
        if (zzf != 0) {
            sb2.append(".");
            if (zzf % 1000000 == 0) {
                format = String.format(Locale.ENGLISH, "%1$03d", Integer.valueOf(zzf / 1000000));
            } else if (zzf % CloseCodes.NORMAL_CLOSURE == 0) {
                format = String.format(Locale.ENGLISH, "%1$06d", Integer.valueOf(zzf / CloseCodes.NORMAL_CLOSURE));
            } else {
                format = String.format(Locale.ENGLISH, "%1$09d", Integer.valueOf(zzf));
            }
            sb2.append(format);
        }
        sb2.append("Z");
        return sb2.toString();
    }

    private static Method zzd(String str) {
        try {
            return Class.forName("java.time.Instant").getMethod(str, new Class[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean zze(long j10) {
        if (j10 >= -62135596800L && j10 <= 253402300799L) {
            return true;
        }
        return false;
    }
}
