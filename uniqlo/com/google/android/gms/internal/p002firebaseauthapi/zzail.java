package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.p002firebaseauthapi.zzajy;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzail {
    private static volatile int zza = 100;

    public static double zza(byte[] bArr, int i10) {
        return Double.longBitsToDouble(zzd(bArr, i10));
    }

    public static float zzb(byte[] bArr, int i10) {
        return Float.intBitsToFloat(zzc(bArr, i10));
    }

    public static int zzc(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static int zzd(byte[] bArr, int i10, zzaik zzaikVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            zzaikVar.zzb = j10;
            return i11;
        }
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
        zzaikVar.zzb = j11;
        return i12;
    }

    public static int zza(byte[] bArr, int i10, zzaik zzaikVar) {
        int zzc = zzc(bArr, i10, zzaikVar);
        int i11 = zzaikVar.zza;
        if (i11 >= 0) {
            if (i11 > bArr.length - zzc) {
                throw zzakf.zzj();
            }
            if (i11 == 0) {
                zzaikVar.zzc = zzaip.zza;
                return zzc;
            }
            zzaikVar.zzc = zzaip.zza(bArr, zzc, i11);
            return zzc + i11;
        }
        throw zzakf.zzf();
    }

    public static int zzb(zzalv<?> zzalvVar, int i10, byte[] bArr, int i11, int i12, zzakc<?> zzakcVar, zzaik zzaikVar) {
        int zza2 = zza(zzalvVar, bArr, i11, i12, zzaikVar);
        zzakcVar.add(zzaikVar.zzc);
        while (zza2 < i12) {
            int zzc = zzc(bArr, zza2, zzaikVar);
            if (i10 != zzaikVar.zza) {
                break;
            }
            zza2 = zza(zzalvVar, bArr, zzc, i12, zzaikVar);
            zzakcVar.add(zzaikVar.zzc);
        }
        return zza2;
    }

    public static int zzc(byte[] bArr, int i10, zzaik zzaikVar) {
        int i11 = i10 + 1;
        byte b9 = bArr[i10];
        if (b9 >= 0) {
            zzaikVar.zza = b9;
            return i11;
        }
        return zza(b9, bArr, i11, zzaikVar);
    }

    public static long zzd(byte[] bArr, int i10) {
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public static int zzb(byte[] bArr, int i10, zzaik zzaikVar) {
        int zzc = zzc(bArr, i10, zzaikVar);
        int i11 = zzaikVar.zza;
        if (i11 < 0) {
            throw zzakf.zzf();
        }
        if (i11 == 0) {
            zzaikVar.zzc = "";
            return zzc;
        }
        zzaikVar.zzc = zzamt.zzb(bArr, zzc, i11);
        return zzc + i11;
    }

    public static int zza(int i10, byte[] bArr, int i11, int i12, Object obj, zzalc zzalcVar, zzamo<zzamn, zzamn> zzamoVar, zzaik zzaikVar) {
        if (zzaikVar.zzd.zza(zzalcVar, i10 >>> 3) == null) {
            return zza(i10, bArr, i11, i12, zzalg.zzc(obj), zzaikVar);
        }
        zzajy.zzb zzbVar = (zzajy.zzb) obj;
        zzbVar.zza();
        zzajr<zzajy.zze> zzajrVar = zzbVar.zzc;
        throw new NoSuchMethodError();
    }

    private static int zza(zzalv zzalvVar, byte[] bArr, int i10, int i11, int i12, zzaik zzaikVar) {
        Object zza2 = zzalvVar.zza();
        int zza3 = zza(zza2, zzalvVar, bArr, i10, i11, i12, zzaikVar);
        zzalvVar.zzd(zza2);
        zzaikVar.zzc = zza2;
        return zza3;
    }

    public static int zza(zzalv zzalvVar, int i10, byte[] bArr, int i11, int i12, zzakc<?> zzakcVar, zzaik zzaikVar) {
        int i13 = (i10 & (-8)) | 4;
        int zza2 = zza(zzalvVar, bArr, i11, i12, i13, zzaikVar);
        zzakcVar.add(zzaikVar.zzc);
        while (zza2 < i12) {
            int zzc = zzc(bArr, zza2, zzaikVar);
            if (i10 != zzaikVar.zza) {
                break;
            }
            zza2 = zza(zzalvVar, bArr, zzc, i12, i13, zzaikVar);
            zzakcVar.add(zzaikVar.zzc);
        }
        return zza2;
    }

    public static int zza(zzalv zzalvVar, byte[] bArr, int i10, int i11, zzaik zzaikVar) {
        Object zza2 = zzalvVar.zza();
        int zza3 = zza(zza2, zzalvVar, bArr, i10, i11, zzaikVar);
        zzalvVar.zzd(zza2);
        zzaikVar.zzc = zza2;
        return zza3;
    }

    public static int zza(byte[] bArr, int i10, zzakc<?> zzakcVar, zzaik zzaikVar) {
        zzajz zzajzVar = (zzajz) zzakcVar;
        int zzc = zzc(bArr, i10, zzaikVar);
        int i11 = zzaikVar.zza + zzc;
        while (zzc < i11) {
            zzc = zzc(bArr, zzc, zzaikVar);
            zzajzVar.zzc(zzaikVar.zza);
        }
        if (zzc == i11) {
            return zzc;
        }
        throw zzakf.zzj();
    }

    public static int zza(int i10, byte[] bArr, int i11, int i12, zzamn zzamnVar, zzaik zzaikVar) {
        if ((i10 >>> 3) == 0) {
            throw zzakf.zzc();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int zzd = zzd(bArr, i11, zzaikVar);
            zzamnVar.zza(i10, Long.valueOf(zzaikVar.zzb));
            return zzd;
        }
        if (i13 == 1) {
            zzamnVar.zza(i10, Long.valueOf(zzd(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int zzc = zzc(bArr, i11, zzaikVar);
            int i14 = zzaikVar.zza;
            if (i14 >= 0) {
                if (i14 > bArr.length - zzc) {
                    throw zzakf.zzj();
                }
                if (i14 == 0) {
                    zzamnVar.zza(i10, zzaip.zza);
                } else {
                    zzamnVar.zza(i10, zzaip.zza(bArr, zzc, i14));
                }
                return zzc + i14;
            }
            throw zzakf.zzf();
        }
        if (i13 != 3) {
            if (i13 == 5) {
                zzamnVar.zza(i10, Integer.valueOf(zzc(bArr, i11)));
                return i11 + 4;
            }
            throw zzakf.zzc();
        }
        zzamn zzd2 = zzamn.zzd();
        int i15 = (i10 & (-8)) | 4;
        int i16 = zzaikVar.zze + 1;
        zzaikVar.zze = i16;
        zza(i16);
        int i17 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int zzc2 = zzc(bArr, i11, zzaikVar);
            int i18 = zzaikVar.zza;
            i17 = i18;
            if (i18 == i15) {
                i11 = zzc2;
                break;
            }
            int zza2 = zza(i17, bArr, zzc2, i12, zzd2, zzaikVar);
            i17 = i18;
            i11 = zza2;
        }
        zzaikVar.zze--;
        if (i11 <= i12 && i17 == i15) {
            zzamnVar.zza(i10, zzd2);
            return i11;
        }
        throw zzakf.zzg();
    }

    public static int zza(int i10, byte[] bArr, int i11, zzaik zzaikVar) {
        int i12 = i10 & ModuleDescriptor.MODULE_VERSION;
        int i13 = i11 + 1;
        byte b9 = bArr[i11];
        if (b9 >= 0) {
            zzaikVar.zza = i12 | (b9 << 7);
            return i13;
        }
        int i14 = i12 | ((b9 & Byte.MAX_VALUE) << 7);
        int i15 = i13 + 1;
        byte b10 = bArr[i13];
        if (b10 >= 0) {
            zzaikVar.zza = i14 | (b10 << 14);
            return i15;
        }
        int i16 = i14 | ((b10 & Byte.MAX_VALUE) << 14);
        int i17 = i15 + 1;
        byte b11 = bArr[i15];
        if (b11 >= 0) {
            zzaikVar.zza = i16 | (b11 << 21);
            return i17;
        }
        int i18 = i16 | ((b11 & Byte.MAX_VALUE) << 21);
        int i19 = i17 + 1;
        byte b12 = bArr[i17];
        if (b12 >= 0) {
            zzaikVar.zza = i18 | (b12 << 28);
            return i19;
        }
        int i20 = i18 | ((b12 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                zzaikVar.zza = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static int zza(int i10, byte[] bArr, int i11, int i12, zzakc<?> zzakcVar, zzaik zzaikVar) {
        zzajz zzajzVar = (zzajz) zzakcVar;
        int zzc = zzc(bArr, i11, zzaikVar);
        zzajzVar.zzc(zzaikVar.zza);
        while (zzc < i12) {
            int zzc2 = zzc(bArr, zzc, zzaikVar);
            if (i10 != zzaikVar.zza) {
                break;
            }
            zzc = zzc(bArr, zzc2, zzaikVar);
            zzajzVar.zzc(zzaikVar.zza);
        }
        return zzc;
    }

    public static int zza(Object obj, zzalv zzalvVar, byte[] bArr, int i10, int i11, int i12, zzaik zzaikVar) {
        zzalg zzalgVar = (zzalg) zzalvVar;
        int i13 = zzaikVar.zze + 1;
        zzaikVar.zze = i13;
        zza(i13);
        int zza2 = zzalgVar.zza((zzalg) obj, bArr, i10, i11, i12, zzaikVar);
        zzaikVar.zze--;
        zzaikVar.zzc = obj;
        return zza2;
    }

    public static int zza(Object obj, zzalv zzalvVar, byte[] bArr, int i10, int i11, zzaik zzaikVar) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = zza(i13, bArr, i12, zzaikVar);
            i13 = zzaikVar.zza;
        }
        int i14 = i12;
        if (i13 >= 0 && i13 <= i11 - i14) {
            int i15 = zzaikVar.zze + 1;
            zzaikVar.zze = i15;
            zza(i15);
            int i16 = i13 + i14;
            zzalvVar.zza(obj, bArr, i14, i16, zzaikVar);
            zzaikVar.zze--;
            zzaikVar.zzc = obj;
            return i16;
        }
        throw zzakf.zzj();
    }

    public static int zza(int i10, byte[] bArr, int i11, int i12, zzaik zzaikVar) {
        if ((i10 >>> 3) == 0) {
            throw zzakf.zzc();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return zzd(bArr, i11, zzaikVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return zzc(bArr, i11, zzaikVar) + zzaikVar.zza;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw zzakf.zzc();
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = zzc(bArr, i11, zzaikVar);
            i15 = zzaikVar.zza;
            if (i15 == i14) {
                break;
            }
            i11 = zza(i15, bArr, i11, i12, zzaikVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw zzakf.zzg();
        }
        return i11;
    }

    private static void zza(int i10) {
        if (i10 >= zza) {
            throw zzakf.zzh();
        }
    }
}
