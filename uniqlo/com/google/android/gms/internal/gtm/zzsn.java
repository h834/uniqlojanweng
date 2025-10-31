package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.a;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zzsn extends zzsp {
    private final byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private int zze;

    public zzsn(ByteBuffer byteBuffer, boolean z10) {
        super(null);
        this.zza = byteBuffer.array();
        this.zzb = byteBuffer.position() + byteBuffer.arrayOffset();
        this.zzc = byteBuffer.limit() + byteBuffer.arrayOffset();
    }

    private final byte zzU() {
        int i10 = this.zzb;
        if (i10 != this.zzc) {
            byte[] bArr = this.zza;
            this.zzb = i10 + 1;
            return bArr[i10];
        }
        throw zzvk.zzj();
    }

    private final int zzV() {
        zzad(4);
        return zzW();
    }

    private final int zzW() {
        int i10 = this.zzb;
        byte[] bArr = this.zza;
        this.zzb = i10 + 4;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    private final int zzX() {
        int i10;
        int i11 = this.zzb;
        int i12 = this.zzc;
        if (i12 != i11) {
            byte[] bArr = this.zza;
            int i13 = i11 + 1;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.zzb = i13;
                return b9;
            }
            if (i12 - i13 < 9) {
                return (int) zzaa();
            }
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
                                            if (bArr[i16] < 0) {
                                                throw zzvk.zze();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i14 = i16;
            }
            this.zzb = i14;
            return i10;
        }
        throw zzvk.zzj();
    }

    private final long zzY() {
        zzad(8);
        return zzZ();
    }

    private final long zzZ() {
        int i10 = this.zzb;
        byte[] bArr = this.zza;
        this.zzb = i10 + 8;
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    private final long zzaa() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((zzU() & 128) == 0) {
                return j10;
            }
        }
        throw zzvk.zze();
    }

    private final <T> T zzab(zzwx<T> zzwxVar, zzuj zzujVar) {
        int i10 = this.zze;
        this.zze = ((this.zzd >>> 3) << 3) | 4;
        try {
            T zze = zzwxVar.zze();
            zzwxVar.zzh(zze, this, zzujVar);
            zzwxVar.zzf(zze);
            if (this.zzd == this.zze) {
                return zze;
            }
            throw zzvk.zzg();
        } finally {
            this.zze = i10;
        }
    }

    private final <T> T zzac(zzwx<T> zzwxVar, zzuj zzujVar) {
        int zzX = zzX();
        zzad(zzX);
        int i10 = this.zzc;
        int i11 = this.zzb + zzX;
        this.zzc = i11;
        try {
            T zze = zzwxVar.zze();
            zzwxVar.zzh(zze, this, zzujVar);
            zzwxVar.zzf(zze);
            if (this.zzb == i11) {
                return zze;
            }
            throw zzvk.zzg();
        } finally {
            this.zzc = i10;
        }
    }

    private final void zzad(int i10) {
        if (i10 >= 0 && i10 <= this.zzc - this.zzb) {
        } else {
            throw zzvk.zzj();
        }
    }

    private final void zzae(int i10) {
        if (this.zzb == i10) {
        } else {
            throw zzvk.zzj();
        }
    }

    private final void zzaf(int i10) {
        if ((this.zzd & 7) == i10) {
        } else {
            throw zzvk.zza();
        }
    }

    private final void zzag(int i10) {
        zzad(i10);
        this.zzb += i10;
    }

    private final void zzah(int i10) {
        zzad(i10);
        if ((i10 & 3) == 0) {
        } else {
            throw zzvk.zzg();
        }
    }

    private final void zzai(int i10) {
        zzad(i10);
        if ((i10 & 7) == 0) {
        } else {
            throw zzvk.zzg();
        }
    }

    private final boolean zzaj() {
        if (this.zzb == this.zzc) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzA(List<Double> list) {
        int i10;
        int i11;
        if (list instanceof zzug) {
            zzug zzugVar = (zzug) list;
            int i12 = this.zzd & 7;
            if (i12 != 1) {
                if (i12 == 2) {
                    int zzX = zzX();
                    zzai(zzX);
                    int i13 = this.zzb + zzX;
                    while (this.zzb < i13) {
                        zzugVar.zze(Double.longBitsToDouble(zzZ()));
                    }
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzugVar.zze(zza());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i14 = this.zzd & 7;
        if (i14 != 1) {
            if (i14 == 2) {
                int zzX2 = zzX();
                zzai(zzX2);
                int i15 = this.zzb + zzX2;
                while (this.zzb < i15) {
                    list.add(Double.valueOf(Double.longBitsToDouble(zzZ())));
                }
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Double.valueOf(zza()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzB(List<Integer> list) {
        int i10;
        int i11;
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    int zzX = this.zzb + zzX();
                    while (this.zzb < zzX) {
                        zzvaVar.zzh(zzX());
                    }
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzvaVar.zzh(zze());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 == 2) {
                int zzX2 = this.zzb + zzX();
                while (this.zzb < zzX2) {
                    list.add(Integer.valueOf(zzX()));
                }
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Integer.valueOf(zze()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzC(List<Integer> list) {
        int i10;
        int i11;
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            int i12 = this.zzd & 7;
            if (i12 != 2) {
                if (i12 != 5) {
                    throw zzvk.zza();
                }
                do {
                    zzvaVar.zzh(zzf());
                    if (zzaj()) {
                        return;
                    } else {
                        i11 = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i11;
                return;
            }
            int zzX = zzX();
            zzah(zzX);
            int i13 = this.zzb + zzX;
            while (this.zzb < i13) {
                zzvaVar.zzh(zzW());
            }
            return;
        }
        int i14 = this.zzd & 7;
        if (i14 != 2) {
            if (i14 != 5) {
                throw zzvk.zza();
            }
            do {
                list.add(Integer.valueOf(zzf()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        int zzX2 = zzX();
        zzah(zzX2);
        int i15 = this.zzb + zzX2;
        while (this.zzb < i15) {
            list.add(Integer.valueOf(zzW()));
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzD(List<Long> list) {
        int i10;
        int i11;
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            int i12 = this.zzd & 7;
            if (i12 != 1) {
                if (i12 == 2) {
                    int zzX = zzX();
                    zzai(zzX);
                    int i13 = this.zzb + zzX;
                    while (this.zzb < i13) {
                        zzvzVar.zzf(zzZ());
                    }
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzvzVar.zzf(zzk());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i14 = this.zzd & 7;
        if (i14 != 1) {
            if (i14 == 2) {
                int zzX2 = zzX();
                zzai(zzX2);
                int i15 = this.zzb + zzX2;
                while (this.zzb < i15) {
                    list.add(Long.valueOf(zzZ()));
                }
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Long.valueOf(zzk()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzE(List<Float> list) {
        int i10;
        int i11;
        if (list instanceof zzuq) {
            zzuq zzuqVar = (zzuq) list;
            int i12 = this.zzd & 7;
            if (i12 != 2) {
                if (i12 != 5) {
                    throw zzvk.zza();
                }
                do {
                    zzuqVar.zze(zzb());
                    if (zzaj()) {
                        return;
                    } else {
                        i11 = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i11;
                return;
            }
            int zzX = zzX();
            zzah(zzX);
            int i13 = this.zzb + zzX;
            while (this.zzb < i13) {
                zzuqVar.zze(Float.intBitsToFloat(zzW()));
            }
            return;
        }
        int i14 = this.zzd & 7;
        if (i14 != 2) {
            if (i14 != 5) {
                throw zzvk.zza();
            }
            do {
                list.add(Float.valueOf(zzb()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        int zzX2 = zzX();
        zzah(zzX2);
        int i15 = this.zzb + zzX2;
        while (this.zzb < i15) {
            list.add(Float.valueOf(Float.intBitsToFloat(zzW())));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> void zzF(List<T> list, zzwx<T> zzwxVar, zzuj zzujVar) {
        int i10;
        int i11 = this.zzd;
        if ((i11 & 7) != 3) {
            throw zzvk.zza();
        }
        do {
            list.add(zzab(zzwxVar, zzujVar));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == i11);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzG(List<Integer> list) {
        int i10;
        int i11;
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    int zzX = this.zzb + zzX();
                    while (this.zzb < zzX) {
                        zzvaVar.zzh(zzX());
                    }
                    zzae(zzX);
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzvaVar.zzh(zzg());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 == 2) {
                int zzX2 = this.zzb + zzX();
                while (this.zzb < zzX2) {
                    list.add(Integer.valueOf(zzX()));
                }
                zzae(zzX2);
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Integer.valueOf(zzg()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzH(List<Long> list) {
        int i10;
        int i11;
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    int zzX = this.zzb + zzX();
                    while (this.zzb < zzX) {
                        zzvzVar.zzf(zzp());
                    }
                    zzae(zzX);
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzvzVar.zzf(zzl());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 == 2) {
                int zzX2 = this.zzb + zzX();
                while (this.zzb < zzX2) {
                    list.add(Long.valueOf(zzp()));
                }
                zzae(zzX2);
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Long.valueOf(zzl()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> void zzI(List<T> list, zzwx<T> zzwxVar, zzuj zzujVar) {
        int i10;
        int i11 = this.zzd;
        if ((i11 & 7) != 2) {
            throw zzvk.zza();
        }
        do {
            list.add(zzac(zzwxVar, zzujVar));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == i11);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzJ(List<Integer> list) {
        int i10;
        int i11;
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            int i12 = this.zzd & 7;
            if (i12 != 2) {
                if (i12 != 5) {
                    throw zzvk.zza();
                }
                do {
                    zzvaVar.zzh(zzh());
                    if (zzaj()) {
                        return;
                    } else {
                        i11 = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i11;
                return;
            }
            int zzX = zzX();
            zzah(zzX);
            int i13 = this.zzb + zzX;
            while (this.zzb < i13) {
                zzvaVar.zzh(zzW());
            }
            return;
        }
        int i14 = this.zzd & 7;
        if (i14 != 2) {
            if (i14 != 5) {
                throw zzvk.zza();
            }
            do {
                list.add(Integer.valueOf(zzh()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        int zzX2 = zzX();
        zzah(zzX2);
        int i15 = this.zzb + zzX2;
        while (this.zzb < i15) {
            list.add(Integer.valueOf(zzW()));
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzK(List<Long> list) {
        int i10;
        int i11;
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            int i12 = this.zzd & 7;
            if (i12 != 1) {
                if (i12 == 2) {
                    int zzX = zzX();
                    zzai(zzX);
                    int i13 = this.zzb + zzX;
                    while (this.zzb < i13) {
                        zzvzVar.zzf(zzZ());
                    }
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzvzVar.zzf(zzm());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i14 = this.zzd & 7;
        if (i14 != 1) {
            if (i14 == 2) {
                int zzX2 = zzX();
                zzai(zzX2);
                int i15 = this.zzb + zzX2;
                while (this.zzb < i15) {
                    list.add(Long.valueOf(zzZ()));
                }
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Long.valueOf(zzm()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzL(List<Integer> list) {
        int i10;
        int i11;
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    int zzX = this.zzb + zzX();
                    while (this.zzb < zzX) {
                        zzvaVar.zzh(zztj.zzs(zzX()));
                    }
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzvaVar.zzh(zzi());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 == 2) {
                int zzX2 = this.zzb + zzX();
                while (this.zzb < zzX2) {
                    list.add(Integer.valueOf(zztj.zzs(zzX())));
                }
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Integer.valueOf(zzi()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzM(List<Long> list) {
        int i10;
        int i11;
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    int zzX = this.zzb + zzX();
                    while (this.zzb < zzX) {
                        zzvzVar.zzf(zztj.zzt(zzp()));
                    }
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzvzVar.zzf(zzn());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 == 2) {
                int zzX2 = this.zzb + zzX();
                while (this.zzb < zzX2) {
                    list.add(Long.valueOf(zztj.zzt(zzp())));
                }
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Long.valueOf(zzn()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzN(List<String> list) {
        zzO(list, false);
    }

    public final void zzO(List<String> list, boolean z10) {
        int i10;
        int i11;
        if ((this.zzd & 7) == 2) {
            if ((list instanceof zzvs) && !z10) {
                zzvs zzvsVar = (zzvs) list;
                do {
                    zzvsVar.zzi(zzq());
                    if (zzaj()) {
                        return;
                    } else {
                        i11 = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i11;
                return;
            }
            do {
                list.add(zzw(z10));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        throw zzvk.zza();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzP(List<String> list) {
        zzO(list, true);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzQ(List<Integer> list) {
        int i10;
        int i11;
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    int zzX = this.zzb + zzX();
                    while (this.zzb < zzX) {
                        zzvaVar.zzh(zzX());
                    }
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzvaVar.zzh(zzj());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 == 2) {
                int zzX2 = this.zzb + zzX();
                while (this.zzb < zzX2) {
                    list.add(Integer.valueOf(zzX()));
                }
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Integer.valueOf(zzj()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzR(List<Long> list) {
        int i10;
        int i11;
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    int zzX = this.zzb + zzX();
                    while (this.zzb < zzX) {
                        zzvzVar.zzf(zzp());
                    }
                    zzae(zzX);
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzvzVar.zzf(zzo());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 == 2) {
                int zzX2 = this.zzb + zzX();
                while (this.zzb < zzX2) {
                    list.add(Long.valueOf(zzp()));
                }
                zzae(zzX2);
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Long.valueOf(zzo()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final boolean zzS() {
        zzaf(0);
        if (zzX() == 0) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final boolean zzT() {
        int i10;
        int i11;
        if (zzaj() || (i10 = this.zzd) == (i11 = this.zze)) {
            return false;
        }
        int i12 = i10 & 7;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 == 5) {
                            zzag(4);
                            return true;
                        }
                        throw zzvk.zza();
                    }
                    this.zze = ((i10 >>> 3) << 3) | 4;
                    while (zzc() != Integer.MAX_VALUE && zzT()) {
                    }
                    if (this.zzd == this.zze) {
                        this.zze = i11;
                        return true;
                    }
                    throw zzvk.zzg();
                }
                zzag(zzX());
                return true;
            }
            zzag(8);
            return true;
        }
        int i13 = this.zzc;
        int i14 = this.zzb;
        if (i13 - i14 >= 10) {
            byte[] bArr = this.zza;
            int i15 = 0;
            while (i15 < 10) {
                int i16 = i14 + 1;
                if (bArr[i14] >= 0) {
                    this.zzb = i16;
                    break;
                }
                i15++;
                i14 = i16;
            }
        }
        for (int i17 = 0; i17 < 10; i17++) {
            if (zzU() >= 0) {
                return true;
            }
        }
        throw zzvk.zze();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final double zza() {
        zzaf(1);
        return Double.longBitsToDouble(zzY());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final float zzb() {
        zzaf(5);
        return Float.intBitsToFloat(zzV());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzc() {
        if (zzaj()) {
            return a.e.API_PRIORITY_OTHER;
        }
        int zzX = zzX();
        this.zzd = zzX;
        if (zzX == this.zze) {
            return a.e.API_PRIORITY_OTHER;
        }
        return zzX >>> 3;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zze() {
        zzaf(0);
        return zzX();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzf() {
        zzaf(5);
        return zzV();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzg() {
        zzaf(0);
        return zzX();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzh() {
        zzaf(5);
        return zzV();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzi() {
        zzaf(0);
        return zztj.zzs(zzX());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzj() {
        zzaf(0);
        return zzX();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzk() {
        zzaf(1);
        return zzY();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzl() {
        zzaf(0);
        return zzp();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzm() {
        zzaf(1);
        return zzY();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzn() {
        zzaf(0);
        return zztj.zzt(zzp());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzo() {
        zzaf(0);
        return zzp();
    }

    public final long zzp() {
        long j10;
        long j11;
        long j12;
        long j13;
        int i10;
        int i11 = this.zzb;
        int i12 = this.zzc;
        if (i12 != i11) {
            byte[] bArr = this.zza;
            int i13 = i11 + 1;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.zzb = i13;
                return b9;
            }
            if (i12 - i13 < 9) {
                return zzaa();
            }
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
                                                this.zzb = i14;
                                                return j11;
                                            }
                                            throw zzvk.zze();
                                        }
                                    }
                                }
                            }
                            j11 = j12 ^ j15;
                            i14 = i19;
                            this.zzb = i14;
                            return j11;
                        }
                        j10 = j14 ^ j13;
                    }
                }
                i14 = i16;
                j11 = j10;
                this.zzb = i14;
                return j11;
            }
            j11 = i10;
            this.zzb = i14;
            return j11;
        }
        throw zzvk.zzj();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final zztd zzq() {
        zzaf(2);
        int zzX = zzX();
        if (zzX == 0) {
            return zztd.zzb;
        }
        zzad(zzX);
        zztd zzq = zztd.zzq(this.zza, this.zzb, zzX);
        this.zzb += zzX;
        return zzq;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzr(Class<T> cls, zzuj zzujVar) {
        zzaf(3);
        return (T) zzab(zzwt.zza().zzb(cls), zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzs(zzwx<T> zzwxVar, zzuj zzujVar) {
        zzaf(3);
        return (T) zzab(zzwxVar, zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzt(Class<T> cls, zzuj zzujVar) {
        zzaf(2);
        return (T) zzac(zzwt.zza().zzb(cls), zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzu(zzwx<T> zzwxVar, zzuj zzujVar) {
        zzaf(2);
        return (T) zzac(zzwxVar, zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final String zzv() {
        return zzw(false);
    }

    public final String zzw(boolean z10) {
        zzaf(2);
        int zzX = zzX();
        if (zzX == 0) {
            return "";
        }
        zzad(zzX);
        if (z10) {
            byte[] bArr = this.zza;
            int i10 = this.zzb;
            if (!zzyd.zzf(bArr, i10, i10 + zzX)) {
                throw zzvk.zzd();
            }
        }
        String str = new String(this.zza, this.zzb, zzX, zzvi.zza);
        this.zzb += zzX;
        return str;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final String zzx() {
        return zzw(true);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzy(List<Boolean> list) {
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        if (list instanceof zzsr) {
            zzsr zzsrVar = (zzsr) list;
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    int zzX = this.zzb + zzX();
                    while (this.zzb < zzX) {
                        if (zzX() != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zzsrVar.zze(z11);
                    }
                    zzae(zzX);
                    return;
                }
                throw zzvk.zza();
            }
            do {
                zzsrVar.zze(zzS());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 == 2) {
                int zzX2 = this.zzb + zzX();
                while (this.zzb < zzX2) {
                    if (zzX() != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    list.add(Boolean.valueOf(z10));
                }
                zzae(zzX2);
                return;
            }
            throw zzvk.zza();
        }
        do {
            list.add(Boolean.valueOf(zzS()));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzz(List<zztd> list) {
        int i10;
        if ((this.zzd & 7) != 2) {
            throw zzvk.zza();
        }
        do {
            list.add(zzq());
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }
}
