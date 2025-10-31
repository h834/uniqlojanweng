package com.google.android.gms.internal.gtm;

import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzxp {
    private static final zzxp zza = new zzxp(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzxp(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zze = -1;
        this.zzb = i10;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z10;
    }

    public static zzxp zzc() {
        return zza;
    }

    public static zzxp zzd(zzxp zzxpVar, zzxp zzxpVar2) {
        int i10 = zzxpVar.zzb + zzxpVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzxpVar.zzc, i10);
        System.arraycopy(zzxpVar2.zzc, 0, copyOf, zzxpVar.zzb, zzxpVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzxpVar.zzd, i10);
        System.arraycopy(zzxpVar2.zzd, 0, copyOf2, zzxpVar.zzb, zzxpVar2.zzb);
        return new zzxp(i10, copyOf, copyOf2, true);
    }

    public static zzxp zze() {
        return new zzxp(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzxp)) {
            return false;
        }
        zzxp zzxpVar = (zzxp) obj;
        int i10 = this.zzb;
        if (i10 == zzxpVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzxpVar.zzc;
            int i11 = 0;
            while (true) {
                if (i11 < i10) {
                    if (iArr[i11] != iArr2[i11]) {
                        break;
                    }
                    i11++;
                } else {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzxpVar.zzd;
                    int i12 = this.zzb;
                    for (int i13 = 0; i13 < i12; i13++) {
                        if (objArr[i13].equals(objArr2[i13])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzb;
        int i11 = (i10 + 527) * 31;
        int[] iArr = this.zzc;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i11 + i13) * 31;
        Object[] objArr = this.zzd;
        int i16 = this.zzb;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return i15 + i12;
    }

    public final int zza() {
        int zzD;
        int zzE;
        int zzD2;
        int i10 = this.zze;
        if (i10 == -1) {
            int i11 = 0;
            for (int i12 = 0; i12 < this.zzb; i12++) {
                int i13 = this.zzc[i12];
                int i14 = i13 >>> 3;
                int i15 = i13 & 7;
                if (i15 != 0) {
                    if (i15 != 1) {
                        if (i15 != 2) {
                            if (i15 != 3) {
                                if (i15 == 5) {
                                    ((Integer) this.zzd[i12]).intValue();
                                    zzD2 = zzto.zzD(i14 << 3) + 4;
                                } else {
                                    throw new IllegalStateException(zzvk.zza());
                                }
                            } else {
                                int zzC = zzto.zzC(i14);
                                zzD = zzC + zzC;
                                zzE = ((zzxp) this.zzd[i12]).zza();
                            }
                        } else {
                            zztd zztdVar = (zztd) this.zzd[i12];
                            int zzD3 = zzto.zzD(i14 << 3);
                            int zzd = zztdVar.zzd();
                            i11 = zzto.zzD(zzd) + zzd + zzD3 + i11;
                        }
                    } else {
                        ((Long) this.zzd[i12]).longValue();
                        zzD2 = zzto.zzD(i14 << 3) + 8;
                    }
                    i11 = zzD2 + i11;
                } else {
                    long longValue = ((Long) this.zzd[i12]).longValue();
                    zzD = zzto.zzD(i14 << 3);
                    zzE = zzto.zzE(longValue);
                }
                i11 = zzE + zzD + i11;
            }
            this.zze = i11;
            return i11;
        }
        return i10;
    }

    public final int zzb() {
        int i10 = this.zze;
        if (i10 == -1) {
            int i11 = 0;
            for (int i12 = 0; i12 < this.zzb; i12++) {
                int i13 = this.zzc[i12];
                zztd zztdVar = (zztd) this.zzd[i12];
                int zzD = zzto.zzD(8);
                int zzd = zztdVar.zzd();
                i11 += zzto.zzD(zzd) + zzd + zzto.zzD(24) + zzto.zzD(i13 >>> 3) + zzto.zzD(16) + zzD + zzD;
            }
            this.zze = i11;
            return i11;
        }
        return i10;
    }

    public final void zzf() {
        this.zzf = false;
    }

    public final void zzg(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.zzb; i11++) {
            zzwm.zzb(sb2, i10, String.valueOf(this.zzc[i11] >>> 3), this.zzd[i11]);
        }
    }

    public final void zzh(int i10, Object obj) {
        int i11;
        if (this.zzf) {
            int i12 = this.zzb;
            int[] iArr = this.zzc;
            if (i12 == iArr.length) {
                if (i12 < 4) {
                    i11 = 8;
                } else {
                    i11 = i12 >> 1;
                }
                int i13 = i12 + i11;
                this.zzc = Arrays.copyOf(iArr, i13);
                this.zzd = Arrays.copyOf(this.zzd, i13);
            }
            int[] iArr2 = this.zzc;
            int i14 = this.zzb;
            iArr2[i14] = i10;
            this.zzd[i14] = obj;
            this.zzb = i14 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void zzi(zztp zztpVar) {
        for (int i10 = 0; i10 < this.zzb; i10++) {
            zztpVar.zzw(this.zzc[i10] >>> 3, this.zzd[i10]);
        }
    }

    public final void zzj(zztp zztpVar) {
        if (this.zzb != 0) {
            for (int i10 = 0; i10 < this.zzb; i10++) {
                int i11 = this.zzc[i10];
                Object obj = this.zzd[i10];
                int i12 = i11 >>> 3;
                int i13 = i11 & 7;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 != 3) {
                                if (i13 == 5) {
                                    zztpVar.zzk(i12, ((Integer) obj).intValue());
                                } else {
                                    throw new RuntimeException(zzvk.zza());
                                }
                            } else {
                                zztpVar.zzF(i12);
                                ((zzxp) obj).zzj(zztpVar);
                                zztpVar.zzh(i12);
                            }
                        } else {
                            zztpVar.zzd(i12, (zztd) obj);
                        }
                    } else {
                        zztpVar.zzm(i12, ((Long) obj).longValue());
                    }
                } else {
                    zztpVar.zzt(i12, ((Long) obj).longValue());
                }
            }
        }
    }

    private zzxp() {
        this(0, new int[8], new Object[8], true);
    }
}
