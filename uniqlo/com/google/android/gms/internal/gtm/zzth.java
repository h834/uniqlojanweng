package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.a;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzth extends zztj {
    private final InputStream zze;
    private final byte[] zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    public /* synthetic */ zzth(InputStream inputStream, int i10, zztg zztgVar) {
        super(null);
        this.zzl = a.e.API_PRIORITY_OTHER;
        zzvi.zzf(inputStream, "input");
        this.zze = inputStream;
        this.zzf = new byte[4096];
        this.zzg = 0;
        this.zzi = 0;
        this.zzk = 0;
    }

    private final List<byte[]> zzu(int i10) {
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
                    throw zzvk.zzj();
                }
            }
            i10 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private final void zzv() {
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

    private final void zzw(int i10) {
        if (!zzx(i10)) {
            if (i10 > (a.e.API_PRIORITY_OTHER - this.zzk) - this.zzi) {
                throw zzvk.zzi();
            }
            throw zzvk.zzj();
        }
    }

    private final boolean zzx(int i10) {
        int i11 = this.zzi;
        int i12 = this.zzg;
        if (i11 + i10 > i12) {
            int i13 = this.zzk;
            if (i10 > (a.e.API_PRIORITY_OTHER - i13) - i11 || i13 + i11 + i10 > this.zzl) {
                return false;
            }
            if (i11 > 0) {
                if (i12 > i11) {
                    byte[] bArr = this.zzf;
                    System.arraycopy(bArr, i11, bArr, 0, i12 - i11);
                }
                i13 = this.zzk + i11;
                this.zzk = i13;
                i12 = this.zzg - i11;
                this.zzg = i12;
                this.zzi = 0;
            }
            try {
                int read = this.zze.read(this.zzf, i12, Math.min(4096 - i12, (a.e.API_PRIORITY_OTHER - i13) - i12));
                if (read != 0 && read >= -1 && read <= 4096) {
                    if (read <= 0) {
                        return false;
                    }
                    this.zzg += read;
                    zzv();
                    if (this.zzg >= i10) {
                        return true;
                    }
                    return zzx(i10);
                }
                String valueOf = String.valueOf(this.zze.getClass());
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 91);
                sb2.append(valueOf);
                sb2.append("#read(byte[]) returned invalid result: ");
                sb2.append(read);
                sb2.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb2.toString());
            } catch (zzvk e10) {
                e10.zzk();
                throw e10;
            }
        }
        StringBuilder sb3 = new StringBuilder(77);
        sb3.append("refillBuffer() called when ");
        sb3.append(i10);
        sb3.append(" bytes were already available in buffer");
        throw new IllegalStateException(sb3.toString());
    }

    private final byte[] zzy(int i10, boolean z10) {
        byte[] zzz = zzz(i10);
        if (zzz != null) {
            return zzz;
        }
        int i11 = this.zzi;
        int i12 = this.zzg;
        int i13 = i12 - i11;
        this.zzk += i12;
        this.zzi = 0;
        this.zzg = 0;
        List<byte[]> zzu = zzu(i10 - i13);
        byte[] bArr = new byte[i10];
        System.arraycopy(this.zzf, i11, bArr, 0, i13);
        for (byte[] bArr2 : zzu) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i13, length);
            i13 += length;
        }
        return bArr;
    }

    private final byte[] zzz(int i10) {
        if (i10 == 0) {
            return zzvi.zzc;
        }
        if (i10 >= 0) {
            int i11 = this.zzk;
            int i12 = this.zzi;
            int i13 = i11 + i12 + i10;
            if ((-2147483647) + i13 <= 0) {
                int i14 = this.zzl;
                if (i13 <= i14) {
                    int i15 = this.zzg - i12;
                    int i16 = i10 - i15;
                    if (i16 >= 4096) {
                        try {
                            if (i16 > this.zze.available()) {
                                return null;
                            }
                        } catch (zzvk e10) {
                            e10.zzk();
                            throw e10;
                        }
                    }
                    byte[] bArr = new byte[i10];
                    System.arraycopy(this.zzf, this.zzi, bArr, 0, i15);
                    this.zzk += this.zzg;
                    this.zzi = 0;
                    this.zzg = 0;
                    while (i15 < i10) {
                        try {
                            int read = this.zze.read(bArr, i15, i10 - i15);
                            if (read != -1) {
                                this.zzk += read;
                                i15 += read;
                            } else {
                                throw zzvk.zzj();
                            }
                        } catch (zzvk e11) {
                            e11.zzk();
                            throw e11;
                        }
                    }
                    return bArr;
                }
                zzr((i14 - i11) - i12);
                throw zzvk.zzj();
            }
            throw zzvk.zzi();
        }
        throw zzvk.zzf();
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final int zza() {
        return this.zzk + this.zzi;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final int zzb(int i10) {
        if (i10 >= 0) {
            int i11 = this.zzk + this.zzi + i10;
            int i12 = this.zzl;
            if (i11 <= i12) {
                this.zzl = i11;
                zzv();
                return i12;
            }
            throw zzvk.zzj();
        }
        throw zzvk.zzf();
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final int zzc() {
        if (zzi()) {
            this.zzj = 0;
            return 0;
        }
        int zzn = zzn();
        this.zzj = zzn;
        if ((zzn >>> 3) != 0) {
            return zzn;
        }
        throw zzvk.zzc();
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final zztd zzd() {
        int zzn = zzn();
        int i10 = this.zzg;
        int i11 = this.zzi;
        if (zzn <= i10 - i11 && zzn > 0) {
            zztd zzn2 = zztd.zzn(this.zzf, i11, zzn);
            this.zzi += zzn;
            return zzn2;
        }
        if (zzn != 0) {
            byte[] zzz = zzz(zzn);
            if (zzz != null) {
                return zztd.zzm(zzz);
            }
            int i12 = this.zzi;
            int i13 = this.zzg;
            int i14 = i13 - i12;
            this.zzk += i13;
            this.zzi = 0;
            this.zzg = 0;
            List<byte[]> zzu = zzu(zzn - i14);
            byte[] bArr = new byte[zzn];
            System.arraycopy(this.zzf, i12, bArr, 0, i14);
            for (byte[] bArr2 : zzu) {
                int length = bArr2.length;
                System.arraycopy(bArr2, 0, bArr, i14, length);
                i14 += length;
            }
            return zztd.zzp(bArr);
        }
        return zztd.zzb;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final String zze() {
        int zzn = zzn();
        if (zzn > 0) {
            int i10 = this.zzg;
            int i11 = this.zzi;
            if (zzn <= i10 - i11) {
                String str = new String(this.zzf, i11, zzn, zzvi.zza);
                this.zzi += zzn;
                return str;
            }
        }
        if (zzn == 0) {
            return "";
        }
        if (zzn <= this.zzg) {
            zzw(zzn);
            String str2 = new String(this.zzf, this.zzi, zzn, zzvi.zza);
            this.zzi += zzn;
            return str2;
        }
        return new String(zzy(zzn, false), zzvi.zza);
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final String zzf() {
        byte[] zzy;
        int zzn = zzn();
        int i10 = this.zzi;
        int i11 = this.zzg;
        if (zzn <= i11 - i10 && zzn > 0) {
            zzy = this.zzf;
            this.zzi = i10 + zzn;
        } else {
            if (zzn == 0) {
                return "";
            }
            i10 = 0;
            if (zzn <= i11) {
                zzw(zzn);
                zzy = this.zzf;
                this.zzi = zzn;
            } else {
                zzy = zzy(zzn, false);
            }
        }
        return zzyd.zzd(zzy, i10, zzn);
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final void zzg(int i10) {
        if (this.zzj == i10) {
        } else {
            throw zzvk.zzb();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final void zzh(int i10) {
        this.zzl = i10;
        zzv();
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final boolean zzi() {
        if (this.zzi == this.zzg && !zzx(1)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final boolean zzj() {
        if (zzp() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.gtm.zztj
    public final boolean zzk(int i10) {
        int zzc;
        int i11 = i10 & 7;
        int i12 = 0;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 == 4) {
                            return false;
                        }
                        if (i11 == 5) {
                            zzr(4);
                            return true;
                        }
                        throw zzvk.zza();
                    }
                    do {
                        zzc = zzc();
                        if (zzc == 0) {
                            break;
                        }
                    } while (zzk(zzc));
                    zzg(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                zzr(zzn());
                return true;
            }
            zzr(8);
            return true;
        }
        if (this.zzg - this.zzi >= 10) {
            while (i12 < 10) {
                byte[] bArr = this.zzf;
                int i13 = this.zzi;
                this.zzi = i13 + 1;
                if (bArr[i13] < 0) {
                    i12++;
                }
            }
            throw zzvk.zze();
        }
        while (i12 < 10) {
            if (zzl() < 0) {
                i12++;
            }
        }
        throw zzvk.zze();
        return true;
    }

    public final byte zzl() {
        if (this.zzi == this.zzg) {
            zzw(1);
        }
        byte[] bArr = this.zzf;
        int i10 = this.zzi;
        this.zzi = i10 + 1;
        return bArr[i10];
    }

    public final int zzm() {
        int i10 = this.zzi;
        if (this.zzg - i10 < 4) {
            zzw(4);
            i10 = this.zzi;
        }
        byte[] bArr = this.zzf;
        this.zzi = i10 + 4;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        if (r2[r3] >= 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzn() {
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
        return (int) zzq();
    }

    public final long zzo() {
        int i10 = this.zzi;
        if (this.zzg - i10 < 8) {
            zzw(8);
            i10 = this.zzi;
        }
        byte[] bArr = this.zzf;
        this.zzi = i10 + 8;
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public final long zzp() {
        long j10;
        long j11;
        long j12;
        long j13;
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
                        j10 = i17 ^ 16256;
                    } else {
                        i14 = i16 + 1;
                        int i18 = i17 ^ (bArr[i16] << 21);
                        if (i18 < 0) {
                            i10 = i18 ^ (-2080896);
                        } else {
                            i16 = i14 + 1;
                            long j14 = (bArr[i14] << 28) ^ i18;
                            if (j14 >= 0) {
                                j13 = 266354560;
                            } else {
                                int i19 = i16 + 1;
                                long j15 = j14 ^ (bArr[i16] << 35);
                                if (j15 < 0) {
                                    j12 = -34093383808L;
                                } else {
                                    i16 = i19 + 1;
                                    j14 = j15 ^ (bArr[i19] << 42);
                                    if (j14 >= 0) {
                                        j13 = 4363953127296L;
                                    } else {
                                        i19 = i16 + 1;
                                        j15 = j14 ^ (bArr[i16] << 49);
                                        if (j15 < 0) {
                                            j12 = -558586000294016L;
                                        } else {
                                            i16 = i19 + 1;
                                            j10 = (j15 ^ (bArr[i19] << 56)) ^ 71499008037633920L;
                                            if (j10 < 0) {
                                                i19 = i16 + 1;
                                                if (bArr[i16] >= 0) {
                                                    j11 = j10;
                                                    i14 = i19;
                                                    this.zzi = i14;
                                                    return j11;
                                                }
                                            }
                                        }
                                    }
                                }
                                j11 = j12 ^ j15;
                                i14 = i19;
                                this.zzi = i14;
                                return j11;
                            }
                            j10 = j14 ^ j13;
                        }
                    }
                    i14 = i16;
                    j11 = j10;
                    this.zzi = i14;
                    return j11;
                }
                j11 = i10;
                this.zzi = i14;
                return j11;
            }
        }
        return zzq();
    }

    public final long zzq() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((zzl() & 128) == 0) {
                return j10;
            }
        }
        throw zzvk.zze();
    }

    public final void zzr(int i10) {
        int i11 = this.zzg;
        int i12 = this.zzi;
        int i13 = i11 - i12;
        if (i10 <= i13 && i10 >= 0) {
            this.zzi = i12 + i10;
            return;
        }
        if (i10 >= 0) {
            int i14 = this.zzk;
            int i15 = i14 + i12;
            int i16 = this.zzl;
            if (i15 + i10 <= i16) {
                this.zzk = i15;
                this.zzg = 0;
                this.zzi = 0;
                while (i13 < i10) {
                    try {
                        long j10 = i10 - i13;
                        try {
                            long skip = this.zze.skip(j10);
                            if (skip >= 0 && skip <= j10) {
                                if (skip == 0) {
                                    break;
                                } else {
                                    i13 += (int) skip;
                                }
                            } else {
                                String valueOf = String.valueOf(this.zze.getClass());
                                StringBuilder sb2 = new StringBuilder(valueOf.length() + 92);
                                sb2.append(valueOf);
                                sb2.append("#skip returned invalid result: ");
                                sb2.append(skip);
                                sb2.append("\nThe InputStream implementation is buggy.");
                                throw new IllegalStateException(sb2.toString());
                            }
                        } catch (zzvk e10) {
                            e10.zzk();
                            throw e10;
                        }
                    } finally {
                        this.zzk += i13;
                        zzv();
                    }
                }
                if (i13 < i10) {
                    int i17 = this.zzg;
                    int i18 = i17 - this.zzi;
                    this.zzi = i17;
                    zzw(1);
                    while (true) {
                        int i19 = i10 - i18;
                        int i20 = this.zzg;
                        if (i19 > i20) {
                            i18 += i20;
                            this.zzi = i20;
                            zzw(1);
                        } else {
                            this.zzi = i19;
                            return;
                        }
                    }
                }
            } else {
                zzr((i16 - i14) - i12);
                throw zzvk.zzj();
            }
        } else {
            throw zzvk.zzf();
        }
    }
}
