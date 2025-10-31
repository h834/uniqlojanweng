package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.api.a;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.2 */
/* loaded from: classes.dex */
public final class zziz extends zziw {
    private final byte[] zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    private final void zzaa() {
        int i10 = this.zze + this.zzf;
        this.zze = i10;
        int i11 = i10 - this.zzh;
        int i12 = this.zzj;
        if (i11 > i12) {
            int i13 = i11 - i12;
            this.zzf = i13;
            this.zze = i10 - i13;
            return;
        }
        this.zzf = 0;
    }

    private final byte zzv() {
        int i10 = this.zzg;
        if (i10 != this.zze) {
            byte[] bArr = this.zzd;
            this.zzg = i10 + 1;
            return bArr[i10];
        }
        throw zzkb.zzi();
    }

    private final int zzw() {
        int i10 = this.zzg;
        if (this.zze - i10 >= 4) {
            byte[] bArr = this.zzd;
            this.zzg = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }
        throw zzkb.zzi();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
    
        if (r2[r3] >= 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzx() {
        int i10;
        int i11 = this.zzg;
        int i12 = this.zze;
        if (i12 != i11) {
            byte[] bArr = this.zzd;
            int i13 = i11 + 1;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.zzg = i13;
                return b9;
            }
            if (i12 - i13 >= 9) {
                int i14 = i13 + 1;
                int i15 = b9 ^ (bArr[i13] << 7);
                if (i15 < 0) {
                    i10 = i15 ^ (-128);
                } else {
                    int i16 = i14 + 1;
                    int i17 = i15 ^ (bArr[i14] << 14);
                    if (i17 >= 0) {
                        i10 = i17 ^ 16256;
                    } else {
                        i14 = i16 + 1;
                        int i18 = i17 ^ (bArr[i16] << 21);
                        if (i18 < 0) {
                            i10 = i18 ^ (-2080896);
                        } else {
                            i16 = i14 + 1;
                            byte b10 = bArr[i14];
                            i10 = (i18 ^ (b10 << 28)) ^ 266354560;
                            if (b10 < 0) {
                                i14 = i16 + 1;
                                if (bArr[i16] < 0) {
                                    i16 = i14 + 1;
                                    if (bArr[i14] < 0) {
                                        i14 = i16 + 1;
                                        if (bArr[i16] < 0) {
                                            i16 = i14 + 1;
                                            if (bArr[i14] < 0) {
                                                i14 = i16 + 1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i14 = i16;
                }
                this.zzg = i14;
                return i10;
            }
        }
        return (int) zzm();
    }

    private final long zzy() {
        int i10 = this.zzg;
        if (this.zze - i10 >= 8) {
            byte[] bArr = this.zzd;
            this.zzg = i10 + 8;
            return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
        }
        throw zzkb.zzi();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        if (r2[r0] >= 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final long zzz() {
        long j10;
        long j11;
        long j12;
        int i10;
        int i11 = this.zzg;
        int i12 = this.zze;
        if (i12 != i11) {
            byte[] bArr = this.zzd;
            int i13 = i11 + 1;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.zzg = i13;
                return b9;
            }
            if (i12 - i13 >= 9) {
                int i14 = i13 + 1;
                int i15 = b9 ^ (bArr[i13] << 7);
                if (i15 < 0) {
                    i10 = i15 ^ (-128);
                } else {
                    int i16 = i14 + 1;
                    int i17 = i15 ^ (bArr[i14] << 14);
                    if (i17 >= 0) {
                        i14 = i16;
                        j10 = i17 ^ 16256;
                    } else {
                        i14 = i16 + 1;
                        int i18 = i17 ^ (bArr[i16] << 21);
                        if (i18 < 0) {
                            i10 = i18 ^ (-2080896);
                        } else {
                            long j13 = i18;
                            int i19 = i14 + 1;
                            long j14 = j13 ^ (bArr[i14] << 28);
                            if (j14 >= 0) {
                                j12 = 266354560;
                            } else {
                                i14 = i19 + 1;
                                long j15 = j14 ^ (bArr[i19] << 35);
                                if (j15 < 0) {
                                    j11 = -34093383808L;
                                } else {
                                    i19 = i14 + 1;
                                    j14 = j15 ^ (bArr[i14] << 42);
                                    if (j14 >= 0) {
                                        j12 = 4363953127296L;
                                    } else {
                                        i14 = i19 + 1;
                                        j15 = j14 ^ (bArr[i19] << 49);
                                        if (j15 < 0) {
                                            j11 = -558586000294016L;
                                        } else {
                                            int i20 = i14 + 1;
                                            long j16 = (j15 ^ (bArr[i14] << 56)) ^ 71499008037633920L;
                                            if (j16 < 0) {
                                                i14 = i20 + 1;
                                            } else {
                                                i14 = i20;
                                            }
                                            j10 = j16;
                                        }
                                    }
                                }
                                j10 = j15 ^ j11;
                            }
                            j10 = j14 ^ j12;
                            i14 = i19;
                        }
                    }
                    this.zzg = i14;
                    return j10;
                }
                j10 = i10;
                this.zzg = i14;
                return j10;
            }
        }
        return zzm();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final double zza() {
        return Double.longBitsToDouble(zzy());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final float zzb() {
        return Float.intBitsToFloat(zzw());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzc() {
        return this.zzg - this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzd() {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zze() {
        return zzw();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzf() {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzg() {
        return zzw();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzh() {
        return zziw.zza(zzx());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzi() {
        if (zzt()) {
            this.zzi = 0;
            return 0;
        }
        int zzx = zzx();
        this.zzi = zzx;
        if ((zzx >>> 3) != 0) {
            return zzx;
        }
        throw zzkb.zzc();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzj() {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzk() {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzl() {
        return zzz();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzm() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((zzv() & 128) == 0) {
                return j10;
            }
        }
        throw zzkb.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzn() {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzo() {
        return zziw.zza(zzz());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzp() {
        return zzz();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final zzik zzq() {
        byte[] bArr;
        int zzx = zzx();
        if (zzx > 0) {
            int i10 = this.zze;
            int i11 = this.zzg;
            if (zzx <= i10 - i11) {
                zzik zza = zzik.zza(this.zzd, i11, zzx);
                this.zzg += zzx;
                return zza;
            }
        }
        if (zzx == 0) {
            return zzik.zza;
        }
        if (zzx > 0) {
            int i12 = this.zze;
            int i13 = this.zzg;
            if (zzx <= i12 - i13) {
                int i14 = zzx + i13;
                this.zzg = i14;
                bArr = Arrays.copyOfRange(this.zzd, i13, i14);
                return zzik.zzb(bArr);
            }
        }
        if (zzx <= 0) {
            if (zzx == 0) {
                bArr = zzjv.zzb;
                return zzik.zzb(bArr);
            }
            throw zzkb.zzf();
        }
        throw zzkb.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final String zzr() {
        int zzx = zzx();
        if (zzx > 0) {
            int i10 = this.zze;
            int i11 = this.zzg;
            if (zzx <= i10 - i11) {
                String str = new String(this.zzd, i11, zzx, zzjv.zza);
                this.zzg += zzx;
                return str;
            }
        }
        if (zzx == 0) {
            return "";
        }
        if (zzx < 0) {
            throw zzkb.zzf();
        }
        throw zzkb.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final String zzs() {
        int zzx = zzx();
        if (zzx > 0) {
            int i10 = this.zze;
            int i11 = this.zzg;
            if (zzx <= i10 - i11) {
                String zzb = zzmp.zzb(this.zzd, i11, zzx);
                this.zzg += zzx;
                return zzb;
            }
        }
        if (zzx == 0) {
            return "";
        }
        if (zzx <= 0) {
            throw zzkb.zzf();
        }
        throw zzkb.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final boolean zzt() {
        if (this.zzg == this.zze) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final boolean zzu() {
        if (zzz() != 0) {
            return true;
        }
        return false;
    }

    private zziz(byte[] bArr, int i10, int i11, boolean z10) {
        super();
        this.zzj = a.e.API_PRIORITY_OTHER;
        this.zzd = bArr;
        this.zze = i11 + i10;
        this.zzg = i10;
        this.zzh = i10;
    }

    private final void zzf(int i10) {
        if (i10 >= 0) {
            int i11 = this.zze;
            int i12 = this.zzg;
            if (i10 <= i11 - i12) {
                this.zzg = i12 + i10;
                return;
            }
        }
        if (i10 < 0) {
            throw zzkb.zzf();
        }
        throw zzkb.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzb(int i10) {
        if (i10 >= 0) {
            int zzc = i10 + zzc();
            if (zzc >= 0) {
                int i11 = this.zzj;
                if (zzc <= i11) {
                    this.zzj = zzc;
                    zzaa();
                    return i11;
                }
                throw zzkb.zzi();
            }
            throw zzkb.zzg();
        }
        throw zzkb.zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final void zzc(int i10) {
        if (this.zzi != i10) {
            throw zzkb.zzb();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final void zzd(int i10) {
        this.zzj = i10;
        zzaa();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final boolean zze(int i10) {
        boolean zze;
        int i11 = i10 & 7;
        int i12 = 0;
        if (i11 == 0) {
            if (this.zze - this.zzg >= 10) {
                while (i12 < 10) {
                    byte[] bArr = this.zzd;
                    int i13 = this.zzg;
                    this.zzg = i13 + 1;
                    if (bArr[i13] < 0) {
                        i12++;
                    }
                }
                throw zzkb.zze();
            }
            while (i12 < 10) {
                if (zzv() < 0) {
                    i12++;
                }
            }
            throw zzkb.zze();
            return true;
        }
        if (i11 == 1) {
            zzf(8);
            return true;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 == 5) {
                    zzf(4);
                    return true;
                }
                throw zzkb.zza();
            }
            do {
                int zzi = zzi();
                if (zzi == 0) {
                    break;
                }
                int i14 = this.zza;
                if (i14 < this.zzb) {
                    this.zza = i14 + 1;
                    zze = zze(zzi);
                    this.zza--;
                } else {
                    throw zzkb.zzh();
                }
            } while (zze);
            zzc(((i10 >>> 3) << 3) | 4);
            return true;
        }
        zzf(zzx());
        return true;
    }
}
