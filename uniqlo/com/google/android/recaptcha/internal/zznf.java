package com.google.android.recaptcha.internal;

import sun.misc.Unsafe;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zznf extends zznh {
    public zznf(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.recaptcha.internal.zznh
    public final double zza(Object obj, long j10) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j10));
    }

    @Override // com.google.android.recaptcha.internal.zznh
    public final float zzb(Object obj, long j10) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j10));
    }

    @Override // com.google.android.recaptcha.internal.zznh
    public final void zzc(Object obj, long j10, boolean z10) {
        if (zzni.zzb) {
            zzni.zzD(obj, j10, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzni.zzE(obj, j10, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.recaptcha.internal.zznh
    public final void zzd(Object obj, long j10, byte b9) {
        if (zzni.zzb) {
            zzni.zzD(obj, j10, b9);
        } else {
            zzni.zzE(obj, j10, b9);
        }
    }

    @Override // com.google.android.recaptcha.internal.zznh
    public final void zze(Object obj, long j10, double d5) {
        this.zza.putLong(obj, j10, Double.doubleToLongBits(d5));
    }

    @Override // com.google.android.recaptcha.internal.zznh
    public final void zzf(Object obj, long j10, float f10) {
        this.zza.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.recaptcha.internal.zznh
    public final boolean zzg(Object obj, long j10) {
        if (zzni.zzb) {
            return zzni.zzt(obj, j10);
        }
        return zzni.zzu(obj, j10);
    }
}
