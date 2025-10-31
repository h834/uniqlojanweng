package com.google.android.recaptcha.internal;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zznp {
    static {
        zzjz zzi = zzka.zzi();
        zzi.zze(-315576000000L);
        zzi.zzd(-999999999);
        zzjz zzi2 = zzka.zzi();
        zzi2.zze(315576000000L);
        zzi2.zzd(999999999);
        zzjz zzi3 = zzka.zzi();
        zzi3.zze(0L);
        zzi3.zzd(0);
    }

    public static zzka zza(long j10) {
        int i10 = (int) (j10 % 1000000000);
        long j11 = j10 / 1000000000;
        if (i10 <= -1000000000 || i10 >= 1000000000) {
            j11 = zzic.zza(j11, i10 / 1000000000);
            i10 %= 1000000000;
        }
        if (j11 > 0 && i10 < 0) {
            i10 += 1000000000;
            j11--;
        }
        if (j11 < 0 && i10 > 0) {
            i10 -= 1000000000;
            j11++;
        }
        zzjz zzi = zzka.zzi();
        zzi.zze(j11);
        zzi.zzd(i10);
        zzka zzkaVar = (zzka) zzi.zzj();
        long zzg = zzkaVar.zzg();
        int zzf = zzkaVar.zzf();
        if (zzg >= -315576000000L && zzg <= 315576000000L && zzf >= -999999999 && zzf < 1000000000 && ((zzg >= 0 && zzf >= 0) || (zzg <= 0 && zzf <= 0))) {
            return zzkaVar;
        }
        throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(zzg), Integer.valueOf(zzf)));
    }
}
