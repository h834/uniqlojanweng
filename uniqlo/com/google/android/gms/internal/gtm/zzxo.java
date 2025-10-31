package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
abstract class zzxo<T, B> {
    public abstract int zza(T t7);

    public abstract int zzb(T t7);

    public abstract B zzc(Object obj);

    public abstract T zzd(Object obj);

    public abstract T zze(T t7, T t10);

    public abstract B zzf();

    public abstract T zzg(B b9);

    public abstract void zzh(B b9, int i10, int i11);

    public abstract void zzi(B b9, int i10, long j10);

    public abstract void zzj(B b9, int i10, T t7);

    public abstract void zzk(B b9, int i10, zztd zztdVar);

    public abstract void zzl(B b9, int i10, long j10);

    public abstract void zzm(Object obj);

    public abstract void zzn(Object obj, B b9);

    public abstract void zzo(Object obj, T t7);

    public final boolean zzp(B b9, zzww zzwwVar) {
        int zzd = zzwwVar.zzd();
        int i10 = zzd >>> 3;
        int i11 = zzd & 7;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                zzh(b9, i10, zzwwVar.zzf());
                                return true;
                            }
                            throw zzvk.zza();
                        }
                        return false;
                    }
                    B zzf = zzf();
                    int i12 = 4 | (i10 << 3);
                    while (zzwwVar.zzc() != Integer.MAX_VALUE && zzp(zzf, zzwwVar)) {
                    }
                    if (i12 == zzwwVar.zzd()) {
                        zzg(zzf);
                        zzj(b9, i10, zzf);
                        return true;
                    }
                    throw zzvk.zzb();
                }
                zzk(b9, i10, zzwwVar.zzq());
                return true;
            }
            zzi(b9, i10, zzwwVar.zzk());
            return true;
        }
        zzl(b9, i10, zzwwVar.zzl());
        return true;
    }

    public abstract boolean zzq(zzww zzwwVar);

    public abstract void zzr(T t7, zztp zztpVar);

    public abstract void zzs(T t7, zztp zztpVar);
}
