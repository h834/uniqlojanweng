package com.google.android.recaptcha.internal;

import a2.p;
import com.google.android.gms.common.api.a;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzma<T> implements zzmk<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzni.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlx zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zznb zzm;
    private final zzke zzn;

    private zzma(int[] iArr, Object[] objArr, int i10, int i11, zzlx zzlxVar, int i12, boolean z10, int[] iArr2, int i13, int i14, zzmd zzmdVar, zzlk zzlkVar, zznb zznbVar, zzke zzkeVar, zzls zzlsVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzi = zzlxVar instanceof zzks;
        boolean z11 = false;
        if (zzkeVar != null && zzkeVar.zzj(zzlxVar)) {
            z11 = true;
        }
        this.zzh = z11;
        this.zzj = iArr2;
        this.zzk = i13;
        this.zzl = i14;
        this.zzm = zznbVar;
        this.zzn = zzkeVar;
        this.zzg = zzlxVar;
    }

    private final Object zzA(Object obj, int i10) {
        zzmk zzx = zzx(i10);
        int zzu = zzu(i10) & 1048575;
        if (!zzN(obj, i10)) {
            return zzx.zze();
        }
        Object object = zzb.getObject(obj, zzu);
        if (zzQ(object)) {
            return object;
        }
        Object zze = zzx.zze();
        if (object != null) {
            zzx.zzg(zze, object);
        }
        return zze;
    }

    private final Object zzB(Object obj, int i10, int i11) {
        zzmk zzx = zzx(i11);
        if (!zzR(obj, i10, i11)) {
            return zzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i11) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object zze = zzx.zze();
        if (object != null) {
            zzx.zzg(zze, object);
        }
        return zze;
    }

    private static Field zzC(Class cls, String str) {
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

    private static void zzD(Object obj) {
        if (zzQ(obj)) {
        } else {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i10) {
        if (!zzN(obj2, i10)) {
            return;
        }
        int zzu = zzu(i10) & 1048575;
        Unsafe unsafe = zzb;
        long j10 = zzu;
        Object object = unsafe.getObject(obj2, j10);
        if (object != null) {
            zzmk zzx = zzx(i10);
            if (!zzN(obj, i10)) {
                if (!zzQ(object)) {
                    unsafe.putObject(obj, j10, object);
                } else {
                    Object zze = zzx.zze();
                    zzx.zzg(zze, object);
                    unsafe.putObject(obj, j10, zze);
                }
                zzH(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!zzQ(object2)) {
                Object zze2 = zzx.zze();
                zzx.zzg(zze2, object2);
                unsafe.putObject(obj, j10, zze2);
                object2 = zze2;
            }
            zzx.zzg(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.zzc[i10] + " is present but null: " + obj2.toString());
    }

    private final void zzF(Object obj, Object obj2, int i10) {
        int i11 = this.zzc[i10];
        if (!zzR(obj2, i11, i10)) {
            return;
        }
        int zzu = zzu(i10) & 1048575;
        Unsafe unsafe = zzb;
        long j10 = zzu;
        Object object = unsafe.getObject(obj2, j10);
        if (object != null) {
            zzmk zzx = zzx(i10);
            if (!zzR(obj, i11, i10)) {
                if (!zzQ(object)) {
                    unsafe.putObject(obj, j10, object);
                } else {
                    Object zze = zzx.zze();
                    zzx.zzg(zze, object);
                    unsafe.putObject(obj, j10, zze);
                }
                zzI(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!zzQ(object2)) {
                Object zze2 = zzx.zze();
                zzx.zzg(zze2, object2);
                unsafe.putObject(obj, j10, zze2);
                object2 = zze2;
            }
            zzx.zzg(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.zzc[i10] + " is present but null: " + obj2.toString());
    }

    private final void zzG(Object obj, int i10, zzmj zzmjVar) {
        long j10 = i10 & 1048575;
        if (zzM(i10)) {
            zzni.zzs(obj, j10, zzmjVar.zzs());
        } else if (this.zzi) {
            zzni.zzs(obj, j10, zzmjVar.zzr());
        } else {
            zzni.zzs(obj, j10, zzmjVar.zzp());
        }
    }

    private final void zzH(Object obj, int i10) {
        int zzr = zzr(i10);
        long j10 = 1048575 & zzr;
        if (j10 == 1048575) {
            return;
        }
        zzni.zzq(obj, j10, (1 << (zzr >>> 20)) | zzni.zzc(obj, j10));
    }

    private final void zzI(Object obj, int i10, int i11) {
        zzni.zzq(obj, zzr(i11) & 1048575, i10);
    }

    private final void zzJ(Object obj, int i10, Object obj2) {
        zzb.putObject(obj, zzu(i10) & 1048575, obj2);
        zzH(obj, i10);
    }

    private final void zzK(Object obj, int i10, int i11, Object obj2) {
        zzb.putObject(obj, zzu(i11) & 1048575, obj2);
        zzI(obj, i10, i11);
    }

    private final boolean zzL(Object obj, Object obj2, int i10) {
        if (zzN(obj, i10) == zzN(obj2, i10)) {
            return true;
        }
        return false;
    }

    private static boolean zzM(int i10) {
        if ((i10 & 536870912) != 0) {
            return true;
        }
        return false;
    }

    private final boolean zzN(Object obj, int i10) {
        int zzr = zzr(i10);
        long j10 = zzr & 1048575;
        if (j10 == 1048575) {
            int zzu = zzu(i10);
            long j11 = zzu & 1048575;
            switch (zzt(zzu)) {
                case 0:
                    if (Double.doubleToRawLongBits(zzni.zza(obj, j11)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(zzni.zzb(obj, j11)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (zzni.zzd(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (zzni.zzd(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (zzni.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (zzni.zzd(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (zzni.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return zzni.zzw(obj, j11);
                case 8:
                    Object zzf = zzni.zzf(obj, j11);
                    if (zzf instanceof String) {
                        if (((String) zzf).isEmpty()) {
                            return false;
                        }
                        return true;
                    }
                    if (zzf instanceof zziv) {
                        if (zziv.zzb.equals(zzf)) {
                            return false;
                        }
                        return true;
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (zzni.zzf(obj, j11) == null) {
                        return false;
                    }
                    return true;
                case 10:
                    if (zziv.zzb.equals(zzni.zzf(obj, j11))) {
                        return false;
                    }
                    return true;
                case 11:
                    if (zzni.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 12:
                    if (zzni.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (zzni.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (zzni.zzd(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (zzni.zzc(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (zzni.zzd(obj, j11) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (zzni.zzf(obj, j11) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        }
        if ((zzni.zzc(obj, j10) & (1 << (zzr >>> 20))) == 0) {
            return false;
        }
        return true;
    }

    private final boolean zzO(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return zzN(obj, i10);
        }
        if ((i12 & i13) != 0) {
            return true;
        }
        return false;
    }

    private static boolean zzP(Object obj, int i10, zzmk zzmkVar) {
        return zzmkVar.zzl(zzni.zzf(obj, i10 & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzks) {
            return ((zzks) obj).zzI();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i10, int i11) {
        if (zzni.zzc(obj, zzr(i11) & 1048575) == i10) {
            return true;
        }
        return false;
    }

    private static boolean zzS(Object obj, long j10) {
        return ((Boolean) zzni.zzf(obj, j10)).booleanValue();
    }

    private static final void zzT(int i10, Object obj, zzno zznoVar) {
        if (obj instanceof String) {
            zznoVar.zzG(i10, (String) obj);
        } else {
            zznoVar.zzd(i10, (zziv) obj);
        }
    }

    public static zznc zzd(Object obj) {
        zzks zzksVar = (zzks) obj;
        zznc zzncVar = zzksVar.zzc;
        if (zzncVar == zznc.zzc()) {
            zznc zzf = zznc.zzf();
            zzksVar.zzc = zzf;
            return zzf;
        }
        return zzncVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0268  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzma zzm(Class cls, zzlu zzluVar, zzmd zzmdVar, zzlk zzlkVar, zznb zznbVar, zzke zzkeVar, zzls zzlsVar) {
        int i10;
        int charAt;
        int charAt2;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char charAt3;
        int i17;
        char charAt4;
        int i18;
        char charAt5;
        int i19;
        char charAt6;
        int i20;
        char charAt7;
        int i21;
        char charAt8;
        int i22;
        char charAt9;
        int i23;
        char charAt10;
        int i24;
        int i25;
        int i26;
        int i27;
        zzmi zzmiVar;
        int i28;
        String str;
        int i29;
        int i30;
        int i31;
        Field zzC;
        char charAt11;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        Object obj;
        Field zzC2;
        Object obj2;
        Field zzC3;
        int i38;
        char charAt12;
        int i39;
        char charAt13;
        int i40;
        char charAt14;
        int i41;
        char charAt15;
        if (zzluVar instanceof zzmi) {
            zzmi zzmiVar2 = (zzmi) zzluVar;
            String zzd = zzmiVar2.zzd();
            int length = zzd.length();
            char c10 = 55296;
            if (zzd.charAt(0) >= 55296) {
                int i42 = 1;
                while (true) {
                    i10 = i42 + 1;
                    if (zzd.charAt(i42) < 55296) {
                        break;
                    }
                    i42 = i10;
                }
            } else {
                i10 = 1;
            }
            int i43 = i10 + 1;
            int charAt16 = zzd.charAt(i10);
            if (charAt16 >= 55296) {
                int i44 = charAt16 & 8191;
                int i45 = 13;
                while (true) {
                    i41 = i43 + 1;
                    charAt15 = zzd.charAt(i43);
                    if (charAt15 < 55296) {
                        break;
                    }
                    i44 |= (charAt15 & 8191) << i45;
                    i45 += 13;
                    i43 = i41;
                }
                charAt16 = i44 | (charAt15 << i45);
                i43 = i41;
            }
            if (charAt16 == 0) {
                charAt = 0;
                charAt2 = 0;
                i12 = 0;
                i15 = 0;
                i11 = 0;
                i13 = 0;
                iArr = zza;
                i14 = 0;
            } else {
                int i46 = i43 + 1;
                int charAt17 = zzd.charAt(i43);
                if (charAt17 >= 55296) {
                    int i47 = charAt17 & 8191;
                    int i48 = 13;
                    while (true) {
                        i23 = i46 + 1;
                        charAt10 = zzd.charAt(i46);
                        if (charAt10 < 55296) {
                            break;
                        }
                        i47 |= (charAt10 & 8191) << i48;
                        i48 += 13;
                        i46 = i23;
                    }
                    charAt17 = i47 | (charAt10 << i48);
                    i46 = i23;
                }
                int i49 = i46 + 1;
                int charAt18 = zzd.charAt(i46);
                if (charAt18 >= 55296) {
                    int i50 = charAt18 & 8191;
                    int i51 = 13;
                    while (true) {
                        i22 = i49 + 1;
                        charAt9 = zzd.charAt(i49);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i50 |= (charAt9 & 8191) << i51;
                        i51 += 13;
                        i49 = i22;
                    }
                    charAt18 = i50 | (charAt9 << i51);
                    i49 = i22;
                }
                int i52 = i49 + 1;
                int charAt19 = zzd.charAt(i49);
                if (charAt19 >= 55296) {
                    int i53 = charAt19 & 8191;
                    int i54 = 13;
                    while (true) {
                        i21 = i52 + 1;
                        charAt8 = zzd.charAt(i52);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i53 |= (charAt8 & 8191) << i54;
                        i54 += 13;
                        i52 = i21;
                    }
                    charAt19 = i53 | (charAt8 << i54);
                    i52 = i21;
                }
                int i55 = i52 + 1;
                int charAt20 = zzd.charAt(i52);
                if (charAt20 >= 55296) {
                    int i56 = charAt20 & 8191;
                    int i57 = 13;
                    while (true) {
                        i20 = i55 + 1;
                        charAt7 = zzd.charAt(i55);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i56 |= (charAt7 & 8191) << i57;
                        i57 += 13;
                        i55 = i20;
                    }
                    charAt20 = i56 | (charAt7 << i57);
                    i55 = i20;
                }
                int i58 = i55 + 1;
                charAt = zzd.charAt(i55);
                if (charAt >= 55296) {
                    int i59 = charAt & 8191;
                    int i60 = 13;
                    while (true) {
                        i19 = i58 + 1;
                        charAt6 = zzd.charAt(i58);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i59 |= (charAt6 & 8191) << i60;
                        i60 += 13;
                        i58 = i19;
                    }
                    charAt = i59 | (charAt6 << i60);
                    i58 = i19;
                }
                int i61 = i58 + 1;
                charAt2 = zzd.charAt(i58);
                if (charAt2 >= 55296) {
                    int i62 = charAt2 & 8191;
                    int i63 = 13;
                    while (true) {
                        i18 = i61 + 1;
                        charAt5 = zzd.charAt(i61);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i62 |= (charAt5 & 8191) << i63;
                        i63 += 13;
                        i61 = i18;
                    }
                    charAt2 = i62 | (charAt5 << i63);
                    i61 = i18;
                }
                int i64 = i61 + 1;
                int charAt21 = zzd.charAt(i61);
                if (charAt21 >= 55296) {
                    int i65 = charAt21 & 8191;
                    int i66 = 13;
                    while (true) {
                        i17 = i64 + 1;
                        charAt4 = zzd.charAt(i64);
                        if (charAt4 < 55296) {
                            break;
                        }
                        i65 |= (charAt4 & 8191) << i66;
                        i66 += 13;
                        i64 = i17;
                    }
                    charAt21 = i65 | (charAt4 << i66);
                    i64 = i17;
                }
                int i67 = i64 + 1;
                int charAt22 = zzd.charAt(i64);
                if (charAt22 >= 55296) {
                    int i68 = charAt22 & 8191;
                    int i69 = 13;
                    while (true) {
                        i16 = i67 + 1;
                        charAt3 = zzd.charAt(i67);
                        if (charAt3 < 55296) {
                            break;
                        }
                        i68 |= (charAt3 & 8191) << i69;
                        i69 += 13;
                        i67 = i16;
                    }
                    charAt22 = i68 | (charAt3 << i69);
                    i67 = i16;
                }
                i11 = charAt17 + charAt17 + charAt18;
                iArr = new int[charAt22 + charAt2 + charAt21];
                i12 = charAt19;
                i13 = charAt22;
                i14 = charAt17;
                i15 = charAt20;
                i43 = i67;
            }
            Unsafe unsafe = zzb;
            Object[] zze = zzmiVar2.zze();
            Class<?> cls2 = zzmiVar2.zza().getClass();
            int i70 = i13 + charAt2;
            int i71 = charAt + charAt;
            int[] iArr2 = new int[charAt * 3];
            Object[] objArr = new Object[i71];
            int i72 = 0;
            int i73 = 0;
            int i74 = i13;
            int i75 = i70;
            while (i43 < length) {
                int i76 = i43 + 1;
                int charAt23 = zzd.charAt(i43);
                if (charAt23 >= c10) {
                    int i77 = charAt23 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i40 = i78 + 1;
                        charAt14 = zzd.charAt(i78);
                        if (charAt14 < c10) {
                            break;
                        }
                        i77 |= (charAt14 & 8191) << i79;
                        i79 += 13;
                        i78 = i40;
                    }
                    charAt23 = i77 | (charAt14 << i79);
                    i24 = i40;
                } else {
                    i24 = i76;
                }
                int i80 = i24 + 1;
                int charAt24 = zzd.charAt(i24);
                if (charAt24 >= c10) {
                    int i81 = charAt24 & 8191;
                    int i82 = i80;
                    int i83 = 13;
                    while (true) {
                        i39 = i82 + 1;
                        charAt13 = zzd.charAt(i82);
                        if (charAt13 < c10) {
                            break;
                        }
                        i81 |= (charAt13 & 8191) << i83;
                        i83 += 13;
                        i82 = i39;
                    }
                    charAt24 = i81 | (charAt13 << i83);
                    i25 = i39;
                } else {
                    i25 = i80;
                }
                if ((charAt24 & 1024) != 0) {
                    iArr[i73] = i72;
                    i73++;
                }
                int i84 = charAt24 & 255;
                int i85 = charAt24 & 2048;
                int i86 = length;
                if (i84 >= 51) {
                    int i87 = i25 + 1;
                    int charAt25 = zzd.charAt(i25);
                    char c11 = 55296;
                    if (charAt25 >= 55296) {
                        int i88 = 13;
                        int i89 = charAt25 & 8191;
                        int i90 = i87;
                        while (true) {
                            i38 = i90 + 1;
                            charAt12 = zzd.charAt(i90);
                            if (charAt12 < c11) {
                                break;
                            }
                            i89 |= (charAt12 & 8191) << i88;
                            i88 += 13;
                            i90 = i38;
                            c11 = 55296;
                        }
                        charAt25 = i89 | (charAt12 << i88);
                        i36 = i38;
                    } else {
                        i36 = i87;
                    }
                    int i91 = i36;
                    int i92 = i84 - 51;
                    i27 = i15;
                    if (i92 != 9 && i92 != 17) {
                        if (i92 == 12) {
                            if (zzmiVar2.zzc() != 1 && i85 == 0) {
                                i85 = 0;
                            } else {
                                i37 = i11 + 1;
                                int i93 = i72 / 3;
                                objArr[i93 + i93 + 1] = zze[i11];
                            }
                        }
                        int i94 = charAt25 + charAt25;
                        obj = zze[i94];
                        if (!(obj instanceof Field)) {
                            zzC2 = (Field) obj;
                        } else {
                            zzC2 = zzC(cls2, (String) obj);
                            zze[i94] = zzC2;
                        }
                        i26 = i12;
                        i31 = (int) unsafe.objectFieldOffset(zzC2);
                        int i95 = i94 + 1;
                        obj2 = zze[i95];
                        if (!(obj2 instanceof Field)) {
                            zzC3 = (Field) obj2;
                        } else {
                            zzC3 = zzC(cls2, (String) obj2);
                            zze[i95] = zzC3;
                        }
                        str = zzd;
                        i28 = (int) unsafe.objectFieldOffset(zzC3);
                        i29 = i91;
                        i30 = 0;
                        zzmiVar = zzmiVar2;
                    } else {
                        i37 = i11 + 1;
                        int i96 = i72 / 3;
                        objArr[i96 + i96 + 1] = zze[i11];
                    }
                    i11 = i37;
                    int i942 = charAt25 + charAt25;
                    obj = zze[i942];
                    if (!(obj instanceof Field)) {
                    }
                    i26 = i12;
                    i31 = (int) unsafe.objectFieldOffset(zzC2);
                    int i952 = i942 + 1;
                    obj2 = zze[i952];
                    if (!(obj2 instanceof Field)) {
                    }
                    str = zzd;
                    i28 = (int) unsafe.objectFieldOffset(zzC3);
                    i29 = i91;
                    i30 = 0;
                    zzmiVar = zzmiVar2;
                } else {
                    i26 = i12;
                    i27 = i15;
                    int i97 = i11 + 1;
                    Field zzC4 = zzC(cls2, (String) zze[i11]);
                    if (i84 != 9 && i84 != 17) {
                        if (i84 != 27) {
                            if (i84 == 49) {
                                i32 = i97 + 1;
                                zzmiVar = zzmiVar2;
                            } else if (i84 != 12 && i84 != 30 && i84 != 44) {
                                if (i84 == 50) {
                                    int i98 = i97 + 1;
                                    int i99 = i74 + 1;
                                    iArr[i74] = i72;
                                    int i100 = i72 / 3;
                                    int i101 = i100 + i100;
                                    objArr[i101] = zze[i97];
                                    if (i85 != 0) {
                                        i97 = i98 + 1;
                                        objArr[i101 + 1] = zze[i98];
                                        i74 = i99;
                                    } else {
                                        i97 = i98;
                                        i74 = i99;
                                        i85 = 0;
                                    }
                                }
                                zzmiVar = zzmiVar2;
                            } else {
                                zzmiVar = zzmiVar2;
                                if (zzmiVar2.zzc() != 1 && i85 == 0) {
                                    i85 = 0;
                                } else {
                                    i32 = i97 + 1;
                                    int i102 = i72 / 3;
                                    objArr[i102 + i102 + 1] = zze[i97];
                                    i97 = i32;
                                }
                            }
                        } else {
                            zzmiVar = zzmiVar2;
                            i32 = i97 + 1;
                        }
                        int i103 = i72 / 3;
                        objArr[i103 + i103 + 1] = zze[i97];
                        i97 = i32;
                    } else {
                        zzmiVar = zzmiVar2;
                        int i104 = i72 / 3;
                        objArr[i104 + i104 + 1] = zzC4.getType();
                    }
                    int objectFieldOffset = (int) unsafe.objectFieldOffset(zzC4);
                    i28 = 1048575;
                    if ((charAt24 & 4096) != 0 && i84 <= 17) {
                        int i105 = i25 + 1;
                        int charAt26 = zzd.charAt(i25);
                        if (charAt26 >= 55296) {
                            int i106 = charAt26 & 8191;
                            int i107 = 13;
                            while (true) {
                                i29 = i105 + 1;
                                charAt11 = zzd.charAt(i105);
                                if (charAt11 < 55296) {
                                    break;
                                }
                                i106 |= (charAt11 & 8191) << i107;
                                i107 += 13;
                                i105 = i29;
                            }
                            charAt26 = i106 | (charAt11 << i107);
                        } else {
                            i29 = i105;
                        }
                        int i108 = (charAt26 / 32) + i14 + i14;
                        Object obj3 = zze[i108];
                        if (obj3 instanceof Field) {
                            zzC = (Field) obj3;
                        } else {
                            zzC = zzC(cls2, (String) obj3);
                            zze[i108] = zzC;
                        }
                        str = zzd;
                        i30 = charAt26 % 32;
                        i28 = (int) unsafe.objectFieldOffset(zzC);
                    } else {
                        str = zzd;
                        i29 = i25;
                        i30 = 0;
                    }
                    if (i84 >= 18 && i84 <= 49) {
                        iArr[i75] = objectFieldOffset;
                        i75++;
                    }
                    i11 = i97;
                    i31 = objectFieldOffset;
                }
                int i109 = i72 + 1;
                iArr2[i72] = charAt23;
                int i110 = i109 + 1;
                if ((charAt24 & 512) != 0) {
                    i33 = 536870912;
                } else {
                    i33 = 0;
                }
                if ((charAt24 & 256) != 0) {
                    i34 = 268435456;
                } else {
                    i34 = 0;
                }
                if (i85 != 0) {
                    i35 = Integer.MIN_VALUE;
                } else {
                    i35 = 0;
                }
                iArr2[i109] = i31 | i34 | i33 | i35 | (i84 << 20);
                i72 = i110 + 1;
                iArr2[i110] = (i30 << 20) | i28;
                i43 = i29;
                length = i86;
                zzmiVar2 = zzmiVar;
                zzd = str;
                i15 = i27;
                i12 = i26;
                c10 = 55296;
            }
            zzmi zzmiVar3 = zzmiVar2;
            return new zzma(iArr2, objArr, i12, i15, zzmiVar3.zza(), zzmiVar3.zzc(), false, iArr, i13, i70, zzmdVar, zzlkVar, zznbVar, zzkeVar, zzlsVar);
        }
        throw null;
    }

    private static double zzn(Object obj, long j10) {
        return ((Double) zzni.zzf(obj, j10)).doubleValue();
    }

    private static float zzo(Object obj, long j10) {
        return ((Float) zzni.zzf(obj, j10)).floatValue();
    }

    private static int zzp(Object obj, long j10) {
        return ((Integer) zzni.zzf(obj, j10)).intValue();
    }

    private final int zzq(int i10) {
        if (i10 >= this.zze && i10 <= this.zzf) {
            return zzs(i10, 0);
        }
        return -1;
    }

    private final int zzr(int i10) {
        return this.zzc[i10 + 2];
    }

    private final int zzs(int i10, int i11) {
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

    private static int zzt(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int zzu(int i10) {
        return this.zzc[i10 + 1];
    }

    private static long zzv(Object obj, long j10) {
        return ((Long) zzni.zzf(obj, j10)).longValue();
    }

    private final zzkw zzw(int i10) {
        int i11 = i10 / 3;
        return (zzkw) this.zzd[i11 + i11 + 1];
    }

    private final zzmk zzx(int i10) {
        Object[] objArr = this.zzd;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzmk zzmkVar = (zzmk) objArr[i12];
        if (zzmkVar != null) {
            return zzmkVar;
        }
        zzmk zzb2 = zzmg.zza().zzb((Class) objArr[i12 + 1]);
        this.zzd[i12] = zzb2;
        return zzb2;
    }

    private final Object zzy(Object obj, int i10, Object obj2, zznb zznbVar, Object obj3) {
        int i11 = this.zzc[i10];
        Object zzf = zzni.zzf(obj, zzu(i10) & 1048575);
        if (zzf == null || zzw(i10) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x005b. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.recaptcha.internal.zzmk
    public final int zza(Object obj) {
        int i10;
        int i11;
        int i12;
        int i13;
        int zzx;
        int zzx2;
        int zzx3;
        int zzy;
        int zzx4;
        int zzx5;
        int zzd;
        int zzx6;
        int zzh;
        int i14;
        int size;
        int zzl;
        int zzx7;
        int zzx8;
        int i15;
        int i16;
        Unsafe unsafe = zzb;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 1048575;
        int i21 = 1048575;
        int i22 = 0;
        while (i18 < this.zzc.length) {
            int zzu = zzu(i18);
            int zzt = zzt(zzu);
            int[] iArr = this.zzc;
            int i23 = iArr[i18];
            int i24 = iArr[i18 + 2];
            int i25 = i24 & i20;
            if (zzt <= 17) {
                if (i25 != i21) {
                    if (i25 == i20) {
                        i17 = i22;
                        i10 = i17;
                    } else {
                        i10 = i22;
                        i17 = unsafe.getInt(obj, i25);
                    }
                    i21 = i25;
                } else {
                    i10 = i22;
                }
                int i26 = 1 << (i24 >>> 20);
                i11 = i17;
                i13 = i26;
                i12 = i21;
            } else {
                i10 = i22;
                i11 = i17;
                i12 = i21;
                i13 = i10;
            }
            int i27 = zzu & i20;
            if (zzt >= zzkj.zzJ.zza()) {
                zzkj.zzW.zza();
            }
            long j10 = i27;
            switch (zzt) {
                case 0:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        zzx = zzjg.zzx(i23 << 3);
                        zzh = zzx + 8;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 1:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        zzx2 = zzjg.zzx(i23 << 3);
                        zzh = zzx2 + 4;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 2:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        long j11 = unsafe.getLong(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzy(j11);
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 3:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        long j12 = unsafe.getLong(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzy(j12);
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 4:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        long j13 = unsafe.getInt(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzy(j13);
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 5:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        zzx = zzjg.zzx(i23 << 3);
                        zzh = zzx + 8;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 6:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        zzx2 = zzjg.zzx(i23 << 3);
                        zzh = zzx2 + 4;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 7:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        zzx4 = zzjg.zzx(i23 << 3);
                        zzh = zzx4 + 1;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 8:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        int i28 = i23 << 3;
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof zziv) {
                            zzx5 = zzjg.zzx(i28);
                            zzd = ((zziv) object).zzd();
                            zzx6 = zzjg.zzx(zzd);
                            i19 = zzx6 + zzd + zzx5 + i19;
                            i18 += 3;
                            i22 = 0;
                            i20 = 1048575;
                            i17 = i11;
                            i21 = i12;
                        } else {
                            zzx3 = zzjg.zzx(i28);
                            zzy = zzjg.zzw((String) object);
                            i19 = zzy + zzx3 + i19;
                            i18 += 3;
                            i22 = 0;
                            i20 = 1048575;
                            i17 = i11;
                            i21 = i12;
                        }
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 9:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        zzh = zzmm.zzh(i23, unsafe.getObject(obj, j10), zzx(i18));
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 10:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        zziv zzivVar = (zziv) unsafe.getObject(obj, j10);
                        zzx5 = zzjg.zzx(i23 << 3);
                        zzd = zzivVar.zzd();
                        zzx6 = zzjg.zzx(zzd);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 11:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        int i29 = unsafe.getInt(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzx(i29);
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 12:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        long j14 = unsafe.getInt(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzy(j14);
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 13:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        zzx2 = zzjg.zzx(i23 << 3);
                        zzh = zzx2 + 4;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 14:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        zzx = zzjg.zzx(i23 << 3);
                        zzh = zzx + 8;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 15:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        int i30 = unsafe.getInt(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzx((i30 >> 31) ^ (i30 + i30));
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 16:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        long j15 = unsafe.getLong(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzy((j15 >> 63) ^ (j15 + j15));
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 17:
                    if (zzO(obj, i18, i12, i11, i13)) {
                        zzh = zzjg.zzt(i23, (zzlx) unsafe.getObject(obj, j10), zzx(i18));
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 18:
                    zzh = zzmm.zzd(i23, (List) unsafe.getObject(obj, j10), i10);
                    i19 += zzh;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 19:
                    zzh = zzmm.zzb(i23, (List) unsafe.getObject(obj, j10), i10);
                    i19 += zzh;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 20:
                    i14 = i10;
                    List list = (List) unsafe.getObject(obj, j10);
                    int i31 = zzmm.zza;
                    if (list.size() != 0) {
                        i14 = (zzjg.zzx(i23 << 3) * list.size()) + zzmm.zzg(list);
                    }
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 21:
                    i14 = i10;
                    List list2 = (List) unsafe.getObject(obj, j10);
                    int i32 = zzmm.zza;
                    size = list2.size();
                    if (size != 0) {
                        zzl = zzmm.zzl(list2);
                        zzx7 = zzjg.zzx(i23 << 3);
                        int i33 = size;
                        i15 = zzx7;
                        i16 = i33;
                        i14 = (i15 * i16) + zzl;
                    }
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 22:
                    i14 = i10;
                    List list3 = (List) unsafe.getObject(obj, j10);
                    int i34 = zzmm.zza;
                    size = list3.size();
                    if (size != 0) {
                        zzl = zzmm.zzf(list3);
                        zzx7 = zzjg.zzx(i23 << 3);
                        int i332 = size;
                        i15 = zzx7;
                        i16 = i332;
                        i14 = (i15 * i16) + zzl;
                    }
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 23:
                    zzh = zzmm.zzd(i23, (List) unsafe.getObject(obj, j10), i10);
                    i19 += zzh;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 24:
                    zzh = zzmm.zzb(i23, (List) unsafe.getObject(obj, j10), i10);
                    i19 += zzh;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 25:
                    i14 = i10;
                    List list4 = (List) unsafe.getObject(obj, j10);
                    int i35 = zzmm.zza;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        i14 = (zzjg.zzx(i23 << 3) + 1) * size2;
                    }
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 26:
                    i14 = i10;
                    List list5 = (List) unsafe.getObject(obj, j10);
                    int i36 = zzmm.zza;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        zzx8 = zzjg.zzx(i23 << 3) * size3;
                        if (list5 instanceof zzlj) {
                            zzlj zzljVar = (zzlj) list5;
                            while (i14 < size3) {
                                Object zzc = zzljVar.zzc();
                                if (zzc instanceof zziv) {
                                    int zzd2 = ((zziv) zzc).zzd();
                                    zzx8 = zzjg.zzx(zzd2) + zzd2 + zzx8;
                                } else {
                                    zzx8 = zzjg.zzw((String) zzc) + zzx8;
                                }
                                i14++;
                            }
                        } else {
                            while (i14 < size3) {
                                Object obj2 = list5.get(i14);
                                if (obj2 instanceof zziv) {
                                    int zzd3 = ((zziv) obj2).zzd();
                                    zzx8 = zzjg.zzx(zzd3) + zzd3 + zzx8;
                                } else {
                                    zzx8 = zzjg.zzw((String) obj2) + zzx8;
                                }
                                i14++;
                            }
                        }
                        i14 = zzx8;
                    }
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 27:
                    i14 = i10;
                    List list6 = (List) unsafe.getObject(obj, j10);
                    zzmk zzx9 = zzx(i18);
                    int i37 = zzmm.zza;
                    int size4 = list6.size();
                    if (size4 != 0) {
                        int zzx10 = zzjg.zzx(i23 << 3) * size4;
                        while (i14 < size4) {
                            Object obj3 = list6.get(i14);
                            if (obj3 instanceof zzli) {
                                int zza2 = ((zzli) obj3).zza();
                                zzx10 = zzjg.zzx(zza2) + zza2 + zzx10;
                            } else {
                                zzx10 = zzjg.zzv((zzlx) obj3, zzx9) + zzx10;
                            }
                            i14++;
                        }
                        i14 = zzx10;
                    }
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 28:
                    i14 = i10;
                    List list7 = (List) unsafe.getObject(obj, j10);
                    int i38 = zzmm.zza;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        zzx8 = zzjg.zzx(i23 << 3) * size5;
                        while (i14 < list7.size()) {
                            int zzd4 = ((zziv) list7.get(i14)).zzd();
                            zzx8 += zzjg.zzx(zzd4) + zzd4;
                            i14++;
                        }
                        i14 = zzx8;
                    }
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 29:
                    i14 = i10;
                    List list8 = (List) unsafe.getObject(obj, j10);
                    int i39 = zzmm.zza;
                    size = list8.size();
                    if (size != 0) {
                        zzl = zzmm.zzk(list8);
                        zzx7 = zzjg.zzx(i23 << 3);
                        int i3322 = size;
                        i15 = zzx7;
                        i16 = i3322;
                        i14 = (i15 * i16) + zzl;
                    }
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 30:
                    i14 = i10;
                    List list9 = (List) unsafe.getObject(obj, j10);
                    int i40 = zzmm.zza;
                    size = list9.size();
                    if (size != 0) {
                        zzl = zzmm.zza(list9);
                        zzx7 = zzjg.zzx(i23 << 3);
                        int i33222 = size;
                        i15 = zzx7;
                        i16 = i33222;
                        i14 = (i15 * i16) + zzl;
                    }
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 31:
                    zzh = zzmm.zzb(i23, (List) unsafe.getObject(obj, j10), i10);
                    i19 += zzh;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 32:
                    zzh = zzmm.zzd(i23, (List) unsafe.getObject(obj, j10), i10);
                    i19 += zzh;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j10);
                    int i41 = zzmm.zza;
                    i16 = list10.size();
                    if (i16 != 0) {
                        zzl = zzmm.zzi(list10);
                        i15 = zzjg.zzx(i23 << 3);
                        i14 = (i15 * i16) + zzl;
                        i19 += i14;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                    i14 = i10;
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j10);
                    int i42 = zzmm.zza;
                    i16 = list11.size();
                    if (i16 != 0) {
                        zzl = zzmm.zzj(list11);
                        i15 = zzjg.zzx(i23 << 3);
                        i14 = (i15 * i16) + zzl;
                        i19 += i14;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                    i14 = i10;
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 35:
                    zzx5 = zzmm.zze((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 36:
                    zzx5 = zzmm.zzc((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 37:
                    zzx5 = zzmm.zzg((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 38:
                    zzx5 = zzmm.zzl((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 39:
                    zzx5 = zzmm.zzf((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 40:
                    zzx5 = zzmm.zze((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 41:
                    zzx5 = zzmm.zzc((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j10);
                    int i43 = zzmm.zza;
                    zzx5 = list12.size();
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 43:
                    zzx5 = zzmm.zzk((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 44:
                    zzx5 = zzmm.zza((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 45:
                    zzx5 = zzmm.zzc((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 46:
                    zzx5 = zzmm.zze((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 47:
                    zzx5 = zzmm.zzi((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 48:
                    zzx5 = zzmm.zzj((List) unsafe.getObject(obj, j10));
                    if (zzx5 > 0) {
                        zzd = zzjg.zzx(i23 << 3);
                        zzx6 = zzjg.zzx(zzx5);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j10);
                    zzmk zzx11 = zzx(i18);
                    int i44 = zzmm.zza;
                    int size6 = list13.size();
                    if (size6 != 0) {
                        zzx8 = i10;
                        while (i10 < size6) {
                            zzx8 += zzjg.zzt(i23, (zzlx) list13.get(i10), zzx11);
                            i10++;
                        }
                        i14 = zzx8;
                        i19 += i14;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                    i14 = i10;
                    i19 += i14;
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 50:
                    zzlr zzlrVar = (zzlr) unsafe.getObject(obj, j10);
                    if (zzlrVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzlrVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
                case 51:
                    if (zzR(obj, i23, i18)) {
                        zzx = zzjg.zzx(i23 << 3);
                        zzh = zzx + 8;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 52:
                    if (zzR(obj, i23, i18)) {
                        zzx2 = zzjg.zzx(i23 << 3);
                        zzh = zzx2 + 4;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 53:
                    if (zzR(obj, i23, i18)) {
                        long zzv = zzv(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzy(zzv);
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 54:
                    if (zzR(obj, i23, i18)) {
                        long zzv2 = zzv(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzy(zzv2);
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 55:
                    if (zzR(obj, i23, i18)) {
                        long zzp = zzp(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzy(zzp);
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 56:
                    if (zzR(obj, i23, i18)) {
                        zzx = zzjg.zzx(i23 << 3);
                        zzh = zzx + 8;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 57:
                    if (zzR(obj, i23, i18)) {
                        zzx2 = zzjg.zzx(i23 << 3);
                        zzh = zzx2 + 4;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 58:
                    if (zzR(obj, i23, i18)) {
                        zzx4 = zzjg.zzx(i23 << 3);
                        zzh = zzx4 + 1;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 59:
                    if (zzR(obj, i23, i18)) {
                        int i45 = i23 << 3;
                        Object object2 = unsafe.getObject(obj, j10);
                        if (object2 instanceof zziv) {
                            zzx5 = zzjg.zzx(i45);
                            zzd = ((zziv) object2).zzd();
                            zzx6 = zzjg.zzx(zzd);
                            i19 = zzx6 + zzd + zzx5 + i19;
                            i18 += 3;
                            i22 = 0;
                            i20 = 1048575;
                            i17 = i11;
                            i21 = i12;
                        } else {
                            zzx3 = zzjg.zzx(i45);
                            zzy = zzjg.zzw((String) object2);
                            i19 = zzy + zzx3 + i19;
                            i18 += 3;
                            i22 = 0;
                            i20 = 1048575;
                            i17 = i11;
                            i21 = i12;
                        }
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 60:
                    if (zzR(obj, i23, i18)) {
                        zzh = zzmm.zzh(i23, unsafe.getObject(obj, j10), zzx(i18));
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 61:
                    if (zzR(obj, i23, i18)) {
                        zziv zzivVar2 = (zziv) unsafe.getObject(obj, j10);
                        zzx5 = zzjg.zzx(i23 << 3);
                        zzd = zzivVar2.zzd();
                        zzx6 = zzjg.zzx(zzd);
                        i19 = zzx6 + zzd + zzx5 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 62:
                    if (zzR(obj, i23, i18)) {
                        int zzp2 = zzp(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzx(zzp2);
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 63:
                    if (zzR(obj, i23, i18)) {
                        long zzp3 = zzp(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzy(zzp3);
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 64:
                    if (zzR(obj, i23, i18)) {
                        zzx2 = zzjg.zzx(i23 << 3);
                        zzh = zzx2 + 4;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 65:
                    if (zzR(obj, i23, i18)) {
                        zzx = zzjg.zzx(i23 << 3);
                        zzh = zzx + 8;
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 66:
                    if (zzR(obj, i23, i18)) {
                        int zzp4 = zzp(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzx((zzp4 >> 31) ^ (zzp4 + zzp4));
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 67:
                    if (zzR(obj, i23, i18)) {
                        long zzv3 = zzv(obj, j10);
                        zzx3 = zzjg.zzx(i23 << 3);
                        zzy = zzjg.zzy((zzv3 >> 63) ^ (zzv3 + zzv3));
                        i19 = zzy + zzx3 + i19;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                case 68:
                    if (zzR(obj, i23, i18)) {
                        zzh = zzjg.zzt(i23, (zzlx) unsafe.getObject(obj, j10), zzx(i18));
                        i19 += zzh;
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    } else {
                        i18 += 3;
                        i22 = 0;
                        i20 = 1048575;
                        i17 = i11;
                        i21 = i12;
                    }
                default:
                    i18 += 3;
                    i22 = 0;
                    i20 = 1048575;
                    i17 = i11;
                    i21 = i12;
            }
        }
        zznb zznbVar = this.zzm;
        int zza3 = i19 + zznbVar.zza(zznbVar.zzd(obj));
        if (this.zzh) {
            zzki zzb2 = this.zzn.zzb(obj);
            int i46 = 0;
            for (int i47 = 0; i47 < zzb2.zza.zzb(); i47++) {
                Map.Entry zzg = zzb2.zza.zzg(i47);
                i46 += zzki.zza((zzkh) zzg.getKey(), zzg.getValue());
            }
            for (Map.Entry entry2 : zzb2.zza.zzc()) {
                i46 += zzki.zza((zzkh) entry2.getKey(), entry2.getValue());
            }
            return zza3 + i46;
        }
        return zza3;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001c. Please report as an issue. */
    @Override // com.google.android.recaptcha.internal.zzmk
    public final int zzb(Object obj) {
        int i10;
        long doubleToLongBits;
        int i11;
        int floatToIntBits;
        int zzc;
        int i12;
        int i13 = 0;
        for (int i14 = 0; i14 < this.zzc.length; i14 += 3) {
            int zzu = zzu(i14);
            int[] iArr = this.zzc;
            int i15 = 1048575 & zzu;
            int zzt = zzt(zzu);
            int i16 = iArr[i14];
            long j10 = i15;
            int i17 = 37;
            switch (zzt) {
                case 0:
                    i10 = i13 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zzni.zza(obj, j10));
                    byte[] bArr = zzla.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i13 = i10 + zzc;
                    break;
                case 1:
                    i11 = i13 * 53;
                    floatToIntBits = Float.floatToIntBits(zzni.zzb(obj, j10));
                    i13 = floatToIntBits + i11;
                    break;
                case 2:
                    i10 = i13 * 53;
                    doubleToLongBits = zzni.zzd(obj, j10);
                    byte[] bArr2 = zzla.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i13 = i10 + zzc;
                    break;
                case 3:
                    i10 = i13 * 53;
                    doubleToLongBits = zzni.zzd(obj, j10);
                    byte[] bArr3 = zzla.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i13 = i10 + zzc;
                    break;
                case 4:
                    i10 = i13 * 53;
                    zzc = zzni.zzc(obj, j10);
                    i13 = i10 + zzc;
                    break;
                case 5:
                    i10 = i13 * 53;
                    doubleToLongBits = zzni.zzd(obj, j10);
                    byte[] bArr4 = zzla.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i13 = i10 + zzc;
                    break;
                case 6:
                    i10 = i13 * 53;
                    zzc = zzni.zzc(obj, j10);
                    i13 = i10 + zzc;
                    break;
                case 7:
                    i11 = i13 * 53;
                    floatToIntBits = zzla.zza(zzni.zzw(obj, j10));
                    i13 = floatToIntBits + i11;
                    break;
                case 8:
                    i11 = i13 * 53;
                    floatToIntBits = ((String) zzni.zzf(obj, j10)).hashCode();
                    i13 = floatToIntBits + i11;
                    break;
                case 9:
                    i12 = i13 * 53;
                    Object zzf = zzni.zzf(obj, j10);
                    if (zzf != null) {
                        i17 = zzf.hashCode();
                    }
                    i13 = i12 + i17;
                    break;
                case 10:
                    i11 = i13 * 53;
                    floatToIntBits = zzni.zzf(obj, j10).hashCode();
                    i13 = floatToIntBits + i11;
                    break;
                case 11:
                    i10 = i13 * 53;
                    zzc = zzni.zzc(obj, j10);
                    i13 = i10 + zzc;
                    break;
                case 12:
                    i10 = i13 * 53;
                    zzc = zzni.zzc(obj, j10);
                    i13 = i10 + zzc;
                    break;
                case 13:
                    i10 = i13 * 53;
                    zzc = zzni.zzc(obj, j10);
                    i13 = i10 + zzc;
                    break;
                case 14:
                    i10 = i13 * 53;
                    doubleToLongBits = zzni.zzd(obj, j10);
                    byte[] bArr5 = zzla.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i13 = i10 + zzc;
                    break;
                case 15:
                    i10 = i13 * 53;
                    zzc = zzni.zzc(obj, j10);
                    i13 = i10 + zzc;
                    break;
                case 16:
                    i10 = i13 * 53;
                    doubleToLongBits = zzni.zzd(obj, j10);
                    byte[] bArr6 = zzla.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i13 = i10 + zzc;
                    break;
                case 17:
                    i12 = i13 * 53;
                    Object zzf2 = zzni.zzf(obj, j10);
                    if (zzf2 != null) {
                        i17 = zzf2.hashCode();
                    }
                    i13 = i12 + i17;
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
                    i11 = i13 * 53;
                    floatToIntBits = zzni.zzf(obj, j10).hashCode();
                    i13 = floatToIntBits + i11;
                    break;
                case 50:
                    i11 = i13 * 53;
                    floatToIntBits = zzni.zzf(obj, j10).hashCode();
                    i13 = floatToIntBits + i11;
                    break;
                case 51:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzn(obj, j10));
                        byte[] bArr7 = zzla.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i16, i14)) {
                        i11 = i13 * 53;
                        floatToIntBits = Float.floatToIntBits(zzo(obj, j10));
                        i13 = floatToIntBits + i11;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        doubleToLongBits = zzv(obj, j10);
                        byte[] bArr8 = zzla.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        doubleToLongBits = zzv(obj, j10);
                        byte[] bArr9 = zzla.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        zzc = zzp(obj, j10);
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        doubleToLongBits = zzv(obj, j10);
                        byte[] bArr10 = zzla.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        zzc = zzp(obj, j10);
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i16, i14)) {
                        i11 = i13 * 53;
                        floatToIntBits = zzla.zza(zzS(obj, j10));
                        i13 = floatToIntBits + i11;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i16, i14)) {
                        i11 = i13 * 53;
                        floatToIntBits = ((String) zzni.zzf(obj, j10)).hashCode();
                        i13 = floatToIntBits + i11;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzR(obj, i16, i14)) {
                        i11 = i13 * 53;
                        floatToIntBits = zzni.zzf(obj, j10).hashCode();
                        i13 = floatToIntBits + i11;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i16, i14)) {
                        i11 = i13 * 53;
                        floatToIntBits = zzni.zzf(obj, j10).hashCode();
                        i13 = floatToIntBits + i11;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        zzc = zzp(obj, j10);
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        zzc = zzp(obj, j10);
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        zzc = zzp(obj, j10);
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        doubleToLongBits = zzv(obj, j10);
                        byte[] bArr11 = zzla.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        zzc = zzp(obj, j10);
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i16, i14)) {
                        i10 = i13 * 53;
                        doubleToLongBits = zzv(obj, j10);
                        byte[] bArr12 = zzla.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i13 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i16, i14)) {
                        i11 = i13 * 53;
                        floatToIntBits = zzni.zzf(obj, j10).hashCode();
                        i13 = floatToIntBits + i11;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = this.zzm.zzd(obj).hashCode() + (i13 * 53);
        if (this.zzh) {
            return (hashCode * 53) + this.zzn.zzb(obj).zza.hashCode();
        }
        return hashCode;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0c69, code lost:
    
        if (r5 == 1048575) goto L523;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0c6b, code lost:
    
        r30.putInt(r7, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0c71, code lost:
    
        r10 = r12.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0c76, code lost:
    
        if (r10 >= r12.zzl) goto L630;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0c78, code lost:
    
        zzy(r33, r12.zzj[r10], null, r12.zzm, r33);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0c8b, code lost:
    
        if (r9 != 0) goto L533;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0c8f, code lost:
    
        if (r6 != r36) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0c96, code lost:
    
        throw com.google.android.recaptcha.internal.zzlc.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0c9d, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0c99, code lost:
    
        if (r6 > r36) goto L537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0c9b, code lost:
    
        if (r8 != r9) goto L537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0ca2, code lost:
    
        throw com.google.android.recaptcha.internal.zzlc.zzg();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x03e7. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:431:0x092c. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:530:0x00ab. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:82:0x0b8e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:39:0x08b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0b31  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0b41  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x08ca A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzc(Object obj, byte[] bArr, int i10, int i11, int i12, zzik zzikVar) {
        zzma<T> zzmaVar;
        Unsafe unsafe;
        int i13;
        int i14;
        int i15;
        int i16;
        int zzq;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        zzik zzikVar2;
        int i22;
        int i23;
        boolean z10;
        int i24;
        int i25;
        zzkd zzkdVar;
        Object obj2;
        int i26;
        zzma<T> zzmaVar2;
        int i27;
        int i28;
        boolean z11;
        int i29;
        zzma<T> zzmaVar3;
        int i30;
        int zzl;
        zzma<T> zzmaVar4;
        Unsafe unsafe2;
        int i31;
        int i32;
        int i33;
        zzma<T> zzmaVar5;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int zza2;
        long j10;
        zzkz zzkzVar;
        int i41;
        int i42;
        int i43;
        int i44;
        zzma<T> zzmaVar6;
        int i45;
        int i46;
        int i47;
        int i48;
        zzik zzikVar3;
        zzma<T> zzmaVar7;
        int zzf;
        Object obj3;
        zzma<T> zzmaVar8;
        int i49;
        int zzk;
        zzma<T> zzmaVar9 = this;
        Object obj4 = obj;
        int i50 = i11;
        int i51 = i12;
        zzik zzikVar4 = zzikVar;
        zzD(obj);
        Unsafe unsafe3 = zzb;
        int i52 = -1;
        int i53 = i10;
        int i54 = -1;
        int i55 = 0;
        int i56 = 0;
        int i57 = 0;
        int i58 = 1048575;
        while (true) {
            if (i53 < i50) {
                int i59 = i53 + 1;
                int i60 = bArr[i53];
                if (i60 < 0) {
                    int zzj = zzil.zzj(i60, bArr, i59, zzikVar4);
                    i16 = zzikVar4.zza;
                    i59 = zzj;
                } else {
                    i16 = i60;
                }
                int i61 = i16 >>> 3;
                if (i61 > i54) {
                    zzq = (i61 < zzmaVar9.zze || i61 > zzmaVar9.zzf) ? i52 : zzmaVar9.zzs(i61, i55 / 3);
                } else {
                    zzq = zzmaVar9.zzq(i61);
                }
                int i62 = zzq;
                Object obj5 = null;
                if (i62 == i52) {
                    i17 = i59;
                    i18 = i57;
                    i19 = i58;
                    i20 = i16;
                    i21 = i52;
                    unsafe = unsafe3;
                    zzikVar2 = zzikVar4;
                    i13 = i51;
                    i22 = i61;
                    zzmaVar = zzmaVar9;
                    i23 = 0;
                    z10 = true;
                } else {
                    int i63 = i16 & 7;
                    int[] iArr = zzmaVar9.zzc;
                    int i64 = iArr[i62 + 1];
                    int zzt = zzt(i64);
                    long j11 = i64 & 1048575;
                    int i65 = i16;
                    if (zzt <= 17) {
                        int i66 = iArr[i62 + 2];
                        int i67 = 1 << (i66 >>> 20);
                        int i68 = i66 & 1048575;
                        if (i68 != i58) {
                            if (i58 != 1048575) {
                                unsafe3.putInt(obj4, i58, i57);
                            }
                            i57 = i68 == 1048575 ? 0 : unsafe3.getInt(obj4, i68);
                            i19 = i68;
                        } else {
                            i19 = i58;
                        }
                        switch (zzt) {
                            case 0:
                                zzmaVar2 = this;
                                i27 = i61;
                                i28 = i65;
                                z11 = true;
                                i23 = i62;
                                if (i63 != 1) {
                                    i29 = i57;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    i53 = i59 + 8;
                                    i57 |= i67;
                                    zzni.zzo(obj4, j11, Double.longBitsToDouble(zzil.zzp(bArr, i59)));
                                    i50 = i11;
                                    i51 = i12;
                                    i54 = i27;
                                    i56 = i28;
                                    i58 = i19;
                                    i52 = -1;
                                    int i69 = i23;
                                    zzmaVar9 = zzmaVar2;
                                    i55 = i69;
                                    break;
                                }
                            case 1:
                                zzmaVar2 = this;
                                i27 = i61;
                                i28 = i65;
                                i23 = i62;
                                if (i63 != 5) {
                                    i29 = i57;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    z11 = true;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    i53 = i59 + 4;
                                    i57 |= i67;
                                    zzni.zzp(obj4, j11, Float.intBitsToFloat(zzil.zzb(bArr, i59)));
                                    i50 = i11;
                                    i51 = i12;
                                    i54 = i27;
                                    i56 = i28;
                                    i58 = i19;
                                    i52 = -1;
                                    int i692 = i23;
                                    zzmaVar9 = zzmaVar2;
                                    i55 = i692;
                                    break;
                                }
                            case 2:
                            case 3:
                                zzmaVar3 = this;
                                i27 = i61;
                                i28 = i65;
                                i23 = i62;
                                if (i63 != 0) {
                                    i29 = i57;
                                    zzmaVar2 = zzmaVar3;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    z11 = true;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    i30 = i67 | i57;
                                    zzl = zzil.zzl(bArr, i59, zzikVar4);
                                    zzmaVar4 = zzmaVar3;
                                    unsafe3.putLong(obj, j11, zzikVar4.zzb);
                                    i50 = i11;
                                    i55 = i23;
                                    i54 = i27;
                                    i57 = i30;
                                    i53 = zzl;
                                    zzmaVar9 = zzmaVar4;
                                    i56 = i28;
                                    i58 = i19;
                                    i52 = -1;
                                    i51 = i12;
                                    break;
                                }
                            case 4:
                            case 11:
                                zzmaVar3 = this;
                                i27 = i61;
                                i28 = i65;
                                i23 = i62;
                                if (i63 != 0) {
                                    i29 = i57;
                                    zzmaVar2 = zzmaVar3;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    z11 = true;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    i57 |= i67;
                                    i53 = zzil.zzi(bArr, i59, zzikVar4);
                                    unsafe3.putInt(obj4, j11, zzikVar4.zza);
                                    i50 = i11;
                                    i51 = i12;
                                    i55 = i23;
                                    i54 = i27;
                                    i56 = i28;
                                    i52 = -1;
                                    zzmaVar9 = zzmaVar3;
                                    i58 = i19;
                                    break;
                                }
                            case 5:
                            case 14:
                                i27 = i61;
                                i28 = i65;
                                i23 = i62;
                                if (i63 != 1) {
                                    z11 = true;
                                    i29 = i57;
                                    zzmaVar2 = this;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    zzl = i59 + 8;
                                    i30 = i67 | i57;
                                    zzmaVar4 = this;
                                    unsafe3.putLong(obj, j11, zzil.zzp(bArr, i59));
                                    i50 = i11;
                                    i55 = i23;
                                    i54 = i27;
                                    i57 = i30;
                                    i53 = zzl;
                                    zzmaVar9 = zzmaVar4;
                                    i56 = i28;
                                    i58 = i19;
                                    i52 = -1;
                                    i51 = i12;
                                    break;
                                }
                            case 6:
                            case 13:
                                zzmaVar3 = this;
                                i27 = i61;
                                i28 = i65;
                                i23 = i62;
                                if (i63 != 5) {
                                    i29 = i57;
                                    zzmaVar2 = zzmaVar3;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    z11 = true;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    i53 = i59 + 4;
                                    i57 |= i67;
                                    unsafe3.putInt(obj4, j11, zzil.zzb(bArr, i59));
                                    i50 = i11;
                                    i51 = i12;
                                    i55 = i23;
                                    i54 = i27;
                                    i56 = i28;
                                    i52 = -1;
                                    zzmaVar9 = zzmaVar3;
                                    i58 = i19;
                                    break;
                                }
                            case 7:
                                zzmaVar3 = this;
                                i27 = i61;
                                i28 = i65;
                                i23 = i62;
                                if (i63 != 0) {
                                    i29 = i57;
                                    zzmaVar2 = zzmaVar3;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    z11 = true;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    i57 |= i67;
                                    i53 = zzil.zzl(bArr, i59, zzikVar4);
                                    zzni.zzm(obj4, j11, zzikVar4.zzb != 0);
                                    i50 = i11;
                                    i51 = i12;
                                    i55 = i23;
                                    i54 = i27;
                                    i56 = i28;
                                    i52 = -1;
                                    zzmaVar9 = zzmaVar3;
                                    i58 = i19;
                                    break;
                                }
                            case 8:
                                zzmaVar3 = this;
                                i27 = i61;
                                i28 = i65;
                                i23 = i62;
                                if (i63 != 2) {
                                    i29 = i57;
                                    zzmaVar2 = zzmaVar3;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    z11 = true;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    if (zzM(i64)) {
                                        i53 = zzil.zzi(bArr, i59, zzikVar4);
                                        int i70 = zzikVar4.zza;
                                        if (i70 < 0) {
                                            throw zzlc.zzf();
                                        }
                                        int i71 = i57 | i67;
                                        if (i70 == 0) {
                                            zzikVar4.zzc = "";
                                        } else {
                                            zzikVar4.zzc = zznl.zzd(bArr, i53, i70);
                                            i53 += i70;
                                        }
                                        i57 = i71;
                                    } else {
                                        i57 |= i67;
                                        i53 = zzil.zzg(bArr, i59, zzikVar4);
                                    }
                                    unsafe3.putObject(obj4, j11, zzikVar4.zzc);
                                    i50 = i11;
                                    i51 = i12;
                                    i55 = i23;
                                    i54 = i27;
                                    i56 = i28;
                                    i52 = -1;
                                    zzmaVar9 = zzmaVar3;
                                    i58 = i19;
                                    break;
                                }
                            case 9:
                                zzmaVar3 = this;
                                i27 = i61;
                                i28 = i65;
                                i23 = i62;
                                if (i63 != 2) {
                                    i29 = i57;
                                    zzmaVar2 = zzmaVar3;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    z11 = true;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    Object zzA = zzmaVar3.zzA(obj4, i23);
                                    zzmaVar4 = zzmaVar3;
                                    i53 = zzil.zzn(zzA, zzmaVar3.zzx(i23), bArr, i59, i11, zzikVar);
                                    zzmaVar4.zzJ(obj4, i23, zzA);
                                    i50 = i11;
                                    i55 = i23;
                                    i54 = i27;
                                    i57 = i67 | i57;
                                    zzmaVar9 = zzmaVar4;
                                    i56 = i28;
                                    i58 = i19;
                                    i52 = -1;
                                    i51 = i12;
                                    break;
                                }
                            case 10:
                                zzmaVar3 = this;
                                i27 = i61;
                                i28 = i65;
                                i23 = i62;
                                if (i63 != 2) {
                                    i29 = i57;
                                    zzmaVar2 = zzmaVar3;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    z11 = true;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    i57 |= i67;
                                    i53 = zzil.zza(bArr, i59, zzikVar4);
                                    unsafe3.putObject(obj4, j11, zzikVar4.zzc);
                                    i50 = i11;
                                    i51 = i12;
                                    i55 = i23;
                                    i54 = i27;
                                    i56 = i28;
                                    i52 = -1;
                                    zzmaVar9 = zzmaVar3;
                                    i58 = i19;
                                    break;
                                }
                            case 12:
                                i23 = i62;
                                i27 = i61;
                                if (i63 != 0) {
                                    zzmaVar2 = this;
                                    i29 = i57;
                                    unsafe2 = unsafe3;
                                    z11 = true;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    i53 = zzil.zzi(bArr, i59, zzikVar4);
                                    int i72 = zzikVar4.zza;
                                    zzmaVar3 = this;
                                    zzkw zzw = zzmaVar3.zzw(i23);
                                    if ((i64 & Integer.MIN_VALUE) != 0 && zzw != null && !zzw.zza(i72)) {
                                        i31 = i65;
                                        zzd(obj).zzj(i31, Long.valueOf(i72));
                                    } else {
                                        i31 = i65;
                                        i57 |= i67;
                                        unsafe3.putInt(obj4, j11, i72);
                                    }
                                    i50 = i11;
                                    i51 = i12;
                                    i55 = i23;
                                    i54 = i27;
                                    i56 = i31;
                                    i52 = -1;
                                    zzmaVar9 = zzmaVar3;
                                    i58 = i19;
                                    break;
                                }
                            case 15:
                                i23 = i62;
                                i27 = i61;
                                if (i63 != 0) {
                                    zzmaVar2 = this;
                                    i29 = i57;
                                    unsafe2 = unsafe3;
                                    z11 = true;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    i57 |= i67;
                                    i53 = zzil.zzi(bArr, i59, zzikVar4);
                                    unsafe3.putInt(obj4, j11, zzjb.zzF(zzikVar4.zza));
                                    i50 = i11;
                                    i51 = i12;
                                    i55 = i23;
                                    i54 = i27;
                                    i56 = i65;
                                    i58 = i19;
                                    i52 = -1;
                                    zzmaVar9 = this;
                                    break;
                                }
                            case 16:
                                if (i63 != 0) {
                                    i23 = i62;
                                    zzmaVar2 = this;
                                    i29 = i57;
                                    unsafe2 = unsafe3;
                                    i32 = i61;
                                    z11 = true;
                                    i21 = -1;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    int i73 = i57 | i67;
                                    int zzl2 = zzil.zzl(bArr, i59, zzikVar4);
                                    unsafe3.putLong(obj, j11, zzjb.zzG(zzikVar4.zzb));
                                    i50 = i11;
                                    i51 = i12;
                                    i55 = i62;
                                    i57 = i73;
                                    i53 = zzl2;
                                    i54 = i61;
                                    i56 = i65;
                                    i58 = i19;
                                    i52 = -1;
                                    zzmaVar9 = this;
                                    break;
                                }
                            default:
                                zzmaVar2 = this;
                                i27 = i61;
                                i28 = i65;
                                z11 = true;
                                i23 = i62;
                                if (i63 != 3) {
                                    i29 = i57;
                                    unsafe2 = unsafe3;
                                    i65 = i28;
                                    i21 = -1;
                                    i32 = i27;
                                    i13 = i12;
                                    i18 = i29;
                                    z10 = z11;
                                    unsafe = unsafe2;
                                    i22 = i32;
                                    zzikVar2 = zzikVar4;
                                    i20 = i65;
                                    zzmaVar = zzmaVar2;
                                    i17 = i59;
                                    break;
                                } else {
                                    Object zzA2 = zzmaVar2.zzA(obj4, i23);
                                    i54 = i27;
                                    int zzm = zzil.zzm(zzA2, zzmaVar2.zzx(i23), bArr, i59, i11, (i27 << 3) | 4, zzikVar);
                                    zzmaVar2.zzJ(obj4, i23, zzA2);
                                    i51 = i12;
                                    zzikVar4 = zzikVar4;
                                    i50 = i11;
                                    unsafe3 = unsafe3;
                                    i53 = zzm;
                                    i52 = -1;
                                    i56 = i28;
                                    i58 = i19;
                                    i57 |= i67;
                                    int i6922 = i23;
                                    zzmaVar9 = zzmaVar2;
                                    i55 = i6922;
                                    break;
                                }
                        }
                    } else {
                        i18 = i57;
                        i19 = i58;
                        Unsafe unsafe4 = unsafe3;
                        i21 = -1;
                        zzma<T> zzmaVar10 = zzmaVar9;
                        i23 = i62;
                        zzmaVar2 = zzmaVar10;
                        if (zzt != 27) {
                            if (zzt > 49) {
                                unsafe = unsafe4;
                                i33 = i65;
                                zzmaVar5 = this;
                                zzik zzikVar5 = zzikVar4;
                                i34 = i59;
                                i35 = i61;
                                zzikVar2 = zzikVar5;
                                if (zzt != 50) {
                                    obj4 = obj;
                                    Unsafe unsafe5 = zzb;
                                    long j12 = iArr[i23 + 2] & 1048575;
                                    switch (zzt) {
                                        case 51:
                                            i36 = i34;
                                            z10 = true;
                                            zzmaVar = zzmaVar5;
                                            i20 = i33;
                                            i22 = i35;
                                            i37 = i23;
                                            if (i63 == 1) {
                                                i38 = i36 + 8;
                                                unsafe5.putObject(obj4, j11, Double.valueOf(Double.longBitsToDouble(zzil.zzp(bArr, i36))));
                                                unsafe5.putInt(obj4, j12, i22);
                                                if (i38 != i36) {
                                                    i13 = i12;
                                                    i17 = i38;
                                                    i23 = i37;
                                                    break;
                                                } else {
                                                    i50 = i11;
                                                    i51 = i12;
                                                    i54 = i22;
                                                    i56 = i20;
                                                    i53 = i38;
                                                    zzmaVar9 = zzmaVar;
                                                    i52 = -1;
                                                    i57 = i18;
                                                    i55 = i37;
                                                    i58 = i19;
                                                    unsafe3 = unsafe;
                                                    zzikVar4 = zzikVar2;
                                                    break;
                                                }
                                            }
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                        case 52:
                                            i36 = i34;
                                            z10 = true;
                                            zzmaVar = zzmaVar5;
                                            i20 = i33;
                                            i22 = i35;
                                            i37 = i23;
                                            if (i63 == 5) {
                                                i38 = i36 + 4;
                                                unsafe5.putObject(obj4, j11, Float.valueOf(Float.intBitsToFloat(zzil.zzb(bArr, i36))));
                                                unsafe5.putInt(obj4, j12, i22);
                                                if (i38 != i36) {
                                                }
                                            }
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            i36 = i34;
                                            z10 = true;
                                            zzmaVar = zzmaVar5;
                                            i20 = i33;
                                            i22 = i35;
                                            i37 = i23;
                                            if (i63 == 0) {
                                                i38 = zzil.zzl(bArr, i36, zzikVar2);
                                                unsafe5.putObject(obj4, j11, Long.valueOf(zzikVar2.zzb));
                                                unsafe5.putInt(obj4, j12, i22);
                                                if (i38 != i36) {
                                                }
                                            }
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            i36 = i34;
                                            z10 = true;
                                            zzmaVar = zzmaVar5;
                                            i20 = i33;
                                            i22 = i35;
                                            i37 = i23;
                                            if (i63 == 0) {
                                                i38 = zzil.zzi(bArr, i36, zzikVar2);
                                                unsafe5.putObject(obj4, j11, Integer.valueOf(zzikVar2.zza));
                                                unsafe5.putInt(obj4, j12, i22);
                                                if (i38 != i36) {
                                                }
                                            }
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            i36 = i34;
                                            z10 = true;
                                            zzmaVar = zzmaVar5;
                                            i20 = i33;
                                            i22 = i35;
                                            i37 = i23;
                                            if (i63 == 1) {
                                                i38 = i36 + 8;
                                                unsafe5.putObject(obj4, j11, Long.valueOf(zzil.zzp(bArr, i36)));
                                                unsafe5.putInt(obj4, j12, i22);
                                                if (i38 != i36) {
                                                }
                                            }
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            i36 = i34;
                                            zzmaVar = zzmaVar5;
                                            i20 = i33;
                                            i22 = i35;
                                            i37 = i23;
                                            if (i63 == 5) {
                                                i39 = i36 + 4;
                                                unsafe5.putObject(obj4, j11, Integer.valueOf(zzil.zzb(bArr, i36)));
                                                unsafe5.putInt(obj4, j12, i22);
                                                i38 = i39;
                                                z10 = true;
                                                if (i38 != i36) {
                                                }
                                            }
                                            z10 = true;
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 58:
                                            i36 = i34;
                                            zzmaVar = zzmaVar5;
                                            i20 = i33;
                                            i22 = i35;
                                            i37 = i23;
                                            if (i63 == 0) {
                                                i39 = zzil.zzl(bArr, i36, zzikVar2);
                                                unsafe5.putObject(obj4, j11, Boolean.valueOf(zzikVar2.zzb != 0));
                                                unsafe5.putInt(obj4, j12, i22);
                                                i38 = i39;
                                                z10 = true;
                                                if (i38 != i36) {
                                                }
                                            }
                                            z10 = true;
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 59:
                                            i36 = i34;
                                            zzmaVar = zzmaVar5;
                                            i20 = i33;
                                            i22 = i35;
                                            i37 = i23;
                                            if (i63 == 2) {
                                                i39 = zzil.zzi(bArr, i36, zzikVar2);
                                                int i74 = zzikVar2.zza;
                                                if (i74 == 0) {
                                                    unsafe5.putObject(obj4, j11, "");
                                                } else {
                                                    int i75 = i39 + i74;
                                                    if ((i64 & 536870912) != 0 && !zznl.zze(bArr, i39, i75)) {
                                                        throw zzlc.zzd();
                                                    }
                                                    unsafe5.putObject(obj4, j11, new String(bArr, i39, i74, zzla.zza));
                                                    i39 = i75;
                                                }
                                                unsafe5.putInt(obj4, j12, i22);
                                                i38 = i39;
                                                z10 = true;
                                                if (i38 != i36) {
                                                }
                                            }
                                            z10 = true;
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 60:
                                            i36 = i34;
                                            i40 = i35;
                                            if (i63 == 2) {
                                                Object zzB = zzmaVar5.zzB(obj4, i40, i23);
                                                zzmaVar = zzmaVar5;
                                                i39 = zzil.zzn(zzB, zzmaVar5.zzx(i23), bArr, i36, i11, zzikVar);
                                                zzmaVar.zzK(obj4, i40, i23, zzB);
                                                i37 = i23;
                                                i22 = i40;
                                                i20 = i33;
                                                i38 = i39;
                                                z10 = true;
                                                if (i38 != i36) {
                                                }
                                            } else {
                                                zzmaVar = zzmaVar5;
                                                i20 = i33;
                                                i37 = i23;
                                                i22 = i40;
                                                z10 = true;
                                                i38 = i36;
                                                if (i38 != i36) {
                                                }
                                            }
                                            break;
                                        case 61:
                                            i36 = i34;
                                            i40 = i35;
                                            if (i63 == 2) {
                                                zza2 = zzil.zza(bArr, i36, zzikVar2);
                                                unsafe5.putObject(obj4, j11, zzikVar2.zzc);
                                                unsafe5.putInt(obj4, j12, i40);
                                                zzmaVar = zzmaVar5;
                                                i37 = i23;
                                                i38 = zza2;
                                                i20 = i33;
                                                i22 = i40;
                                                z10 = true;
                                                if (i38 != i36) {
                                                }
                                            }
                                            zzmaVar = zzmaVar5;
                                            i37 = i23;
                                            i20 = i33;
                                            i22 = i40;
                                            z10 = true;
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 63:
                                            i36 = i34;
                                            i40 = i35;
                                            if (i63 == 0) {
                                                zza2 = zzil.zzi(bArr, i36, zzikVar2);
                                                int i76 = zzikVar2.zza;
                                                zzkw zzw2 = zzmaVar5.zzw(i23);
                                                if (zzw2 != null && !zzw2.zza(i76)) {
                                                    zzd(obj).zzj(i33, Long.valueOf(i76));
                                                } else {
                                                    unsafe5.putObject(obj4, j11, Integer.valueOf(i76));
                                                    unsafe5.putInt(obj4, j12, i40);
                                                }
                                                zzmaVar = zzmaVar5;
                                                i37 = i23;
                                                i38 = zza2;
                                                i20 = i33;
                                                i22 = i40;
                                                z10 = true;
                                                if (i38 != i36) {
                                                }
                                            }
                                            zzmaVar = zzmaVar5;
                                            i37 = i23;
                                            i20 = i33;
                                            i22 = i40;
                                            z10 = true;
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 66:
                                            i36 = i34;
                                            i40 = i35;
                                            if (i63 == 0) {
                                                zza2 = zzil.zzi(bArr, i36, zzikVar2);
                                                unsafe5.putObject(obj4, j11, Integer.valueOf(zzjb.zzF(zzikVar2.zza)));
                                                unsafe5.putInt(obj4, j12, i40);
                                                zzmaVar = zzmaVar5;
                                                i37 = i23;
                                                i38 = zza2;
                                                i20 = i33;
                                                i22 = i40;
                                                z10 = true;
                                                if (i38 != i36) {
                                                }
                                            }
                                            zzmaVar = zzmaVar5;
                                            i37 = i23;
                                            i20 = i33;
                                            i22 = i40;
                                            z10 = true;
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 67:
                                            i36 = i34;
                                            i40 = i35;
                                            if (i63 == 0) {
                                                zza2 = zzil.zzl(bArr, i36, zzikVar2);
                                                unsafe5.putObject(obj4, j11, Long.valueOf(zzjb.zzG(zzikVar2.zzb)));
                                                unsafe5.putInt(obj4, j12, i40);
                                                zzmaVar = zzmaVar5;
                                                i37 = i23;
                                                i38 = zza2;
                                                i20 = i33;
                                                i22 = i40;
                                                z10 = true;
                                                if (i38 != i36) {
                                                }
                                            }
                                            zzmaVar = zzmaVar5;
                                            i37 = i23;
                                            i20 = i33;
                                            i22 = i40;
                                            z10 = true;
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                        case 68:
                                            if (i63 == 3) {
                                                i40 = i35;
                                                Object zzB2 = zzmaVar5.zzB(obj4, i40, i23);
                                                int zzm2 = zzil.zzm(zzB2, zzmaVar5.zzx(i23), bArr, i34, i11, (i33 & (-8)) | 4, zzikVar);
                                                zzmaVar5.zzK(obj4, i40, i23, zzB2);
                                                i36 = i34;
                                                zzmaVar = zzmaVar5;
                                                i37 = i23;
                                                i38 = zzm2;
                                                zzikVar2 = zzikVar2;
                                                i20 = i33;
                                                i22 = i40;
                                                z10 = true;
                                                if (i38 != i36) {
                                                }
                                            }
                                            break;
                                        default:
                                            i36 = i34;
                                            z10 = true;
                                            zzmaVar = zzmaVar5;
                                            i20 = i33;
                                            i22 = i35;
                                            i37 = i23;
                                            i38 = i36;
                                            if (i38 != i36) {
                                            }
                                            break;
                                    }
                                } else {
                                    if (i63 == 2) {
                                        Unsafe unsafe6 = zzb;
                                        Object zzz = zzmaVar5.zzz(i23);
                                        Object object = unsafe6.getObject(obj, j11);
                                        if (zzls.zza(object)) {
                                            zzlr zzb2 = zzlr.zza().zzb();
                                            zzls.zzb(zzb2, object);
                                            unsafe6.putObject(obj, j11, zzb2);
                                        }
                                        throw null;
                                    }
                                    obj4 = obj;
                                }
                            } else {
                                long j13 = i64;
                                Unsafe unsafe7 = zzb;
                                zzkz zzkzVar2 = (zzkz) unsafe7.getObject(obj4, j11);
                                if (zzkzVar2.zzc()) {
                                    j10 = j13;
                                    zzkzVar = zzkzVar2;
                                } else {
                                    int size = zzkzVar2.size();
                                    j10 = j13;
                                    zzkz zzd = zzkzVar2.zzd(size != 0 ? size + size : 10);
                                    unsafe7.putObject(obj4, j11, zzd);
                                    zzkzVar = zzd;
                                }
                                switch (zzt) {
                                    case 18:
                                    case 35:
                                        i41 = i59;
                                        i42 = i11;
                                        i43 = i61;
                                        i44 = i65;
                                        zzikVar2 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar6 = this;
                                        if (i63 == 2) {
                                            zzjx zzjxVar = (zzjx) zzkzVar;
                                            i53 = zzil.zzi(bArr, i41, zzikVar2);
                                            int i77 = zzikVar2.zza + i53;
                                            while (i53 < i77) {
                                                zzjxVar.zzf(Double.longBitsToDouble(zzil.zzp(bArr, i53)));
                                                i53 += 8;
                                            }
                                            if (i53 != i77) {
                                                throw zzlc.zzi();
                                            }
                                            i46 = i41;
                                            if (i53 == i46) {
                                                obj4 = obj;
                                                i17 = i53;
                                                i20 = i44;
                                                zzmaVar = zzmaVar6;
                                                i22 = i43;
                                                z10 = true;
                                                i13 = i12;
                                                break;
                                            } else {
                                                i51 = i12;
                                                i55 = i23;
                                                zzikVar4 = zzikVar2;
                                                i56 = i44;
                                                zzmaVar9 = zzmaVar6;
                                                i54 = i43;
                                                i52 = -1;
                                                i57 = i18;
                                                i58 = i19;
                                                unsafe3 = unsafe;
                                                i50 = i42;
                                                obj4 = obj;
                                                break;
                                            }
                                        } else {
                                            if (i63 == 1) {
                                                i45 = i41 + 8;
                                                zzjx zzjxVar2 = (zzjx) zzkzVar;
                                                zzjxVar2.zzf(Double.longBitsToDouble(zzil.zzp(bArr, i41)));
                                                while (i45 < i42) {
                                                    int zzi = zzil.zzi(bArr, i45, zzikVar2);
                                                    if (i44 == zzikVar2.zza) {
                                                        zzjxVar2.zzf(Double.longBitsToDouble(zzil.zzp(bArr, zzi)));
                                                        i45 = zzi + 8;
                                                    } else {
                                                        i53 = i45;
                                                        i46 = i41;
                                                        if (i53 == i46) {
                                                        }
                                                    }
                                                }
                                                i53 = i45;
                                                i46 = i41;
                                                if (i53 == i46) {
                                                }
                                            }
                                            i46 = i41;
                                            i53 = i46;
                                            if (i53 == i46) {
                                            }
                                        }
                                    case 19:
                                    case 36:
                                        i41 = i59;
                                        i42 = i11;
                                        i43 = i61;
                                        i44 = i65;
                                        zzikVar2 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar6 = this;
                                        if (i63 == 2) {
                                            zzkk zzkkVar = (zzkk) zzkzVar;
                                            i53 = zzil.zzi(bArr, i41, zzikVar2);
                                            int i78 = zzikVar2.zza + i53;
                                            while (i53 < i78) {
                                                zzkkVar.zzf(Float.intBitsToFloat(zzil.zzb(bArr, i53)));
                                                i53 += 4;
                                            }
                                            if (i53 != i78) {
                                                throw zzlc.zzi();
                                            }
                                            i46 = i41;
                                            if (i53 == i46) {
                                            }
                                        } else {
                                            if (i63 == 5) {
                                                i45 = i41 + 4;
                                                zzkk zzkkVar2 = (zzkk) zzkzVar;
                                                zzkkVar2.zzf(Float.intBitsToFloat(zzil.zzb(bArr, i41)));
                                                while (i45 < i42) {
                                                    int zzi2 = zzil.zzi(bArr, i45, zzikVar2);
                                                    if (i44 == zzikVar2.zza) {
                                                        zzkkVar2.zzf(Float.intBitsToFloat(zzil.zzb(bArr, zzi2)));
                                                        i45 = zzi2 + 4;
                                                    } else {
                                                        i53 = i45;
                                                        i46 = i41;
                                                        if (i53 == i46) {
                                                        }
                                                    }
                                                }
                                                i53 = i45;
                                                i46 = i41;
                                                if (i53 == i46) {
                                                }
                                            }
                                            i46 = i41;
                                            i53 = i46;
                                            if (i53 == i46) {
                                            }
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i41 = i59;
                                        i42 = i11;
                                        i43 = i61;
                                        i44 = i65;
                                        zzikVar2 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar6 = this;
                                        if (i63 == 2) {
                                            zzlm zzlmVar = (zzlm) zzkzVar;
                                            i53 = zzil.zzi(bArr, i41, zzikVar2);
                                            int i79 = zzikVar2.zza + i53;
                                            while (i53 < i79) {
                                                i53 = zzil.zzl(bArr, i53, zzikVar2);
                                                zzlmVar.zzg(zzikVar2.zzb);
                                            }
                                            if (i53 != i79) {
                                                throw zzlc.zzi();
                                            }
                                        } else {
                                            if (i63 == 0) {
                                                zzlm zzlmVar2 = (zzlm) zzkzVar;
                                                i53 = zzil.zzl(bArr, i41, zzikVar2);
                                                zzlmVar2.zzg(zzikVar2.zzb);
                                                while (i53 < i42) {
                                                    int zzi3 = zzil.zzi(bArr, i53, zzikVar2);
                                                    if (i44 == zzikVar2.zza) {
                                                        i53 = zzil.zzl(bArr, zzi3, zzikVar2);
                                                        zzlmVar2.zzg(zzikVar2.zzb);
                                                    }
                                                }
                                            }
                                            i46 = i41;
                                            i53 = i46;
                                            if (i53 == i46) {
                                            }
                                        }
                                        i46 = i41;
                                        if (i53 == i46) {
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i41 = i59;
                                        i42 = i11;
                                        i47 = i61;
                                        i48 = i65;
                                        zzikVar3 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar7 = this;
                                        if (i63 == 2) {
                                            zzf = zzil.zzf(bArr, i41, zzkzVar, zzikVar3);
                                            i44 = i48;
                                            zzmaVar6 = zzmaVar7;
                                            i43 = i47;
                                            i46 = i41;
                                            i53 = zzf;
                                            zzikVar2 = zzikVar3;
                                            if (i53 == i46) {
                                            }
                                        } else {
                                            if (i63 == 0) {
                                                zzikVar2 = zzikVar3;
                                                i44 = i48;
                                                zzmaVar6 = zzmaVar7;
                                                i43 = i47;
                                                i53 = zzil.zzk(i48, bArr, i41, i11, zzkzVar, zzikVar);
                                                i46 = i41;
                                                if (i53 == i46) {
                                                }
                                            }
                                            zzikVar2 = zzikVar3;
                                            i44 = i48;
                                            zzmaVar6 = zzmaVar7;
                                            i43 = i47;
                                            i46 = i41;
                                            i53 = i46;
                                            if (i53 == i46) {
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i41 = i59;
                                        i42 = i11;
                                        i47 = i61;
                                        i48 = i65;
                                        zzikVar3 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar7 = this;
                                        if (i63 == 2) {
                                            zzlm zzlmVar3 = (zzlm) zzkzVar;
                                            zzf = zzil.zzi(bArr, i41, zzikVar3);
                                            int i80 = zzikVar3.zza + zzf;
                                            while (zzf < i80) {
                                                zzlmVar3.zzg(zzil.zzp(bArr, zzf));
                                                zzf += 8;
                                            }
                                            if (zzf != i80) {
                                                throw zzlc.zzi();
                                            }
                                        } else {
                                            if (i63 == 1) {
                                                zzf = i41 + 8;
                                                zzlm zzlmVar4 = (zzlm) zzkzVar;
                                                zzlmVar4.zzg(zzil.zzp(bArr, i41));
                                                while (zzf < i42) {
                                                    int zzi4 = zzil.zzi(bArr, zzf, zzikVar3);
                                                    if (i48 == zzikVar3.zza) {
                                                        zzlmVar4.zzg(zzil.zzp(bArr, zzi4));
                                                        zzf = zzi4 + 8;
                                                    }
                                                }
                                            }
                                            zzikVar2 = zzikVar3;
                                            i44 = i48;
                                            zzmaVar6 = zzmaVar7;
                                            i43 = i47;
                                            i46 = i41;
                                            i53 = i46;
                                            if (i53 == i46) {
                                            }
                                        }
                                        i44 = i48;
                                        zzmaVar6 = zzmaVar7;
                                        i43 = i47;
                                        i46 = i41;
                                        i53 = zzf;
                                        zzikVar2 = zzikVar3;
                                        if (i53 == i46) {
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i41 = i59;
                                        i42 = i11;
                                        i47 = i61;
                                        i48 = i65;
                                        zzikVar3 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar7 = this;
                                        if (i63 == 2) {
                                            zzkt zzktVar = (zzkt) zzkzVar;
                                            zzf = zzil.zzi(bArr, i41, zzikVar3);
                                            int i81 = zzikVar3.zza + zzf;
                                            while (zzf < i81) {
                                                zzktVar.zzh(zzil.zzb(bArr, zzf));
                                                zzf += 4;
                                            }
                                            if (zzf != i81) {
                                                throw zzlc.zzi();
                                            }
                                        } else {
                                            if (i63 == 5) {
                                                zzf = i41 + 4;
                                                zzkt zzktVar2 = (zzkt) zzkzVar;
                                                zzktVar2.zzh(zzil.zzb(bArr, i41));
                                                while (zzf < i42) {
                                                    int zzi5 = zzil.zzi(bArr, zzf, zzikVar3);
                                                    if (i48 == zzikVar3.zza) {
                                                        zzktVar2.zzh(zzil.zzb(bArr, zzi5));
                                                        zzf = zzi5 + 4;
                                                    }
                                                }
                                            }
                                            zzikVar2 = zzikVar3;
                                            i44 = i48;
                                            zzmaVar6 = zzmaVar7;
                                            i43 = i47;
                                            i46 = i41;
                                            i53 = i46;
                                            if (i53 == i46) {
                                            }
                                        }
                                        i44 = i48;
                                        zzmaVar6 = zzmaVar7;
                                        i43 = i47;
                                        i46 = i41;
                                        i53 = zzf;
                                        zzikVar2 = zzikVar3;
                                        if (i53 == i46) {
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i41 = i59;
                                        i42 = i11;
                                        i47 = i61;
                                        i48 = i65;
                                        zzikVar3 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar7 = this;
                                        if (i63 == 2) {
                                            zzim zzimVar = (zzim) zzkzVar;
                                            zzf = zzil.zzi(bArr, i41, zzikVar3);
                                            int i82 = zzikVar3.zza + zzf;
                                            while (zzf < i82) {
                                                zzf = zzil.zzl(bArr, zzf, zzikVar3);
                                                zzimVar.zze(zzikVar3.zzb != 0);
                                            }
                                            if (zzf != i82) {
                                                throw zzlc.zzi();
                                            }
                                        } else {
                                            if (i63 == 0) {
                                                zzim zzimVar2 = (zzim) zzkzVar;
                                                zzf = zzil.zzl(bArr, i41, zzikVar3);
                                                zzimVar2.zze(zzikVar3.zzb != 0);
                                                while (zzf < i42) {
                                                    int zzi6 = zzil.zzi(bArr, zzf, zzikVar3);
                                                    if (i48 == zzikVar3.zza) {
                                                        zzf = zzil.zzl(bArr, zzi6, zzikVar3);
                                                        zzimVar2.zze(zzikVar3.zzb != 0);
                                                    }
                                                }
                                            }
                                            zzikVar2 = zzikVar3;
                                            i44 = i48;
                                            zzmaVar6 = zzmaVar7;
                                            i43 = i47;
                                            i46 = i41;
                                            i53 = i46;
                                            if (i53 == i46) {
                                            }
                                        }
                                        i44 = i48;
                                        zzmaVar6 = zzmaVar7;
                                        i43 = i47;
                                        i46 = i41;
                                        i53 = zzf;
                                        zzikVar2 = zzikVar3;
                                        if (i53 == i46) {
                                        }
                                        break;
                                    case 26:
                                        i41 = i59;
                                        i42 = i11;
                                        i47 = i61;
                                        i48 = i65;
                                        zzikVar3 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar7 = this;
                                        if (i63 == 2) {
                                            if ((j10 & 536870912) == 0) {
                                                zzf = zzil.zzi(bArr, i41, zzikVar3);
                                                int i83 = zzikVar3.zza;
                                                if (i83 < 0) {
                                                    throw zzlc.zzf();
                                                }
                                                if (i83 == 0) {
                                                    obj3 = "";
                                                    zzkzVar.add(obj3);
                                                } else {
                                                    obj3 = "";
                                                    zzkzVar.add(new String(bArr, zzf, i83, zzla.zza));
                                                    zzf += i83;
                                                }
                                                while (zzf < i42) {
                                                    int zzi7 = zzil.zzi(bArr, zzf, zzikVar3);
                                                    if (i48 == zzikVar3.zza) {
                                                        zzf = zzil.zzi(bArr, zzi7, zzikVar3);
                                                        int i84 = zzikVar3.zza;
                                                        if (i84 < 0) {
                                                            throw zzlc.zzf();
                                                        }
                                                        if (i84 == 0) {
                                                            zzkzVar.add(obj3);
                                                        } else {
                                                            zzkzVar.add(new String(bArr, zzf, i84, zzla.zza));
                                                            zzf += i84;
                                                        }
                                                    }
                                                }
                                            } else {
                                                zzf = zzil.zzi(bArr, i41, zzikVar3);
                                                int i85 = zzikVar3.zza;
                                                if (i85 < 0) {
                                                    throw zzlc.zzf();
                                                }
                                                if (i85 == 0) {
                                                    zzkzVar.add("");
                                                } else {
                                                    int i86 = zzf + i85;
                                                    if (zznl.zze(bArr, zzf, i86)) {
                                                        zzkzVar.add(new String(bArr, zzf, i85, zzla.zza));
                                                        zzf = i86;
                                                    } else {
                                                        throw zzlc.zzd();
                                                    }
                                                }
                                                while (zzf < i42) {
                                                    int zzi8 = zzil.zzi(bArr, zzf, zzikVar3);
                                                    if (i48 == zzikVar3.zza) {
                                                        zzf = zzil.zzi(bArr, zzi8, zzikVar3);
                                                        int i87 = zzikVar3.zza;
                                                        if (i87 < 0) {
                                                            throw zzlc.zzf();
                                                        }
                                                        if (i87 == 0) {
                                                            zzkzVar.add("");
                                                        } else {
                                                            int i88 = zzf + i87;
                                                            if (zznl.zze(bArr, zzf, i88)) {
                                                                zzkzVar.add(new String(bArr, zzf, i87, zzla.zza));
                                                                zzf = i88;
                                                            } else {
                                                                throw zzlc.zzd();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i44 = i48;
                                            zzmaVar6 = zzmaVar7;
                                            i43 = i47;
                                            i46 = i41;
                                            i53 = zzf;
                                            zzikVar2 = zzikVar3;
                                            if (i53 == i46) {
                                            }
                                        }
                                        zzikVar2 = zzikVar3;
                                        i44 = i48;
                                        zzmaVar6 = zzmaVar7;
                                        i43 = i47;
                                        i46 = i41;
                                        i53 = i46;
                                        if (i53 == i46) {
                                        }
                                        break;
                                    case 27:
                                        zzmaVar8 = this;
                                        i41 = i59;
                                        i42 = i11;
                                        unsafe = unsafe4;
                                        if (i63 == 2) {
                                            i47 = i61;
                                            zzmaVar7 = zzmaVar8;
                                            i48 = i65;
                                            zzikVar3 = zzikVar4;
                                            zzf = zzil.zze(zzmaVar8.zzx(i23), i65, bArr, i41, i11, zzkzVar, zzikVar);
                                            i44 = i48;
                                            zzmaVar6 = zzmaVar7;
                                            i43 = i47;
                                            i46 = i41;
                                            i53 = zzf;
                                            zzikVar2 = zzikVar3;
                                            if (i53 == i46) {
                                            }
                                        }
                                        i43 = i61;
                                        zzikVar2 = zzikVar4;
                                        i46 = i41;
                                        zzmaVar6 = zzmaVar8;
                                        i44 = i65;
                                        i53 = i46;
                                        if (i53 == i46) {
                                        }
                                        break;
                                    case 28:
                                        zzmaVar8 = this;
                                        i41 = i59;
                                        i42 = i11;
                                        unsafe = unsafe4;
                                        if (i63 == 2) {
                                            i53 = zzil.zzi(bArr, i41, zzikVar4);
                                            int i89 = zzikVar4.zza;
                                            if (i89 >= 0) {
                                                if (i89 > bArr.length - i53) {
                                                    throw zzlc.zzi();
                                                }
                                                if (i89 == 0) {
                                                    zzkzVar.add(zziv.zzb);
                                                } else {
                                                    zzkzVar.add(zziv.zzk(bArr, i53, i89));
                                                    i53 += i89;
                                                }
                                                while (i53 < i42) {
                                                    int zzi9 = zzil.zzi(bArr, i53, zzikVar4);
                                                    if (i65 == zzikVar4.zza) {
                                                        i53 = zzil.zzi(bArr, zzi9, zzikVar4);
                                                        int i90 = zzikVar4.zza;
                                                        if (i90 >= 0) {
                                                            if (i90 > bArr.length - i53) {
                                                                throw zzlc.zzi();
                                                            }
                                                            if (i90 == 0) {
                                                                zzkzVar.add(zziv.zzb);
                                                            } else {
                                                                zzkzVar.add(zziv.zzk(bArr, i53, i90));
                                                                i53 += i90;
                                                            }
                                                        } else {
                                                            throw zzlc.zzf();
                                                        }
                                                    } else {
                                                        i43 = i61;
                                                        zzikVar2 = zzikVar4;
                                                        i46 = i41;
                                                        zzmaVar6 = zzmaVar8;
                                                        i44 = i65;
                                                        if (i53 == i46) {
                                                        }
                                                    }
                                                }
                                                i43 = i61;
                                                zzikVar2 = zzikVar4;
                                                i46 = i41;
                                                zzmaVar6 = zzmaVar8;
                                                i44 = i65;
                                                if (i53 == i46) {
                                                }
                                            } else {
                                                throw zzlc.zzf();
                                            }
                                        }
                                        i43 = i61;
                                        zzikVar2 = zzikVar4;
                                        i46 = i41;
                                        zzmaVar6 = zzmaVar8;
                                        i44 = i65;
                                        i53 = i46;
                                        if (i53 == i46) {
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        if (i63 == 2) {
                                            zzmaVar8 = this;
                                            zzk = zzil.zzf(bArr, i59, zzkzVar, zzikVar4);
                                            i49 = i59;
                                            i42 = i11;
                                            unsafe = unsafe4;
                                        } else if (i63 == 0) {
                                            zzmaVar8 = this;
                                            i49 = i59;
                                            i42 = i11;
                                            unsafe = unsafe4;
                                            zzk = zzil.zzk(i65, bArr, i59, i11, zzkzVar, zzikVar);
                                        } else {
                                            i42 = i11;
                                            unsafe = unsafe4;
                                            i43 = i61;
                                            i44 = i65;
                                            zzikVar2 = zzikVar4;
                                            zzmaVar6 = this;
                                            i46 = i59;
                                            i53 = i46;
                                            if (i53 == i46) {
                                            }
                                        }
                                        zzmm.zzo(obj, i61, zzkzVar, zzmaVar8.zzw(i23), null, zzmaVar8.zzm);
                                        i43 = i61;
                                        zzikVar2 = zzikVar4;
                                        i53 = zzk;
                                        i46 = i49;
                                        zzmaVar6 = zzmaVar8;
                                        i44 = i65;
                                        if (i53 == i46) {
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        if (i63 == 2) {
                                            zzkt zzktVar3 = (zzkt) zzkzVar;
                                            i53 = zzil.zzi(bArr, i59, zzikVar4);
                                            int i91 = zzikVar4.zza + i53;
                                            while (i53 < i91) {
                                                i53 = zzil.zzi(bArr, i53, zzikVar4);
                                                zzktVar3.zzh(zzjb.zzF(zzikVar4.zza));
                                            }
                                            if (i53 != i91) {
                                                throw zzlc.zzi();
                                            }
                                        } else {
                                            if (i63 == 0) {
                                                zzkt zzktVar4 = (zzkt) zzkzVar;
                                                i53 = zzil.zzi(bArr, i59, zzikVar4);
                                                zzktVar4.zzh(zzjb.zzF(zzikVar4.zza));
                                                while (i53 < i11) {
                                                    int zzi10 = zzil.zzi(bArr, i53, zzikVar4);
                                                    if (i65 == zzikVar4.zza) {
                                                        i53 = zzil.zzi(bArr, zzi10, zzikVar4);
                                                        zzktVar4.zzh(zzjb.zzF(zzikVar4.zza));
                                                    }
                                                }
                                            }
                                            i42 = i11;
                                            i43 = i61;
                                            i44 = i65;
                                            zzikVar2 = zzikVar4;
                                            unsafe = unsafe4;
                                            zzmaVar6 = this;
                                            i46 = i59;
                                            i53 = i46;
                                            if (i53 == i46) {
                                            }
                                        }
                                        i42 = i11;
                                        i43 = i61;
                                        i44 = i65;
                                        zzikVar2 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar6 = this;
                                        i46 = i59;
                                        if (i53 == i46) {
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        if (i63 == 2) {
                                            zzlm zzlmVar5 = (zzlm) zzkzVar;
                                            i53 = zzil.zzi(bArr, i59, zzikVar4);
                                            int i92 = zzikVar4.zza + i53;
                                            while (i53 < i92) {
                                                i53 = zzil.zzl(bArr, i53, zzikVar4);
                                                zzlmVar5.zzg(zzjb.zzG(zzikVar4.zzb));
                                            }
                                            if (i53 != i92) {
                                                throw zzlc.zzi();
                                            }
                                        } else {
                                            if (i63 == 0) {
                                                zzlm zzlmVar6 = (zzlm) zzkzVar;
                                                i53 = zzil.zzl(bArr, i59, zzikVar4);
                                                zzlmVar6.zzg(zzjb.zzG(zzikVar4.zzb));
                                                while (i53 < i11) {
                                                    int zzi11 = zzil.zzi(bArr, i53, zzikVar4);
                                                    if (i65 == zzikVar4.zza) {
                                                        i53 = zzil.zzl(bArr, zzi11, zzikVar4);
                                                        zzlmVar6.zzg(zzjb.zzG(zzikVar4.zzb));
                                                    }
                                                }
                                            }
                                            i42 = i11;
                                            i43 = i61;
                                            i44 = i65;
                                            zzikVar2 = zzikVar4;
                                            unsafe = unsafe4;
                                            zzmaVar6 = this;
                                            i46 = i59;
                                            i53 = i46;
                                            if (i53 == i46) {
                                            }
                                        }
                                        i42 = i11;
                                        i43 = i61;
                                        i44 = i65;
                                        zzikVar2 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar6 = this;
                                        i46 = i59;
                                        if (i53 == i46) {
                                        }
                                        break;
                                    default:
                                        i41 = i59;
                                        i42 = i11;
                                        i43 = i61;
                                        i44 = i65;
                                        zzikVar2 = zzikVar4;
                                        unsafe = unsafe4;
                                        zzmaVar6 = this;
                                        if (i63 == 3) {
                                            int i93 = (i44 & (-8)) | 4;
                                            zzmk zzx = zzmaVar6.zzx(i23);
                                            i46 = i41;
                                            i53 = zzil.zzc(zzx, bArr, i41, i11, i93, zzikVar);
                                            zzkzVar.add(zzikVar2.zzc);
                                            while (i53 < i42) {
                                                int zzi12 = zzil.zzi(bArr, i53, zzikVar2);
                                                if (i44 == zzikVar2.zza) {
                                                    i53 = zzil.zzc(zzx, bArr, zzi12, i11, i93, zzikVar);
                                                    zzkzVar.add(zzikVar2.zzc);
                                                } else if (i53 == i46) {
                                                }
                                            }
                                            if (i53 == i46) {
                                            }
                                        }
                                        i46 = i41;
                                        i53 = i46;
                                        if (i53 == i46) {
                                        }
                                        break;
                                }
                            }
                        } else if (i63 == 2) {
                            zzkz zzkzVar3 = (zzkz) unsafe4.getObject(obj4, j11);
                            if (!zzkzVar3.zzc()) {
                                int size2 = zzkzVar3.size();
                                zzkzVar3 = zzkzVar3.zzd(size2 != 0 ? size2 + size2 : 10);
                                unsafe4.putObject(obj4, j11, zzkzVar3);
                            }
                            i54 = i61;
                            int zze = zzil.zze(zzmaVar2.zzx(i23), i65, bArr, i59, i11, zzkzVar3, zzikVar);
                            i51 = i12;
                            zzikVar4 = zzikVar4;
                            i50 = i11;
                            unsafe3 = unsafe4;
                            i52 = -1;
                            i57 = i18;
                            i58 = i19;
                            i56 = i65;
                            i53 = zze;
                            int i69222 = i23;
                            zzmaVar9 = zzmaVar2;
                            i55 = i69222;
                        } else {
                            unsafe = unsafe4;
                            zzikVar2 = zzikVar4;
                            i33 = i65;
                            zzmaVar5 = zzmaVar2;
                            i34 = i59;
                            i35 = i61;
                        }
                        i13 = i12;
                        i17 = i34;
                        z10 = true;
                        zzmaVar = zzmaVar5;
                        i20 = i33;
                        i22 = i35;
                    }
                }
                if (i20 != i13 || i13 == 0) {
                    if (zzmaVar.zzh && (zzkdVar = zzikVar2.zzd) != zzkd.zza) {
                        zzkq zza3 = zzkdVar.zza(zzmaVar.zzg, i22);
                        if (zza3 == null) {
                            i24 = i22;
                            i25 = i20;
                            i53 = zzil.zzh(i20, bArr, i17, i11, zzd(obj), zzikVar);
                        } else {
                            i24 = i22;
                            i25 = i20;
                            zzko zzkoVar = (zzko) obj4;
                            zzkoVar.zzi();
                            zzki zzkiVar = zzkoVar.zzb;
                            zznm zznmVar = zza3.zza.zzb;
                            if (zznmVar != zznm.zzn) {
                                switch (zznmVar.ordinal()) {
                                    case 0:
                                        i26 = i17 + 8;
                                        obj5 = Double.valueOf(Double.longBitsToDouble(zzil.zzp(bArr, i17)));
                                        i17 = i26;
                                        obj2 = obj5;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    case 1:
                                        i26 = i17 + 4;
                                        obj5 = Float.valueOf(Float.intBitsToFloat(zzil.zzb(bArr, i17)));
                                        i17 = i26;
                                        obj2 = obj5;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    case 2:
                                    case 3:
                                        i17 = zzil.zzl(bArr, i17, zzikVar2);
                                        obj5 = Long.valueOf(zzikVar2.zzb);
                                        obj2 = obj5;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    case 4:
                                    case 12:
                                        i17 = zzil.zzi(bArr, i17, zzikVar2);
                                        obj5 = Integer.valueOf(zzikVar2.zza);
                                        obj2 = obj5;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    case 5:
                                    case 15:
                                        i26 = i17 + 8;
                                        obj5 = Long.valueOf(zzil.zzp(bArr, i17));
                                        i17 = i26;
                                        obj2 = obj5;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    case 6:
                                    case 14:
                                        i26 = i17 + 4;
                                        obj5 = Integer.valueOf(zzil.zzb(bArr, i17));
                                        i17 = i26;
                                        obj2 = obj5;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    case 7:
                                        i17 = zzil.zzl(bArr, i17, zzikVar2);
                                        if (zzikVar2.zzb == 0) {
                                            z10 = false;
                                        }
                                        obj5 = Boolean.valueOf(z10);
                                        obj2 = obj5;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    case 8:
                                        i17 = zzil.zzg(bArr, i17, zzikVar2);
                                        obj2 = zzikVar2.zzc;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    case 9:
                                        int i94 = zzmg.zza;
                                        throw null;
                                    case 10:
                                        int i95 = zzmg.zza;
                                        throw null;
                                    case 11:
                                        i17 = zzil.zza(bArr, i17, zzikVar2);
                                        obj2 = zzikVar2.zzc;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    case 13:
                                        throw new IllegalStateException("Shouldn't reach here.");
                                    case 16:
                                        i17 = zzil.zzi(bArr, i17, zzikVar2);
                                        obj5 = Integer.valueOf(zzjb.zzF(zzikVar2.zza));
                                        obj2 = obj5;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    case 17:
                                        i17 = zzil.zzl(bArr, i17, zzikVar2);
                                        obj5 = Long.valueOf(zzjb.zzG(zzikVar2.zzb));
                                        obj2 = obj5;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                    default:
                                        obj2 = obj5;
                                        zzkiVar.zzi(zza3.zza, obj2);
                                        i53 = i17;
                                        break;
                                }
                            } else {
                                zzil.zzi(bArr, i17, zzikVar2);
                                throw null;
                            }
                        }
                    } else {
                        i24 = i22;
                        i25 = i20;
                        i53 = zzil.zzh(i25, bArr, i17, i11, zzd(obj), zzikVar);
                    }
                    i50 = i11;
                    i55 = i23;
                    i51 = i13;
                    i56 = i25;
                    i54 = i24;
                    zzmaVar9 = zzmaVar;
                    i52 = i21;
                    i57 = i18;
                    i58 = i19;
                    unsafe3 = unsafe;
                    zzikVar4 = zzikVar2;
                } else {
                    i14 = i17;
                    i15 = i20;
                    i57 = i18;
                    i58 = i19;
                }
            } else {
                zzmaVar = zzmaVar9;
                unsafe = unsafe3;
                i13 = i51;
                i14 = i53;
                i15 = i56;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final Object zze() {
        return ((zzks) this.zzg).zzt();
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzks) {
                zzks zzksVar = (zzks) obj;
                zzksVar.zzG(a.e.API_PRIORITY_OTHER);
                zzksVar.zza = 0;
                zzksVar.zzE();
            }
            int[] iArr = this.zzc;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int zzu = zzu(i10);
                int i11 = 1048575 & zzu;
                int zzt = zzt(zzu);
                long j10 = i11;
                if (zzt != 9) {
                    if (zzt != 60 && zzt != 68) {
                        switch (zzt) {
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
                                ((zzkz) zzni.zzf(obj, j10)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((zzlr) object).zzc();
                                    unsafe.putObject(obj, j10, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzR(obj, this.zzc[i10], i10)) {
                        zzx(i10).zzf(zzb.getObject(obj, j10));
                    }
                }
                if (zzN(obj, i10)) {
                    zzx(i10).zzf(zzb.getObject(obj, j10));
                }
            }
            this.zzm.zzm(obj);
            if (this.zzh) {
                this.zzn.zzf(obj);
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzu = zzu(i10);
            int i11 = 1048575 & zzu;
            int[] iArr = this.zzc;
            int zzt = zzt(zzu);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (zzt) {
                case 0:
                    if (zzN(obj2, i10)) {
                        zzni.zzo(obj, j10, zzni.zza(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzN(obj2, i10)) {
                        zzni.zzp(obj, j10, zzni.zzb(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzN(obj2, i10)) {
                        zzni.zzr(obj, j10, zzni.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzN(obj2, i10)) {
                        zzni.zzr(obj, j10, zzni.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzN(obj2, i10)) {
                        zzni.zzq(obj, j10, zzni.zzc(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzN(obj2, i10)) {
                        zzni.zzr(obj, j10, zzni.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzN(obj2, i10)) {
                        zzni.zzq(obj, j10, zzni.zzc(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzN(obj2, i10)) {
                        zzni.zzm(obj, j10, zzni.zzw(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzN(obj2, i10)) {
                        zzni.zzs(obj, j10, zzni.zzf(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzE(obj, obj2, i10);
                    break;
                case 10:
                    if (zzN(obj2, i10)) {
                        zzni.zzs(obj, j10, zzni.zzf(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzN(obj2, i10)) {
                        zzni.zzq(obj, j10, zzni.zzc(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzN(obj2, i10)) {
                        zzni.zzq(obj, j10, zzni.zzc(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzN(obj2, i10)) {
                        zzni.zzq(obj, j10, zzni.zzc(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzN(obj2, i10)) {
                        zzni.zzr(obj, j10, zzni.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzN(obj2, i10)) {
                        zzni.zzq(obj, j10, zzni.zzc(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzN(obj2, i10)) {
                        zzni.zzr(obj, j10, zzni.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzE(obj, obj2, i10);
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
                    zzkz zzkzVar = (zzkz) zzni.zzf(obj, j10);
                    zzkz zzkzVar2 = (zzkz) zzni.zzf(obj2, j10);
                    int size = zzkzVar.size();
                    int size2 = zzkzVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzkzVar.zzc()) {
                            zzkzVar = zzkzVar.zzd(size2 + size);
                        }
                        zzkzVar.addAll(zzkzVar2);
                    }
                    if (size > 0) {
                        zzkzVar2 = zzkzVar;
                    }
                    zzni.zzs(obj, j10, zzkzVar2);
                    break;
                case 50:
                    int i13 = zzmm.zza;
                    zzni.zzs(obj, j10, zzls.zzb(zzni.zzf(obj, j10), zzni.zzf(obj2, j10)));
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
                    if (zzR(obj2, i12, i10)) {
                        zzni.zzs(obj, j10, zzni.zzf(obj2, j10));
                        zzI(obj, i12, i10);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzF(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i12, i10)) {
                        zzni.zzs(obj, j10, zzni.zzf(obj2, j10));
                        zzI(obj, i12, i10);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzF(obj, obj2, i10);
                    break;
            }
        }
        zzmm.zzr(this.zzm, obj, obj2);
        if (this.zzh) {
            zzmm.zzq(this.zzn, obj, obj2);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x00c1. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:28:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0603 A[LOOP:3: B:50:0x05ff->B:52:0x0603, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0617  */
    @Override // com.google.android.recaptcha.internal.zzmk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzh(Object obj, zzmj zzmjVar, zzkd zzkdVar) {
        zznb zznbVar;
        Object obj2;
        int i10;
        Object zzd;
        zzki zzkiVar;
        Object obj3;
        zzke zzkeVar;
        zzkd zzkdVar2;
        Object obj4 = obj;
        zzkd zzkdVar3 = zzkdVar;
        zzkdVar.getClass();
        zzD(obj);
        zznb zznbVar2 = this.zzm;
        zzke zzkeVar2 = this.zzn;
        zzki zzkiVar2 = null;
        Object obj5 = null;
        while (true) {
            try {
                int zzc = zzmjVar.zzc();
                int zzq = zzq(zzc);
                if (zzq < 0) {
                    if (zzc == Integer.MAX_VALUE) {
                        for (int i11 = this.zzk; i11 < this.zzl; i11++) {
                            zzy(obj, this.zzj[i11], obj5, zznbVar2, obj);
                        }
                        zznbVar = zznbVar2;
                        obj2 = obj4;
                    } else {
                        if (!this.zzh) {
                            zzd = null;
                        } else {
                            zzd = zzkeVar2.zzd(zzkdVar3, this.zzg, zzc);
                        }
                        if (zzd != null) {
                            if (zzkiVar2 == null) {
                                zzkiVar = zzkeVar2.zzc(obj4);
                            } else {
                                zzkiVar = zzkiVar2;
                            }
                            obj3 = obj5;
                            zznb zznbVar3 = zznbVar2;
                            Object obj6 = obj4;
                            try {
                                zzkeVar2.zze(obj, zzmjVar, zzd, zzkdVar, zzkiVar, obj3, zznbVar3);
                                zzkiVar2 = zzkiVar;
                                obj4 = obj6;
                                zznbVar2 = zznbVar3;
                                obj5 = obj3;
                            } catch (Throwable th2) {
                                th = th2;
                                obj2 = obj6;
                                zznbVar = zznbVar3;
                                obj5 = obj3;
                                while (i10 < this.zzl) {
                                }
                                if (obj5 != null) {
                                }
                                throw th;
                            }
                        } else {
                            Object obj7 = obj5;
                            zznb zznbVar4 = zznbVar2;
                            Object obj8 = obj4;
                            zznbVar4.zzs(zzmjVar);
                            if (obj7 == null) {
                                obj5 = zznbVar4.zzc(obj8);
                            } else {
                                obj5 = obj7;
                            }
                            try {
                                if (!zznbVar4.zzr(obj5, zzmjVar)) {
                                    int i12 = this.zzk;
                                    while (i12 < this.zzl) {
                                        zznb zznbVar5 = zznbVar4;
                                        zzy(obj, this.zzj[i12], obj5, zznbVar5, obj);
                                        i12++;
                                        obj8 = obj8;
                                        zznbVar4 = zznbVar5;
                                    }
                                    obj2 = obj8;
                                    zznbVar = zznbVar4;
                                } else {
                                    obj4 = obj8;
                                    zznbVar2 = zznbVar4;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                obj2 = obj8;
                                zznbVar = zznbVar4;
                                while (i10 < this.zzl) {
                                }
                                if (obj5 != null) {
                                }
                                throw th;
                            }
                        }
                    }
                } else {
                    obj3 = obj5;
                    zznbVar = zznbVar2;
                    obj2 = obj4;
                    try {
                        int zzu = zzu(zzq);
                        try {
                        } catch (zzlb unused) {
                            obj5 = obj3;
                            zzkeVar = zzkeVar2;
                            zzkdVar2 = zzkdVar3;
                        }
                        switch (zzt(zzu)) {
                            case 0:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzo(obj2, zzu & 1048575, zzmjVar.zza());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 1:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzp(obj2, zzu & 1048575, zzmjVar.zzb());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 2:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzr(obj2, zzu & 1048575, zzmjVar.zzl());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 3:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzr(obj2, zzu & 1048575, zzmjVar.zzo());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 4:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzq(obj2, zzu & 1048575, zzmjVar.zzg());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 5:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzr(obj2, zzu & 1048575, zzmjVar.zzk());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 6:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzq(obj2, zzu & 1048575, zzmjVar.zzf());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 7:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzm(obj2, zzu & 1048575, zzmjVar.zzN());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 8:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzG(obj2, zzu, zzmjVar);
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 9:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzlx zzlxVar = (zzlx) zzA(obj2, zzq);
                                zzmjVar.zzu(zzlxVar, zzx(zzq), zzkdVar2);
                                zzJ(obj2, zzq, zzlxVar);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 10:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzs(obj2, zzu & 1048575, zzmjVar.zzp());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 11:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzq(obj2, zzu & 1048575, zzmjVar.zzj());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 12:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                int zze = zzmjVar.zze();
                                zzkw zzw = zzw(zzq);
                                if (zzw != null && !zzw.zza(zze)) {
                                    obj5 = zzmm.zzp(obj2, zzc, zze, obj5, zznbVar);
                                    obj4 = obj2;
                                    zzkeVar2 = zzkeVar;
                                    zzkdVar3 = zzkdVar2;
                                    zznbVar2 = zznbVar;
                                }
                                zzni.zzq(obj2, zzu & 1048575, zze);
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                                break;
                            case 13:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzq(obj2, zzu & 1048575, zzmjVar.zzh());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 14:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzr(obj2, zzu & 1048575, zzmjVar.zzm());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 15:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzq(obj2, zzu & 1048575, zzmjVar.zzi());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 16:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzni.zzr(obj2, zzu & 1048575, zzmjVar.zzn());
                                zzH(obj2, zzq);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 17:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzlx zzlxVar2 = (zzlx) zzA(obj2, zzq);
                                zzmjVar.zzt(zzlxVar2, zzx(zzq), zzkdVar2);
                                zzJ(obj2, zzq, zzlxVar2);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 18:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzx(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 19:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzB(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 20:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzE(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 21:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzM(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 22:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzD(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 23:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzA(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 24:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzz(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 25:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzv(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 26:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                if (zzM(zzu)) {
                                    ((zzjc) zzmjVar).zzK(zzlk.zza(obj2, zzu & 1048575), true);
                                } else {
                                    ((zzjc) zzmjVar).zzK(zzlk.zza(obj2, zzu & 1048575), false);
                                }
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 27:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzF(zzlk.zza(obj2, zzu & 1048575), zzx(zzq), zzkdVar2);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 28:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzw(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 29:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzL(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 30:
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                List zza2 = zzlk.zza(obj2, zzu & 1048575);
                                zzmjVar.zzy(zza2);
                                obj5 = zzmm.zzo(obj, zzc, zza2, zzw(zzq), obj3, zznbVar);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 31:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzG(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 32:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzH(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 33:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzI(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 34:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzJ(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 35:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzx(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 36:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzB(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 37:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzE(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 38:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzM(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 39:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzD(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 40:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzA(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 41:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzz(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 42:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzv(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 43:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                zzmjVar.zzL(zzlk.zza(obj2, zzu & 1048575));
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 44:
                                List zza3 = zzlk.zza(obj2, zzu & 1048575);
                                zzmjVar.zzy(zza3);
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj5 = zzmm.zzo(obj, zzc, zza3, zzw(zzq), obj3, zznbVar);
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 45:
                                zzmjVar.zzG(zzlk.zza(obj2, zzu & 1048575));
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 46:
                                zzmjVar.zzH(zzlk.zza(obj2, zzu & 1048575));
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 47:
                                zzmjVar.zzI(zzlk.zza(obj2, zzu & 1048575));
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 48:
                                zzmjVar.zzJ(zzlk.zza(obj2, zzu & 1048575));
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 49:
                                zzmjVar.zzC(zzlk.zza(obj2, zzu & 1048575), zzx(zzq), zzkdVar3);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 50:
                                Object zzz = zzz(zzq);
                                long zzu2 = zzu(zzq) & 1048575;
                                Object zzf = zzni.zzf(obj2, zzu2);
                                if (zzf != null) {
                                    if (zzls.zza(zzf)) {
                                        Object zzb2 = zzlr.zza().zzb();
                                        zzls.zzb(zzb2, zzf);
                                        zzni.zzs(obj2, zzu2, zzb2);
                                        zzf = zzb2;
                                    }
                                } else {
                                    zzf = zzlr.zza().zzb();
                                    zzni.zzs(obj2, zzu2, zzf);
                                }
                                throw null;
                                break;
                            case 51:
                                zzni.zzs(obj2, zzu & 1048575, Double.valueOf(zzmjVar.zza()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 52:
                                zzni.zzs(obj2, zzu & 1048575, Float.valueOf(zzmjVar.zzb()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 53:
                                zzni.zzs(obj2, zzu & 1048575, Long.valueOf(zzmjVar.zzl()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 54:
                                zzni.zzs(obj2, zzu & 1048575, Long.valueOf(zzmjVar.zzo()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 55:
                                zzni.zzs(obj2, zzu & 1048575, Integer.valueOf(zzmjVar.zzg()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 56:
                                zzni.zzs(obj2, zzu & 1048575, Long.valueOf(zzmjVar.zzk()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 57:
                                zzni.zzs(obj2, zzu & 1048575, Integer.valueOf(zzmjVar.zzf()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 58:
                                zzni.zzs(obj2, zzu & 1048575, Boolean.valueOf(zzmjVar.zzN()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 59:
                                zzG(obj2, zzu, zzmjVar);
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 60:
                                zzlx zzlxVar3 = (zzlx) zzB(obj2, zzc, zzq);
                                zzmjVar.zzu(zzlxVar3, zzx(zzq), zzkdVar3);
                                zzK(obj2, zzc, zzq, zzlxVar3);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 61:
                                zzni.zzs(obj2, zzu & 1048575, zzmjVar.zzp());
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 62:
                                zzni.zzs(obj2, zzu & 1048575, Integer.valueOf(zzmjVar.zzj()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 63:
                                int zze2 = zzmjVar.zze();
                                zzkw zzw2 = zzw(zzq);
                                if (zzw2 != null && !zzw2.zza(zze2)) {
                                    obj5 = zzmm.zzp(obj2, zzc, zze2, obj3, zznbVar);
                                    obj4 = obj2;
                                    zznbVar2 = zznbVar;
                                }
                                zzni.zzs(obj2, zzu & 1048575, Integer.valueOf(zze2));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                                break;
                            case 64:
                                zzni.zzs(obj2, zzu & 1048575, Integer.valueOf(zzmjVar.zzh()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 65:
                                zzni.zzs(obj2, zzu & 1048575, Long.valueOf(zzmjVar.zzm()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 66:
                                zzni.zzs(obj2, zzu & 1048575, Integer.valueOf(zzmjVar.zzi()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 67:
                                zzni.zzs(obj2, zzu & 1048575, Long.valueOf(zzmjVar.zzn()));
                                zzI(obj2, zzc, zzq);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            case 68:
                                zzlx zzlxVar4 = (zzlx) zzB(obj2, zzc, zzq);
                                zzmjVar.zzt(zzlxVar4, zzx(zzq), zzkdVar3);
                                zzK(obj2, zzc, zzq, zzlxVar4);
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                            default:
                                obj5 = obj3;
                                zzkeVar = zzkeVar2;
                                zzkdVar2 = zzkdVar3;
                                if (obj5 == null) {
                                    try {
                                        try {
                                            obj5 = zznbVar.zzc(obj2);
                                        } catch (zzlb unused2) {
                                            zznbVar.zzs(zzmjVar);
                                            if (obj5 == null) {
                                                obj5 = zznbVar.zzc(obj2);
                                            }
                                            if (!zznbVar.zzr(obj5, zzmjVar)) {
                                                for (int i13 = this.zzk; i13 < this.zzl; i13++) {
                                                    zzy(obj, this.zzj[i13], obj5, zznbVar, obj);
                                                }
                                                if (obj5 == null) {
                                                }
                                            }
                                            obj4 = obj2;
                                            zzkeVar2 = zzkeVar;
                                            zzkdVar3 = zzkdVar2;
                                            zznbVar2 = zznbVar;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        for (i10 = this.zzk; i10 < this.zzl; i10++) {
                                            zzy(obj, this.zzj[i10], obj5, zznbVar, obj);
                                        }
                                        if (obj5 != null) {
                                            zznbVar.zzn(obj2, obj5);
                                        }
                                        throw th;
                                    }
                                }
                                if (!zznbVar.zzr(obj5, zzmjVar)) {
                                    for (int i14 = this.zzk; i14 < this.zzl; i14++) {
                                        zzy(obj, this.zzj[i14], obj5, zznbVar, obj);
                                    }
                                }
                                obj4 = obj2;
                                zzkeVar2 = zzkeVar;
                                zzkdVar3 = zzkdVar2;
                                zznbVar2 = zznbVar;
                                break;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        obj5 = obj3;
                        while (i10 < this.zzl) {
                        }
                        if (obj5 != null) {
                        }
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                zznbVar = zznbVar2;
                obj2 = obj4;
            }
        }
        if (obj5 == null) {
            zznbVar.zzn(obj2, obj5);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final void zzi(Object obj, byte[] bArr, int i10, int i11, zzik zzikVar) {
        zzc(obj, bArr, i10, i11, 0, zzikVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0093. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    @Override // com.google.android.recaptcha.internal.zzmk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzj(Object obj, zzno zznoVar) {
        Map.Entry entry;
        Iterator it;
        int[] iArr;
        int i10;
        int i11;
        Map.Entry entry2;
        int i12;
        Iterator it2;
        int[] iArr2;
        boolean z10;
        boolean z11;
        Map.Entry entry3;
        if (this.zzh) {
            zzki zzb2 = this.zzn.zzb(obj);
            if (!zzb2.zza.isEmpty()) {
                Iterator zzf = zzb2.zzf();
                entry = (Map.Entry) zzf.next();
                it = zzf;
                iArr = this.zzc;
                Unsafe unsafe = zzb;
                int i13 = 1048575;
                int i14 = 0;
                i10 = 0;
                while (i10 < iArr.length) {
                    int zzu = zzu(i10);
                    int[] iArr3 = this.zzc;
                    int zzt = zzt(zzu);
                    int i15 = iArr3[i10];
                    if (zzt <= 17) {
                        int i16 = iArr3[i10 + 2];
                        int i17 = i16 & 1048575;
                        if (i17 != i13) {
                            if (i17 == 1048575) {
                                entry3 = entry;
                                i14 = 0;
                            } else {
                                entry3 = entry;
                                i14 = unsafe.getInt(obj, i17);
                            }
                            i13 = i17;
                        } else {
                            entry3 = entry;
                        }
                        i12 = 1 << (i16 >>> 20);
                        i11 = i14;
                        entry2 = entry3;
                    } else {
                        i11 = i14;
                        entry2 = entry;
                        i12 = 0;
                    }
                    int i18 = i13;
                    while (entry2 != null && this.zzn.zza(entry2) <= i15) {
                        this.zzn.zzi(zznoVar, entry2);
                        if (it.hasNext()) {
                            entry2 = (Map.Entry) it.next();
                        } else {
                            entry2 = null;
                        }
                    }
                    long j10 = zzu & 1048575;
                    switch (zzt) {
                        case 0:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzf(i15, zzni.zza(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 1:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzo(i15, zzni.zzb(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 2:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzt(i15, unsafe.getLong(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 3:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzK(i15, unsafe.getLong(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 4:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzr(i15, unsafe.getInt(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 5:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzm(i15, unsafe.getLong(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 6:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzk(i15, unsafe.getInt(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 7:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzb(i15, zzni.zzw(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 8:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zzT(i15, unsafe.getObject(obj, j10), zznoVar);
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 9:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzv(i15, unsafe.getObject(obj, j10), zzx(i10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 10:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzd(i15, (zziv) unsafe.getObject(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 11:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzI(i15, unsafe.getInt(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 12:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzi(i15, unsafe.getInt(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 13:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzx(i15, unsafe.getInt(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 14:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzz(i15, unsafe.getLong(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 15:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzB(i15, unsafe.getInt(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 16:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzD(i15, unsafe.getLong(obj, j10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 17:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzO(obj, i10, i18, i11, i12)) {
                                zznoVar.zzq(i15, unsafe.getObject(obj, j10), zzx(i10));
                            }
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 18:
                            z10 = false;
                            zzmm.zzu(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 19:
                            z10 = false;
                            zzmm.zzy(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 20:
                            z10 = false;
                            zzmm.zzA(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 21:
                            z10 = false;
                            zzmm.zzG(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 22:
                            z10 = false;
                            zzmm.zzz(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 23:
                            z10 = false;
                            zzmm.zzx(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 24:
                            z10 = false;
                            zzmm.zzw(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 25:
                            z10 = false;
                            zzmm.zzt(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 26:
                            int i19 = this.zzc[i10];
                            List list = (List) unsafe.getObject(obj, j10);
                            int i20 = zzmm.zza;
                            if (list != null && !list.isEmpty()) {
                                zznoVar.zzH(i19, list);
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                            break;
                        case 27:
                            int i21 = this.zzc[i10];
                            List list2 = (List) unsafe.getObject(obj, j10);
                            zzmk zzx = zzx(i10);
                            int i22 = zzmm.zza;
                            if (list2 != null && !list2.isEmpty()) {
                                for (int i23 = 0; i23 < list2.size(); i23++) {
                                    ((zzjh) zznoVar).zzv(i21, list2.get(i23), zzx);
                                }
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                            break;
                        case 28:
                            int i24 = this.zzc[i10];
                            List list3 = (List) unsafe.getObject(obj, j10);
                            int i25 = zzmm.zza;
                            if (list3 != null && !list3.isEmpty()) {
                                zznoVar.zze(i24, list3);
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                            break;
                        case 29:
                            z11 = false;
                            zzmm.zzF(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 30:
                            z11 = false;
                            zzmm.zzv(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 31:
                            z11 = false;
                            zzmm.zzB(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 32:
                            z11 = false;
                            zzmm.zzC(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 33:
                            z11 = false;
                            zzmm.zzD(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 34:
                            z11 = false;
                            zzmm.zzE(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 35:
                            zzmm.zzu(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 36:
                            zzmm.zzy(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 37:
                            zzmm.zzA(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 38:
                            zzmm.zzG(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 39:
                            zzmm.zzz(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 40:
                            zzmm.zzx(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 41:
                            zzmm.zzw(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 42:
                            zzmm.zzt(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 43:
                            zzmm.zzF(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 44:
                            zzmm.zzv(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 45:
                            zzmm.zzB(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 46:
                            zzmm.zzC(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 47:
                            zzmm.zzD(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 48:
                            zzmm.zzE(this.zzc[i10], (List) unsafe.getObject(obj, j10), zznoVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 49:
                            int i26 = this.zzc[i10];
                            List list4 = (List) unsafe.getObject(obj, j10);
                            zzmk zzx2 = zzx(i10);
                            int i27 = zzmm.zza;
                            if (list4 != null && !list4.isEmpty()) {
                                for (int i28 = 0; i28 < list4.size(); i28++) {
                                    ((zzjh) zznoVar).zzq(i26, list4.get(i28), zzx2);
                                }
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                            break;
                        case 50:
                            if (unsafe.getObject(obj, j10) != null) {
                                throw null;
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 51:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzf(i15, zzn(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 52:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzo(i15, zzo(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 53:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzt(i15, zzv(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 54:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzK(i15, zzv(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 55:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzr(i15, zzp(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 56:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzm(i15, zzv(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 57:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzk(i15, zzp(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 58:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzb(i15, zzS(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 59:
                            if (zzR(obj, i15, i10)) {
                                zzT(i15, unsafe.getObject(obj, j10), zznoVar);
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 60:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzv(i15, unsafe.getObject(obj, j10), zzx(i10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 61:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzd(i15, (zziv) unsafe.getObject(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 62:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzI(i15, zzp(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 63:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzi(i15, zzp(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 64:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzx(i15, zzp(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 65:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzz(i15, zzv(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 66:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzB(i15, zzp(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 67:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzD(i15, zzv(obj, j10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        case 68:
                            if (zzR(obj, i15, i10)) {
                                zznoVar.zzq(i15, unsafe.getObject(obj, j10), zzx(i10));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                        default:
                            it2 = it;
                            iArr2 = iArr;
                            i10 += 3;
                            i13 = i18;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i14 = i11;
                    }
                }
                Iterator it3 = it;
                while (entry != null) {
                    this.zzn.zzi(zznoVar, entry);
                    if (it3.hasNext()) {
                        entry = (Map.Entry) it3.next();
                    } else {
                        entry = null;
                    }
                }
                zznb zznbVar = this.zzm;
                zznbVar.zzq(zznbVar.zzd(obj), zznoVar);
            }
        }
        entry = null;
        it = null;
        iArr = this.zzc;
        Unsafe unsafe2 = zzb;
        int i132 = 1048575;
        int i142 = 0;
        i10 = 0;
        while (i10 < iArr.length) {
        }
        Iterator it32 = it;
        while (entry != null) {
        }
        zznb zznbVar2 = this.zzm;
        zznbVar2.zzq(zznbVar2.zzd(obj), zznoVar);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01c3 A[SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzmk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzk(Object obj, Object obj2) {
        boolean zzH;
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzu = zzu(i10);
            long j10 = zzu & 1048575;
            switch (zzt(zzu)) {
                case 0:
                    if (zzL(obj, obj2, i10) && Double.doubleToLongBits(zzni.zza(obj, j10)) == Double.doubleToLongBits(zzni.zza(obj2, j10))) {
                    }
                    return false;
                case 1:
                    if (zzL(obj, obj2, i10) && Float.floatToIntBits(zzni.zzb(obj, j10)) == Float.floatToIntBits(zzni.zzb(obj2, j10))) {
                    }
                    return false;
                case 2:
                    if (zzL(obj, obj2, i10) && zzni.zzd(obj, j10) == zzni.zzd(obj2, j10)) {
                    }
                    return false;
                case 3:
                    if (zzL(obj, obj2, i10) && zzni.zzd(obj, j10) == zzni.zzd(obj2, j10)) {
                    }
                    return false;
                case 4:
                    if (zzL(obj, obj2, i10) && zzni.zzc(obj, j10) == zzni.zzc(obj2, j10)) {
                    }
                    return false;
                case 5:
                    if (zzL(obj, obj2, i10) && zzni.zzd(obj, j10) == zzni.zzd(obj2, j10)) {
                    }
                    return false;
                case 6:
                    if (zzL(obj, obj2, i10) && zzni.zzc(obj, j10) == zzni.zzc(obj2, j10)) {
                    }
                    return false;
                case 7:
                    if (zzL(obj, obj2, i10) && zzni.zzw(obj, j10) == zzni.zzw(obj2, j10)) {
                    }
                    return false;
                case 8:
                    if (zzL(obj, obj2, i10) && zzmm.zzH(zzni.zzf(obj, j10), zzni.zzf(obj2, j10))) {
                    }
                    return false;
                case 9:
                    if (zzL(obj, obj2, i10) && zzmm.zzH(zzni.zzf(obj, j10), zzni.zzf(obj2, j10))) {
                    }
                    return false;
                case 10:
                    if (zzL(obj, obj2, i10) && zzmm.zzH(zzni.zzf(obj, j10), zzni.zzf(obj2, j10))) {
                    }
                    return false;
                case 11:
                    if (zzL(obj, obj2, i10) && zzni.zzc(obj, j10) == zzni.zzc(obj2, j10)) {
                    }
                    return false;
                case 12:
                    if (zzL(obj, obj2, i10) && zzni.zzc(obj, j10) == zzni.zzc(obj2, j10)) {
                    }
                    return false;
                case 13:
                    if (zzL(obj, obj2, i10) && zzni.zzc(obj, j10) == zzni.zzc(obj2, j10)) {
                    }
                    return false;
                case 14:
                    if (zzL(obj, obj2, i10) && zzni.zzd(obj, j10) == zzni.zzd(obj2, j10)) {
                    }
                    return false;
                case 15:
                    if (zzL(obj, obj2, i10) && zzni.zzc(obj, j10) == zzni.zzc(obj2, j10)) {
                    }
                    return false;
                case 16:
                    if (zzL(obj, obj2, i10) && zzni.zzd(obj, j10) == zzni.zzd(obj2, j10)) {
                    }
                    return false;
                case 17:
                    if (zzL(obj, obj2, i10) && zzmm.zzH(zzni.zzf(obj, j10), zzni.zzf(obj2, j10))) {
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
                    zzH = zzmm.zzH(zzni.zzf(obj, j10), zzni.zzf(obj2, j10));
                    if (zzH) {
                        return false;
                    }
                case 50:
                    zzH = zzmm.zzH(zzni.zzf(obj, j10), zzni.zzf(obj2, j10));
                    if (zzH) {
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
                    long zzr = zzr(i10) & 1048575;
                    if (zzni.zzc(obj, zzr) == zzni.zzc(obj2, zzr) && zzmm.zzH(zzni.zzf(obj, j10), zzni.zzf(obj2, j10))) {
                    }
                    return false;
                default:
            }
        }
        if (!this.zzm.zzd(obj).equals(this.zzm.zzd(obj2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzn.zzb(obj).equals(this.zzn.zzb(obj2));
        }
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final boolean zzl(Object obj) {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i13 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i15 = iArr[i13];
            int i16 = iArr2[i15];
            int zzu = zzu(i15);
            int i17 = this.zzc[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i14) {
                if (i18 != 1048575) {
                    i12 = zzb.getInt(obj, i18);
                }
                i11 = i12;
                i10 = i18;
            } else {
                i10 = i14;
                i11 = i12;
            }
            if ((268435456 & zzu) != 0 && !zzO(obj, i15, i10, i11, i19)) {
                return false;
            }
            int zzt = zzt(zzu);
            if (zzt != 9 && zzt != 17) {
                if (zzt != 27) {
                    if (zzt != 60 && zzt != 68) {
                        if (zzt != 49) {
                            if (zzt == 50 && !((zzlr) zzni.zzf(obj, zzu & 1048575)).isEmpty()) {
                                throw null;
                            }
                        }
                    } else if (zzR(obj, i16, i15) && !zzP(obj, zzu, zzx(i15))) {
                        return false;
                    }
                }
                List list = (List) zzni.zzf(obj, zzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzmk zzx = zzx(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zzx.zzl(list.get(i20))) {
                            return false;
                        }
                    }
                }
            } else if (zzO(obj, i15, i10, i11, i19) && !zzP(obj, zzu, zzx(i15))) {
                return false;
            }
            i13++;
            i14 = i10;
            i12 = i11;
        }
        if (this.zzh && !this.zzn.zzb(obj).zzk()) {
            return false;
        }
        return true;
    }
}
