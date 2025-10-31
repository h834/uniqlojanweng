package com.google.android.gms.internal.gtm;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzsm {
    public static int zza(byte[] bArr, int i10, zzsl zzslVar) {
        int zzj = zzj(bArr, i10, zzslVar);
        int i11 = zzslVar.zza;
        if (i11 >= 0) {
            if (i11 <= bArr.length - zzj) {
                if (i11 == 0) {
                    zzslVar.zzc = zztd.zzb;
                    return zzj;
                }
                zzslVar.zzc = zztd.zzn(bArr, zzj, i11);
                return zzj + i11;
            }
            throw zzvk.zzj();
        }
        throw zzvk.zzf();
    }

    public static int zzb(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static int zzc(zzwx zzwxVar, byte[] bArr, int i10, int i11, int i12, zzsl zzslVar) {
        zzwn zzwnVar = (zzwn) zzwxVar;
        Object zze = zzwnVar.zze();
        int zzc = zzwnVar.zzc(zze, bArr, i10, i11, i12, zzslVar);
        zzwnVar.zzf(zze);
        zzslVar.zzc = zze;
        return zzc;
    }

    public static int zzd(zzwx zzwxVar, byte[] bArr, int i10, int i11, zzsl zzslVar) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = zzk(i13, bArr, i12, zzslVar);
            i13 = zzslVar.zza;
        }
        int i14 = i12;
        if (i13 >= 0 && i13 <= i11 - i14) {
            Object zze = zzwxVar.zze();
            int i15 = i13 + i14;
            zzwxVar.zzi(zze, bArr, i14, i15, zzslVar);
            zzwxVar.zzf(zze);
            zzslVar.zzc = zze;
            return i15;
        }
        throw zzvk.zzj();
    }

    public static int zze(zzwx<?> zzwxVar, int i10, byte[] bArr, int i11, int i12, zzvh<?> zzvhVar, zzsl zzslVar) {
        int zzd = zzd(zzwxVar, bArr, i11, i12, zzslVar);
        zzvhVar.add(zzslVar.zzc);
        while (zzd < i12) {
            int zzj = zzj(bArr, zzd, zzslVar);
            if (i10 != zzslVar.zza) {
                break;
            }
            zzd = zzd(zzwxVar, bArr, zzj, i12, zzslVar);
            zzvhVar.add(zzslVar.zzc);
        }
        return zzd;
    }

    public static int zzf(byte[] bArr, int i10, zzvh<?> zzvhVar, zzsl zzslVar) {
        zzva zzvaVar = (zzva) zzvhVar;
        int zzj = zzj(bArr, i10, zzslVar);
        int i11 = zzslVar.zza + zzj;
        while (zzj < i11) {
            zzj = zzj(bArr, zzj, zzslVar);
            zzvaVar.zzh(zzslVar.zza);
        }
        if (zzj == i11) {
            return zzj;
        }
        throw zzvk.zzj();
    }

    public static int zzg(byte[] bArr, int i10, zzsl zzslVar) {
        int zzj = zzj(bArr, i10, zzslVar);
        int i11 = zzslVar.zza;
        if (i11 >= 0) {
            if (i11 == 0) {
                zzslVar.zzc = "";
                return zzj;
            }
            zzslVar.zzc = new String(bArr, zzj, i11, zzvi.zza);
            return zzj + i11;
        }
        throw zzvk.zzf();
    }

    public static int zzh(byte[] bArr, int i10, zzsl zzslVar) {
        int zzj = zzj(bArr, i10, zzslVar);
        int i11 = zzslVar.zza;
        if (i11 >= 0) {
            if (i11 == 0) {
                zzslVar.zzc = "";
                return zzj;
            }
            zzslVar.zzc = zzyd.zzd(bArr, zzj, i11);
            return zzj + i11;
        }
        throw zzvk.zzf();
    }

    public static int zzi(int i10, byte[] bArr, int i11, int i12, zzxp zzxpVar, zzsl zzslVar) {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            if (i13 == 5) {
                                zzxpVar.zzh(i10, Integer.valueOf(zzb(bArr, i11)));
                                return i11 + 4;
                            }
                            throw zzvk.zzc();
                        }
                        int i14 = (i10 & (-8)) | 4;
                        zzxp zze = zzxp.zze();
                        int i15 = 0;
                        while (true) {
                            if (i11 >= i12) {
                                break;
                            }
                            int zzj = zzj(bArr, i11, zzslVar);
                            int i16 = zzslVar.zza;
                            if (i16 == i14) {
                                i15 = i16;
                                i11 = zzj;
                                break;
                            }
                            i15 = i16;
                            i11 = zzi(i16, bArr, zzj, i12, zze, zzslVar);
                        }
                        if (i11 <= i12 && i15 == i14) {
                            zzxpVar.zzh(i10, zze);
                            return i11;
                        }
                        throw zzvk.zzg();
                    }
                    int zzj2 = zzj(bArr, i11, zzslVar);
                    int i17 = zzslVar.zza;
                    if (i17 >= 0) {
                        if (i17 <= bArr.length - zzj2) {
                            if (i17 == 0) {
                                zzxpVar.zzh(i10, zztd.zzb);
                            } else {
                                zzxpVar.zzh(i10, zztd.zzn(bArr, zzj2, i17));
                            }
                            return zzj2 + i17;
                        }
                        throw zzvk.zzj();
                    }
                    throw zzvk.zzf();
                }
                zzxpVar.zzh(i10, Long.valueOf(zzo(bArr, i11)));
                return i11 + 8;
            }
            int zzm = zzm(bArr, i11, zzslVar);
            zzxpVar.zzh(i10, Long.valueOf(zzslVar.zzb));
            return zzm;
        }
        throw zzvk.zzc();
    }

    public static int zzj(byte[] bArr, int i10, zzsl zzslVar) {
        int i11 = i10 + 1;
        byte b9 = bArr[i10];
        if (b9 >= 0) {
            zzslVar.zza = b9;
            return i11;
        }
        return zzk(b9, bArr, i11, zzslVar);
    }

    public static int zzk(int i10, byte[] bArr, int i11, zzsl zzslVar) {
        int i12 = i10 & ModuleDescriptor.MODULE_VERSION;
        int i13 = i11 + 1;
        byte b9 = bArr[i11];
        if (b9 >= 0) {
            zzslVar.zza = i12 | (b9 << 7);
            return i13;
        }
        int i14 = i12 | ((b9 & Byte.MAX_VALUE) << 7);
        int i15 = i13 + 1;
        byte b10 = bArr[i13];
        if (b10 >= 0) {
            zzslVar.zza = i14 | (b10 << 14);
            return i15;
        }
        int i16 = i14 | ((b10 & Byte.MAX_VALUE) << 14);
        int i17 = i15 + 1;
        byte b11 = bArr[i15];
        if (b11 >= 0) {
            zzslVar.zza = i16 | (b11 << 21);
            return i17;
        }
        int i18 = i16 | ((b11 & Byte.MAX_VALUE) << 21);
        int i19 = i17 + 1;
        byte b12 = bArr[i17];
        if (b12 >= 0) {
            zzslVar.zza = i18 | (b12 << 28);
            return i19;
        }
        int i20 = i18 | ((b12 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] < 0) {
                i19 = i21;
            } else {
                zzslVar.zza = i20;
                return i21;
            }
        }
    }

    public static int zzl(int i10, byte[] bArr, int i11, int i12, zzvh<?> zzvhVar, zzsl zzslVar) {
        zzva zzvaVar = (zzva) zzvhVar;
        int zzj = zzj(bArr, i11, zzslVar);
        zzvaVar.zzh(zzslVar.zza);
        while (zzj < i12) {
            int zzj2 = zzj(bArr, zzj, zzslVar);
            if (i10 != zzslVar.zza) {
                break;
            }
            zzj = zzj(bArr, zzj2, zzslVar);
            zzvaVar.zzh(zzslVar.zza);
        }
        return zzj;
    }

    public static int zzm(byte[] bArr, int i10, zzsl zzslVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 < 0) {
            int i12 = i11 + 1;
            byte b9 = bArr[i11];
            long j11 = (j10 & 127) | ((b9 & Byte.MAX_VALUE) << 7);
            int i13 = 7;
            while (b9 < 0) {
                int i14 = i12 + 1;
                i13 += 7;
                j11 |= (r10 & Byte.MAX_VALUE) << i13;
                b9 = bArr[i12];
                i12 = i14;
            }
            zzslVar.zzb = j11;
            return i12;
        }
        zzslVar.zzb = j10;
        return i11;
    }

    public static int zzn(int i10, byte[] bArr, int i11, int i12, zzsl zzslVar) {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            if (i13 == 5) {
                                return i11 + 4;
                            }
                            throw zzvk.zzc();
                        }
                        int i14 = (i10 & (-8)) | 4;
                        int i15 = 0;
                        while (i11 < i12) {
                            i11 = zzj(bArr, i11, zzslVar);
                            i15 = zzslVar.zza;
                            if (i15 == i14) {
                                break;
                            }
                            i11 = zzn(i15, bArr, i11, i12, zzslVar);
                        }
                        if (i11 <= i12 && i15 == i14) {
                            return i11;
                        }
                        throw zzvk.zzg();
                    }
                    return zzj(bArr, i11, zzslVar) + zzslVar.zza;
                }
                return i11 + 8;
            }
            return zzm(bArr, i11, zzslVar);
        }
        throw zzvk.zzc();
    }

    public static long zzo(byte[] bArr, int i10) {
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }
}
