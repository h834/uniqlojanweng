package com.google.android.recaptcha.internal;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzil {
    public static int zza(byte[] bArr, int i10, zzik zzikVar) {
        int zzi = zzi(bArr, i10, zzikVar);
        int i11 = zzikVar.zza;
        if (i11 >= 0) {
            if (i11 <= bArr.length - zzi) {
                if (i11 == 0) {
                    zzikVar.zzc = zziv.zzb;
                    return zzi;
                }
                zzikVar.zzc = zziv.zzk(bArr, zzi, i11);
                return zzi + i11;
            }
            throw zzlc.zzi();
        }
        throw zzlc.zzf();
    }

    public static int zzb(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public static int zzc(zzmk zzmkVar, byte[] bArr, int i10, int i11, int i12, zzik zzikVar) {
        Object zze = zzmkVar.zze();
        int zzm = zzm(zze, zzmkVar, bArr, i10, i11, i12, zzikVar);
        zzmkVar.zzf(zze);
        zzikVar.zzc = zze;
        return zzm;
    }

    public static int zzd(zzmk zzmkVar, byte[] bArr, int i10, int i11, zzik zzikVar) {
        Object zze = zzmkVar.zze();
        int zzn = zzn(zze, zzmkVar, bArr, i10, i11, zzikVar);
        zzmkVar.zzf(zze);
        zzikVar.zzc = zze;
        return zzn;
    }

    public static int zze(zzmk zzmkVar, int i10, byte[] bArr, int i11, int i12, zzkz zzkzVar, zzik zzikVar) {
        int zzd = zzd(zzmkVar, bArr, i11, i12, zzikVar);
        zzkzVar.add(zzikVar.zzc);
        while (zzd < i12) {
            int zzi = zzi(bArr, zzd, zzikVar);
            if (i10 != zzikVar.zza) {
                break;
            }
            zzd = zzd(zzmkVar, bArr, zzi, i12, zzikVar);
            zzkzVar.add(zzikVar.zzc);
        }
        return zzd;
    }

    public static int zzf(byte[] bArr, int i10, zzkz zzkzVar, zzik zzikVar) {
        zzkt zzktVar = (zzkt) zzkzVar;
        int zzi = zzi(bArr, i10, zzikVar);
        int i11 = zzikVar.zza + zzi;
        while (zzi < i11) {
            zzi = zzi(bArr, zzi, zzikVar);
            zzktVar.zzh(zzikVar.zza);
        }
        if (zzi == i11) {
            return zzi;
        }
        throw zzlc.zzi();
    }

    public static int zzg(byte[] bArr, int i10, zzik zzikVar) {
        int zzi = zzi(bArr, i10, zzikVar);
        int i11 = zzikVar.zza;
        if (i11 >= 0) {
            if (i11 == 0) {
                zzikVar.zzc = "";
                return zzi;
            }
            zzikVar.zzc = new String(bArr, zzi, i11, zzla.zza);
            return zzi + i11;
        }
        throw zzlc.zzf();
    }

    public static int zzh(int i10, byte[] bArr, int i11, int i12, zznc zzncVar, zzik zzikVar) {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            if (i13 == 5) {
                                zzncVar.zzj(i10, Integer.valueOf(zzb(bArr, i11)));
                                return i11 + 4;
                            }
                            throw zzlc.zzc();
                        }
                        int i14 = (i10 & (-8)) | 4;
                        zznc zzf = zznc.zzf();
                        int i15 = 0;
                        while (true) {
                            if (i11 >= i12) {
                                break;
                            }
                            int zzi = zzi(bArr, i11, zzikVar);
                            int i16 = zzikVar.zza;
                            i15 = i16;
                            if (i16 != i14) {
                                int zzh = zzh(i15, bArr, zzi, i12, zzf, zzikVar);
                                i15 = i16;
                                i11 = zzh;
                            } else {
                                i11 = zzi;
                                break;
                            }
                        }
                        if (i11 <= i12 && i15 == i14) {
                            zzncVar.zzj(i10, zzf);
                            return i11;
                        }
                        throw zzlc.zzg();
                    }
                    int zzi2 = zzi(bArr, i11, zzikVar);
                    int i17 = zzikVar.zza;
                    if (i17 >= 0) {
                        if (i17 <= bArr.length - zzi2) {
                            if (i17 == 0) {
                                zzncVar.zzj(i10, zziv.zzb);
                            } else {
                                zzncVar.zzj(i10, zziv.zzk(bArr, zzi2, i17));
                            }
                            return zzi2 + i17;
                        }
                        throw zzlc.zzi();
                    }
                    throw zzlc.zzf();
                }
                zzncVar.zzj(i10, Long.valueOf(zzp(bArr, i11)));
                return i11 + 8;
            }
            int zzl = zzl(bArr, i11, zzikVar);
            zzncVar.zzj(i10, Long.valueOf(zzikVar.zzb));
            return zzl;
        }
        throw zzlc.zzc();
    }

    public static int zzi(byte[] bArr, int i10, zzik zzikVar) {
        int i11 = i10 + 1;
        byte b9 = bArr[i10];
        if (b9 >= 0) {
            zzikVar.zza = b9;
            return i11;
        }
        return zzj(b9, bArr, i11, zzikVar);
    }

    public static int zzj(int i10, byte[] bArr, int i11, zzik zzikVar) {
        byte b9 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & ModuleDescriptor.MODULE_VERSION;
        if (b9 >= 0) {
            zzikVar.zza = i13 | (b9 << 7);
            return i12;
        }
        int i14 = i13 | ((b9 & Byte.MAX_VALUE) << 7);
        int i15 = i12 + 1;
        byte b10 = bArr[i12];
        if (b10 >= 0) {
            zzikVar.zza = i14 | (b10 << 14);
            return i15;
        }
        int i16 = i14 | ((b10 & Byte.MAX_VALUE) << 14);
        int i17 = i15 + 1;
        byte b11 = bArr[i15];
        if (b11 >= 0) {
            zzikVar.zza = i16 | (b11 << 21);
            return i17;
        }
        int i18 = i16 | ((b11 & Byte.MAX_VALUE) << 21);
        int i19 = i17 + 1;
        byte b12 = bArr[i17];
        if (b12 >= 0) {
            zzikVar.zza = i18 | (b12 << 28);
            return i19;
        }
        int i20 = i18 | ((b12 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] < 0) {
                i19 = i21;
            } else {
                zzikVar.zza = i20;
                return i21;
            }
        }
    }

    public static int zzk(int i10, byte[] bArr, int i11, int i12, zzkz zzkzVar, zzik zzikVar) {
        zzkt zzktVar = (zzkt) zzkzVar;
        int zzi = zzi(bArr, i11, zzikVar);
        zzktVar.zzh(zzikVar.zza);
        while (zzi < i12) {
            int zzi2 = zzi(bArr, zzi, zzikVar);
            if (i10 != zzikVar.zza) {
                break;
            }
            zzi = zzi(bArr, zzi2, zzikVar);
            zzktVar.zzh(zzikVar.zza);
        }
        return zzi;
    }

    public static int zzl(byte[] bArr, int i10, zzik zzikVar) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            zzikVar.zzb = j10;
            return i11;
        }
        int i12 = i11 + 1;
        byte b9 = bArr[i11];
        long j11 = (j10 & 127) | ((b9 & Byte.MAX_VALUE) << 7);
        int i13 = 7;
        while (b9 < 0) {
            int i14 = i12 + 1;
            byte b10 = bArr[i12];
            i13 += 7;
            j11 |= (b10 & Byte.MAX_VALUE) << i13;
            i12 = i14;
            b9 = b10;
        }
        zzikVar.zzb = j11;
        return i12;
    }

    public static int zzm(Object obj, zzmk zzmkVar, byte[] bArr, int i10, int i11, int i12, zzik zzikVar) {
        int zzc = ((zzma) zzmkVar).zzc(obj, bArr, i10, i11, i12, zzikVar);
        zzikVar.zzc = obj;
        return zzc;
    }

    public static int zzn(Object obj, zzmk zzmkVar, byte[] bArr, int i10, int i11, zzik zzikVar) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = zzj(i13, bArr, i12, zzikVar);
            i13 = zzikVar.zza;
        }
        int i14 = i12;
        if (i13 >= 0 && i13 <= i11 - i14) {
            int i15 = i13 + i14;
            zzmkVar.zzi(obj, bArr, i14, i15, zzikVar);
            zzikVar.zzc = obj;
            return i15;
        }
        throw zzlc.zzi();
    }

    public static int zzo(int i10, byte[] bArr, int i11, int i12, zzik zzikVar) {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            if (i13 == 5) {
                                return i11 + 4;
                            }
                            throw zzlc.zzc();
                        }
                        int i14 = (i10 & (-8)) | 4;
                        int i15 = 0;
                        while (i11 < i12) {
                            i11 = zzi(bArr, i11, zzikVar);
                            i15 = zzikVar.zza;
                            if (i15 == i14) {
                                break;
                            }
                            i11 = zzo(i15, bArr, i11, i12, zzikVar);
                        }
                        if (i11 <= i12 && i15 == i14) {
                            return i11;
                        }
                        throw zzlc.zzg();
                    }
                    return zzi(bArr, i11, zzikVar) + zzikVar.zza;
                }
                return i11 + 8;
            }
            return zzl(bArr, i11, zzikVar);
        }
        throw zzlc.zzc();
    }

    public static long zzp(byte[] bArr, int i10) {
        return (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48) | ((bArr[i10 + 7] & 255) << 56);
    }
}
