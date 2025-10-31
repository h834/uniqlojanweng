package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.2 */
/* loaded from: classes.dex */
abstract class zzmk<T, B> {
    private static volatile int zza = 100;

    public abstract int zza(T t7);

    public abstract B zza();

    public abstract T zza(T t7, T t10);

    public abstract void zza(B b9, int i10, int i11);

    public abstract void zza(B b9, int i10, long j10);

    public abstract void zza(B b9, int i10, zzik zzikVar);

    public abstract void zza(B b9, int i10, T t7);

    public abstract void zza(T t7, zznb zznbVar);

    public abstract boolean zza(zzlr zzlrVar);

    public final boolean zza(B b9, zzlr zzlrVar, int i10) {
        int zzd = zzlrVar.zzd();
        int i11 = zzd >>> 3;
        int i12 = zzd & 7;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            if (i12 == 5) {
                                zza((zzmk<T, B>) b9, i11, zzlrVar.zzf());
                                return true;
                            }
                            throw zzkb.zza();
                        }
                        return false;
                    }
                    B zza2 = zza();
                    int i13 = 4 | (i11 << 3);
                    int i14 = i10 + 1;
                    if (i14 >= zza) {
                        throw zzkb.zzh();
                    }
                    while (zzlrVar.zzc() != Integer.MAX_VALUE && zza((zzmk<T, B>) zza2, zzlrVar, i14)) {
                    }
                    if (i13 == zzlrVar.zzd()) {
                        zza((zzmk<T, B>) b9, i11, (int) zze(zza2));
                        return true;
                    }
                    throw zzkb.zzb();
                }
                zza((zzmk<T, B>) b9, i11, zzlrVar.zzp());
                return true;
            }
            zza((zzmk<T, B>) b9, i11, zzlrVar.zzk());
            return true;
        }
        zzb(b9, i11, zzlrVar.zzl());
        return true;
    }

    public abstract int zzb(T t7);

    public abstract void zzb(B b9, int i10, long j10);

    public abstract void zzb(T t7, zznb zznbVar);

    public abstract void zzb(Object obj, B b9);

    public abstract B zzc(Object obj);

    public abstract void zzc(Object obj, T t7);

    public abstract T zzd(Object obj);

    public abstract T zze(B b9);

    public abstract void zzf(Object obj);
}
