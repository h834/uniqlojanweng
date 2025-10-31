package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.activity.b;
import com.google.android.gms.common.api.a;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzajd extends zzajb {
    private final InputStream zze;
    private final byte[] zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        if (r2[r0] >= 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final long zzaa() {
        long j10;
        long j11;
        long j12;
        int i10;
        int i11 = this.zzi;
        int i12 = this.zzg;
        if (i12 != i11) {
            byte[] bArr = this.zzf;
            int i13 = i11 + 1;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.zzi = i13;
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
                    this.zzi = i14;
                    return j10;
                }
                j10 = i10;
                this.zzi = i14;
                return j10;
            }
        }
        return zzm();
    }

    private final void zzab() {
        int i10 = this.zzg + this.zzh;
        this.zzg = i10;
        int i11 = this.zzk + i10;
        int i12 = this.zzl;
        if (i11 > i12) {
            int i13 = i11 - i12;
            this.zzh = i13;
            this.zzg = i10 - i13;
            return;
        }
        this.zzh = 0;
    }

    private final byte zzw() {
        if (this.zzi == this.zzg) {
            zzg(1);
        }
        byte[] bArr = this.zzf;
        int i10 = this.zzi;
        this.zzi = i10 + 1;
        return bArr[i10];
    }

    private final int zzx() {
        int i10 = this.zzi;
        if (this.zzg - i10 < 4) {
            zzg(4);
            i10 = this.zzi;
        }
        byte[] bArr = this.zzf;
        this.zzi = i10 + 4;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
    
        if (r2[r3] >= 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzy() {
        int i10;
        int i11 = this.zzi;
        int i12 = this.zzg;
        if (i12 != i11) {
            byte[] bArr = this.zzf;
            int i13 = i11 + 1;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.zzi = i13;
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
                this.zzi = i14;
                return i10;
            }
        }
        return (int) zzm();
    }

    private final long zzz() {
        int i10 = this.zzi;
        if (this.zzg - i10 < 8) {
            zzg(8);
            i10 = this.zzi;
        }
        byte[] bArr = this.zzf;
        this.zzi = i10 + 8;
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final double zza() {
        return Double.longBitsToDouble(zzz());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final float zzb() {
        return Float.intBitsToFloat(zzx());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final int zzc() {
        return this.zzk + this.zzi;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final int zzd() {
        return zzy();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final int zze() {
        return zzx();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final int zzf() {
        return zzy();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final int zzg() {
        return zzx();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final int zzh() {
        return zzajb.zze(zzy());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final int zzi() {
        if (zzt()) {
            this.zzj = 0;
            return 0;
        }
        int zzy = zzy();
        this.zzj = zzy;
        if ((zzy >>> 3) != 0) {
            return zzy;
        }
        throw zzakf.zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final int zzj() {
        return zzy();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final long zzk() {
        return zzz();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final long zzl() {
        return zzaa();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final long zzm() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((zzw() & 128) == 0) {
                return j10;
            }
        }
        throw zzakf.zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final long zzn() {
        return zzz();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final long zzo() {
        return zzajb.zza(zzaa());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final long zzp() {
        return zzaa();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final zzaip zzq() {
        int zzy = zzy();
        int i10 = this.zzg;
        int i11 = this.zzi;
        if (zzy <= i10 - i11 && zzy > 0) {
            zzaip zza = zzaip.zza(this.zzf, i11, zzy);
            this.zzi += zzy;
            return zza;
        }
        if (zzy == 0) {
            return zzaip.zza;
        }
        if (zzy >= 0) {
            byte[] zzj = zzj(zzy);
            if (zzj != null) {
                return zzaip.zza(zzj);
            }
            int i12 = this.zzi;
            int i13 = this.zzg;
            int i14 = i13 - i12;
            this.zzk += i13;
            this.zzi = 0;
            this.zzg = 0;
            List<byte[]> zzf = zzf(zzy - i14);
            byte[] bArr = new byte[zzy];
            System.arraycopy(this.zzf, i12, bArr, 0, i14);
            for (byte[] bArr2 : zzf) {
                System.arraycopy(bArr2, 0, bArr, i14, bArr2.length);
                i14 += bArr2.length;
            }
            return zzaip.zzb(bArr);
        }
        throw zzakf.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final String zzr() {
        int zzy = zzy();
        if (zzy > 0) {
            int i10 = this.zzg;
            int i11 = this.zzi;
            if (zzy <= i10 - i11) {
                String str = new String(this.zzf, i11, zzy, zzakb.zza);
                this.zzi += zzy;
                return str;
            }
        }
        if (zzy == 0) {
            return "";
        }
        if (zzy >= 0) {
            if (zzy <= this.zzg) {
                zzg(zzy);
                String str2 = new String(this.zzf, this.zzi, zzy, zzakb.zza);
                this.zzi += zzy;
                return str2;
            }
            return new String(zza(zzy, false), zzakb.zza);
        }
        throw zzakf.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final String zzs() {
        byte[] zza;
        int zzy = zzy();
        int i10 = this.zzi;
        int i11 = this.zzg;
        if (zzy <= i11 - i10 && zzy > 0) {
            zza = this.zzf;
            this.zzi = i10 + zzy;
        } else {
            if (zzy == 0) {
                return "";
            }
            if (zzy >= 0) {
                i10 = 0;
                if (zzy <= i11) {
                    zzg(zzy);
                    zza = this.zzf;
                    this.zzi = zzy;
                } else {
                    zza = zza(zzy, false);
                }
            } else {
                throw zzakf.zzf();
            }
        }
        return zzamt.zzb(zza, i10, zzy);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final boolean zzt() {
        if (this.zzi == this.zzg && !zzi(1)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final boolean zzu() {
        if (zzaa() != 0) {
            return true;
        }
        return false;
    }

    private zzajd(InputStream inputStream, int i10) {
        super();
        this.zzl = a.e.API_PRIORITY_OTHER;
        zzakb.zza(inputStream, "input");
        this.zze = inputStream;
        this.zzf = new byte[4096];
        this.zzg = 0;
        this.zzi = 0;
        this.zzk = 0;
    }

    private static int zza(InputStream inputStream) {
        try {
            return inputStream.available();
        } catch (zzakf e10) {
            e10.zzk();
            throw e10;
        }
    }

    private final List<byte[]> zzf(int i10) {
        ArrayList arrayList = new ArrayList();
        while (i10 > 0) {
            int min = Math.min(i10, 4096);
            byte[] bArr = new byte[min];
            int i11 = 0;
            while (i11 < min) {
                int read = this.zze.read(bArr, i11, min - i11);
                if (read != -1) {
                    this.zzk += read;
                    i11 += read;
                } else {
                    throw zzakf.zzj();
                }
            }
            i10 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private final void zzg(int i10) {
        if (zzi(i10)) {
            return;
        }
        if (i10 > (this.zzc - this.zzk) - this.zzi) {
            throw zzakf.zzi();
        }
        throw zzakf.zzj();
    }

    private final void zzh(int i10) {
        int i11 = this.zzg;
        int i12 = this.zzi;
        if (i10 <= i11 - i12 && i10 >= 0) {
            this.zzi = i12 + i10;
            return;
        }
        if (i10 >= 0) {
            int i13 = this.zzk;
            int i14 = i13 + i12 + i10;
            int i15 = this.zzl;
            if (i14 <= i15) {
                this.zzk = i13 + i12;
                int i16 = i11 - i12;
                this.zzg = 0;
                this.zzi = 0;
                while (i16 < i10) {
                    try {
                        long j10 = i10 - i16;
                        long zza = zza(this.zze, j10);
                        if (zza >= 0 && zza <= j10) {
                            if (zza == 0) {
                                break;
                            } else {
                                i16 += (int) zza;
                            }
                        } else {
                            throw new IllegalStateException(String.valueOf(this.zze.getClass()) + "#skip returned invalid result: " + zza + "\nThe InputStream implementation is buggy.");
                        }
                    } finally {
                        this.zzk += i16;
                        zzab();
                    }
                }
                if (i16 >= i10) {
                    return;
                }
                int i17 = this.zzg;
                int i18 = i17 - this.zzi;
                this.zzi = i17;
                zzg(1);
                while (true) {
                    int i19 = i10 - i18;
                    int i20 = this.zzg;
                    if (i19 > i20) {
                        i18 += i20;
                        this.zzi = i20;
                        zzg(1);
                    } else {
                        this.zzi = i19;
                        return;
                    }
                }
            } else {
                zzh((i15 - i13) - i12);
                throw zzakf.zzj();
            }
        } else {
            throw zzakf.zzf();
        }
    }

    private final byte[] zzj(int i10) {
        if (i10 == 0) {
            return zzakb.zzb;
        }
        if (i10 >= 0) {
            int i11 = this.zzk;
            int i12 = this.zzi;
            int i13 = i11 + i12 + i10;
            if (i13 - this.zzc <= 0) {
                int i14 = this.zzl;
                if (i13 <= i14) {
                    int i15 = this.zzg - i12;
                    int i16 = i10 - i15;
                    if (i16 >= 4096 && i16 > zza(this.zze)) {
                        return null;
                    }
                    byte[] bArr = new byte[i10];
                    System.arraycopy(this.zzf, this.zzi, bArr, 0, i15);
                    this.zzk += this.zzg;
                    this.zzi = 0;
                    this.zzg = 0;
                    while (i15 < i10) {
                        int zza = zza(this.zze, bArr, i15, i10 - i15);
                        if (zza != -1) {
                            this.zzk += zza;
                            i15 += zza;
                        } else {
                            throw zzakf.zzj();
                        }
                    }
                    return bArr;
                }
                zzh((i14 - i11) - i12);
                throw zzakf.zzj();
            }
            throw zzakf.zzi();
        }
        throw zzakf.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final void zzb(int i10) {
        if (this.zzj != i10) {
            throw zzakf.zzb();
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final void zzc(int i10) {
        this.zzl = i10;
        zzab();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final boolean zzd(int i10) {
        int i11 = i10 & 7;
        int i12 = 0;
        if (i11 == 0) {
            if (this.zzg - this.zzi >= 10) {
                while (i12 < 10) {
                    byte[] bArr = this.zzf;
                    int i13 = this.zzi;
                    this.zzi = i13 + 1;
                    if (bArr[i13] < 0) {
                        i12++;
                    }
                }
                throw zzakf.zze();
            }
            while (i12 < 10) {
                if (zzw() < 0) {
                    i12++;
                }
            }
            throw zzakf.zze();
            return true;
        }
        if (i11 == 1) {
            zzh(8);
            return true;
        }
        if (i11 == 2) {
            zzh(zzy());
            return true;
        }
        if (i11 == 3) {
            zzv();
            zzb(((i10 >>> 3) << 3) | 4);
            return true;
        }
        if (i11 == 4) {
            return false;
        }
        if (i11 == 5) {
            zzh(4);
            return true;
        }
        throw zzakf.zza();
    }

    private final boolean zzi(int i10) {
        do {
            int i11 = this.zzi;
            int i12 = i11 + i10;
            int i13 = this.zzg;
            if (i12 > i13) {
                int i14 = this.zzc;
                int i15 = this.zzk;
                if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.zzl) {
                    return false;
                }
                if (i11 > 0) {
                    if (i13 > i11) {
                        byte[] bArr = this.zzf;
                        System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                    }
                    this.zzk += i11;
                    this.zzg -= i11;
                    this.zzi = 0;
                }
                InputStream inputStream = this.zze;
                byte[] bArr2 = this.zzf;
                int i16 = this.zzg;
                int zza = zza(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.zzc - this.zzk) - i16));
                if (zza == 0 || zza < -1 || zza > this.zzf.length) {
                    throw new IllegalStateException(String.valueOf(this.zze.getClass()) + "#read(byte[]) returned invalid result: " + zza + "\nThe InputStream implementation is buggy.");
                }
                if (zza <= 0) {
                    return false;
                }
                this.zzg += zza;
                zzab();
            } else {
                throw new IllegalStateException(b.c("refillBuffer() called when ", i10, " bytes were already available in buffer"));
            }
        } while (this.zzg < i10);
        return true;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajb
    public final int zza(int i10) {
        if (i10 >= 0) {
            int i11 = this.zzk + this.zzi + i10;
            if (i11 >= 0) {
                int i12 = this.zzl;
                if (i11 <= i12) {
                    this.zzl = i11;
                    zzab();
                    return i12;
                }
                throw zzakf.zzj();
            }
            throw zzakf.zzg();
        }
        throw zzakf.zzf();
    }

    private static int zza(InputStream inputStream, byte[] bArr, int i10, int i11) {
        try {
            return inputStream.read(bArr, i10, i11);
        } catch (zzakf e10) {
            e10.zzk();
            throw e10;
        }
    }

    private static long zza(InputStream inputStream, long j10) {
        try {
            return inputStream.skip(j10);
        } catch (zzakf e10) {
            e10.zzk();
            throw e10;
        }
    }

    private final byte[] zza(int i10, boolean z10) {
        byte[] zzj = zzj(i10);
        if (zzj != null) {
            return zzj;
        }
        int i11 = this.zzi;
        int i12 = this.zzg;
        int i13 = i12 - i11;
        this.zzk += i12;
        this.zzi = 0;
        this.zzg = 0;
        List<byte[]> zzf = zzf(i10 - i13);
        byte[] bArr = new byte[i10];
        System.arraycopy(this.zzf, i11, bArr, 0, i13);
        for (byte[] bArr2 : zzf) {
            System.arraycopy(bArr2, 0, bArr, i13, bArr2.length);
            i13 += bArr2.length;
        }
        return bArr;
    }
}
