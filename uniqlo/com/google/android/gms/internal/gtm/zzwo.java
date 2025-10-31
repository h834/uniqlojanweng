package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zzwo<T> implements zzwx<T> {
    private final zzwk zza;
    private final zzxo<?, ?> zzb;
    private final boolean zzc;
    private final zzuk<?> zzd;

    private zzwo(zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwk zzwkVar) {
        this.zzb = zzxoVar;
        this.zzc = zzukVar.zzi(zzwkVar);
        this.zzd = zzukVar;
        this.zza = zzwkVar;
    }

    public static <T> zzwo<T> zzc(zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwk zzwkVar) {
        return new zzwo<>(zzxoVar, zzukVar, zzwkVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zza(T t7) {
        zzxo<?, ?> zzxoVar = this.zzb;
        int zzb = zzxoVar.zzb(zzxoVar.zzd(t7));
        if (this.zzc) {
            return zzb + this.zzd.zzb(t7).zzb();
        }
        return zzb;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zzb(T t7) {
        int hashCode = this.zzb.zzd(t7).hashCode();
        if (this.zzc) {
            return (hashCode * 53) + this.zzd.zzb(t7).zza.hashCode();
        }
        return hashCode;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final T zze() {
        return (T) this.zza.zzao().zzD();
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzf(T t7) {
        this.zzb.zzm(t7);
        this.zzd.zzf(t7);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzg(T t7, T t10) {
        zzwz.zzF(this.zzb, t7, t10);
        if (this.zzc) {
            zzwz.zzE(this.zzd, t7, t10);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzh(T t7, zzww zzwwVar, zzuj zzujVar) {
        boolean zzT;
        zzxo<?, ?> zzxoVar = this.zzb;
        zzuk<?> zzukVar = this.zzd;
        Object zzc = zzxoVar.zzc(t7);
        zzuo<?> zzc2 = zzukVar.zzc(t7);
        while (zzwwVar.zzc() != Integer.MAX_VALUE) {
            try {
                int zzd = zzwwVar.zzd();
                if (zzd != 11) {
                    if ((zzd & 7) == 2) {
                        Object zzd2 = zzukVar.zzd(zzujVar, this.zza, zzd >>> 3);
                        if (zzd2 != null) {
                            zzukVar.zzg(zzwwVar, zzd2, zzujVar, zzc2);
                        } else {
                            zzT = zzxoVar.zzp(zzc, zzwwVar);
                        }
                    } else {
                        zzT = zzwwVar.zzT();
                    }
                    if (!zzT) {
                        return;
                    }
                } else {
                    Object obj = null;
                    int i10 = 0;
                    zztd zztdVar = null;
                    while (zzwwVar.zzc() != Integer.MAX_VALUE) {
                        int zzd3 = zzwwVar.zzd();
                        if (zzd3 == 16) {
                            i10 = zzwwVar.zzj();
                            obj = zzukVar.zzd(zzujVar, this.zza, i10);
                        } else if (zzd3 == 26) {
                            if (obj != null) {
                                zzukVar.zzg(zzwwVar, obj, zzujVar, zzc2);
                            } else {
                                zztdVar = zzwwVar.zzq();
                            }
                        } else if (!zzwwVar.zzT()) {
                            break;
                        }
                    }
                    if (zzwwVar.zzd() == 12) {
                        if (zztdVar != null) {
                            if (obj != null) {
                                zzukVar.zzh(zztdVar, obj, zzujVar, zzc2);
                            } else {
                                zzxoVar.zzk(zzc, i10, zztdVar);
                            }
                        }
                    } else {
                        throw zzvk.zzb();
                    }
                }
            } finally {
                zzxoVar.zzn(t7, zzc);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bf A[EDGE_INSN: B:24:0x00bf->B:25:0x00bf BREAK  A[LOOP:1: B:10:0x0067->B:18:0x0067], SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzi(T t7, byte[] bArr, int i10, int i11, zzsl zzslVar) {
        zzuz zzuzVar = (zzuz) t7;
        zzxp zzxpVar = zzuzVar.zzc;
        if (zzxpVar == zzxp.zzc()) {
            zzxpVar = zzxp.zze();
            zzuzVar.zzc = zzxpVar;
        }
        zzuo<zzuw> zzU = ((zzuv) t7).zzU();
        Object obj = null;
        while (i10 < i11) {
            int zzj = zzsm.zzj(bArr, i10, zzslVar);
            int i12 = zzslVar.zza;
            if (i12 != 11) {
                if ((i12 & 7) == 2) {
                    Object zzd = this.zzd.zzd(zzslVar.zzd, this.zza, i12 >>> 3);
                    if (zzd != null) {
                        zzux zzuxVar = (zzux) zzd;
                        i10 = zzsm.zzd(zzwt.zza().zzb(zzuxVar.zzc.getClass()), bArr, zzj, i11, zzslVar);
                        zzU.zzi(zzuxVar.zzd, zzslVar.zzc);
                    } else {
                        i10 = zzsm.zzi(i12, bArr, zzj, i11, zzxpVar, zzslVar);
                    }
                    obj = zzd;
                } else {
                    i10 = zzsm.zzn(i12, bArr, zzj, i11, zzslVar);
                }
            } else {
                int i13 = 0;
                zztd zztdVar = null;
                while (zzj < i11) {
                    zzj = zzsm.zzj(bArr, zzj, zzslVar);
                    int i14 = zzslVar.zza;
                    int i15 = i14 & 7;
                    int i16 = i14 >>> 3;
                    if (i16 != 2) {
                        if (i16 == 3) {
                            if (obj != null) {
                                zzux zzuxVar2 = (zzux) obj;
                                zzj = zzsm.zzd(zzwt.zza().zzb(zzuxVar2.zzc.getClass()), bArr, zzj, i11, zzslVar);
                                zzU.zzi(zzuxVar2.zzd, zzslVar.zzc);
                            } else if (i15 == 2) {
                                zzj = zzsm.zza(bArr, zzj, zzslVar);
                                zztdVar = (zztd) zzslVar.zzc;
                            }
                        }
                        if (i14 != 12) {
                            break;
                        } else {
                            zzj = zzsm.zzn(i14, bArr, zzj, i11, zzslVar);
                        }
                    } else if (i15 == 0) {
                        zzj = zzsm.zzj(bArr, zzj, zzslVar);
                        i13 = zzslVar.zza;
                        obj = this.zzd.zzd(zzslVar.zzd, this.zza, i13);
                    } else if (i14 != 12) {
                    }
                }
                if (zztdVar != null) {
                    zzxpVar.zzh((i13 << 3) | 2, zztdVar);
                }
                i10 = zzj;
            }
        }
        if (i10 == i11) {
        } else {
            throw zzvk.zzg();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzj(T t7, T t10) {
        if (!this.zzb.zzd(t7).equals(this.zzb.zzd(t10))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zzb(t7).equals(this.zzd.zzb(t10));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzk(T t7) {
        return this.zzd.zzb(t7).zzk();
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzn(T t7, zztp zztpVar) {
        Iterator<Map.Entry<?, Object>> zzf = this.zzd.zzb(t7).zzf();
        while (zzf.hasNext()) {
            Map.Entry<?, Object> next = zzf.next();
            zzun zzunVar = (zzun) next.getKey();
            if (zzunVar.zze() == zzyf.MESSAGE) {
                zzunVar.zzg();
                zzunVar.zzf();
                if (next instanceof zzvn) {
                    zztpVar.zzw(zzunVar.zza(), ((zzvn) next).zza().zzb());
                } else {
                    zztpVar.zzw(zzunVar.zza(), next.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        zzxo<?, ?> zzxoVar = this.zzb;
        zzxoVar.zzr(zzxoVar.zzd(t7), zztpVar);
    }
}
