package com.google.android.recaptcha.internal;

import java.util.Arrays;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zznc {
    private static final zznc zza = new zznc(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zznc(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zze = -1;
        this.zzb = i10;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z10;
    }

    public static zznc zzc() {
        return zza;
    }

    public static zznc zze(zznc zzncVar, zznc zzncVar2) {
        int i10 = zzncVar.zzb + zzncVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzncVar.zzc, i10);
        System.arraycopy(zzncVar2.zzc, 0, copyOf, zzncVar.zzb, zzncVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzncVar.zzd, i10);
        System.arraycopy(zzncVar2.zzd, 0, copyOf2, zzncVar.zzb, zzncVar2.zzb);
        return new zznc(i10, copyOf, copyOf2, true);
    }

    public static zznc zzf() {
        return new zznc(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i10) {
        int[] iArr = this.zzc;
        if (i10 > iArr.length) {
            int i11 = this.zzb;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i10);
            this.zzd = Arrays.copyOf(this.zzd, i10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zznc)) {
            return false;
        }
        zznc zzncVar = (zznc) obj;
        int i10 = this.zzb;
        if (i10 == zzncVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzncVar.zzc;
            int i11 = 0;
            while (true) {
                if (i11 < i10) {
                    if (iArr[i11] != iArr2[i11]) {
                        break;
                    }
                    i11++;
                } else {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzncVar.zzd;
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
        int i11 = i10 + 527;
        int[] iArr = this.zzc;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = ((i11 * 31) + i13) * 31;
        Object[] objArr = this.zzd;
        int i16 = this.zzb;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return i15 + i12;
    }

    public final int zza() {
        int zzx;
        int zzy;
        int zzx2;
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
                                    zzx2 = zzjg.zzx(i14 << 3) + 4;
                                } else {
                                    throw new IllegalStateException(zzlc.zza());
                                }
                            } else {
                                int zzx3 = zzjg.zzx(i14 << 3);
                                zzx = zzx3 + zzx3;
                                zzy = ((zznc) this.zzd[i12]).zza();
                            }
                        } else {
                            int i16 = i14 << 3;
                            zziv zzivVar = (zziv) this.zzd[i12];
                            int zzx4 = zzjg.zzx(i16);
                            int zzd = zzivVar.zzd();
                            i11 = zzjg.zzx(zzd) + zzd + zzx4 + i11;
                        }
                    } else {
                        ((Long) this.zzd[i12]).longValue();
                        zzx2 = zzjg.zzx(i14 << 3) + 8;
                    }
                    i11 = zzx2 + i11;
                } else {
                    int i17 = i14 << 3;
                    long longValue = ((Long) this.zzd[i12]).longValue();
                    zzx = zzjg.zzx(i17);
                    zzy = zzjg.zzy(longValue);
                }
                i11 = zzy + zzx + i11;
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
                int i13 = this.zzc[i12] >>> 3;
                zziv zzivVar = (zziv) this.zzd[i12];
                int zzx = zzjg.zzx(8);
                int zzx2 = zzjg.zzx(i13) + zzjg.zzx(16);
                int zzx3 = zzjg.zzx(24);
                int zzd = zzivVar.zzd();
                i11 += zzx + zzx + zzx2 + zzjg.zzx(zzd) + zzd + zzx3;
            }
            this.zze = i11;
            return i11;
        }
        return i10;
    }

    public final zznc zzd(zznc zzncVar) {
        if (zzncVar.equals(zza)) {
            return this;
        }
        zzg();
        int i10 = this.zzb + zzncVar.zzb;
        zzm(i10);
        System.arraycopy(zzncVar.zzc, 0, this.zzc, this.zzb, zzncVar.zzb);
        System.arraycopy(zzncVar.zzd, 0, this.zzd, this.zzb, zzncVar.zzb);
        this.zzb = i10;
        return this;
    }

    public final void zzg() {
        if (this.zzf) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.zzb; i11++) {
            zzlz.zzb(sb2, i10, String.valueOf(this.zzc[i11] >>> 3), this.zzd[i11]);
        }
    }

    public final void zzj(int i10, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i11 = this.zzb;
        iArr[i11] = i10;
        this.zzd[i11] = obj;
        this.zzb = i11 + 1;
    }

    public final void zzk(zzno zznoVar) {
        for (int i10 = 0; i10 < this.zzb; i10++) {
            zznoVar.zzw(this.zzc[i10] >>> 3, this.zzd[i10]);
        }
    }

    public final void zzl(zzno zznoVar) {
        if (this.zzb != 0) {
            for (int i10 = 0; i10 < this.zzb; i10++) {
                int i11 = this.zzc[i10];
                Object obj = this.zzd[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            if (i12 != 3) {
                                if (i12 == 5) {
                                    zznoVar.zzk(i13, ((Integer) obj).intValue());
                                } else {
                                    throw new RuntimeException(zzlc.zza());
                                }
                            } else {
                                zznoVar.zzF(i13);
                                ((zznc) obj).zzl(zznoVar);
                                zznoVar.zzh(i13);
                            }
                        } else {
                            zznoVar.zzd(i13, (zziv) obj);
                        }
                    } else {
                        zznoVar.zzm(i13, ((Long) obj).longValue());
                    }
                } else {
                    zznoVar.zzt(i13, ((Long) obj).longValue());
                }
            }
        }
    }

    private zznc() {
        this(0, new int[8], new Object[8], true);
    }
}
