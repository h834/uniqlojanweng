package com.google.android.recaptcha.internal;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public abstract class zzhn {
    private static final char[] zza = "0123456789abcdef".toCharArray();
    public static final /* synthetic */ int zzb = 0;

    public final boolean equals(Object obj) {
        if (obj instanceof zzhn) {
            zzhn zzhnVar = (zzhn) obj;
            if (zzb() == zzhnVar.zzb() && zzc(zzhnVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (zzb() >= 32) {
            return zza();
        }
        byte[] zze = zze();
        int i10 = zze[0] & 255;
        for (int i11 = 1; i11 < zze.length; i11++) {
            i10 |= (zze[i11] & 255) << (i11 * 8);
        }
        return i10;
    }

    public final String toString() {
        byte[] zze = zze();
        int length = zze.length;
        StringBuilder sb2 = new StringBuilder(length + length);
        for (byte b9 : zze) {
            char[] cArr = zza;
            sb2.append(cArr[(b9 >> 4) & 15]);
            sb2.append(cArr[b9 & 15]);
        }
        return sb2.toString();
    }

    public abstract int zza();

    public abstract int zzb();

    public abstract boolean zzc(zzhn zzhnVar);

    public abstract byte[] zzd();

    public byte[] zze() {
        throw null;
    }
}
