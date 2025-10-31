package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
abstract class zzamo<T, B> {
    private static volatile int zza = 100;

    public abstract int zza(T t7);

    public abstract B zza();

    public abstract T zza(T t7, T t10);

    public abstract void zza(B b9, int i10, int i11);

    public abstract void zza(B b9, int i10, long j10);

    public abstract void zza(B b9, int i10, zzaip zzaipVar);

    public abstract void zza(B b9, int i10, T t7);

    public abstract void zza(T t7, zzanf zzanfVar);

    public abstract boolean zza(zzals zzalsVar);

    public final boolean zza(B b9, zzals zzalsVar, int i10) {
        int zzd = zzalsVar.zzd();
        int i11 = zzd >>> 3;
        int i12 = zzd & 7;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            if (i12 == 5) {
                                zza((zzamo<T, B>) b9, i11, zzalsVar.zzf());
                                return true;
                            }
                            throw zzakf.zza();
                        }
                        return false;
                    }
                    B zza2 = zza();
                    int i13 = 4 | (i11 << 3);
                    int i14 = i10 + 1;
                    if (i14 >= zza) {
                        throw zzakf.zzh();
                    }
                    while (zzalsVar.zzc() != Integer.MAX_VALUE && zza((zzamo<T, B>) zza2, zzalsVar, i14)) {
                    }
                    if (i13 == zzalsVar.zzd()) {
                        zza((zzamo<T, B>) b9, i11, (int) zze(zza2));
                        return true;
                    }
                    throw zzakf.zzb();
                }
                zza((zzamo<T, B>) b9, i11, zzalsVar.zzp());
                return true;
            }
            zza((zzamo<T, B>) b9, i11, zzalsVar.zzk());
            return true;
        }
        zzb(b9, i11, zzalsVar.zzl());
        return true;
    }

    public abstract int zzb(T t7);

    public abstract void zzb(B b9, int i10, long j10);

    public abstract void zzb(T t7, zzanf zzanfVar);

    public abstract void zzb(Object obj, B b9);

    public abstract B zzc(Object obj);

    public abstract void zzc(Object obj, T t7);

    public abstract T zzd(Object obj);

    public abstract T zze(B b9);

    public abstract void zzf(Object obj);
}
