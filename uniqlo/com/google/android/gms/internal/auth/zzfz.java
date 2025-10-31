package com.google.android.gms.internal.auth;

import a2.p;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class zzfz<T> implements zzgh<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhi.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfw zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzfk zzl;
    private final zzgy zzm;
    private final zzel zzn;
    private final zzgb zzo;
    private final zzfr zzp;

    private zzfz(int[] iArr, Object[] objArr, int i10, int i11, zzfw zzfwVar, boolean z10, boolean z11, int[] iArr2, int i12, int i13, zzgb zzgbVar, zzfk zzfkVar, zzgy zzgyVar, zzel zzelVar, zzfr zzfrVar, byte[] bArr) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzh = z10;
        this.zzi = iArr2;
        this.zzj = i12;
        this.zzk = i13;
        this.zzo = zzgbVar;
        this.zzl = zzfkVar;
        this.zzm = zzgyVar;
        this.zzn = zzelVar;
        this.zzg = zzfwVar;
        this.zzp = zzfrVar;
    }

    private static Field zzA(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder n10 = p.n("Field ", str, " for ", name, " not found. Known fields are ");
            n10.append(arrays);
            throw new RuntimeException(n10.toString());
        }
    }

    private final void zzB(Object obj, Object obj2, int i10) {
        long zzv = zzv(i10) & 1048575;
        if (!zzG(obj2, i10)) {
            return;
        }
        Object zzf = zzhi.zzf(obj, zzv);
        Object zzf2 = zzhi.zzf(obj2, zzv);
        if (zzf != null && zzf2 != null) {
            zzhi.zzp(obj, zzv, zzez.zzg(zzf, zzf2));
            zzD(obj, i10);
        } else if (zzf2 != null) {
            zzhi.zzp(obj, zzv, zzf2);
            zzD(obj, i10);
        }
    }

    private final void zzC(Object obj, Object obj2, int i10) {
        Object obj3;
        int zzv = zzv(i10);
        int i11 = this.zzc[i10];
        long j10 = zzv & 1048575;
        if (!zzJ(obj2, i11, i10)) {
            return;
        }
        if (zzJ(obj, i11, i10)) {
            obj3 = zzhi.zzf(obj, j10);
        } else {
            obj3 = null;
        }
        Object zzf = zzhi.zzf(obj2, j10);
        if (obj3 != null && zzf != null) {
            zzhi.zzp(obj, j10, zzez.zzg(obj3, zzf));
            zzE(obj, i11, i10);
        } else if (zzf != null) {
            zzhi.zzp(obj, j10, zzf);
            zzE(obj, i11, i10);
        }
    }

    private final void zzD(Object obj, int i10) {
        int zzs = zzs(i10);
        long j10 = 1048575 & zzs;
        if (j10 == 1048575) {
            return;
        }
        zzhi.zzn(obj, j10, (1 << (zzs >>> 20)) | zzhi.zzc(obj, j10));
    }

    private final void zzE(Object obj, int i10, int i11) {
        zzhi.zzn(obj, zzs(i11) & 1048575, i10);
    }

    private final boolean zzF(Object obj, Object obj2, int i10) {
        if (zzG(obj, i10) == zzG(obj2, i10)) {
            return true;
        }
        return false;
    }

    private final boolean zzG(Object obj, int i10) {
        int zzs = zzs(i10);
        long j10 = zzs & 1048575;
        if (j10 == 1048575) {
            int zzv = zzv(i10);
            long j11 = zzv & 1048575;
            switch (zzu(zzv)) {
                case 0:
                    if (Double.doubleToRawLongBits(zzhi.zza(obj, j11)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(zzhi.zzb(obj, j11)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (zzhi.zzd(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (zzhi.zzd(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (zzhi.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (zzhi.zzd(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (zzhi.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return zzhi.zzt(obj, j11);
                case 8:
                    Object zzf = zzhi.zzf(obj, j11);
                    if (zzf instanceof String) {
                        if (((String) zzf).isEmpty()) {
                            return false;
                        }
                        return true;
                    }
                    if (zzf instanceof zzee) {
                        if (zzee.zzb.equals(zzf)) {
                            return false;
                        }
                        return true;
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (zzhi.zzf(obj, j11) == null) {
                        return false;
                    }
                    return true;
                case 10:
                    if (zzee.zzb.equals(zzhi.zzf(obj, j11))) {
                        return false;
                    }
                    return true;
                case 11:
                    if (zzhi.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 12:
                    if (zzhi.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (zzhi.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (zzhi.zzd(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (zzhi.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (zzhi.zzd(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (zzhi.zzf(obj, j11) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        }
        if ((zzhi.zzc(obj, j10) & (1 << (zzs >>> 20))) == 0) {
            return false;
        }
        return true;
    }

    private final boolean zzH(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return zzG(obj, i10);
        }
        if ((i12 & i13) != 0) {
            return true;
        }
        return false;
    }

    private static boolean zzI(Object obj, int i10, zzgh zzghVar) {
        return zzghVar.zzi(zzhi.zzf(obj, i10 & 1048575));
    }

    private final boolean zzJ(Object obj, int i10, int i11) {
        if (zzhi.zzc(obj, zzs(i11) & 1048575) == i10) {
            return true;
        }
        return false;
    }

    public static zzgz zzc(Object obj) {
        zzeu zzeuVar = (zzeu) obj;
        zzgz zzgzVar = zzeuVar.zzc;
        if (zzgzVar == zzgz.zza()) {
            zzgz zzc = zzgz.zzc();
            zzeuVar.zzc = zzc;
            return zzc;
        }
        return zzgzVar;
    }

    public static zzfz zzj(Class cls, zzft zzftVar, zzgb zzgbVar, zzfk zzfkVar, zzgy zzgyVar, zzel zzelVar, zzfr zzfrVar) {
        if (zzftVar instanceof zzgg) {
            return zzk((zzgg) zzftVar, zzgbVar, zzfkVar, zzgyVar, zzelVar, zzfrVar);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0261  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzfz zzk(zzgg zzggVar, zzgb zzgbVar, zzfk zzfkVar, zzgy zzgyVar, zzel zzelVar, zzfr zzfrVar) {
        int i10;
        int charAt;
        int charAt2;
        int charAt3;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        char charAt4;
        int i16;
        char charAt5;
        int i17;
        char charAt6;
        int i18;
        char charAt7;
        int i19;
        char charAt8;
        int i20;
        char charAt9;
        int i21;
        char charAt10;
        int i22;
        char charAt11;
        int i23;
        int i24;
        int i25;
        int[] iArr2;
        int i26;
        int i27;
        int i28;
        int objectFieldOffset;
        Object[] objArr;
        int i29;
        int i30;
        int i31;
        int i32;
        Field zzA;
        char charAt12;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field zzA2;
        Object obj2;
        Field zzA3;
        int i36;
        char charAt13;
        int i37;
        char charAt14;
        int i38;
        char charAt15;
        int i39;
        char charAt16;
        boolean z10 = zzggVar.zzc() == 2;
        String zzd = zzggVar.zzd();
        int length = zzd.length();
        char c10 = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (zzd.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int charAt17 = zzd.charAt(i10);
        if (charAt17 >= 55296) {
            int i42 = charAt17 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                charAt16 = zzd.charAt(i41);
                if (charAt16 < 55296) {
                    break;
                }
                i42 |= (charAt16 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            charAt17 = i42 | (charAt16 << i43);
            i41 = i39;
        }
        if (charAt17 == 0) {
            charAt = 0;
            i14 = 0;
            charAt2 = 0;
            i13 = 0;
            charAt3 = 0;
            i11 = 0;
            iArr = zza;
            i12 = 0;
        } else {
            int i44 = i41 + 1;
            int charAt18 = zzd.charAt(i41);
            if (charAt18 >= 55296) {
                int i45 = charAt18 & 8191;
                int i46 = 13;
                while (true) {
                    i22 = i44 + 1;
                    charAt11 = zzd.charAt(i44);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i45 |= (charAt11 & 8191) << i46;
                    i46 += 13;
                    i44 = i22;
                }
                charAt18 = i45 | (charAt11 << i46);
                i44 = i22;
            }
            int i47 = i44 + 1;
            int charAt19 = zzd.charAt(i44);
            if (charAt19 >= 55296) {
                int i48 = charAt19 & 8191;
                int i49 = 13;
                while (true) {
                    i21 = i47 + 1;
                    charAt10 = zzd.charAt(i47);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i48 |= (charAt10 & 8191) << i49;
                    i49 += 13;
                    i47 = i21;
                }
                charAt19 = i48 | (charAt10 << i49);
                i47 = i21;
            }
            int i50 = i47 + 1;
            charAt = zzd.charAt(i47);
            if (charAt >= 55296) {
                int i51 = charAt & 8191;
                int i52 = 13;
                while (true) {
                    i20 = i50 + 1;
                    charAt9 = zzd.charAt(i50);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i51 |= (charAt9 & 8191) << i52;
                    i52 += 13;
                    i50 = i20;
                }
                charAt = i51 | (charAt9 << i52);
                i50 = i20;
            }
            int i53 = i50 + 1;
            int charAt20 = zzd.charAt(i50);
            if (charAt20 >= 55296) {
                int i54 = charAt20 & 8191;
                int i55 = 13;
                while (true) {
                    i19 = i53 + 1;
                    charAt8 = zzd.charAt(i53);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i54 |= (charAt8 & 8191) << i55;
                    i55 += 13;
                    i53 = i19;
                }
                charAt20 = i54 | (charAt8 << i55);
                i53 = i19;
            }
            int i56 = i53 + 1;
            charAt2 = zzd.charAt(i53);
            if (charAt2 >= 55296) {
                int i57 = charAt2 & 8191;
                int i58 = 13;
                while (true) {
                    i18 = i56 + 1;
                    charAt7 = zzd.charAt(i56);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i57 |= (charAt7 & 8191) << i58;
                    i58 += 13;
                    i56 = i18;
                }
                charAt2 = i57 | (charAt7 << i58);
                i56 = i18;
            }
            int i59 = i56 + 1;
            int charAt21 = zzd.charAt(i56);
            if (charAt21 >= 55296) {
                int i60 = charAt21 & 8191;
                int i61 = 13;
                while (true) {
                    i17 = i59 + 1;
                    charAt6 = zzd.charAt(i59);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i60 |= (charAt6 & 8191) << i61;
                    i61 += 13;
                    i59 = i17;
                }
                charAt21 = i60 | (charAt6 << i61);
                i59 = i17;
            }
            int i62 = i59 + 1;
            int charAt22 = zzd.charAt(i59);
            if (charAt22 >= 55296) {
                int i63 = charAt22 & 8191;
                int i64 = 13;
                while (true) {
                    i16 = i62 + 1;
                    charAt5 = zzd.charAt(i62);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i63 |= (charAt5 & 8191) << i64;
                    i64 += 13;
                    i62 = i16;
                }
                charAt22 = i63 | (charAt5 << i64);
                i62 = i16;
            }
            int i65 = i62 + 1;
            charAt3 = zzd.charAt(i62);
            if (charAt3 >= 55296) {
                int i66 = charAt3 & 8191;
                int i67 = 13;
                while (true) {
                    i15 = i65 + 1;
                    charAt4 = zzd.charAt(i65);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i66 |= (charAt4 & 8191) << i67;
                    i67 += 13;
                    i65 = i15;
                }
                charAt3 = i66 | (charAt4 << i67);
                i65 = i15;
            }
            iArr = new int[charAt3 + charAt21 + charAt22];
            i11 = charAt18 + charAt18 + charAt19;
            i12 = charAt18;
            i41 = i65;
            int i68 = charAt21;
            i13 = charAt20;
            i14 = i68;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzggVar.zze();
        Class<?> cls = zzggVar.zza().getClass();
        int[] iArr3 = new int[charAt2 * 3];
        Object[] objArr2 = new Object[charAt2 + charAt2];
        int i69 = charAt3 + i14;
        int i70 = charAt3;
        int i71 = i69;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int charAt23 = zzd.charAt(i41);
            if (charAt23 >= c10) {
                int i75 = charAt23 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    charAt15 = zzd.charAt(i76);
                    if (charAt15 < c10) {
                        break;
                    }
                    i75 |= (charAt15 & 8191) << i77;
                    i77 += 13;
                    i76 = i38;
                }
                charAt23 = i75 | (charAt15 << i77);
                i23 = i38;
            } else {
                i23 = i74;
            }
            int i78 = i23 + 1;
            int charAt24 = zzd.charAt(i23);
            if (charAt24 >= c10) {
                int i79 = charAt24 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    charAt14 = zzd.charAt(i80);
                    i24 = length;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i79 |= (charAt14 & 8191) << i81;
                    i81 += 13;
                    i80 = i37;
                    length = i24;
                }
                charAt24 = i79 | (charAt14 << i81);
                i25 = i37;
            } else {
                i24 = length;
                i25 = i78;
            }
            int i82 = charAt24 & 255;
            int i83 = charAt3;
            if ((charAt24 & 1024) != 0) {
                iArr[i73] = i72;
                i73++;
            }
            if (i82 >= 51) {
                int i84 = i25 + 1;
                int charAt25 = zzd.charAt(i25);
                if (charAt25 >= 55296) {
                    int i85 = charAt25 & 8191;
                    int i86 = i84;
                    int i87 = 13;
                    while (true) {
                        i36 = i86 + 1;
                        charAt13 = zzd.charAt(i86);
                        i27 = i13;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i85 |= (charAt13 & 8191) << i87;
                        i87 += 13;
                        i86 = i36;
                        i13 = i27;
                    }
                    charAt25 = i85 | (charAt13 << i87);
                    i34 = i36;
                } else {
                    i27 = i13;
                    i34 = i84;
                }
                int i88 = i82 - 51;
                i31 = i34;
                if (i88 == 9 || i88 == 17) {
                    int i89 = i72 / 3;
                    i35 = i11 + 1;
                    objArr2[i89 + i89 + 1] = zze[i11];
                } else {
                    if (i88 == 12 && !z10) {
                        int i90 = i72 / 3;
                        i35 = i11 + 1;
                        objArr2[i90 + i90 + 1] = zze[i11];
                    }
                    int i91 = charAt25 + charAt25;
                    obj = zze[i91];
                    if (!(obj instanceof Field)) {
                        zzA2 = (Field) obj;
                    } else {
                        zzA2 = zzA(cls, (String) obj);
                        zze[i91] = zzA2;
                    }
                    iArr2 = iArr3;
                    i26 = charAt;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzA2);
                    int i92 = i91 + 1;
                    obj2 = zze[i92];
                    if (!(obj2 instanceof Field)) {
                        zzA3 = (Field) obj2;
                    } else {
                        zzA3 = zzA(cls, (String) obj2);
                        zze[i92] = zzA3;
                    }
                    i30 = (int) unsafe.objectFieldOffset(zzA3);
                    objArr = objArr2;
                    objectFieldOffset = objectFieldOffset2;
                    i32 = 0;
                }
                i11 = i35;
                int i912 = charAt25 + charAt25;
                obj = zze[i912];
                if (!(obj instanceof Field)) {
                }
                iArr2 = iArr3;
                i26 = charAt;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzA2);
                int i922 = i912 + 1;
                obj2 = zze[i922];
                if (!(obj2 instanceof Field)) {
                }
                i30 = (int) unsafe.objectFieldOffset(zzA3);
                objArr = objArr2;
                objectFieldOffset = objectFieldOffset22;
                i32 = 0;
            } else {
                iArr2 = iArr3;
                i26 = charAt;
                i27 = i13;
                int i93 = i11 + 1;
                Field zzA4 = zzA(cls, (String) zze[i11]);
                if (i82 == 9 || i82 == 17) {
                    int i94 = i72 / 3;
                    objArr2[i94 + i94 + 1] = zzA4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        int i95 = i72 / 3;
                        i33 = i93 + 1;
                        objArr2[i95 + i95 + 1] = zze[i93];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        if (!z10) {
                            int i96 = i72 / 3;
                            i33 = i93 + 1;
                            objArr2[i96 + i96 + 1] = zze[i93];
                        }
                    } else if (i82 == 50) {
                        int i97 = i70 + 1;
                        iArr[i70] = i72;
                        int i98 = i72 / 3;
                        int i99 = i98 + i98;
                        int i100 = i93 + 1;
                        objArr2[i99] = zze[i93];
                        if ((charAt24 & 2048) != 0) {
                            i93 = i100 + 1;
                            objArr2[i99 + 1] = zze[i100];
                            i70 = i97;
                        } else {
                            i70 = i97;
                            i28 = i100;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzA4);
                            objArr = objArr2;
                            if ((charAt24 & 4096) == 4096 || i82 > 17) {
                                i29 = i28;
                                i30 = 1048575;
                                i31 = i25;
                                i32 = 0;
                            } else {
                                int i101 = i25 + 1;
                                int charAt26 = zzd.charAt(i25);
                                if (charAt26 >= 55296) {
                                    int i102 = charAt26 & 8191;
                                    int i103 = 13;
                                    while (true) {
                                        i31 = i101 + 1;
                                        charAt12 = zzd.charAt(i101);
                                        if (charAt12 < 55296) {
                                            break;
                                        }
                                        i102 |= (charAt12 & 8191) << i103;
                                        i103 += 13;
                                        i101 = i31;
                                    }
                                    charAt26 = i102 | (charAt12 << i103);
                                } else {
                                    i31 = i101;
                                }
                                int i104 = (charAt26 / 32) + i12 + i12;
                                Object obj3 = zze[i104];
                                if (obj3 instanceof Field) {
                                    zzA = (Field) obj3;
                                } else {
                                    zzA = zzA(cls, (String) obj3);
                                    zze[i104] = zzA;
                                }
                                i29 = i28;
                                i30 = (int) unsafe.objectFieldOffset(zzA);
                                i32 = charAt26 % 32;
                            }
                            if (i82 >= 18 && i82 <= 49) {
                                iArr[i71] = objectFieldOffset;
                                i71++;
                            }
                            i11 = i29;
                        }
                    }
                    i28 = i33;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzA4);
                    objArr = objArr2;
                    if ((charAt24 & 4096) == 4096) {
                    }
                    i29 = i28;
                    i30 = 1048575;
                    i31 = i25;
                    i32 = 0;
                    if (i82 >= 18) {
                        iArr[i71] = objectFieldOffset;
                        i71++;
                    }
                    i11 = i29;
                }
                i28 = i93;
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzA4);
                objArr = objArr2;
                if ((charAt24 & 4096) == 4096) {
                }
                i29 = i28;
                i30 = 1048575;
                i31 = i25;
                i32 = 0;
                if (i82 >= 18) {
                }
                i11 = i29;
            }
            int i105 = i72 + 1;
            iArr2[i72] = charAt23;
            int i106 = i105 + 1;
            iArr2[i105] = ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 512) != 0 ? 536870912 : 0) | (i82 << 20) | objectFieldOffset;
            i72 = i106 + 1;
            iArr2[i106] = (i32 << 20) | i30;
            charAt = i26;
            charAt3 = i83;
            i41 = i31;
            length = i24;
            objArr2 = objArr;
            iArr3 = iArr2;
            i13 = i27;
            c10 = 55296;
        }
        return new zzfz(iArr3, objArr2, charAt, i13, zzggVar.zza(), z10, false, iArr, charAt3, i69, zzgbVar, zzfkVar, zzgyVar, zzelVar, zzfrVar, null);
    }

    private static int zzl(Object obj, long j10) {
        return ((Integer) zzhi.zzf(obj, j10)).intValue();
    }

    private final int zzm(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, zzds zzdsVar) {
        Unsafe unsafe = zzb;
        Object zzz = zzz(i12);
        Object object = unsafe.getObject(obj, j10);
        if (!((zzfq) object).zze()) {
            zzfq zzb2 = zzfq.zza().zzb();
            zzfr.zza(zzb2, object);
            unsafe.putObject(obj, j10, zzb2);
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0023. Please report as an issue. */
    private final int zzn(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zzds zzdsVar) {
        boolean z10;
        Object obj2;
        Object obj3;
        Unsafe unsafe = zzb;
        long j11 = this.zzc[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 == 1) {
                    unsafe.putObject(obj, j10, Double.valueOf(Double.longBitsToDouble(zzdt.zzn(bArr, i10))));
                    unsafe.putInt(obj, j11, i13);
                    return i10 + 8;
                }
                return i10;
            case 52:
                if (i14 == 5) {
                    unsafe.putObject(obj, j10, Float.valueOf(Float.intBitsToFloat(zzdt.zzb(bArr, i10))));
                    unsafe.putInt(obj, j11, i13);
                    return i10 + 4;
                }
                return i10;
            case 53:
            case 54:
                if (i14 == 0) {
                    int zzm = zzdt.zzm(bArr, i10, zzdsVar);
                    unsafe.putObject(obj, j10, Long.valueOf(zzdsVar.zzb));
                    unsafe.putInt(obj, j11, i13);
                    return zzm;
                }
                return i10;
            case 55:
            case 62:
                if (i14 == 0) {
                    int zzj = zzdt.zzj(bArr, i10, zzdsVar);
                    unsafe.putObject(obj, j10, Integer.valueOf(zzdsVar.zza));
                    unsafe.putInt(obj, j11, i13);
                    return zzj;
                }
                return i10;
            case 56:
            case 65:
                if (i14 == 1) {
                    unsafe.putObject(obj, j10, Long.valueOf(zzdt.zzn(bArr, i10)));
                    unsafe.putInt(obj, j11, i13);
                    return i10 + 8;
                }
                return i10;
            case 57:
            case 64:
                if (i14 == 5) {
                    unsafe.putObject(obj, j10, Integer.valueOf(zzdt.zzb(bArr, i10)));
                    unsafe.putInt(obj, j11, i13);
                    return i10 + 4;
                }
                return i10;
            case 58:
                if (i14 == 0) {
                    int zzm2 = zzdt.zzm(bArr, i10, zzdsVar);
                    if (zzdsVar.zzb != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    unsafe.putObject(obj, j10, Boolean.valueOf(z10));
                    unsafe.putInt(obj, j11, i13);
                    return zzm2;
                }
                return i10;
            case 59:
                if (i14 == 2) {
                    int zzj2 = zzdt.zzj(bArr, i10, zzdsVar);
                    int i18 = zzdsVar.zza;
                    if (i18 == 0) {
                        unsafe.putObject(obj, j10, "");
                    } else {
                        if ((i15 & 536870912) != 0 && !zzhm.zzd(bArr, zzj2, zzj2 + i18)) {
                            throw zzfa.zzb();
                        }
                        unsafe.putObject(obj, j10, new String(bArr, zzj2, i18, zzez.zzb));
                        zzj2 += i18;
                    }
                    unsafe.putInt(obj, j11, i13);
                    return zzj2;
                }
                return i10;
            case 60:
                if (i14 == 2) {
                    int zzd = zzdt.zzd(zzy(i17), bArr, i10, i11, zzdsVar);
                    if (unsafe.getInt(obj, j11) == i13) {
                        obj2 = unsafe.getObject(obj, j10);
                    } else {
                        obj2 = null;
                    }
                    if (obj2 == null) {
                        unsafe.putObject(obj, j10, zzdsVar.zzc);
                    } else {
                        unsafe.putObject(obj, j10, zzez.zzg(obj2, zzdsVar.zzc));
                    }
                    unsafe.putInt(obj, j11, i13);
                    return zzd;
                }
                return i10;
            case 61:
                if (i14 == 2) {
                    int zza2 = zzdt.zza(bArr, i10, zzdsVar);
                    unsafe.putObject(obj, j10, zzdsVar.zzc);
                    unsafe.putInt(obj, j11, i13);
                    return zza2;
                }
                return i10;
            case 63:
                if (i14 == 0) {
                    int zzj3 = zzdt.zzj(bArr, i10, zzdsVar);
                    int i19 = zzdsVar.zza;
                    zzex zzx = zzx(i17);
                    if (zzx != null && !zzx.zza()) {
                        zzc(obj).zzf(i12, Long.valueOf(i19));
                    } else {
                        unsafe.putObject(obj, j10, Integer.valueOf(i19));
                        unsafe.putInt(obj, j11, i13);
                    }
                    return zzj3;
                }
                return i10;
            case 66:
                if (i14 == 0) {
                    int zzj4 = zzdt.zzj(bArr, i10, zzdsVar);
                    unsafe.putObject(obj, j10, Integer.valueOf(zzei.zzb(zzdsVar.zza)));
                    unsafe.putInt(obj, j11, i13);
                    return zzj4;
                }
                return i10;
            case 67:
                if (i14 == 0) {
                    int zzm3 = zzdt.zzm(bArr, i10, zzdsVar);
                    unsafe.putObject(obj, j10, Long.valueOf(zzei.zzc(zzdsVar.zzb)));
                    unsafe.putInt(obj, j11, i13);
                    return zzm3;
                }
                return i10;
            case 68:
                if (i14 == 3) {
                    int zzc = zzdt.zzc(zzy(i17), bArr, i10, i11, (i12 & (-8)) | 4, zzdsVar);
                    if (unsafe.getInt(obj, j11) == i13) {
                        obj3 = unsafe.getObject(obj, j10);
                    } else {
                        obj3 = null;
                    }
                    if (obj3 == null) {
                        unsafe.putObject(obj, j10, zzdsVar.zzc);
                    } else {
                        unsafe.putObject(obj, j10, zzez.zzg(obj3, zzdsVar.zzc));
                    }
                    unsafe.putInt(obj, j11, i13);
                    return zzc;
                }
                return i10;
            default:
                return i10;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:68:0x0080. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v22, types: [int] */
    private final int zzo(Object obj, byte[] bArr, int i10, int i11, zzds zzdsVar) {
        byte b9;
        int i12;
        int zzq;
        int i13;
        int i14;
        int i15;
        Unsafe unsafe;
        int i16;
        int i17;
        int i18;
        int i19;
        int zzm;
        boolean z10;
        int zzd;
        int i20;
        int i21;
        int i22;
        int i23;
        zzfz<T> zzfzVar = this;
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i24 = i11;
        zzds zzdsVar2 = zzdsVar;
        Unsafe unsafe2 = zzb;
        int i25 = 1048575;
        int i26 = -1;
        int i27 = i10;
        int i28 = -1;
        int i29 = 1048575;
        int i30 = 0;
        int i31 = 0;
        while (i27 < i24) {
            int i32 = i27 + 1;
            byte b10 = bArr2[i27];
            if (b10 < 0) {
                i12 = zzdt.zzk(b10, bArr2, i32, zzdsVar2);
                b9 = zzdsVar2.zza;
            } else {
                b9 = b10;
                i12 = i32;
            }
            int i33 = b9 >>> 3;
            int i34 = b9 & 7;
            if (i33 > i28) {
                zzq = zzfzVar.zzr(i33, i30 / 3);
            } else {
                zzq = zzfzVar.zzq(i33);
            }
            int i35 = zzq;
            if (i35 == i26) {
                i13 = i12;
                i14 = i33;
                i15 = i26;
                unsafe = unsafe2;
                i16 = 0;
            } else {
                int[] iArr = zzfzVar.zzc;
                int i36 = iArr[i35 + 1];
                int zzu = zzu(i36);
                long j10 = i36 & i25;
                if (zzu <= 17) {
                    int i37 = iArr[i35 + 2];
                    int i38 = 1 << (i37 >>> 20);
                    int i39 = i37 & 1048575;
                    if (i39 != i29) {
                        if (i29 != 1048575) {
                            unsafe2.putInt(obj2, i29, i31);
                        }
                        if (i39 != 1048575) {
                            i31 = unsafe2.getInt(obj2, i39);
                        }
                        i29 = i39;
                    }
                    switch (zzu) {
                        case 0:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i18 = i12;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 1) {
                                zzhi.zzl(obj2, j10, Double.longBitsToDouble(zzdt.zzn(bArr2, i18)));
                                i27 = i18 + 8;
                                i31 |= i38;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 1:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i18 = i12;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 5) {
                                zzhi.zzm(obj2, j10, Float.intBitsToFloat(zzdt.zzb(bArr2, i18)));
                                i27 = i18 + 4;
                                i31 |= i38;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i18 = i12;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 0) {
                                zzm = zzdt.zzm(bArr2, i18, zzdsVar2);
                                unsafe2.putLong(obj, j10, zzdsVar2.zzb);
                                i31 |= i38;
                                i27 = zzm;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 4:
                        case 11:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i18 = i12;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 0) {
                                i27 = zzdt.zzj(bArr2, i18, zzdsVar2);
                                unsafe2.putInt(obj2, j10, zzdsVar2.zza);
                                i31 |= i38;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 1) {
                                i18 = i12;
                                unsafe2.putLong(obj, j10, zzdt.zzn(bArr2, i12));
                                i27 = i18 + 8;
                                i31 |= i38;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i18 = i12;
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 5) {
                                unsafe2.putInt(obj2, j10, zzdt.zzb(bArr2, i12));
                                i27 = i12 + 4;
                                i31 |= i38;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i18 = i12;
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 7:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 0) {
                                i27 = zzdt.zzm(bArr2, i12, zzdsVar2);
                                if (zzdsVar2.zzb != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                zzhi.zzk(obj2, j10, z10);
                                i31 |= i38;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i18 = i12;
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 8:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 2) {
                                if ((536870912 & i36) == 0) {
                                    i27 = zzdt.zzg(bArr2, i12, zzdsVar2);
                                } else {
                                    i27 = zzdt.zzh(bArr2, i12, zzdsVar2);
                                }
                                unsafe2.putObject(obj2, j10, zzdsVar2.zzc);
                                i31 |= i38;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i18 = i12;
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 9:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 2) {
                                zzd = zzdt.zzd(zzfzVar.zzy(i17), bArr2, i12, i24, zzdsVar2);
                                Object object = unsafe2.getObject(obj2, j10);
                                if (object == null) {
                                    unsafe2.putObject(obj2, j10, zzdsVar2.zzc);
                                } else {
                                    unsafe2.putObject(obj2, j10, zzez.zzg(object, zzdsVar2.zzc));
                                }
                                i31 |= i38;
                                i27 = zzd;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i18 = i12;
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 10:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 2) {
                                zzd = zzdt.zza(bArr2, i12, zzdsVar2);
                                unsafe2.putObject(obj2, j10, zzdsVar2.zzc);
                                i31 |= i38;
                                i27 = zzd;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i18 = i12;
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 12:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 0) {
                                zzd = zzdt.zzj(bArr2, i12, zzdsVar2);
                                unsafe2.putInt(obj2, j10, zzdsVar2.zza);
                                i31 |= i38;
                                i27 = zzd;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i18 = i12;
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 15:
                            zzdsVar2 = zzdsVar;
                            i17 = i35;
                            i19 = 1048575;
                            i14 = i33;
                            if (i34 == 0) {
                                zzd = zzdt.zzj(bArr2, i12, zzdsVar2);
                                unsafe2.putInt(obj2, j10, zzei.zzb(zzdsVar2.zza));
                                i31 |= i38;
                                i27 = zzd;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i18 = i12;
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        case 16:
                            if (i34 == 0) {
                                zzdsVar2 = zzdsVar;
                                zzm = zzdt.zzm(bArr2, i12, zzdsVar2);
                                i17 = i35;
                                i14 = i33;
                                i19 = 1048575;
                                unsafe2.putLong(obj, j10, zzei.zzc(zzdsVar2.zzb));
                                i31 |= i38;
                                i27 = zzm;
                                i30 = i17;
                                i28 = i14;
                                i25 = i19;
                                i26 = -1;
                                break;
                            } else {
                                i14 = i33;
                                i17 = i35;
                                i18 = i12;
                                i13 = i18;
                                unsafe = unsafe2;
                                i16 = i17;
                                i15 = -1;
                                break;
                            }
                        default:
                            i14 = i33;
                            i17 = i35;
                            i18 = i12;
                            i13 = i18;
                            unsafe = unsafe2;
                            i16 = i17;
                            i15 = -1;
                            break;
                    }
                } else {
                    zzdsVar2 = zzdsVar;
                    i17 = i35;
                    int i40 = i12;
                    i19 = 1048575;
                    i14 = i33;
                    if (zzu == 27) {
                        if (i34 == 2) {
                            zzey zzeyVar = (zzey) unsafe2.getObject(obj2, j10);
                            if (!zzeyVar.zzc()) {
                                int size = zzeyVar.size();
                                if (size == 0) {
                                    i23 = 10;
                                } else {
                                    i23 = size + size;
                                }
                                zzeyVar = zzeyVar.zzd(i23);
                                unsafe2.putObject(obj2, j10, zzeyVar);
                            }
                            i27 = zzdt.zze(zzfzVar.zzy(i17), b9, bArr, i40, i11, zzeyVar, zzdsVar);
                            i31 = i31;
                            i30 = i17;
                            i28 = i14;
                            i25 = i19;
                            i26 = -1;
                        } else {
                            i20 = i40;
                            i21 = i31;
                            i22 = i29;
                            unsafe = unsafe2;
                            i16 = i17;
                            i15 = -1;
                        }
                    } else if (zzu <= 49) {
                        i21 = i31;
                        i22 = i29;
                        i15 = -1;
                        unsafe = unsafe2;
                        i16 = i17;
                        i27 = zzp(obj, bArr, i40, i11, b9, i14, i34, i17, i36, zzu, j10, zzdsVar);
                        if (i27 != i40) {
                            obj2 = obj;
                            bArr2 = bArr;
                            i24 = i11;
                            zzdsVar2 = zzdsVar;
                            i29 = i22;
                            i26 = i15;
                            i28 = i14;
                            i31 = i21;
                            i30 = i16;
                            unsafe2 = unsafe;
                            i25 = 1048575;
                            zzfzVar = this;
                        } else {
                            i13 = i27;
                            i29 = i22;
                            i31 = i21;
                        }
                    } else {
                        i20 = i40;
                        i21 = i31;
                        i22 = i29;
                        unsafe = unsafe2;
                        i16 = i17;
                        i15 = -1;
                        if (zzu == 50) {
                            if (i34 == 2) {
                                i27 = zzm(obj, bArr, i20, i11, i16, j10, zzdsVar);
                                if (i27 != i20) {
                                    obj2 = obj;
                                    bArr2 = bArr;
                                    i24 = i11;
                                    zzdsVar2 = zzdsVar;
                                    i29 = i22;
                                    i26 = i15;
                                    i28 = i14;
                                    i31 = i21;
                                    i30 = i16;
                                    unsafe2 = unsafe;
                                    i25 = 1048575;
                                    zzfzVar = this;
                                } else {
                                    i13 = i27;
                                    i29 = i22;
                                    i31 = i21;
                                }
                            }
                        } else {
                            i27 = zzn(obj, bArr, i20, i11, b9, i14, i34, i36, zzu, j10, i16, zzdsVar);
                            if (i27 != i20) {
                                obj2 = obj;
                                bArr2 = bArr;
                                i24 = i11;
                                zzdsVar2 = zzdsVar;
                                i29 = i22;
                                i26 = i15;
                                i28 = i14;
                                i31 = i21;
                                i30 = i16;
                                unsafe2 = unsafe;
                                i25 = 1048575;
                                zzfzVar = this;
                            } else {
                                i13 = i27;
                                i29 = i22;
                                i31 = i21;
                            }
                        }
                    }
                    i13 = i20;
                    i29 = i22;
                    i31 = i21;
                }
            }
            i27 = zzdt.zzi(b9, bArr, i13, i11, zzc(obj), zzdsVar);
            zzfzVar = this;
            obj2 = obj;
            bArr2 = bArr;
            i24 = i11;
            zzdsVar2 = zzdsVar;
            i26 = i15;
            i28 = i14;
            i30 = i16;
            unsafe2 = unsafe;
            i25 = 1048575;
        }
        int i41 = i31;
        int i42 = i29;
        Unsafe unsafe3 = unsafe2;
        if (i42 != i25) {
            unsafe3.putInt(obj, i42, i41);
        }
        if (i27 == i11) {
            return i27;
        }
        throw zzfa.zzd();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0037. Please report as an issue. */
    private final int zzp(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, zzds zzdsVar) {
        int i17;
        int i18;
        int i19;
        int i20;
        int zzj;
        int i21 = i10;
        Unsafe unsafe = zzb;
        zzey zzeyVar = (zzey) unsafe.getObject(obj, j11);
        if (!zzeyVar.zzc()) {
            int size = zzeyVar.size();
            zzeyVar = zzeyVar.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j11, zzeyVar);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    zzej zzejVar = (zzej) zzeyVar;
                    int zzj2 = zzdt.zzj(bArr, i21, zzdsVar);
                    int i22 = zzdsVar.zza + zzj2;
                    while (zzj2 < i22) {
                        zzejVar.zze(Double.longBitsToDouble(zzdt.zzn(bArr, zzj2)));
                        zzj2 += 8;
                    }
                    if (zzj2 == i22) {
                        return zzj2;
                    }
                    throw zzfa.zzf();
                }
                if (i14 == 1) {
                    zzej zzejVar2 = (zzej) zzeyVar;
                    zzejVar2.zze(Double.longBitsToDouble(zzdt.zzn(bArr, i10)));
                    while (true) {
                        i17 = i21 + 8;
                        if (i17 < i11) {
                            i21 = zzdt.zzj(bArr, i17, zzdsVar);
                            if (i12 == zzdsVar.zza) {
                                zzejVar2.zze(Double.longBitsToDouble(zzdt.zzn(bArr, i21)));
                            }
                        }
                    }
                    return i17;
                }
                return i21;
            case 19:
            case 36:
                if (i14 == 2) {
                    zzeq zzeqVar = (zzeq) zzeyVar;
                    int zzj3 = zzdt.zzj(bArr, i21, zzdsVar);
                    int i23 = zzdsVar.zza + zzj3;
                    while (zzj3 < i23) {
                        zzeqVar.zze(Float.intBitsToFloat(zzdt.zzb(bArr, zzj3)));
                        zzj3 += 4;
                    }
                    if (zzj3 == i23) {
                        return zzj3;
                    }
                    throw zzfa.zzf();
                }
                if (i14 == 5) {
                    zzeq zzeqVar2 = (zzeq) zzeyVar;
                    zzeqVar2.zze(Float.intBitsToFloat(zzdt.zzb(bArr, i10)));
                    while (true) {
                        i18 = i21 + 4;
                        if (i18 < i11) {
                            i21 = zzdt.zzj(bArr, i18, zzdsVar);
                            if (i12 == zzdsVar.zza) {
                                zzeqVar2.zze(Float.intBitsToFloat(zzdt.zzb(bArr, i21)));
                            }
                        }
                    }
                    return i18;
                }
                return i21;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    zzfl zzflVar = (zzfl) zzeyVar;
                    int zzj4 = zzdt.zzj(bArr, i21, zzdsVar);
                    int i24 = zzdsVar.zza + zzj4;
                    while (zzj4 < i24) {
                        zzj4 = zzdt.zzm(bArr, zzj4, zzdsVar);
                        zzflVar.zze(zzdsVar.zzb);
                    }
                    if (zzj4 == i24) {
                        return zzj4;
                    }
                    throw zzfa.zzf();
                }
                if (i14 == 0) {
                    zzfl zzflVar2 = (zzfl) zzeyVar;
                    int zzm = zzdt.zzm(bArr, i21, zzdsVar);
                    zzflVar2.zze(zzdsVar.zzb);
                    while (zzm < i11) {
                        int zzj5 = zzdt.zzj(bArr, zzm, zzdsVar);
                        if (i12 != zzdsVar.zza) {
                            return zzm;
                        }
                        zzm = zzdt.zzm(bArr, zzj5, zzdsVar);
                        zzflVar2.zze(zzdsVar.zzb);
                    }
                    return zzm;
                }
                return i21;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return zzdt.zzf(bArr, i21, zzeyVar, zzdsVar);
                }
                if (i14 == 0) {
                    return zzdt.zzl(i12, bArr, i10, i11, zzeyVar, zzdsVar);
                }
                return i21;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    zzfl zzflVar3 = (zzfl) zzeyVar;
                    int zzj6 = zzdt.zzj(bArr, i21, zzdsVar);
                    int i25 = zzdsVar.zza + zzj6;
                    while (zzj6 < i25) {
                        zzflVar3.zze(zzdt.zzn(bArr, zzj6));
                        zzj6 += 8;
                    }
                    if (zzj6 == i25) {
                        return zzj6;
                    }
                    throw zzfa.zzf();
                }
                if (i14 == 1) {
                    zzfl zzflVar4 = (zzfl) zzeyVar;
                    zzflVar4.zze(zzdt.zzn(bArr, i10));
                    while (true) {
                        i19 = i21 + 8;
                        if (i19 < i11) {
                            i21 = zzdt.zzj(bArr, i19, zzdsVar);
                            if (i12 == zzdsVar.zza) {
                                zzflVar4.zze(zzdt.zzn(bArr, i21));
                            }
                        }
                    }
                    return i19;
                }
                return i21;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    zzev zzevVar = (zzev) zzeyVar;
                    int zzj7 = zzdt.zzj(bArr, i21, zzdsVar);
                    int i26 = zzdsVar.zza + zzj7;
                    while (zzj7 < i26) {
                        zzevVar.zze(zzdt.zzb(bArr, zzj7));
                        zzj7 += 4;
                    }
                    if (zzj7 == i26) {
                        return zzj7;
                    }
                    throw zzfa.zzf();
                }
                if (i14 == 5) {
                    zzev zzevVar2 = (zzev) zzeyVar;
                    zzevVar2.zze(zzdt.zzb(bArr, i10));
                    while (true) {
                        i20 = i21 + 4;
                        if (i20 < i11) {
                            i21 = zzdt.zzj(bArr, i20, zzdsVar);
                            if (i12 == zzdsVar.zza) {
                                zzevVar2.zze(zzdt.zzb(bArr, i21));
                            }
                        }
                    }
                    return i20;
                }
                return i21;
            case 25:
            case 42:
                if (i14 == 2) {
                    zzdu zzduVar = (zzdu) zzeyVar;
                    zzj = zzdt.zzj(bArr, i21, zzdsVar);
                    int i27 = zzdsVar.zza + zzj;
                    while (zzj < i27) {
                        zzj = zzdt.zzm(bArr, zzj, zzdsVar);
                        zzduVar.zze(zzdsVar.zzb != 0);
                    }
                    if (zzj != i27) {
                        throw zzfa.zzf();
                    }
                    return zzj;
                }
                if (i14 == 0) {
                    zzdu zzduVar2 = (zzdu) zzeyVar;
                    int zzm2 = zzdt.zzm(bArr, i21, zzdsVar);
                    zzduVar2.zze(zzdsVar.zzb != 0);
                    while (zzm2 < i11) {
                        int zzj8 = zzdt.zzj(bArr, zzm2, zzdsVar);
                        if (i12 != zzdsVar.zza) {
                            return zzm2;
                        }
                        zzm2 = zzdt.zzm(bArr, zzj8, zzdsVar);
                        zzduVar2.zze(zzdsVar.zzb != 0);
                    }
                    return zzm2;
                }
                return i21;
            case 26:
                if (i14 == 2) {
                    if ((j10 & 536870912) == 0) {
                        int zzj9 = zzdt.zzj(bArr, i21, zzdsVar);
                        int i28 = zzdsVar.zza;
                        if (i28 < 0) {
                            throw zzfa.zzc();
                        }
                        if (i28 == 0) {
                            zzeyVar.add("");
                        } else {
                            zzeyVar.add(new String(bArr, zzj9, i28, zzez.zzb));
                            zzj9 += i28;
                        }
                        while (zzj9 < i11) {
                            int zzj10 = zzdt.zzj(bArr, zzj9, zzdsVar);
                            if (i12 != zzdsVar.zza) {
                                return zzj9;
                            }
                            zzj9 = zzdt.zzj(bArr, zzj10, zzdsVar);
                            int i29 = zzdsVar.zza;
                            if (i29 < 0) {
                                throw zzfa.zzc();
                            }
                            if (i29 == 0) {
                                zzeyVar.add("");
                            } else {
                                zzeyVar.add(new String(bArr, zzj9, i29, zzez.zzb));
                                zzj9 += i29;
                            }
                        }
                        return zzj9;
                    }
                    int zzj11 = zzdt.zzj(bArr, i21, zzdsVar);
                    int i30 = zzdsVar.zza;
                    if (i30 < 0) {
                        throw zzfa.zzc();
                    }
                    if (i30 == 0) {
                        zzeyVar.add("");
                    } else {
                        int i31 = zzj11 + i30;
                        if (zzhm.zzd(bArr, zzj11, i31)) {
                            zzeyVar.add(new String(bArr, zzj11, i30, zzez.zzb));
                            zzj11 = i31;
                        } else {
                            throw zzfa.zzb();
                        }
                    }
                    while (zzj11 < i11) {
                        int zzj12 = zzdt.zzj(bArr, zzj11, zzdsVar);
                        if (i12 != zzdsVar.zza) {
                            return zzj11;
                        }
                        zzj11 = zzdt.zzj(bArr, zzj12, zzdsVar);
                        int i32 = zzdsVar.zza;
                        if (i32 < 0) {
                            throw zzfa.zzc();
                        }
                        if (i32 == 0) {
                            zzeyVar.add("");
                        } else {
                            int i33 = zzj11 + i32;
                            if (zzhm.zzd(bArr, zzj11, i33)) {
                                zzeyVar.add(new String(bArr, zzj11, i32, zzez.zzb));
                                zzj11 = i33;
                            } else {
                                throw zzfa.zzb();
                            }
                        }
                    }
                    return zzj11;
                }
                return i21;
            case 27:
                if (i14 == 2) {
                    return zzdt.zze(zzy(i15), i12, bArr, i10, i11, zzeyVar, zzdsVar);
                }
                return i21;
            case 28:
                if (i14 == 2) {
                    int zzj13 = zzdt.zzj(bArr, i21, zzdsVar);
                    int i34 = zzdsVar.zza;
                    if (i34 >= 0) {
                        if (i34 > bArr.length - zzj13) {
                            throw zzfa.zzf();
                        }
                        if (i34 == 0) {
                            zzeyVar.add(zzee.zzb);
                        } else {
                            zzeyVar.add(zzee.zzk(bArr, zzj13, i34));
                            zzj13 += i34;
                        }
                        while (zzj13 < i11) {
                            int zzj14 = zzdt.zzj(bArr, zzj13, zzdsVar);
                            if (i12 != zzdsVar.zza) {
                                return zzj13;
                            }
                            zzj13 = zzdt.zzj(bArr, zzj14, zzdsVar);
                            int i35 = zzdsVar.zza;
                            if (i35 >= 0) {
                                if (i35 > bArr.length - zzj13) {
                                    throw zzfa.zzf();
                                }
                                if (i35 == 0) {
                                    zzeyVar.add(zzee.zzb);
                                } else {
                                    zzeyVar.add(zzee.zzk(bArr, zzj13, i35));
                                    zzj13 += i35;
                                }
                            } else {
                                throw zzfa.zzc();
                            }
                        }
                        return zzj13;
                    }
                    throw zzfa.zzc();
                }
                return i21;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        zzj = zzdt.zzl(i12, bArr, i10, i11, zzeyVar, zzdsVar);
                    }
                    return i21;
                }
                zzj = zzdt.zzf(bArr, i21, zzeyVar, zzdsVar);
                zzeu zzeuVar = (zzeu) obj;
                zzgz zzgzVar = zzeuVar.zzc;
                if (zzgzVar == zzgz.zza()) {
                    zzgzVar = null;
                }
                Object zzd = zzgj.zzd(i13, zzeyVar, zzx(i15), zzgzVar, this.zzm);
                if (zzd != null) {
                    zzeuVar.zzc = (zzgz) zzd;
                    return zzj;
                }
                return zzj;
            case 33:
            case 47:
                if (i14 == 2) {
                    zzev zzevVar3 = (zzev) zzeyVar;
                    int zzj15 = zzdt.zzj(bArr, i21, zzdsVar);
                    int i36 = zzdsVar.zza + zzj15;
                    while (zzj15 < i36) {
                        zzj15 = zzdt.zzj(bArr, zzj15, zzdsVar);
                        zzevVar3.zze(zzei.zzb(zzdsVar.zza));
                    }
                    if (zzj15 == i36) {
                        return zzj15;
                    }
                    throw zzfa.zzf();
                }
                if (i14 == 0) {
                    zzev zzevVar4 = (zzev) zzeyVar;
                    int zzj16 = zzdt.zzj(bArr, i21, zzdsVar);
                    zzevVar4.zze(zzei.zzb(zzdsVar.zza));
                    while (zzj16 < i11) {
                        int zzj17 = zzdt.zzj(bArr, zzj16, zzdsVar);
                        if (i12 != zzdsVar.zza) {
                            return zzj16;
                        }
                        zzj16 = zzdt.zzj(bArr, zzj17, zzdsVar);
                        zzevVar4.zze(zzei.zzb(zzdsVar.zza));
                    }
                    return zzj16;
                }
                return i21;
            case 34:
            case 48:
                if (i14 == 2) {
                    zzfl zzflVar5 = (zzfl) zzeyVar;
                    int zzj18 = zzdt.zzj(bArr, i21, zzdsVar);
                    int i37 = zzdsVar.zza + zzj18;
                    while (zzj18 < i37) {
                        zzj18 = zzdt.zzm(bArr, zzj18, zzdsVar);
                        zzflVar5.zze(zzei.zzc(zzdsVar.zzb));
                    }
                    if (zzj18 == i37) {
                        return zzj18;
                    }
                    throw zzfa.zzf();
                }
                if (i14 == 0) {
                    zzfl zzflVar6 = (zzfl) zzeyVar;
                    int zzm3 = zzdt.zzm(bArr, i21, zzdsVar);
                    zzflVar6.zze(zzei.zzc(zzdsVar.zzb));
                    while (zzm3 < i11) {
                        int zzj19 = zzdt.zzj(bArr, zzm3, zzdsVar);
                        if (i12 != zzdsVar.zza) {
                            return zzm3;
                        }
                        zzm3 = zzdt.zzm(bArr, zzj19, zzdsVar);
                        zzflVar6.zze(zzei.zzc(zzdsVar.zzb));
                    }
                    return zzm3;
                }
                return i21;
            default:
                if (i14 == 3) {
                    zzgh zzy = zzy(i15);
                    int i38 = (i12 & (-8)) | 4;
                    int zzc = zzdt.zzc(zzy, bArr, i10, i11, i38, zzdsVar);
                    zzeyVar.add(zzdsVar.zzc);
                    while (zzc < i11) {
                        int zzj20 = zzdt.zzj(bArr, zzc, zzdsVar);
                        if (i12 != zzdsVar.zza) {
                            return zzc;
                        }
                        zzc = zzdt.zzc(zzy, bArr, zzj20, i11, i38, zzdsVar);
                        zzeyVar.add(zzdsVar.zzc);
                    }
                    return zzc;
                }
                return i21;
        }
    }

    private final int zzq(int i10) {
        if (i10 >= this.zze && i10 <= this.zzf) {
            return zzt(i10, 0);
        }
        return -1;
    }

    private final int zzr(int i10, int i11) {
        if (i10 >= this.zze && i10 <= this.zzf) {
            return zzt(i10, i11);
        }
        return -1;
    }

    private final int zzs(int i10) {
        return this.zzc[i10 + 2];
    }

    private final int zzt(int i10, int i11) {
        int length = (this.zzc.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.zzc[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static int zzu(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int zzv(int i10) {
        return this.zzc[i10 + 1];
    }

    private static long zzw(Object obj, long j10) {
        return ((Long) zzhi.zzf(obj, j10)).longValue();
    }

    private final zzex zzx(int i10) {
        int i11 = i10 / 3;
        return (zzex) this.zzd[i11 + i11 + 1];
    }

    private final zzgh zzy(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzgh zzghVar = (zzgh) this.zzd[i12];
        if (zzghVar != null) {
            return zzghVar;
        }
        zzgh zzb2 = zzge.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzb2;
        return zzb2;
    }

    private final Object zzz(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001a. Please report as an issue. */
    @Override // com.google.android.gms.internal.auth.zzgh
    public final int zza(Object obj) {
        int i10;
        int zzc;
        int i11;
        int zzc2;
        int length = this.zzc.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int zzv = zzv(i13);
            int i14 = this.zzc[i13];
            long j10 = 1048575 & zzv;
            int i15 = 37;
            switch (zzu(zzv)) {
                case 0:
                    i10 = i12 * 53;
                    zzc = zzez.zzc(Double.doubleToLongBits(zzhi.zza(obj, j10)));
                    i12 = zzc + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    zzc = Float.floatToIntBits(zzhi.zzb(obj, j10));
                    i12 = zzc + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    zzc = zzez.zzc(zzhi.zzd(obj, j10));
                    i12 = zzc + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    zzc = zzez.zzc(zzhi.zzd(obj, j10));
                    i12 = zzc + i10;
                    break;
                case 4:
                    i11 = i12 * 53;
                    zzc2 = zzhi.zzc(obj, j10);
                    i12 = i11 + zzc2;
                    break;
                case 5:
                    i10 = i12 * 53;
                    zzc = zzez.zzc(zzhi.zzd(obj, j10));
                    i12 = zzc + i10;
                    break;
                case 6:
                    i11 = i12 * 53;
                    zzc2 = zzhi.zzc(obj, j10);
                    i12 = i11 + zzc2;
                    break;
                case 7:
                    i10 = i12 * 53;
                    zzc = zzez.zza(zzhi.zzt(obj, j10));
                    i12 = zzc + i10;
                    break;
                case 8:
                    i10 = i12 * 53;
                    zzc = ((String) zzhi.zzf(obj, j10)).hashCode();
                    i12 = zzc + i10;
                    break;
                case 9:
                    Object zzf = zzhi.zzf(obj, j10);
                    if (zzf != null) {
                        i15 = zzf.hashCode();
                    }
                    i12 = (i12 * 53) + i15;
                    break;
                case 10:
                    i10 = i12 * 53;
                    zzc = zzhi.zzf(obj, j10).hashCode();
                    i12 = zzc + i10;
                    break;
                case 11:
                    i11 = i12 * 53;
                    zzc2 = zzhi.zzc(obj, j10);
                    i12 = i11 + zzc2;
                    break;
                case 12:
                    i11 = i12 * 53;
                    zzc2 = zzhi.zzc(obj, j10);
                    i12 = i11 + zzc2;
                    break;
                case 13:
                    i11 = i12 * 53;
                    zzc2 = zzhi.zzc(obj, j10);
                    i12 = i11 + zzc2;
                    break;
                case 14:
                    i10 = i12 * 53;
                    zzc = zzez.zzc(zzhi.zzd(obj, j10));
                    i12 = zzc + i10;
                    break;
                case 15:
                    i11 = i12 * 53;
                    zzc2 = zzhi.zzc(obj, j10);
                    i12 = i11 + zzc2;
                    break;
                case 16:
                    i10 = i12 * 53;
                    zzc = zzez.zzc(zzhi.zzd(obj, j10));
                    i12 = zzc + i10;
                    break;
                case 17:
                    Object zzf2 = zzhi.zzf(obj, j10);
                    if (zzf2 != null) {
                        i15 = zzf2.hashCode();
                    }
                    i12 = (i12 * 53) + i15;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i12 * 53;
                    zzc = zzhi.zzf(obj, j10).hashCode();
                    i12 = zzc + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    zzc = zzhi.zzf(obj, j10).hashCode();
                    i12 = zzc + i10;
                    break;
                case 51:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzez.zzc(Double.doubleToLongBits(((Double) zzhi.zzf(obj, j10)).doubleValue()));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = Float.floatToIntBits(((Float) zzhi.zzf(obj, j10)).floatValue());
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzez.zzc(zzw(obj, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzez.zzc(zzw(obj, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzJ(obj, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzl(obj, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzez.zzc(zzw(obj, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzJ(obj, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzl(obj, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzez.zza(((Boolean) zzhi.zzf(obj, j10)).booleanValue());
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = ((String) zzhi.zzf(obj, j10)).hashCode();
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzhi.zzf(obj, j10).hashCode();
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzhi.zzf(obj, j10).hashCode();
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzJ(obj, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzl(obj, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzJ(obj, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzl(obj, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzJ(obj, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzl(obj, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzez.zzc(zzw(obj, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzJ(obj, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzl(obj, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzez.zzc(zzw(obj, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzJ(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzhi.zzf(obj, j10).hashCode();
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this.zzm.zza(obj).hashCode() + (i12 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0335, code lost:
    
        if (r0 != r20) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0337, code lost:
    
        r15 = r29;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r34;
        r9 = r35;
        r1 = r17;
        r2 = r19;
        r3 = r21;
        r5 = r22;
        r6 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x034f, code lost:
    
        r7 = r34;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0372, code lost:
    
        if (r0 != r15) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0398, code lost:
    
        if (r0 != r15) goto L115;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:93:0x008e. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzb(Object obj, byte[] bArr, int i10, int i11, int i12, zzds zzdsVar) {
        Unsafe unsafe;
        int i13;
        Object obj2;
        int i14;
        int zzq;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int zzh;
        int i26;
        zzfz<T> zzfzVar = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i27 = i11;
        int i28 = i12;
        zzds zzdsVar2 = zzdsVar;
        Unsafe unsafe2 = zzb;
        int i29 = i10;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = -1;
        int i34 = 1048575;
        while (true) {
            if (i29 < i27) {
                int i35 = i29 + 1;
                byte b9 = bArr2[i29];
                if (b9 < 0) {
                    int zzk = zzdt.zzk(b9, bArr2, i35, zzdsVar2);
                    i14 = zzdsVar2.zza;
                    i35 = zzk;
                } else {
                    i14 = b9;
                }
                int i36 = i14 >>> 3;
                int i37 = i14 & 7;
                if (i36 > i33) {
                    zzq = zzfzVar.zzr(i36, i31 / 3);
                } else {
                    zzq = zzfzVar.zzq(i36);
                }
                if (zzq == -1) {
                    i15 = i36;
                    i16 = i35;
                    i17 = i14;
                    i18 = i32;
                    unsafe = unsafe2;
                    i13 = i28;
                    i19 = 0;
                } else {
                    int[] iArr = zzfzVar.zzc;
                    int i38 = iArr[zzq + 1];
                    int zzu = zzu(i38);
                    i15 = i36;
                    int i39 = i35;
                    long j10 = i38 & 1048575;
                    if (zzu <= 17) {
                        int i40 = iArr[zzq + 2];
                        int i41 = 1 << (i40 >>> 20);
                        int i42 = i40 & 1048575;
                        if (i42 != i34) {
                            i20 = i14;
                            if (i34 != 1048575) {
                                unsafe2.putInt(obj3, i34, i32);
                            }
                            i32 = unsafe2.getInt(obj3, i42);
                            i21 = i42;
                        } else {
                            i20 = i14;
                            i21 = i34;
                        }
                        int i43 = i32;
                        switch (zzu) {
                            case 0:
                                i22 = zzq;
                                i23 = i39;
                                if (i37 != 1) {
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    zzhi.zzl(obj3, j10, Double.longBitsToDouble(zzdt.zzn(bArr2, i23)));
                                    i29 = i23 + 8;
                                    i32 = i43 | i41;
                                    i27 = i11;
                                    i31 = i22;
                                    i30 = i20;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 1:
                                i22 = zzq;
                                i23 = i39;
                                if (i37 != 5) {
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    zzhi.zzm(obj3, j10, Float.intBitsToFloat(zzdt.zzb(bArr2, i23)));
                                    i29 = i23 + 4;
                                    i32 = i43 | i41;
                                    i27 = i11;
                                    i31 = i22;
                                    i30 = i20;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 2:
                            case 3:
                                i22 = zzq;
                                i23 = i39;
                                if (i37 != 0) {
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    int zzm = zzdt.zzm(bArr2, i23, zzdsVar2);
                                    unsafe2.putLong(obj, j10, zzdsVar2.zzb);
                                    i32 = i43 | i41;
                                    i27 = i11;
                                    i29 = zzm;
                                    i31 = i22;
                                    i30 = i20;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 4:
                            case 11:
                                i22 = zzq;
                                i23 = i39;
                                if (i37 != 0) {
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    i29 = zzdt.zzj(bArr2, i23, zzdsVar2);
                                    unsafe2.putInt(obj3, j10, zzdsVar2.zza);
                                    i32 = i43 | i41;
                                    i27 = i11;
                                    i31 = i22;
                                    i30 = i20;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 5:
                            case 14:
                                i22 = zzq;
                                i24 = i20;
                                i25 = i39;
                                if (i37 != 1) {
                                    i23 = i25;
                                    i20 = i24;
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    i20 = i24;
                                    i23 = i25;
                                    unsafe2.putLong(obj, j10, zzdt.zzn(bArr2, i25));
                                    i29 = i23 + 8;
                                    i32 = i43 | i41;
                                    i27 = i11;
                                    i31 = i22;
                                    i30 = i20;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 6:
                            case 13:
                                i22 = zzq;
                                i24 = i20;
                                i25 = i39;
                                if (i37 != 5) {
                                    i23 = i25;
                                    i20 = i24;
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    unsafe2.putInt(obj3, j10, zzdt.zzb(bArr2, i25));
                                    i29 = i25 + 4;
                                    i32 = i43 | i41;
                                    i30 = i24;
                                    i31 = i22;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 7:
                                i22 = zzq;
                                i24 = i20;
                                i25 = i39;
                                if (i37 != 0) {
                                    i23 = i25;
                                    i20 = i24;
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    i29 = zzdt.zzm(bArr2, i25, zzdsVar2);
                                    zzhi.zzk(obj3, j10, zzdsVar2.zzb != 0);
                                    i32 = i43 | i41;
                                    i30 = i24;
                                    i31 = i22;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 8:
                                i22 = zzq;
                                i24 = i20;
                                i25 = i39;
                                if (i37 != 2) {
                                    i23 = i25;
                                    i20 = i24;
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    if ((536870912 & i38) == 0) {
                                        zzh = zzdt.zzg(bArr2, i25, zzdsVar2);
                                    } else {
                                        zzh = zzdt.zzh(bArr2, i25, zzdsVar2);
                                    }
                                    unsafe2.putObject(obj3, j10, zzdsVar2.zzc);
                                    i32 = i43 | i41;
                                    i29 = zzh;
                                    i30 = i24;
                                    i31 = i22;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 9:
                                i22 = zzq;
                                i24 = i20;
                                i25 = i39;
                                if (i37 != 2) {
                                    i23 = i25;
                                    i20 = i24;
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    zzh = zzdt.zzd(zzfzVar.zzy(i22), bArr2, i25, i27, zzdsVar2);
                                    if ((i43 & i41) == 0) {
                                        unsafe2.putObject(obj3, j10, zzdsVar2.zzc);
                                    } else {
                                        unsafe2.putObject(obj3, j10, zzez.zzg(unsafe2.getObject(obj3, j10), zzdsVar2.zzc));
                                    }
                                    i32 = i43 | i41;
                                    i29 = zzh;
                                    i30 = i24;
                                    i31 = i22;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 10:
                                i22 = zzq;
                                i24 = i20;
                                i25 = i39;
                                if (i37 != 2) {
                                    i23 = i25;
                                    i20 = i24;
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    zzh = zzdt.zza(bArr2, i25, zzdsVar2);
                                    unsafe2.putObject(obj3, j10, zzdsVar2.zzc);
                                    i32 = i43 | i41;
                                    i29 = zzh;
                                    i30 = i24;
                                    i31 = i22;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 12:
                                i22 = zzq;
                                i24 = i20;
                                i25 = i39;
                                if (i37 != 0) {
                                    i23 = i25;
                                    i20 = i24;
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    zzh = zzdt.zzj(bArr2, i25, zzdsVar2);
                                    int i44 = zzdsVar2.zza;
                                    zzex zzx = zzfzVar.zzx(i22);
                                    if (zzx != null && !zzx.zza()) {
                                        zzc(obj).zzf(i24, Long.valueOf(i44));
                                        i29 = zzh;
                                        i30 = i24;
                                        i32 = i43;
                                        i31 = i22;
                                        i33 = i15;
                                        i34 = i21;
                                        i28 = i12;
                                    } else {
                                        unsafe2.putInt(obj3, j10, i44);
                                        i32 = i43 | i41;
                                        i29 = zzh;
                                        i30 = i24;
                                        i31 = i22;
                                        i33 = i15;
                                        i34 = i21;
                                        i28 = i12;
                                    }
                                }
                                break;
                            case 15:
                                i22 = zzq;
                                i24 = i20;
                                i25 = i39;
                                if (i37 != 0) {
                                    i23 = i25;
                                    i20 = i24;
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    i29 = zzdt.zzj(bArr2, i25, zzdsVar2);
                                    unsafe2.putInt(obj3, j10, zzei.zzb(zzdsVar2.zza));
                                    i32 = i43 | i41;
                                    i30 = i24;
                                    i31 = i22;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            case 16:
                                if (i37 != 0) {
                                    i22 = zzq;
                                    i23 = i39;
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    int zzm2 = zzdt.zzm(bArr2, i39, zzdsVar2);
                                    i22 = zzq;
                                    unsafe2.putLong(obj, j10, zzei.zzc(zzdsVar2.zzb));
                                    i32 = i43 | i41;
                                    i29 = zzm2;
                                    i30 = i20;
                                    i31 = i22;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                            default:
                                i22 = zzq;
                                i23 = i39;
                                if (i37 != 3) {
                                    i13 = i12;
                                    i18 = i43;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i16 = i23;
                                    i17 = i20;
                                    i34 = i21;
                                    break;
                                } else {
                                    i29 = zzdt.zzc(zzfzVar.zzy(i22), bArr, i23, i11, (i15 << 3) | 4, zzdsVar);
                                    if ((i43 & i41) == 0) {
                                        unsafe2.putObject(obj3, j10, zzdsVar2.zzc);
                                    } else {
                                        unsafe2.putObject(obj3, j10, zzez.zzg(unsafe2.getObject(obj3, j10), zzdsVar2.zzc));
                                    }
                                    i32 = i43 | i41;
                                    i27 = i11;
                                    i31 = i22;
                                    i30 = i20;
                                    i33 = i15;
                                    i34 = i21;
                                    i28 = i12;
                                }
                        }
                    } else {
                        i20 = i14;
                        int i45 = zzq;
                        if (zzu != 27) {
                            i19 = i45;
                            i18 = i32;
                            i21 = i34;
                            if (zzu <= 49) {
                                unsafe = unsafe2;
                                i29 = zzp(obj, bArr, i39, i11, i20, i15, i37, i19, i38, zzu, j10, zzdsVar);
                            } else {
                                unsafe = unsafe2;
                                i26 = i39;
                                if (zzu != 50) {
                                    i29 = zzn(obj, bArr, i26, i11, i20, i15, i37, i38, zzu, j10, i19, zzdsVar);
                                } else if (i37 == 2) {
                                    i29 = zzm(obj, bArr, i26, i11, i19, j10, zzdsVar);
                                }
                            }
                        } else if (i37 == 2) {
                            zzey zzeyVar = (zzey) unsafe2.getObject(obj3, j10);
                            if (!zzeyVar.zzc()) {
                                int size = zzeyVar.size();
                                zzeyVar = zzeyVar.zzd(size == 0 ? 10 : size + size);
                                unsafe2.putObject(obj3, j10, zzeyVar);
                            }
                            i30 = i20;
                            i29 = zzdt.zze(zzfzVar.zzy(i45), i30, bArr, i39, i11, zzeyVar, zzdsVar);
                            i27 = i11;
                            i28 = i12;
                            i33 = i15;
                            i31 = i45;
                            i32 = i32;
                            i34 = i34;
                        } else {
                            i19 = i45;
                            i18 = i32;
                            i21 = i34;
                            unsafe = unsafe2;
                            i26 = i39;
                        }
                        i13 = i12;
                        i16 = i26;
                        i17 = i20;
                        i34 = i21;
                    }
                }
                if (i17 != i13 || i13 == 0) {
                    i29 = zzdt.zzi(i17, bArr, i16, i11, zzc(obj), zzdsVar);
                    zzfzVar = this;
                    obj3 = obj;
                    bArr2 = bArr;
                    i27 = i11;
                    zzdsVar2 = zzdsVar;
                    i28 = i13;
                    i30 = i17;
                    i33 = i15;
                    i31 = i19;
                    i32 = i18;
                    unsafe2 = unsafe;
                } else {
                    i29 = i16;
                    i30 = i17;
                    i32 = i18;
                }
            } else {
                unsafe = unsafe2;
                i13 = i28;
            }
        }
        if (i34 != 1048575) {
            long j11 = i34;
            obj2 = obj;
            unsafe.putInt(obj2, j11, i32);
        } else {
            obj2 = obj;
        }
        for (int i46 = this.zzj; i46 < this.zzk; i46++) {
            int i47 = this.zzi[i46];
            int i48 = this.zzc[i47];
            Object zzf = zzhi.zzf(obj2, zzv(i47) & 1048575);
            if (zzf != null && zzx(i47) != null) {
                throw null;
            }
        }
        if (i13 == 0) {
            if (i29 != i11) {
                throw zzfa.zzd();
            }
        } else if (i29 > i11 || i30 != i13) {
            throw zzfa.zzd();
        }
        return i29;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final Object zzd() {
        return ((zzeu) this.zzg).zzi(4, null, null);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zze(Object obj) {
        int i10;
        int i11 = this.zzj;
        while (true) {
            i10 = this.zzk;
            if (i11 >= i10) {
                break;
            }
            long zzv = zzv(this.zzi[i11]) & 1048575;
            Object zzf = zzhi.zzf(obj, zzv);
            if (zzf != null) {
                ((zzfq) zzf).zzc();
                zzhi.zzp(obj, zzv, zzf);
            }
            i11++;
        }
        int length = this.zzi.length;
        while (i10 < length) {
            this.zzl.zza(obj, this.zzi[i10]);
            i10++;
        }
        this.zzm.zze(obj);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzf(Object obj, Object obj2) {
        obj2.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzv = zzv(i10);
            long j10 = 1048575 & zzv;
            int i11 = this.zzc[i10];
            switch (zzu(zzv)) {
                case 0:
                    if (zzG(obj2, i10)) {
                        zzhi.zzl(obj, j10, zzhi.zza(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzG(obj2, i10)) {
                        zzhi.zzm(obj, j10, zzhi.zzb(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzG(obj2, i10)) {
                        zzhi.zzo(obj, j10, zzhi.zzd(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzG(obj2, i10)) {
                        zzhi.zzo(obj, j10, zzhi.zzd(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzG(obj2, i10)) {
                        zzhi.zzn(obj, j10, zzhi.zzc(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzG(obj2, i10)) {
                        zzhi.zzo(obj, j10, zzhi.zzd(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzG(obj2, i10)) {
                        zzhi.zzn(obj, j10, zzhi.zzc(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzG(obj2, i10)) {
                        zzhi.zzk(obj, j10, zzhi.zzt(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzG(obj2, i10)) {
                        zzhi.zzp(obj, j10, zzhi.zzf(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzB(obj, obj2, i10);
                    break;
                case 10:
                    if (zzG(obj2, i10)) {
                        zzhi.zzp(obj, j10, zzhi.zzf(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzG(obj2, i10)) {
                        zzhi.zzn(obj, j10, zzhi.zzc(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzG(obj2, i10)) {
                        zzhi.zzn(obj, j10, zzhi.zzc(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzG(obj2, i10)) {
                        zzhi.zzn(obj, j10, zzhi.zzc(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzG(obj2, i10)) {
                        zzhi.zzo(obj, j10, zzhi.zzd(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzG(obj2, i10)) {
                        zzhi.zzn(obj, j10, zzhi.zzc(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzG(obj2, i10)) {
                        zzhi.zzo(obj, j10, zzhi.zzd(obj2, j10));
                        zzD(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzB(obj, obj2, i10);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzl.zzb(obj, obj2, j10);
                    break;
                case 50:
                    zzgj.zzi(this.zzp, obj, obj2, j10);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzJ(obj2, i11, i10)) {
                        zzhi.zzp(obj, j10, zzhi.zzf(obj2, j10));
                        zzE(obj, i11, i10);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzC(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzJ(obj2, i11, i10)) {
                        zzhi.zzp(obj, j10, zzhi.zzf(obj2, j10));
                        zzE(obj, i11, i10);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzC(obj, obj2, i10);
                    break;
            }
        }
        zzgj.zzf(this.zzm, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzg(Object obj, byte[] bArr, int i10, int i11, zzds zzdsVar) {
        if (this.zzh) {
            zzo(obj, bArr, i10, i11, zzdsVar);
        } else {
            zzb(obj, bArr, i10, i11, 0, zzdsVar);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.zzgh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzh(Object obj, Object obj2) {
        boolean zzh;
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzv = zzv(i10);
            long j10 = zzv & 1048575;
            switch (zzu(zzv)) {
                case 0:
                    if (zzF(obj, obj2, i10) && Double.doubleToLongBits(zzhi.zza(obj, j10)) == Double.doubleToLongBits(zzhi.zza(obj2, j10))) {
                    }
                    return false;
                case 1:
                    if (zzF(obj, obj2, i10) && Float.floatToIntBits(zzhi.zzb(obj, j10)) == Float.floatToIntBits(zzhi.zzb(obj2, j10))) {
                    }
                    return false;
                case 2:
                    if (zzF(obj, obj2, i10) && zzhi.zzd(obj, j10) == zzhi.zzd(obj2, j10)) {
                    }
                    return false;
                case 3:
                    if (zzF(obj, obj2, i10) && zzhi.zzd(obj, j10) == zzhi.zzd(obj2, j10)) {
                    }
                    return false;
                case 4:
                    if (zzF(obj, obj2, i10) && zzhi.zzc(obj, j10) == zzhi.zzc(obj2, j10)) {
                    }
                    return false;
                case 5:
                    if (zzF(obj, obj2, i10) && zzhi.zzd(obj, j10) == zzhi.zzd(obj2, j10)) {
                    }
                    return false;
                case 6:
                    if (zzF(obj, obj2, i10) && zzhi.zzc(obj, j10) == zzhi.zzc(obj2, j10)) {
                    }
                    return false;
                case 7:
                    if (zzF(obj, obj2, i10) && zzhi.zzt(obj, j10) == zzhi.zzt(obj2, j10)) {
                    }
                    return false;
                case 8:
                    if (zzF(obj, obj2, i10) && zzgj.zzh(zzhi.zzf(obj, j10), zzhi.zzf(obj2, j10))) {
                    }
                    return false;
                case 9:
                    if (zzF(obj, obj2, i10) && zzgj.zzh(zzhi.zzf(obj, j10), zzhi.zzf(obj2, j10))) {
                    }
                    return false;
                case 10:
                    if (zzF(obj, obj2, i10) && zzgj.zzh(zzhi.zzf(obj, j10), zzhi.zzf(obj2, j10))) {
                    }
                    return false;
                case 11:
                    if (zzF(obj, obj2, i10) && zzhi.zzc(obj, j10) == zzhi.zzc(obj2, j10)) {
                    }
                    return false;
                case 12:
                    if (zzF(obj, obj2, i10) && zzhi.zzc(obj, j10) == zzhi.zzc(obj2, j10)) {
                    }
                    return false;
                case 13:
                    if (zzF(obj, obj2, i10) && zzhi.zzc(obj, j10) == zzhi.zzc(obj2, j10)) {
                    }
                    return false;
                case 14:
                    if (zzF(obj, obj2, i10) && zzhi.zzd(obj, j10) == zzhi.zzd(obj2, j10)) {
                    }
                    return false;
                case 15:
                    if (zzF(obj, obj2, i10) && zzhi.zzc(obj, j10) == zzhi.zzc(obj2, j10)) {
                    }
                    return false;
                case 16:
                    if (zzF(obj, obj2, i10) && zzhi.zzd(obj, j10) == zzhi.zzd(obj2, j10)) {
                    }
                    return false;
                case 17:
                    if (zzF(obj, obj2, i10) && zzgj.zzh(zzhi.zzf(obj, j10), zzhi.zzf(obj2, j10))) {
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzh = zzgj.zzh(zzhi.zzf(obj, j10), zzhi.zzf(obj2, j10));
                    if (zzh) {
                        return false;
                    }
                case 50:
                    zzh = zzgj.zzh(zzhi.zzf(obj, j10), zzhi.zzf(obj2, j10));
                    if (zzh) {
                    }
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zzs = zzs(i10) & 1048575;
                    if (zzhi.zzc(obj, zzs) == zzhi.zzc(obj2, zzs) && zzgj.zzh(zzhi.zzf(obj, j10), zzhi.zzf(obj2, j10))) {
                    }
                    return false;
                default:
            }
        }
        if (!this.zzm.zza(obj).equals(this.zzm.zza(obj2))) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzi(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.zzj) {
            int i15 = this.zzi[i14];
            int i16 = this.zzc[i15];
            int zzv = zzv(i15);
            int i17 = this.zzc[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = zzb.getInt(obj, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                i10 = i12;
                i11 = i13;
            }
            if ((268435456 & zzv) != 0 && !zzH(obj, i15, i10, i11, i19)) {
                return false;
            }
            int zzu = zzu(zzv);
            if (zzu != 9 && zzu != 17) {
                if (zzu != 27) {
                    if (zzu != 60 && zzu != 68) {
                        if (zzu != 49) {
                            if (zzu == 50 && !((zzfq) zzhi.zzf(obj, zzv & 1048575)).isEmpty()) {
                                throw null;
                            }
                        }
                    } else if (zzJ(obj, i16, i15) && !zzI(obj, zzv, zzy(i15))) {
                        return false;
                    }
                }
                List list = (List) zzhi.zzf(obj, zzv & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgh zzy = zzy(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zzy.zzi(list.get(i20))) {
                            return false;
                        }
                    }
                }
            } else if (zzH(obj, i15, i10, i11, i19) && !zzI(obj, zzv, zzy(i15))) {
                return false;
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
        return true;
    }
}
