package com.google.android.recaptcha.internal;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
abstract class zznb {
    public abstract int zza(Object obj);

    public abstract int zzb(Object obj);

    public abstract Object zzc(Object obj);

    public abstract Object zzd(Object obj);

    public abstract Object zze(Object obj, Object obj2);

    public abstract Object zzf();

    public abstract Object zzg(Object obj);

    public abstract void zzh(Object obj, int i10, int i11);

    public abstract void zzi(Object obj, int i10, long j10);

    public abstract void zzj(Object obj, int i10, Object obj2);

    public abstract void zzk(Object obj, int i10, zziv zzivVar);

    public abstract void zzl(Object obj, int i10, long j10);

    public abstract void zzm(Object obj);

    public abstract void zzn(Object obj, Object obj2);

    public abstract void zzo(Object obj, Object obj2);

    public abstract void zzp(Object obj, zzno zznoVar);

    public abstract void zzq(Object obj, zzno zznoVar);

    public final boolean zzr(Object obj, zzmj zzmjVar) {
        int zzd = zzmjVar.zzd();
        int i10 = zzd >>> 3;
        int i11 = zzd & 7;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                zzh(obj, i10, zzmjVar.zzf());
                                return true;
                            }
                            throw zzlc.zza();
                        }
                        return false;
                    }
                    Object zzf = zzf();
                    int i12 = i10 << 3;
                    while (zzmjVar.zzc() != Integer.MAX_VALUE && zzr(zzf, zzmjVar)) {
                    }
                    if ((4 | i12) == zzmjVar.zzd()) {
                        zzg(zzf);
                        zzj(obj, i10, zzf);
                        return true;
                    }
                    throw zzlc.zzb();
                }
                zzk(obj, i10, zzmjVar.zzp());
                return true;
            }
            zzi(obj, i10, zzmjVar.zzk());
            return true;
        }
        zzl(obj, i10, zzmjVar.zzl());
        return true;
    }

    public abstract boolean zzs(zzmj zzmjVar);
}
