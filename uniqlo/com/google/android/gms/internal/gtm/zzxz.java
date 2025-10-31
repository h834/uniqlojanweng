package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zzxz {
    public static /* bridge */ /* synthetic */ void zza(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i10) {
        if (!zze(b10)) {
            if ((((b10 + 112) + (b9 << 28)) >> 30) == 0 && !zze(b11) && !zze(b12)) {
                int i11 = ((b9 & 7) << 18) | ((b10 & 63) << 12) | ((b11 & 63) << 6) | (b12 & 63);
                cArr[i10] = (char) ((i11 >>> 10) + 55232);
                cArr[i10 + 1] = (char) ((i11 & 1023) + 56320);
                return;
            }
        }
        throw zzvk.zzd();
    }

    public static /* bridge */ /* synthetic */ void zzb(byte b9, byte b10, byte b11, char[] cArr, int i10) {
        if (!zze(b10)) {
            if (b9 == -32) {
                if (b10 >= -96) {
                    b9 = -32;
                }
            }
            if (b9 == -19) {
                if (b10 < -96) {
                    b9 = -19;
                }
            }
            if (!zze(b11)) {
                cArr[i10] = (char) (((b9 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                return;
            }
        }
        throw zzvk.zzd();
    }

    public static /* bridge */ /* synthetic */ void zzc(byte b9, byte b10, char[] cArr, int i10) {
        if (b9 >= -62 && !zze(b10)) {
            cArr[i10] = (char) (((b9 & 31) << 6) | (b10 & 63));
            return;
        }
        throw zzvk.zzd();
    }

    public static /* bridge */ /* synthetic */ boolean zzd(byte b9) {
        if (b9 >= 0) {
            return true;
        }
        return false;
    }

    private static boolean zze(byte b9) {
        if (b9 > -65) {
            return true;
        }
        return false;
    }
}
