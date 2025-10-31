package com.google.android.gms.internal.gtm;

import a0.a;
import ag.x;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzwn<T> implements zzwx<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzxy.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzwk zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzvy zzn;
    private final zzxo<?, ?> zzo;
    private final zzuk<?> zzp;
    private final zzwq zzq;
    private final zzwf zzr;

    /* JADX WARN: Multi-variable type inference failed */
    private zzwn(int[] iArr, int[] iArr2, Object[] objArr, int i10, int i11, zzwk zzwkVar, boolean z10, boolean z11, int[] iArr3, int i12, int i13, zzwq zzwqVar, zzvy zzvyVar, zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwf zzwfVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i10;
        this.zzi = i11 instanceof zzuz;
        this.zzj = zzwkVar;
        boolean z12 = false;
        if (zzxoVar != 0 && zzxoVar.zzi(i11)) {
            z12 = true;
        }
        this.zzh = z12;
        this.zzk = z11;
        this.zzl = iArr3;
        this.zzm = i12;
        this.zzq = i13;
        this.zzn = zzwqVar;
        this.zzo = zzvyVar;
        this.zzp = zzxoVar;
        this.zzg = i11;
        this.zzr = zzukVar;
    }

    private final int zzA(int i10, int i11) {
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

    private static int zzB(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int zzC(int i10) {
        return this.zzc[i10 + 1];
    }

    private static <T> long zzD(T t7, long j10) {
        return ((Long) zzxy.zzf(t7, j10)).longValue();
    }

    private final zzvd zzE(int i10) {
        int i11 = i10 / 3;
        return (zzvd) this.zzd[i11 + i11 + 1];
    }

    private final zzwx zzF(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzwx zzwxVar = (zzwx) this.zzd[i12];
        if (zzwxVar != null) {
            return zzwxVar;
        }
        zzwx<T> zzb2 = zzwt.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzb2;
        return zzb2;
    }

    private final <UT, UB> UB zzG(Object obj, int i10, UB ub2, zzxo<UT, UB> zzxoVar) {
        int i11 = this.zzc[i10];
        Object zzf = zzxy.zzf(obj, zzC(i10) & 1048575);
        if (zzf == null) {
            return ub2;
        }
        if (zzE(i10) == null) {
            return ub2;
        }
        throw null;
    }

    private final Object zzH(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private static Field zzI(Class<?> cls, String str) {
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
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(arrays).length());
            x.m(sb2, "Field ", str, " for ", name);
            throw new RuntimeException(a.n(sb2, " not found. Known fields are ", arrays));
        }
    }

    private final void zzJ(T t7, T t10, int i10) {
        long zzC = zzC(i10) & 1048575;
        if (!zzQ(t10, i10)) {
            return;
        }
        Object zzf = zzxy.zzf(t7, zzC);
        Object zzf2 = zzxy.zzf(t10, zzC);
        if (zzf != null && zzf2 != null) {
            zzxy.zzs(t7, zzC, zzvi.zzg(zzf, zzf2));
            zzM(t7, i10);
        } else if (zzf2 != null) {
            zzxy.zzs(t7, zzC, zzf2);
            zzM(t7, i10);
        }
    }

    private final void zzK(T t7, T t10, int i10) {
        Object obj;
        int zzC = zzC(i10);
        int i11 = this.zzc[i10];
        long j10 = zzC & 1048575;
        if (!zzT(t10, i11, i10)) {
            return;
        }
        if (zzT(t7, i11, i10)) {
            obj = zzxy.zzf(t7, j10);
        } else {
            obj = null;
        }
        Object zzf = zzxy.zzf(t10, j10);
        if (obj != null && zzf != null) {
            zzxy.zzs(t7, j10, zzvi.zzg(obj, zzf));
            zzN(t7, i11, i10);
        } else if (zzf != null) {
            zzxy.zzs(t7, j10, zzf);
            zzN(t7, i11, i10);
        }
    }

    private final void zzL(Object obj, int i10, zzww zzwwVar) {
        if (zzP(i10)) {
            zzxy.zzs(obj, i10 & 1048575, zzwwVar.zzx());
        } else if (this.zzi) {
            zzxy.zzs(obj, i10 & 1048575, zzwwVar.zzv());
        } else {
            zzxy.zzs(obj, i10 & 1048575, zzwwVar.zzq());
        }
    }

    private final void zzM(T t7, int i10) {
        int zzz = zzz(i10);
        long j10 = 1048575 & zzz;
        if (j10 == 1048575) {
            return;
        }
        zzxy.zzq(t7, j10, (1 << (zzz >>> 20)) | zzxy.zzc(t7, j10));
    }

    private final void zzN(T t7, int i10, int i11) {
        zzxy.zzq(t7, zzz(i11) & 1048575, i10);
    }

    private final boolean zzO(T t7, T t10, int i10) {
        if (zzQ(t7, i10) == zzQ(t10, i10)) {
            return true;
        }
        return false;
    }

    private static boolean zzP(int i10) {
        if ((i10 & 536870912) != 0) {
            return true;
        }
        return false;
    }

    private final boolean zzQ(T t7, int i10) {
        int zzz = zzz(i10);
        long j10 = zzz & 1048575;
        if (j10 == 1048575) {
            int zzC = zzC(i10);
            long j11 = zzC & 1048575;
            switch (zzB(zzC)) {
                case 0:
                    if (zzxy.zza(t7, j11) == 0.0d) {
                        return false;
                    }
                    return true;
                case 1:
                    if (zzxy.zzb(t7, j11) == 0.0f) {
                        return false;
                    }
                    return true;
                case 2:
                    if (zzxy.zzd(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (zzxy.zzd(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (zzxy.zzc(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (zzxy.zzd(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (zzxy.zzc(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return zzxy.zzw(t7, j11);
                case 8:
                    Object zzf = zzxy.zzf(t7, j11);
                    if (zzf instanceof String) {
                        if (((String) zzf).isEmpty()) {
                            return false;
                        }
                        return true;
                    }
                    if (zzf instanceof zztd) {
                        if (zztd.zzb.equals(zzf)) {
                            return false;
                        }
                        return true;
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (zzxy.zzf(t7, j11) == null) {
                        return false;
                    }
                    return true;
                case 10:
                    if (zztd.zzb.equals(zzxy.zzf(t7, j11))) {
                        return false;
                    }
                    return true;
                case 11:
                    if (zzxy.zzc(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 12:
                    if (zzxy.zzc(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (zzxy.zzc(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (zzxy.zzd(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (zzxy.zzc(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (zzxy.zzd(t7, j11) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (zzxy.zzf(t7, j11) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        }
        if ((zzxy.zzc(t7, j10) & (1 << (zzz >>> 20))) == 0) {
            return false;
        }
        return true;
    }

    private final boolean zzR(T t7, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return zzQ(t7, i10);
        }
        if ((i12 & i13) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzS(Object obj, int i10, zzwx zzwxVar) {
        return zzwxVar.zzk(zzxy.zzf(obj, i10 & 1048575));
    }

    private final boolean zzT(T t7, int i10, int i11) {
        if (zzxy.zzc(t7, zzz(i11) & 1048575) == i10) {
            return true;
        }
        return false;
    }

    private static <T> boolean zzU(T t7, long j10) {
        return ((Boolean) zzxy.zzf(t7, j10)).booleanValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x007a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:224:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzV(T t7, zztp zztpVar) {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, ?> entry;
        int length;
        int i10;
        int i11;
        boolean z10;
        if (this.zzh) {
            zzuo<?> zzb2 = this.zzp.zzb(t7);
            if (!zzb2.zza.isEmpty()) {
                it = zzb2.zzf();
                entry = (Map.Entry) it.next();
                length = this.zzc.length;
                Unsafe unsafe = zzb;
                int i12 = 1048575;
                int i13 = 1048575;
                i10 = 0;
                int i14 = 0;
                while (i10 < length) {
                    int zzC = zzC(i10);
                    int i15 = this.zzc[i10];
                    int zzB = zzB(zzC);
                    if (zzB <= 17) {
                        int i16 = this.zzc[i10 + 2];
                        int i17 = i16 & i12;
                        if (i17 != i13) {
                            i14 = unsafe.getInt(t7, i17);
                            i13 = i17;
                        }
                        i11 = 1 << (i16 >>> 20);
                    } else {
                        i11 = 0;
                    }
                    while (entry != null && this.zzp.zza(entry) <= i15) {
                        this.zzp.zzj(zztpVar, entry);
                        if (it.hasNext()) {
                            entry = (Map.Entry) it.next();
                        } else {
                            entry = null;
                        }
                    }
                    long j10 = zzC & i12;
                    switch (zzB) {
                        case 0:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzf(i15, zzxy.zza(t7, j10));
                                break;
                            }
                        case 1:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzo(i15, zzxy.zzb(t7, j10));
                                break;
                            }
                        case 2:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzt(i15, unsafe.getLong(t7, j10));
                                break;
                            }
                        case 3:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzK(i15, unsafe.getLong(t7, j10));
                                break;
                            }
                        case 4:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzr(i15, unsafe.getInt(t7, j10));
                                break;
                            }
                        case 5:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzm(i15, unsafe.getLong(t7, j10));
                                break;
                            }
                        case 6:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzk(i15, unsafe.getInt(t7, j10));
                                break;
                            }
                        case 7:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzb(i15, zzxy.zzw(t7, j10));
                                break;
                            }
                        case 8:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zzX(i15, unsafe.getObject(t7, j10), zztpVar);
                                break;
                            }
                        case 9:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzv(i15, unsafe.getObject(t7, j10), zzF(i10));
                                break;
                            }
                        case 10:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzd(i15, (zztd) unsafe.getObject(t7, j10));
                                break;
                            }
                        case 11:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzI(i15, unsafe.getInt(t7, j10));
                                break;
                            }
                        case 12:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzi(i15, unsafe.getInt(t7, j10));
                                break;
                            }
                        case 13:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzx(i15, unsafe.getInt(t7, j10));
                                break;
                            }
                        case 14:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzz(i15, unsafe.getLong(t7, j10));
                                break;
                            }
                        case 15:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzB(i15, unsafe.getInt(t7, j10));
                                break;
                            }
                        case 16:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzD(i15, unsafe.getLong(t7, j10));
                                break;
                            }
                        case 17:
                            if ((i11 & i14) == 0) {
                                break;
                            } else {
                                zztpVar.zzq(i15, unsafe.getObject(t7, j10), zzF(i10));
                                break;
                            }
                        case 18:
                            zzwz.zzL(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 19:
                            zzwz.zzP(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 20:
                            zzwz.zzS(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 21:
                            zzwz.zzaa(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 22:
                            zzwz.zzR(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 23:
                            zzwz.zzO(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 24:
                            zzwz.zzN(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 25:
                            zzwz.zzJ(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 26:
                            zzwz.zzY(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar);
                            break;
                        case 27:
                            zzwz.zzT(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, zzF(i10));
                            break;
                        case 28:
                            zzwz.zzK(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar);
                            break;
                        case 29:
                            z10 = false;
                            zzwz.zzZ(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 30:
                            z10 = false;
                            zzwz.zzM(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 31:
                            z10 = false;
                            zzwz.zzU(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 32:
                            z10 = false;
                            zzwz.zzV(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 33:
                            z10 = false;
                            zzwz.zzW(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 34:
                            z10 = false;
                            zzwz.zzX(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, false);
                            break;
                        case 35:
                            zzwz.zzL(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 36:
                            zzwz.zzP(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 37:
                            zzwz.zzS(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 38:
                            zzwz.zzaa(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 39:
                            zzwz.zzR(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 40:
                            zzwz.zzO(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 41:
                            zzwz.zzN(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 42:
                            zzwz.zzJ(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 43:
                            zzwz.zzZ(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 44:
                            zzwz.zzM(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 45:
                            zzwz.zzU(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 46:
                            zzwz.zzV(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 47:
                            zzwz.zzW(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 48:
                            zzwz.zzX(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, true);
                            break;
                        case 49:
                            zzwz.zzQ(this.zzc[i10], (List) unsafe.getObject(t7, j10), zztpVar, zzF(i10));
                            break;
                        case 50:
                            zzW(zztpVar, i15, unsafe.getObject(t7, j10), i10);
                            break;
                        case 51:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzf(i15, zzo(t7, j10));
                            }
                            break;
                        case 52:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzo(i15, zzp(t7, j10));
                            }
                            break;
                        case 53:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzt(i15, zzD(t7, j10));
                            }
                            break;
                        case 54:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzK(i15, zzD(t7, j10));
                            }
                            break;
                        case 55:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzr(i15, zzs(t7, j10));
                            }
                            break;
                        case 56:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzm(i15, zzD(t7, j10));
                            }
                            break;
                        case 57:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzk(i15, zzs(t7, j10));
                            }
                            break;
                        case 58:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzb(i15, zzU(t7, j10));
                            }
                            break;
                        case 59:
                            if (zzT(t7, i15, i10)) {
                                zzX(i15, unsafe.getObject(t7, j10), zztpVar);
                            }
                            break;
                        case 60:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzv(i15, unsafe.getObject(t7, j10), zzF(i10));
                            }
                            break;
                        case 61:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzd(i15, (zztd) unsafe.getObject(t7, j10));
                            }
                            break;
                        case 62:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzI(i15, zzs(t7, j10));
                            }
                            break;
                        case 63:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzi(i15, zzs(t7, j10));
                            }
                            break;
                        case 64:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzx(i15, zzs(t7, j10));
                            }
                            break;
                        case 65:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzz(i15, zzD(t7, j10));
                            }
                            break;
                        case 66:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzB(i15, zzs(t7, j10));
                            }
                            break;
                        case 67:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzD(i15, zzD(t7, j10));
                            }
                            break;
                        case 68:
                            if (zzT(t7, i15, i10)) {
                                zztpVar.zzq(i15, unsafe.getObject(t7, j10), zzF(i10));
                            }
                            break;
                    }
                    i10 += 3;
                    i12 = 1048575;
                }
                while (entry != null) {
                    this.zzp.zzj(zztpVar, entry);
                    if (it.hasNext()) {
                        entry = (Map.Entry) it.next();
                    } else {
                        entry = null;
                    }
                }
                zzxo<?, ?> zzxoVar = this.zzo;
                zzxoVar.zzs(zzxoVar.zzd(t7), zztpVar);
            }
        }
        it = null;
        entry = null;
        length = this.zzc.length;
        Unsafe unsafe2 = zzb;
        int i122 = 1048575;
        int i132 = 1048575;
        i10 = 0;
        int i142 = 0;
        while (i10 < length) {
        }
        while (entry != null) {
        }
        zzxo<?, ?> zzxoVar2 = this.zzo;
        zzxoVar2.zzs(zzxoVar2.zzd(t7), zztpVar);
    }

    private final <K, V> void zzW(zztp zztpVar, int i10, Object obj, int i11) {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzX(int i10, Object obj, zztp zztpVar) {
        if (obj instanceof String) {
            zztpVar.zzG(i10, (String) obj);
        } else {
            zztpVar.zzd(i10, (zztd) obj);
        }
    }

    public static zzxp zzd(Object obj) {
        zzuz zzuzVar = (zzuz) obj;
        zzxp zzxpVar = zzuzVar.zzc;
        if (zzxpVar == zzxp.zzc()) {
            zzxp zze = zzxp.zze();
            zzuzVar.zzc = zze;
            return zze;
        }
        return zzxpVar;
    }

    public static <T> zzwn<T> zzl(Class<T> cls, zzwh zzwhVar, zzwq zzwqVar, zzvy zzvyVar, zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwf zzwfVar) {
        if (zzwhVar instanceof zzwv) {
            return zzm((zzwv) zzwhVar, zzwqVar, zzvyVar, zzxoVar, zzukVar, zzwfVar);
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
    public static <T> zzwn<T> zzm(zzwv zzwvVar, zzwq zzwqVar, zzvy zzvyVar, zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwf zzwfVar) {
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
        Field zzI;
        char charAt12;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field zzI2;
        Object obj2;
        Field zzI3;
        int i36;
        char charAt13;
        int i37;
        char charAt14;
        int i38;
        char charAt15;
        int i39;
        char charAt16;
        boolean z10 = zzwvVar.zzc() == 2;
        String zzd = zzwvVar.zzd();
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
        Object[] zze = zzwvVar.zze();
        Class<?> cls = zzwvVar.zza().getClass();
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
                        zzI2 = (Field) obj;
                    } else {
                        zzI2 = zzI(cls, (String) obj);
                        zze[i91] = zzI2;
                    }
                    iArr2 = iArr3;
                    i26 = charAt;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzI2);
                    int i92 = i91 + 1;
                    obj2 = zze[i92];
                    if (!(obj2 instanceof Field)) {
                        zzI3 = (Field) obj2;
                    } else {
                        zzI3 = zzI(cls, (String) obj2);
                        zze[i92] = zzI3;
                    }
                    i30 = (int) unsafe.objectFieldOffset(zzI3);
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
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzI2);
                int i922 = i912 + 1;
                obj2 = zze[i922];
                if (!(obj2 instanceof Field)) {
                }
                i30 = (int) unsafe.objectFieldOffset(zzI3);
                objArr = objArr2;
                objectFieldOffset = objectFieldOffset22;
                i32 = 0;
            } else {
                iArr2 = iArr3;
                i26 = charAt;
                i27 = i13;
                int i93 = i11 + 1;
                Field zzI4 = zzI(cls, (String) zze[i11]);
                if (i82 == 9 || i82 == 17) {
                    int i94 = i72 / 3;
                    objArr2[i94 + i94 + 1] = zzI4.getType();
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
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzI4);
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
                                    zzI = (Field) obj3;
                                } else {
                                    zzI = zzI(cls, (String) obj3);
                                    zze[i104] = zzI;
                                }
                                i29 = i28;
                                i30 = (int) unsafe.objectFieldOffset(zzI);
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
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzI4);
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
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzI4);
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
        return new zzwn<>(iArr3, objArr2, charAt, i13, zzwvVar.zza(), z10, false, iArr, charAt3, i69, zzwqVar, zzvyVar, zzxoVar, zzukVar, zzwfVar, null);
    }

    private static <T> double zzo(T t7, long j10) {
        return ((Double) zzxy.zzf(t7, j10)).doubleValue();
    }

    private static <T> float zzp(T t7, long j10) {
        return ((Float) zzxy.zzf(t7, j10)).floatValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x003a. Please report as an issue. */
    private final int zzq(T t7) {
        int i10;
        int zzD;
        int zzD2;
        int zzD3;
        int zzE;
        int zzD4;
        int zzx;
        int zzD5;
        int zzD6;
        int zzd;
        int zzD7;
        int zzo;
        int zzi;
        int zzC;
        int zzD8;
        int i11;
        Unsafe unsafe = zzb;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        for (int i15 = 0; i15 < this.zzc.length; i15 += 3) {
            int zzC2 = zzC(i15);
            int i16 = this.zzc[i15];
            int zzB = zzB(zzC2);
            if (zzB <= 17) {
                int i17 = this.zzc[i15 + 2];
                int i18 = i17 & 1048575;
                i10 = 1 << (i17 >>> 20);
                if (i18 != i14) {
                    i13 = unsafe.getInt(t7, i18);
                    i14 = i18;
                }
            } else {
                i10 = 0;
            }
            long j10 = zzC2 & 1048575;
            switch (zzB) {
                case 0:
                    if ((i13 & i10) != 0) {
                        zzD = zzto.zzD(i16 << 3);
                        zzo = zzD + 8;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i13 & i10) != 0) {
                        zzD2 = zzto.zzD(i16 << 3);
                        zzo = zzD2 + 4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i13 & i10) != 0) {
                        long j11 = unsafe.getLong(t7, j10);
                        zzD3 = zzto.zzD(i16 << 3);
                        zzE = zzto.zzE(j11);
                        i12 += zzE + zzD3;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i13 & i10) != 0) {
                        long j12 = unsafe.getLong(t7, j10);
                        zzD3 = zzto.zzD(i16 << 3);
                        zzE = zzto.zzE(j12);
                        i12 += zzE + zzD3;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i13 & i10) != 0) {
                        int i19 = unsafe.getInt(t7, j10);
                        zzD4 = zzto.zzD(i16 << 3);
                        zzx = zzto.zzx(i19);
                        zzo = zzx + zzD4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i13 & i10) != 0) {
                        zzD = zzto.zzD(i16 << 3);
                        zzo = zzD + 8;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i13 & i10) != 0) {
                        zzD2 = zzto.zzD(i16 << 3);
                        zzo = zzD2 + 4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i13 & i10) != 0) {
                        zzD5 = zzto.zzD(i16 << 3);
                        zzo = zzD5 + 1;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i13 & i10) != 0) {
                        Object object = unsafe.getObject(t7, j10);
                        if (object instanceof zztd) {
                            zzD6 = zzto.zzD(i16 << 3);
                            zzd = ((zztd) object).zzd();
                            zzD7 = zzto.zzD(zzd);
                            i11 = zzD7 + zzd + zzD6;
                            i12 += i11;
                            break;
                        } else {
                            zzD4 = zzto.zzD(i16 << 3);
                            zzx = zzto.zzB((String) object);
                            zzo = zzx + zzD4;
                            i12 += zzo;
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if ((i13 & i10) != 0) {
                        zzo = zzwz.zzo(i16, unsafe.getObject(t7, j10), zzF(i15));
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i13 & i10) != 0) {
                        zztd zztdVar = (zztd) unsafe.getObject(t7, j10);
                        zzD6 = zzto.zzD(i16 << 3);
                        zzd = zztdVar.zzd();
                        zzD7 = zzto.zzD(zzd);
                        i11 = zzD7 + zzd + zzD6;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i13 & i10) != 0) {
                        int i20 = unsafe.getInt(t7, j10);
                        zzD4 = zzto.zzD(i16 << 3);
                        zzx = zzto.zzD(i20);
                        zzo = zzx + zzD4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i13 & i10) != 0) {
                        int i21 = unsafe.getInt(t7, j10);
                        zzD4 = zzto.zzD(i16 << 3);
                        zzx = zzto.zzx(i21);
                        zzo = zzx + zzD4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i13 & i10) != 0) {
                        zzD2 = zzto.zzD(i16 << 3);
                        zzo = zzD2 + 4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i13 & i10) != 0) {
                        zzD = zzto.zzD(i16 << 3);
                        zzo = zzD + 8;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i13 & i10) != 0) {
                        int i22 = unsafe.getInt(t7, j10);
                        zzD4 = zzto.zzD(i16 << 3);
                        zzx = zzto.zzD((i22 >> 31) ^ (i22 + i22));
                        zzo = zzx + zzD4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i13 & i10) != 0) {
                        long j13 = unsafe.getLong(t7, j10);
                        zzD4 = zzto.zzD(i16 << 3);
                        zzx = zzto.zzE((j13 >> 63) ^ (j13 + j13));
                        zzo = zzx + zzD4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i13 & i10) != 0) {
                        zzo = zzto.zzv(i16, (zzwk) unsafe.getObject(t7, j10), zzF(i15));
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzwz.zzh(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 19:
                    zzo = zzwz.zzf(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 20:
                    zzo = zzwz.zzm(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 21:
                    zzo = zzwz.zzx(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 22:
                    zzo = zzwz.zzk(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 23:
                    zzo = zzwz.zzh(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 24:
                    zzo = zzwz.zzf(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 25:
                    zzo = zzwz.zza(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 26:
                    zzo = zzwz.zzu(i16, (List) unsafe.getObject(t7, j10));
                    i12 += zzo;
                    break;
                case 27:
                    zzo = zzwz.zzp(i16, (List) unsafe.getObject(t7, j10), zzF(i15));
                    i12 += zzo;
                    break;
                case 28:
                    zzo = zzwz.zzc(i16, (List) unsafe.getObject(t7, j10));
                    i12 += zzo;
                    break;
                case 29:
                    zzo = zzwz.zzv(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 30:
                    zzo = zzwz.zzd(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 31:
                    zzo = zzwz.zzf(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 32:
                    zzo = zzwz.zzh(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 33:
                    zzo = zzwz.zzq(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 34:
                    zzo = zzwz.zzs(i16, (List) unsafe.getObject(t7, j10), false);
                    i12 += zzo;
                    break;
                case 35:
                    zzi = zzwz.zzi((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzi = zzwz.zzg((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzi = zzwz.zzn((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzi = zzwz.zzy((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzi = zzwz.zzl((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzi = zzwz.zzi((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzi = zzwz.zzg((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzi = zzwz.zzb((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzi = zzwz.zzw((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzi = zzwz.zze((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzi = zzwz.zzg((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzi = zzwz.zzi((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzi = zzwz.zzr((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzi = zzwz.zzt((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i16);
                        zzD8 = zzto.zzD(zzi);
                        i11 = zzD8 + zzC + zzi;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzwz.zzj(i16, (List) unsafe.getObject(t7, j10), zzF(i15));
                    i12 += zzo;
                    break;
                case 50:
                    zzwf.zza(i16, unsafe.getObject(t7, j10), zzH(i15));
                    break;
                case 51:
                    if (zzT(t7, i16, i15)) {
                        zzD = zzto.zzD(i16 << 3);
                        zzo = zzD + 8;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(t7, i16, i15)) {
                        zzD2 = zzto.zzD(i16 << 3);
                        zzo = zzD2 + 4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(t7, i16, i15)) {
                        long zzD9 = zzD(t7, j10);
                        zzD3 = zzto.zzD(i16 << 3);
                        zzE = zzto.zzE(zzD9);
                        i12 += zzE + zzD3;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(t7, i16, i15)) {
                        long zzD10 = zzD(t7, j10);
                        zzD3 = zzto.zzD(i16 << 3);
                        zzE = zzto.zzE(zzD10);
                        i12 += zzE + zzD3;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(t7, i16, i15)) {
                        int zzs = zzs(t7, j10);
                        zzD4 = zzto.zzD(i16 << 3);
                        zzx = zzto.zzx(zzs);
                        zzo = zzx + zzD4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(t7, i16, i15)) {
                        zzD = zzto.zzD(i16 << 3);
                        zzo = zzD + 8;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(t7, i16, i15)) {
                        zzD2 = zzto.zzD(i16 << 3);
                        zzo = zzD2 + 4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(t7, i16, i15)) {
                        zzD5 = zzto.zzD(i16 << 3);
                        zzo = zzD5 + 1;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzT(t7, i16, i15)) {
                        Object object2 = unsafe.getObject(t7, j10);
                        if (object2 instanceof zztd) {
                            zzD6 = zzto.zzD(i16 << 3);
                            zzd = ((zztd) object2).zzd();
                            zzD7 = zzto.zzD(zzd);
                            i11 = zzD7 + zzd + zzD6;
                            i12 += i11;
                            break;
                        } else {
                            zzD4 = zzto.zzD(i16 << 3);
                            zzx = zzto.zzB((String) object2);
                            zzo = zzx + zzD4;
                            i12 += zzo;
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (zzT(t7, i16, i15)) {
                        zzo = zzwz.zzo(i16, unsafe.getObject(t7, j10), zzF(i15));
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(t7, i16, i15)) {
                        zztd zztdVar2 = (zztd) unsafe.getObject(t7, j10);
                        zzD6 = zzto.zzD(i16 << 3);
                        zzd = zztdVar2.zzd();
                        zzD7 = zzto.zzD(zzd);
                        i11 = zzD7 + zzd + zzD6;
                        i12 += i11;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(t7, i16, i15)) {
                        int zzs2 = zzs(t7, j10);
                        zzD4 = zzto.zzD(i16 << 3);
                        zzx = zzto.zzD(zzs2);
                        zzo = zzx + zzD4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(t7, i16, i15)) {
                        int zzs3 = zzs(t7, j10);
                        zzD4 = zzto.zzD(i16 << 3);
                        zzx = zzto.zzx(zzs3);
                        zzo = zzx + zzD4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(t7, i16, i15)) {
                        zzD2 = zzto.zzD(i16 << 3);
                        zzo = zzD2 + 4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(t7, i16, i15)) {
                        zzD = zzto.zzD(i16 << 3);
                        zzo = zzD + 8;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(t7, i16, i15)) {
                        int zzs4 = zzs(t7, j10);
                        zzD4 = zzto.zzD(i16 << 3);
                        zzx = zzto.zzD((zzs4 >> 31) ^ (zzs4 + zzs4));
                        zzo = zzx + zzD4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(t7, i16, i15)) {
                        long zzD11 = zzD(t7, j10);
                        zzD4 = zzto.zzD(i16 << 3);
                        zzx = zzto.zzE((zzD11 >> 63) ^ (zzD11 + zzD11));
                        zzo = zzx + zzD4;
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(t7, i16, i15)) {
                        zzo = zzto.zzv(i16, (zzwk) unsafe.getObject(t7, j10), zzF(i15));
                        i12 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzxo<?, ?> zzxoVar = this.zzo;
        int zza2 = i12 + zzxoVar.zza(zzxoVar.zzd(t7));
        if (this.zzh) {
            zzuo<?> zzb2 = this.zzp.zzb(t7);
            int i23 = 0;
            for (int i24 = 0; i24 < zzb2.zza.zzb(); i24++) {
                Map.Entry<?, Object> zzg = zzb2.zza.zzg(i24);
                i23 += zzuo.zza((zzun) zzg.getKey(), zzg.getValue());
            }
            for (Map.Entry<?, Object> entry : zzb2.zza.zzc()) {
                i23 += zzuo.zza((zzun) entry.getKey(), entry.getValue());
            }
            return zza2 + i23;
        }
        return zza2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0033. Please report as an issue. */
    private final int zzr(T t7) {
        int zzD;
        int zzD2;
        int zzD3;
        int zzE;
        int zzD4;
        int zzx;
        int zzD5;
        int zzD6;
        int zzd;
        int zzD7;
        int zzo;
        int zzi;
        int zzC;
        int zzD8;
        int i10;
        Unsafe unsafe = zzb;
        int i11 = 0;
        for (int i12 = 0; i12 < this.zzc.length; i12 += 3) {
            int zzC2 = zzC(i12);
            int zzB = zzB(zzC2);
            int i13 = this.zzc[i12];
            long j10 = zzC2 & 1048575;
            if (zzB >= zzup.zzJ.zza() && zzB <= zzup.zzW.zza()) {
                int i14 = this.zzc[i12 + 2];
            }
            switch (zzB) {
                case 0:
                    if (zzQ(t7, i12)) {
                        zzD = zzto.zzD(i13 << 3);
                        zzo = zzD + 8;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzQ(t7, i12)) {
                        zzD2 = zzto.zzD(i13 << 3);
                        zzo = zzD2 + 4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzQ(t7, i12)) {
                        long zzd2 = zzxy.zzd(t7, j10);
                        zzD3 = zzto.zzD(i13 << 3);
                        zzE = zzto.zzE(zzd2);
                        zzo = zzE + zzD3;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzQ(t7, i12)) {
                        long zzd3 = zzxy.zzd(t7, j10);
                        zzD3 = zzto.zzD(i13 << 3);
                        zzE = zzto.zzE(zzd3);
                        zzo = zzE + zzD3;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzQ(t7, i12)) {
                        int zzc = zzxy.zzc(t7, j10);
                        zzD4 = zzto.zzD(i13 << 3);
                        zzx = zzto.zzx(zzc);
                        zzo = zzx + zzD4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzQ(t7, i12)) {
                        zzD = zzto.zzD(i13 << 3);
                        zzo = zzD + 8;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzQ(t7, i12)) {
                        zzD2 = zzto.zzD(i13 << 3);
                        zzo = zzD2 + 4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzQ(t7, i12)) {
                        zzD5 = zzto.zzD(i13 << 3);
                        zzo = zzD5 + 1;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzQ(t7, i12)) {
                        Object zzf = zzxy.zzf(t7, j10);
                        if (zzf instanceof zztd) {
                            zzD6 = zzto.zzD(i13 << 3);
                            zzd = ((zztd) zzf).zzd();
                            zzD7 = zzto.zzD(zzd);
                            i10 = zzD7 + zzd + zzD6;
                            i11 += i10;
                            break;
                        } else {
                            zzD4 = zzto.zzD(i13 << 3);
                            zzx = zzto.zzB((String) zzf);
                            zzo = zzx + zzD4;
                            i11 += zzo;
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (zzQ(t7, i12)) {
                        zzo = zzwz.zzo(i13, zzxy.zzf(t7, j10), zzF(i12));
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzQ(t7, i12)) {
                        zztd zztdVar = (zztd) zzxy.zzf(t7, j10);
                        zzD6 = zzto.zzD(i13 << 3);
                        zzd = zztdVar.zzd();
                        zzD7 = zzto.zzD(zzd);
                        i10 = zzD7 + zzd + zzD6;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzQ(t7, i12)) {
                        int zzc2 = zzxy.zzc(t7, j10);
                        zzD4 = zzto.zzD(i13 << 3);
                        zzx = zzto.zzD(zzc2);
                        zzo = zzx + zzD4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzQ(t7, i12)) {
                        int zzc3 = zzxy.zzc(t7, j10);
                        zzD4 = zzto.zzD(i13 << 3);
                        zzx = zzto.zzx(zzc3);
                        zzo = zzx + zzD4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzQ(t7, i12)) {
                        zzD2 = zzto.zzD(i13 << 3);
                        zzo = zzD2 + 4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzQ(t7, i12)) {
                        zzD = zzto.zzD(i13 << 3);
                        zzo = zzD + 8;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzQ(t7, i12)) {
                        int zzc4 = zzxy.zzc(t7, j10);
                        zzD4 = zzto.zzD(i13 << 3);
                        zzx = zzto.zzD((zzc4 >> 31) ^ (zzc4 + zzc4));
                        zzo = zzx + zzD4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzQ(t7, i12)) {
                        long zzd4 = zzxy.zzd(t7, j10);
                        zzD4 = zzto.zzD(i13 << 3);
                        zzx = zzto.zzE((zzd4 >> 63) ^ (zzd4 + zzd4));
                        zzo = zzx + zzD4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzQ(t7, i12)) {
                        zzo = zzto.zzv(i13, (zzwk) zzxy.zzf(t7, j10), zzF(i12));
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzwz.zzh(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 19:
                    zzo = zzwz.zzf(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 20:
                    zzo = zzwz.zzm(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 21:
                    zzo = zzwz.zzx(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 22:
                    zzo = zzwz.zzk(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 23:
                    zzo = zzwz.zzh(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 24:
                    zzo = zzwz.zzf(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 25:
                    zzo = zzwz.zza(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 26:
                    zzo = zzwz.zzu(i13, (List) zzxy.zzf(t7, j10));
                    i11 += zzo;
                    break;
                case 27:
                    zzo = zzwz.zzp(i13, (List) zzxy.zzf(t7, j10), zzF(i12));
                    i11 += zzo;
                    break;
                case 28:
                    zzo = zzwz.zzc(i13, (List) zzxy.zzf(t7, j10));
                    i11 += zzo;
                    break;
                case 29:
                    zzo = zzwz.zzv(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 30:
                    zzo = zzwz.zzd(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 31:
                    zzo = zzwz.zzf(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 32:
                    zzo = zzwz.zzh(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 33:
                    zzo = zzwz.zzq(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 34:
                    zzo = zzwz.zzs(i13, (List) zzxy.zzf(t7, j10), false);
                    i11 += zzo;
                    break;
                case 35:
                    zzi = zzwz.zzi((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzi = zzwz.zzg((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzi = zzwz.zzn((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzi = zzwz.zzy((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzi = zzwz.zzl((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzi = zzwz.zzi((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzi = zzwz.zzg((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzi = zzwz.zzb((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzi = zzwz.zzw((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzi = zzwz.zze((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzi = zzwz.zzg((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzi = zzwz.zzi((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzi = zzwz.zzr((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzi = zzwz.zzt((List) unsafe.getObject(t7, j10));
                    if (zzi > 0) {
                        zzC = zzto.zzC(i13);
                        zzD8 = zzto.zzD(zzi);
                        i10 = zzD8 + zzC + zzi;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzwz.zzj(i13, (List) zzxy.zzf(t7, j10), zzF(i12));
                    i11 += zzo;
                    break;
                case 50:
                    zzwf.zza(i13, zzxy.zzf(t7, j10), zzH(i12));
                    break;
                case 51:
                    if (zzT(t7, i13, i12)) {
                        zzD = zzto.zzD(i13 << 3);
                        zzo = zzD + 8;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(t7, i13, i12)) {
                        zzD2 = zzto.zzD(i13 << 3);
                        zzo = zzD2 + 4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(t7, i13, i12)) {
                        long zzD9 = zzD(t7, j10);
                        zzD3 = zzto.zzD(i13 << 3);
                        zzE = zzto.zzE(zzD9);
                        zzo = zzE + zzD3;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(t7, i13, i12)) {
                        long zzD10 = zzD(t7, j10);
                        zzD3 = zzto.zzD(i13 << 3);
                        zzE = zzto.zzE(zzD10);
                        zzo = zzE + zzD3;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(t7, i13, i12)) {
                        int zzs = zzs(t7, j10);
                        zzD4 = zzto.zzD(i13 << 3);
                        zzx = zzto.zzx(zzs);
                        zzo = zzx + zzD4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(t7, i13, i12)) {
                        zzD = zzto.zzD(i13 << 3);
                        zzo = zzD + 8;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(t7, i13, i12)) {
                        zzD2 = zzto.zzD(i13 << 3);
                        zzo = zzD2 + 4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(t7, i13, i12)) {
                        zzD5 = zzto.zzD(i13 << 3);
                        zzo = zzD5 + 1;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzT(t7, i13, i12)) {
                        Object zzf2 = zzxy.zzf(t7, j10);
                        if (zzf2 instanceof zztd) {
                            zzD6 = zzto.zzD(i13 << 3);
                            zzd = ((zztd) zzf2).zzd();
                            zzD7 = zzto.zzD(zzd);
                            i10 = zzD7 + zzd + zzD6;
                            i11 += i10;
                            break;
                        } else {
                            zzD4 = zzto.zzD(i13 << 3);
                            zzx = zzto.zzB((String) zzf2);
                            zzo = zzx + zzD4;
                            i11 += zzo;
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (zzT(t7, i13, i12)) {
                        zzo = zzwz.zzo(i13, zzxy.zzf(t7, j10), zzF(i12));
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(t7, i13, i12)) {
                        zztd zztdVar2 = (zztd) zzxy.zzf(t7, j10);
                        zzD6 = zzto.zzD(i13 << 3);
                        zzd = zztdVar2.zzd();
                        zzD7 = zzto.zzD(zzd);
                        i10 = zzD7 + zzd + zzD6;
                        i11 += i10;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(t7, i13, i12)) {
                        int zzs2 = zzs(t7, j10);
                        zzD4 = zzto.zzD(i13 << 3);
                        zzx = zzto.zzD(zzs2);
                        zzo = zzx + zzD4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(t7, i13, i12)) {
                        int zzs3 = zzs(t7, j10);
                        zzD4 = zzto.zzD(i13 << 3);
                        zzx = zzto.zzx(zzs3);
                        zzo = zzx + zzD4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(t7, i13, i12)) {
                        zzD2 = zzto.zzD(i13 << 3);
                        zzo = zzD2 + 4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(t7, i13, i12)) {
                        zzD = zzto.zzD(i13 << 3);
                        zzo = zzD + 8;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(t7, i13, i12)) {
                        int zzs4 = zzs(t7, j10);
                        zzD4 = zzto.zzD(i13 << 3);
                        zzx = zzto.zzD((zzs4 >> 31) ^ (zzs4 + zzs4));
                        zzo = zzx + zzD4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(t7, i13, i12)) {
                        long zzD11 = zzD(t7, j10);
                        zzD4 = zzto.zzD(i13 << 3);
                        zzx = zzto.zzE((zzD11 >> 63) ^ (zzD11 + zzD11));
                        zzo = zzx + zzD4;
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(t7, i13, i12)) {
                        zzo = zzto.zzv(i13, (zzwk) zzxy.zzf(t7, j10), zzF(i12));
                        i11 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzxo<?, ?> zzxoVar = this.zzo;
        return i11 + zzxoVar.zza(zzxoVar.zzd(t7));
    }

    private static <T> int zzs(T t7, long j10) {
        return ((Integer) zzxy.zzf(t7, j10)).intValue();
    }

    private final <K, V> int zzt(T t7, byte[] bArr, int i10, int i11, int i12, long j10, zzsl zzslVar) {
        Unsafe unsafe = zzb;
        Object zzH = zzH(i12);
        Object object = unsafe.getObject(t7, j10);
        if (zzwf.zzb(object)) {
            zzwe<K, V> zzb2 = zzwe.zza().zzb();
            zzwf.zzc(zzb2, object);
            unsafe.putObject(t7, j10, zzb2);
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0023. Please report as an issue. */
    private final int zzu(T t7, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zzsl zzslVar) {
        boolean z10;
        Object obj;
        Object obj2;
        Unsafe unsafe = zzb;
        long j11 = this.zzc[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 == 1) {
                    unsafe.putObject(t7, j10, Double.valueOf(Double.longBitsToDouble(zzsm.zzo(bArr, i10))));
                    unsafe.putInt(t7, j11, i13);
                    return i10 + 8;
                }
                return i10;
            case 52:
                if (i14 == 5) {
                    unsafe.putObject(t7, j10, Float.valueOf(Float.intBitsToFloat(zzsm.zzb(bArr, i10))));
                    unsafe.putInt(t7, j11, i13);
                    return i10 + 4;
                }
                return i10;
            case 53:
            case 54:
                if (i14 == 0) {
                    int zzm = zzsm.zzm(bArr, i10, zzslVar);
                    unsafe.putObject(t7, j10, Long.valueOf(zzslVar.zzb));
                    unsafe.putInt(t7, j11, i13);
                    return zzm;
                }
                return i10;
            case 55:
            case 62:
                if (i14 == 0) {
                    int zzj = zzsm.zzj(bArr, i10, zzslVar);
                    unsafe.putObject(t7, j10, Integer.valueOf(zzslVar.zza));
                    unsafe.putInt(t7, j11, i13);
                    return zzj;
                }
                return i10;
            case 56:
            case 65:
                if (i14 == 1) {
                    unsafe.putObject(t7, j10, Long.valueOf(zzsm.zzo(bArr, i10)));
                    unsafe.putInt(t7, j11, i13);
                    return i10 + 8;
                }
                return i10;
            case 57:
            case 64:
                if (i14 == 5) {
                    unsafe.putObject(t7, j10, Integer.valueOf(zzsm.zzb(bArr, i10)));
                    unsafe.putInt(t7, j11, i13);
                    return i10 + 4;
                }
                return i10;
            case 58:
                if (i14 == 0) {
                    int zzm2 = zzsm.zzm(bArr, i10, zzslVar);
                    if (zzslVar.zzb != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    unsafe.putObject(t7, j10, Boolean.valueOf(z10));
                    unsafe.putInt(t7, j11, i13);
                    return zzm2;
                }
                return i10;
            case 59:
                if (i14 == 2) {
                    int zzj2 = zzsm.zzj(bArr, i10, zzslVar);
                    int i18 = zzslVar.zza;
                    if (i18 == 0) {
                        unsafe.putObject(t7, j10, "");
                    } else {
                        if ((i15 & 536870912) != 0 && !zzyd.zzf(bArr, zzj2, zzj2 + i18)) {
                            throw zzvk.zzd();
                        }
                        unsafe.putObject(t7, j10, new String(bArr, zzj2, i18, zzvi.zza));
                        zzj2 += i18;
                    }
                    unsafe.putInt(t7, j11, i13);
                    return zzj2;
                }
                return i10;
            case 60:
                if (i14 == 2) {
                    int zzd = zzsm.zzd(zzF(i17), bArr, i10, i11, zzslVar);
                    if (unsafe.getInt(t7, j11) == i13) {
                        obj = unsafe.getObject(t7, j10);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        unsafe.putObject(t7, j10, zzslVar.zzc);
                    } else {
                        unsafe.putObject(t7, j10, zzvi.zzg(obj, zzslVar.zzc));
                    }
                    unsafe.putInt(t7, j11, i13);
                    return zzd;
                }
                return i10;
            case 61:
                if (i14 == 2) {
                    int zza2 = zzsm.zza(bArr, i10, zzslVar);
                    unsafe.putObject(t7, j10, zzslVar.zzc);
                    unsafe.putInt(t7, j11, i13);
                    return zza2;
                }
                return i10;
            case 63:
                if (i14 == 0) {
                    int zzj3 = zzsm.zzj(bArr, i10, zzslVar);
                    int i19 = zzslVar.zza;
                    zzvd zzE = zzE(i17);
                    if (zzE != null && !zzE.zza(i19)) {
                        zzd(t7).zzh(i12, Long.valueOf(i19));
                    } else {
                        unsafe.putObject(t7, j10, Integer.valueOf(i19));
                        unsafe.putInt(t7, j11, i13);
                    }
                    return zzj3;
                }
                return i10;
            case 66:
                if (i14 == 0) {
                    int zzj4 = zzsm.zzj(bArr, i10, zzslVar);
                    unsafe.putObject(t7, j10, Integer.valueOf(zztj.zzs(zzslVar.zza)));
                    unsafe.putInt(t7, j11, i13);
                    return zzj4;
                }
                return i10;
            case 67:
                if (i14 == 0) {
                    int zzm3 = zzsm.zzm(bArr, i10, zzslVar);
                    unsafe.putObject(t7, j10, Long.valueOf(zztj.zzt(zzslVar.zzb)));
                    unsafe.putInt(t7, j11, i13);
                    return zzm3;
                }
                return i10;
            case 68:
                if (i14 == 3) {
                    int zzc = zzsm.zzc(zzF(i17), bArr, i10, i11, (i12 & (-8)) | 4, zzslVar);
                    if (unsafe.getInt(t7, j11) == i13) {
                        obj2 = unsafe.getObject(t7, j10);
                    } else {
                        obj2 = null;
                    }
                    if (obj2 == null) {
                        unsafe.putObject(t7, j10, zzslVar.zzc);
                    } else {
                        unsafe.putObject(t7, j10, zzvi.zzg(obj2, zzslVar.zzc));
                    }
                    unsafe.putInt(t7, j11, i13);
                    return zzc;
                }
                return i10;
            default:
                return i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x02a1, code lost:
    
        if (r0 != r15) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x02a3, code lost:
    
        r15 = r29;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r34;
        r2 = r18;
        r1 = r19;
        r6 = r23;
        r7 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x02b7, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x02e8, code lost:
    
        if (r0 != r15) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x030b, code lost:
    
        if (r0 != r15) goto L101;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:60:0x0085. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzv(T t7, byte[] bArr, int i10, int i11, zzsl zzslVar) {
        byte b9;
        int i12;
        int zzx;
        int i13;
        int i14;
        int i15;
        Unsafe unsafe;
        int i16;
        int i17;
        int i18;
        int zzm;
        int zzd;
        int i19;
        int i20;
        int i21;
        int i22;
        zzwn<T> zzwnVar = this;
        T t10 = t7;
        byte[] bArr2 = bArr;
        int i23 = i11;
        zzsl zzslVar2 = zzslVar;
        Unsafe unsafe2 = zzb;
        int i24 = 1048575;
        int i25 = -1;
        int i26 = i10;
        int i27 = -1;
        int i28 = 1048575;
        int i29 = 0;
        int i30 = 0;
        while (i26 < i23) {
            int i31 = i26 + 1;
            byte b10 = bArr2[i26];
            if (b10 < 0) {
                i12 = zzsm.zzk(b10, bArr2, i31, zzslVar2);
                b9 = zzslVar2.zza;
            } else {
                b9 = b10;
                i12 = i31;
            }
            int i32 = b9 >>> 3;
            int i33 = b9 & 7;
            if (i32 > i27) {
                zzx = zzwnVar.zzy(i32, i29 / 3);
            } else {
                zzx = zzwnVar.zzx(i32);
            }
            int i34 = zzx;
            if (i34 == i25) {
                i13 = i12;
                i14 = i32;
                i15 = i25;
                unsafe = unsafe2;
                i16 = 0;
            } else {
                int i35 = zzwnVar.zzc[i34 + 1];
                int zzB = zzB(i35);
                long j10 = i35 & i24;
                if (zzB <= 17) {
                    int i36 = zzwnVar.zzc[i34 + 2];
                    int i37 = 1 << (i36 >>> 20);
                    i24 = 1048575;
                    int i38 = i36 & 1048575;
                    if (i38 != i28) {
                        if (i28 != 1048575) {
                            unsafe2.putInt(t10, i28, i30);
                            i24 = 1048575;
                        }
                        if (i38 != i24) {
                            i30 = unsafe2.getInt(t10, i38);
                        }
                        i28 = i38;
                    }
                    switch (zzB) {
                        case 0:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i17 = i34;
                            i18 = i30;
                            if (i33 == 1) {
                                zzxy.zzo(t10, j10, Double.longBitsToDouble(zzsm.zzo(bArr2, i12)));
                                i26 = i12 + 8;
                                i30 = i18 | i37;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            } else {
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            }
                        case 1:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i18 = i30;
                            i17 = i34;
                            if (i33 == 5) {
                                zzxy.zzp(t10, j10, Float.intBitsToFloat(zzsm.zzb(bArr2, i12)));
                                i26 = i12 + 4;
                                i30 = i18 | i37;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            } else {
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i17 = i34;
                            i18 = i30;
                            if (i33 == 0) {
                                zzm = zzsm.zzm(bArr2, i12, zzslVar2);
                                unsafe2.putLong(t7, j10, zzslVar2.zzb);
                                i30 = i18 | i37;
                                i29 = i17;
                                i26 = zzm;
                                i27 = i14;
                                i25 = -1;
                                break;
                            } else {
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            }
                        case 4:
                        case 11:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i17 = i34;
                            i18 = i30;
                            if (i33 == 0) {
                                i26 = zzsm.zzj(bArr2, i12, zzslVar2);
                                unsafe2.putInt(t10, j10, zzslVar2.zza);
                                i30 = i18 | i37;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            } else {
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i17 = i34;
                            i18 = i30;
                            if (i33 == 1) {
                                unsafe2.putLong(t7, j10, zzsm.zzo(bArr2, i12));
                                i26 = i12 + 8;
                                i30 = i18 | i37;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            } else {
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i18 = i30;
                            i17 = i34;
                            if (i33 == 5) {
                                unsafe2.putInt(t10, j10, zzsm.zzb(bArr2, i12));
                                i26 = i12 + 4;
                                i30 = i18 | i37;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            } else {
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            }
                        case 7:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i17 = i34;
                            boolean z10 = true;
                            i18 = i30;
                            if (i33 == 0) {
                                int zzm2 = zzsm.zzm(bArr2, i12, zzslVar2);
                                if (zzslVar2.zzb == 0) {
                                    z10 = false;
                                }
                                zzxy.zzm(t10, j10, z10);
                                i30 = i18 | i37;
                                i26 = zzm2;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            } else {
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            }
                        case 8:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i17 = i34;
                            i18 = i30;
                            if (i33 == 2) {
                                if ((536870912 & i35) == 0) {
                                    i26 = zzsm.zzg(bArr2, i12, zzslVar2);
                                } else {
                                    i26 = zzsm.zzh(bArr2, i12, zzslVar2);
                                }
                                unsafe2.putObject(t10, j10, zzslVar2.zzc);
                                i30 = i18 | i37;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            } else {
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            }
                        case 9:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i17 = i34;
                            if (i33 != 2) {
                                i18 = i30;
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            } else {
                                zzd = zzsm.zzd(zzwnVar.zzF(i17), bArr2, i12, i23, zzslVar2);
                                Object object = unsafe2.getObject(t10, j10);
                                if (object == null) {
                                    unsafe2.putObject(t10, j10, zzslVar2.zzc);
                                } else {
                                    unsafe2.putObject(t10, j10, zzvi.zzg(object, zzslVar2.zzc));
                                }
                                i30 |= i37;
                                i26 = zzd;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            }
                        case 10:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i17 = i34;
                            if (i33 != 2) {
                                i18 = i30;
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            } else {
                                zzd = zzsm.zza(bArr2, i12, zzslVar2);
                                unsafe2.putObject(t10, j10, zzslVar2.zzc);
                                i30 |= i37;
                                i26 = zzd;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            }
                        case 12:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i17 = i34;
                            if (i33 != 0) {
                                i18 = i30;
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            } else {
                                zzd = zzsm.zzj(bArr2, i12, zzslVar2);
                                unsafe2.putInt(t10, j10, zzslVar2.zza);
                                i30 |= i37;
                                i26 = zzd;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            }
                        case 15:
                            i14 = i32;
                            zzslVar2 = zzslVar;
                            i17 = i34;
                            if (i33 != 0) {
                                i18 = i30;
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            } else {
                                i26 = zzsm.zzj(bArr2, i12, zzslVar2);
                                unsafe2.putInt(t10, j10, zztj.zzs(zzslVar2.zza));
                                i30 |= i37;
                                i29 = i17;
                                i27 = i14;
                                i25 = -1;
                                break;
                            }
                        case 16:
                            if (i33 != 0) {
                                i14 = i32;
                                i17 = i34;
                                i18 = i30;
                                i30 = i18;
                                i13 = i12;
                                i16 = i17;
                                unsafe = unsafe2;
                                i15 = -1;
                                break;
                            } else {
                                zzslVar2 = zzslVar;
                                zzm = zzsm.zzm(bArr2, i12, zzslVar2);
                                i17 = i34;
                                i14 = i32;
                                unsafe2.putLong(t7, j10, zztj.zzt(zzslVar2.zzb));
                                i30 |= i37;
                                i29 = i17;
                                i26 = zzm;
                                i27 = i14;
                                i25 = -1;
                                break;
                            }
                        default:
                            i14 = i32;
                            i17 = i34;
                            i18 = i30;
                            i30 = i18;
                            i13 = i12;
                            i16 = i17;
                            unsafe = unsafe2;
                            i15 = -1;
                            break;
                    }
                } else {
                    i14 = i32;
                    int i39 = i30;
                    i24 = 1048575;
                    zzslVar2 = zzslVar;
                    if (zzB == 27) {
                        if (i33 == 2) {
                            zzvh zzvhVar = (zzvh) unsafe2.getObject(t10, j10);
                            if (!zzvhVar.zzc()) {
                                int size = zzvhVar.size();
                                if (size == 0) {
                                    i22 = 10;
                                } else {
                                    i22 = size + size;
                                }
                                zzvhVar = zzvhVar.zzd(i22);
                                unsafe2.putObject(t10, j10, zzvhVar);
                            }
                            i26 = zzsm.zze(zzwnVar.zzF(i34), b9, bArr, i12, i11, zzvhVar, zzslVar);
                            i29 = i34;
                            i30 = i39;
                            i27 = i14;
                            i25 = -1;
                            zzwnVar = this;
                        } else {
                            i21 = i12;
                            i19 = i28;
                            i16 = i34;
                            unsafe = unsafe2;
                            i20 = i39;
                            i15 = -1;
                        }
                    } else if (zzB <= 49) {
                        i20 = i39;
                        int i40 = i12;
                        i19 = i28;
                        i16 = i34;
                        i15 = -1;
                        unsafe = unsafe2;
                        i26 = zzw(t7, bArr, i12, i11, b9, i14, i33, i34, i35, zzB, j10, zzslVar);
                    } else {
                        i19 = i28;
                        i16 = i34;
                        unsafe = unsafe2;
                        i20 = i39;
                        i15 = -1;
                        i21 = i12;
                        if (zzB == 50) {
                            if (i33 == 2) {
                                i26 = zzt(t7, bArr, i21, i11, i16, j10, zzslVar);
                            }
                        } else {
                            i26 = zzu(t7, bArr, i21, i11, b9, i14, i33, i35, zzB, j10, i16, zzslVar);
                        }
                    }
                    i13 = i21;
                    i30 = i20;
                    i28 = i19;
                }
                i25 = i15;
                unsafe2 = unsafe;
                i24 = 1048575;
            }
            i26 = zzsm.zzi(b9, bArr, i13, i11, zzd(t7), zzslVar);
            zzwnVar = this;
            t10 = t7;
            bArr2 = bArr;
            i23 = i11;
            zzslVar2 = zzslVar;
            i29 = i16;
            i27 = i14;
            i25 = i15;
            unsafe2 = unsafe;
            i24 = 1048575;
        }
        int i41 = i30;
        Unsafe unsafe3 = unsafe2;
        if (i28 != i24) {
            unsafe3.putInt(t7, i28, i41);
        }
        if (i26 == i11) {
            return i26;
        }
        throw zzvk.zzg();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0037. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    private final int zzw(T t7, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, zzsl zzslVar) {
        int i17;
        int i18;
        int i19;
        int i20;
        int zzj;
        int i21 = i10;
        Unsafe unsafe = zzb;
        zzvh zzvhVar = (zzvh) unsafe.getObject(t7, j11);
        if (!zzvhVar.zzc()) {
            int size = zzvhVar.size();
            zzvhVar = zzvhVar.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(t7, j11, zzvhVar);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    zzug zzugVar = (zzug) zzvhVar;
                    int zzj2 = zzsm.zzj(bArr, i21, zzslVar);
                    int i22 = zzslVar.zza + zzj2;
                    while (zzj2 < i22) {
                        zzugVar.zze(Double.longBitsToDouble(zzsm.zzo(bArr, zzj2)));
                        zzj2 += 8;
                    }
                    if (zzj2 == i22) {
                        return zzj2;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 1) {
                    zzug zzugVar2 = (zzug) zzvhVar;
                    zzugVar2.zze(Double.longBitsToDouble(zzsm.zzo(bArr, i10)));
                    while (true) {
                        i17 = i21 + 8;
                        if (i17 < i11) {
                            i21 = zzsm.zzj(bArr, i17, zzslVar);
                            if (i12 == zzslVar.zza) {
                                zzugVar2.zze(Double.longBitsToDouble(zzsm.zzo(bArr, i21)));
                            }
                        }
                    }
                    return i17;
                }
                return i21;
            case 19:
            case 36:
                if (i14 == 2) {
                    zzuq zzuqVar = (zzuq) zzvhVar;
                    int zzj3 = zzsm.zzj(bArr, i21, zzslVar);
                    int i23 = zzslVar.zza + zzj3;
                    while (zzj3 < i23) {
                        zzuqVar.zze(Float.intBitsToFloat(zzsm.zzb(bArr, zzj3)));
                        zzj3 += 4;
                    }
                    if (zzj3 == i23) {
                        return zzj3;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 5) {
                    zzuq zzuqVar2 = (zzuq) zzvhVar;
                    zzuqVar2.zze(Float.intBitsToFloat(zzsm.zzb(bArr, i10)));
                    while (true) {
                        i18 = i21 + 4;
                        if (i18 < i11) {
                            i21 = zzsm.zzj(bArr, i18, zzslVar);
                            if (i12 == zzslVar.zza) {
                                zzuqVar2.zze(Float.intBitsToFloat(zzsm.zzb(bArr, i21)));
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
                    zzvz zzvzVar = (zzvz) zzvhVar;
                    int zzj4 = zzsm.zzj(bArr, i21, zzslVar);
                    int i24 = zzslVar.zza + zzj4;
                    while (zzj4 < i24) {
                        zzj4 = zzsm.zzm(bArr, zzj4, zzslVar);
                        zzvzVar.zzf(zzslVar.zzb);
                    }
                    if (zzj4 == i24) {
                        return zzj4;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 0) {
                    zzvz zzvzVar2 = (zzvz) zzvhVar;
                    int zzm = zzsm.zzm(bArr, i21, zzslVar);
                    zzvzVar2.zzf(zzslVar.zzb);
                    while (zzm < i11) {
                        int zzj5 = zzsm.zzj(bArr, zzm, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return zzm;
                        }
                        zzm = zzsm.zzm(bArr, zzj5, zzslVar);
                        zzvzVar2.zzf(zzslVar.zzb);
                    }
                    return zzm;
                }
                return i21;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return zzsm.zzf(bArr, i21, zzvhVar, zzslVar);
                }
                if (i14 == 0) {
                    return zzsm.zzl(i12, bArr, i10, i11, zzvhVar, zzslVar);
                }
                return i21;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    zzvz zzvzVar3 = (zzvz) zzvhVar;
                    int zzj6 = zzsm.zzj(bArr, i21, zzslVar);
                    int i25 = zzslVar.zza + zzj6;
                    while (zzj6 < i25) {
                        zzvzVar3.zzf(zzsm.zzo(bArr, zzj6));
                        zzj6 += 8;
                    }
                    if (zzj6 == i25) {
                        return zzj6;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 1) {
                    zzvz zzvzVar4 = (zzvz) zzvhVar;
                    zzvzVar4.zzf(zzsm.zzo(bArr, i10));
                    while (true) {
                        i19 = i21 + 8;
                        if (i19 < i11) {
                            i21 = zzsm.zzj(bArr, i19, zzslVar);
                            if (i12 == zzslVar.zza) {
                                zzvzVar4.zzf(zzsm.zzo(bArr, i21));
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
                    zzva zzvaVar = (zzva) zzvhVar;
                    int zzj7 = zzsm.zzj(bArr, i21, zzslVar);
                    int i26 = zzslVar.zza + zzj7;
                    while (zzj7 < i26) {
                        zzvaVar.zzh(zzsm.zzb(bArr, zzj7));
                        zzj7 += 4;
                    }
                    if (zzj7 == i26) {
                        return zzj7;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 5) {
                    zzva zzvaVar2 = (zzva) zzvhVar;
                    zzvaVar2.zzh(zzsm.zzb(bArr, i10));
                    while (true) {
                        i20 = i21 + 4;
                        if (i20 < i11) {
                            i21 = zzsm.zzj(bArr, i20, zzslVar);
                            if (i12 == zzslVar.zza) {
                                zzvaVar2.zzh(zzsm.zzb(bArr, i21));
                            }
                        }
                    }
                    return i20;
                }
                return i21;
            case 25:
            case 42:
                if (i14 == 2) {
                    zzsr zzsrVar = (zzsr) zzvhVar;
                    zzj = zzsm.zzj(bArr, i21, zzslVar);
                    int i27 = zzslVar.zza + zzj;
                    while (zzj < i27) {
                        zzj = zzsm.zzm(bArr, zzj, zzslVar);
                        zzsrVar.zze(zzslVar.zzb != 0);
                    }
                    if (zzj != i27) {
                        throw zzvk.zzj();
                    }
                    return zzj;
                }
                if (i14 == 0) {
                    zzsr zzsrVar2 = (zzsr) zzvhVar;
                    int zzm2 = zzsm.zzm(bArr, i21, zzslVar);
                    zzsrVar2.zze(zzslVar.zzb != 0);
                    while (zzm2 < i11) {
                        int zzj8 = zzsm.zzj(bArr, zzm2, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return zzm2;
                        }
                        zzm2 = zzsm.zzm(bArr, zzj8, zzslVar);
                        zzsrVar2.zze(zzslVar.zzb != 0);
                    }
                    return zzm2;
                }
                return i21;
            case 26:
                if (i14 == 2) {
                    if ((j10 & 536870912) == 0) {
                        int zzj9 = zzsm.zzj(bArr, i21, zzslVar);
                        int i28 = zzslVar.zza;
                        if (i28 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i28 == 0) {
                            zzvhVar.add("");
                        } else {
                            zzvhVar.add(new String(bArr, zzj9, i28, zzvi.zza));
                            zzj9 += i28;
                        }
                        while (zzj9 < i11) {
                            int zzj10 = zzsm.zzj(bArr, zzj9, zzslVar);
                            if (i12 != zzslVar.zza) {
                                return zzj9;
                            }
                            zzj9 = zzsm.zzj(bArr, zzj10, zzslVar);
                            int i29 = zzslVar.zza;
                            if (i29 < 0) {
                                throw zzvk.zzf();
                            }
                            if (i29 == 0) {
                                zzvhVar.add("");
                            } else {
                                zzvhVar.add(new String(bArr, zzj9, i29, zzvi.zza));
                                zzj9 += i29;
                            }
                        }
                        return zzj9;
                    }
                    int zzj11 = zzsm.zzj(bArr, i21, zzslVar);
                    int i30 = zzslVar.zza;
                    if (i30 < 0) {
                        throw zzvk.zzf();
                    }
                    if (i30 == 0) {
                        zzvhVar.add("");
                    } else {
                        int i31 = zzj11 + i30;
                        if (zzyd.zzf(bArr, zzj11, i31)) {
                            zzvhVar.add(new String(bArr, zzj11, i30, zzvi.zza));
                            zzj11 = i31;
                        } else {
                            throw zzvk.zzd();
                        }
                    }
                    while (zzj11 < i11) {
                        int zzj12 = zzsm.zzj(bArr, zzj11, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return zzj11;
                        }
                        zzj11 = zzsm.zzj(bArr, zzj12, zzslVar);
                        int i32 = zzslVar.zza;
                        if (i32 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i32 == 0) {
                            zzvhVar.add("");
                        } else {
                            int i33 = zzj11 + i32;
                            if (zzyd.zzf(bArr, zzj11, i33)) {
                                zzvhVar.add(new String(bArr, zzj11, i32, zzvi.zza));
                                zzj11 = i33;
                            } else {
                                throw zzvk.zzd();
                            }
                        }
                    }
                    return zzj11;
                }
                return i21;
            case 27:
                if (i14 == 2) {
                    return zzsm.zze(zzF(i15), i12, bArr, i10, i11, zzvhVar, zzslVar);
                }
                return i21;
            case 28:
                if (i14 == 2) {
                    int zzj13 = zzsm.zzj(bArr, i21, zzslVar);
                    int i34 = zzslVar.zza;
                    if (i34 >= 0) {
                        if (i34 > bArr.length - zzj13) {
                            throw zzvk.zzj();
                        }
                        if (i34 == 0) {
                            zzvhVar.add(zztd.zzb);
                        } else {
                            zzvhVar.add(zztd.zzn(bArr, zzj13, i34));
                            zzj13 += i34;
                        }
                        while (zzj13 < i11) {
                            int zzj14 = zzsm.zzj(bArr, zzj13, zzslVar);
                            if (i12 != zzslVar.zza) {
                                return zzj13;
                            }
                            zzj13 = zzsm.zzj(bArr, zzj14, zzslVar);
                            int i35 = zzslVar.zza;
                            if (i35 >= 0) {
                                if (i35 > bArr.length - zzj13) {
                                    throw zzvk.zzj();
                                }
                                if (i35 == 0) {
                                    zzvhVar.add(zztd.zzb);
                                } else {
                                    zzvhVar.add(zztd.zzn(bArr, zzj13, i35));
                                    zzj13 += i35;
                                }
                            } else {
                                throw zzvk.zzf();
                            }
                        }
                        return zzj13;
                    }
                    throw zzvk.zzf();
                }
                return i21;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        zzj = zzsm.zzl(i12, bArr, i10, i11, zzvhVar, zzslVar);
                    }
                    return i21;
                }
                zzj = zzsm.zzf(bArr, i21, zzvhVar, zzslVar);
                zzuz zzuzVar = (zzuz) t7;
                zzxp zzxpVar = zzuzVar.zzc;
                if (zzxpVar == zzxp.zzc()) {
                    zzxpVar = null;
                }
                Object zzC = zzwz.zzC(i13, zzvhVar, zzE(i15), zzxpVar, this.zzo);
                if (zzC != null) {
                    zzuzVar.zzc = (zzxp) zzC;
                    return zzj;
                }
                return zzj;
            case 33:
            case 47:
                if (i14 == 2) {
                    zzva zzvaVar3 = (zzva) zzvhVar;
                    int zzj15 = zzsm.zzj(bArr, i21, zzslVar);
                    int i36 = zzslVar.zza + zzj15;
                    while (zzj15 < i36) {
                        zzj15 = zzsm.zzj(bArr, zzj15, zzslVar);
                        zzvaVar3.zzh(zztj.zzs(zzslVar.zza));
                    }
                    if (zzj15 == i36) {
                        return zzj15;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 0) {
                    zzva zzvaVar4 = (zzva) zzvhVar;
                    int zzj16 = zzsm.zzj(bArr, i21, zzslVar);
                    zzvaVar4.zzh(zztj.zzs(zzslVar.zza));
                    while (zzj16 < i11) {
                        int zzj17 = zzsm.zzj(bArr, zzj16, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return zzj16;
                        }
                        zzj16 = zzsm.zzj(bArr, zzj17, zzslVar);
                        zzvaVar4.zzh(zztj.zzs(zzslVar.zza));
                    }
                    return zzj16;
                }
                return i21;
            case 34:
            case 48:
                if (i14 == 2) {
                    zzvz zzvzVar5 = (zzvz) zzvhVar;
                    int zzj18 = zzsm.zzj(bArr, i21, zzslVar);
                    int i37 = zzslVar.zza + zzj18;
                    while (zzj18 < i37) {
                        zzj18 = zzsm.zzm(bArr, zzj18, zzslVar);
                        zzvzVar5.zzf(zztj.zzt(zzslVar.zzb));
                    }
                    if (zzj18 == i37) {
                        return zzj18;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 0) {
                    zzvz zzvzVar6 = (zzvz) zzvhVar;
                    int zzm3 = zzsm.zzm(bArr, i21, zzslVar);
                    zzvzVar6.zzf(zztj.zzt(zzslVar.zzb));
                    while (zzm3 < i11) {
                        int zzj19 = zzsm.zzj(bArr, zzm3, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return zzm3;
                        }
                        zzm3 = zzsm.zzm(bArr, zzj19, zzslVar);
                        zzvzVar6.zzf(zztj.zzt(zzslVar.zzb));
                    }
                    return zzm3;
                }
                return i21;
            default:
                if (i14 == 3) {
                    zzwx zzF = zzF(i15);
                    int i38 = (i12 & (-8)) | 4;
                    int zzc = zzsm.zzc(zzF, bArr, i10, i11, i38, zzslVar);
                    zzvhVar.add(zzslVar.zzc);
                    while (zzc < i11) {
                        int zzj20 = zzsm.zzj(bArr, zzc, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return zzc;
                        }
                        zzc = zzsm.zzc(zzF, bArr, zzj20, i11, i38, zzslVar);
                        zzvhVar.add(zzslVar.zzc);
                    }
                    return zzc;
                }
                return i21;
        }
    }

    private final int zzx(int i10) {
        if (i10 >= this.zze && i10 <= this.zzf) {
            return zzA(i10, 0);
        }
        return -1;
    }

    private final int zzy(int i10, int i11) {
        if (i10 >= this.zze && i10 <= this.zzf) {
            return zzA(i10, i11);
        }
        return -1;
    }

    private final int zzz(int i10) {
        return this.zzc[i10 + 2];
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zza(T t7) {
        if (this.zzj) {
            return zzr(t7);
        }
        return zzq(t7);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001a. Please report as an issue. */
    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zzb(T t7) {
        int i10;
        int zzc;
        int i11;
        int zzc2;
        int length = this.zzc.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int zzC = zzC(i13);
            int i14 = this.zzc[i13];
            long j10 = 1048575 & zzC;
            int i15 = 37;
            switch (zzB(zzC)) {
                case 0:
                    i10 = i12 * 53;
                    zzc = zzvi.zzc(Double.doubleToLongBits(zzxy.zza(t7, j10)));
                    i12 = zzc + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    zzc = Float.floatToIntBits(zzxy.zzb(t7, j10));
                    i12 = zzc + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    zzc = zzvi.zzc(zzxy.zzd(t7, j10));
                    i12 = zzc + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    zzc = zzvi.zzc(zzxy.zzd(t7, j10));
                    i12 = zzc + i10;
                    break;
                case 4:
                    i11 = i12 * 53;
                    zzc2 = zzxy.zzc(t7, j10);
                    i12 = i11 + zzc2;
                    break;
                case 5:
                    i10 = i12 * 53;
                    zzc = zzvi.zzc(zzxy.zzd(t7, j10));
                    i12 = zzc + i10;
                    break;
                case 6:
                    i11 = i12 * 53;
                    zzc2 = zzxy.zzc(t7, j10);
                    i12 = i11 + zzc2;
                    break;
                case 7:
                    i10 = i12 * 53;
                    zzc = zzvi.zza(zzxy.zzw(t7, j10));
                    i12 = zzc + i10;
                    break;
                case 8:
                    i10 = i12 * 53;
                    zzc = ((String) zzxy.zzf(t7, j10)).hashCode();
                    i12 = zzc + i10;
                    break;
                case 9:
                    Object zzf = zzxy.zzf(t7, j10);
                    if (zzf != null) {
                        i15 = zzf.hashCode();
                    }
                    i12 = (i12 * 53) + i15;
                    break;
                case 10:
                    i10 = i12 * 53;
                    zzc = zzxy.zzf(t7, j10).hashCode();
                    i12 = zzc + i10;
                    break;
                case 11:
                    i11 = i12 * 53;
                    zzc2 = zzxy.zzc(t7, j10);
                    i12 = i11 + zzc2;
                    break;
                case 12:
                    i11 = i12 * 53;
                    zzc2 = zzxy.zzc(t7, j10);
                    i12 = i11 + zzc2;
                    break;
                case 13:
                    i11 = i12 * 53;
                    zzc2 = zzxy.zzc(t7, j10);
                    i12 = i11 + zzc2;
                    break;
                case 14:
                    i10 = i12 * 53;
                    zzc = zzvi.zzc(zzxy.zzd(t7, j10));
                    i12 = zzc + i10;
                    break;
                case 15:
                    i11 = i12 * 53;
                    zzc2 = zzxy.zzc(t7, j10);
                    i12 = i11 + zzc2;
                    break;
                case 16:
                    i10 = i12 * 53;
                    zzc = zzvi.zzc(zzxy.zzd(t7, j10));
                    i12 = zzc + i10;
                    break;
                case 17:
                    Object zzf2 = zzxy.zzf(t7, j10);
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
                    zzc = zzxy.zzf(t7, j10).hashCode();
                    i12 = zzc + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    zzc = zzxy.zzf(t7, j10).hashCode();
                    i12 = zzc + i10;
                    break;
                case 51:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzvi.zzc(Double.doubleToLongBits(zzo(t7, j10)));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = Float.floatToIntBits(zzp(t7, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzvi.zzc(zzD(t7, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzvi.zzc(zzD(t7, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzs(t7, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzvi.zzc(zzD(t7, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzs(t7, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzvi.zza(zzU(t7, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = ((String) zzxy.zzf(t7, j10)).hashCode();
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzxy.zzf(t7, j10).hashCode();
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzxy.zzf(t7, j10).hashCode();
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzs(t7, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzs(t7, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzs(t7, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzvi.zzc(zzD(t7, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc2 = zzs(t7, j10);
                        i12 = i11 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzvi.zzc(zzD(t7, j10));
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(t7, i14, i13)) {
                        i10 = i12 * 53;
                        zzc = zzxy.zzf(t7, j10).hashCode();
                        i12 = zzc + i10;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = this.zzo.zzd(t7).hashCode() + (i12 * 53);
        if (this.zzh) {
            return (hashCode * 53) + this.zzp.zzb(t7).zza.hashCode();
        }
        return hashCode;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:141:0x0091. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:77:0x042f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x053b  */
    /* JADX WARN: Type inference failed for: r13v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzc(T t7, byte[] bArr, int i10, int i11, int i12, zzsl zzslVar) {
        Unsafe unsafe;
        int i13;
        int i14;
        T t10;
        zzwn<T> zzwnVar;
        int i15;
        int i16;
        int i17;
        int i18;
        int zzx;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z10;
        T t11;
        byte[] bArr2;
        zzsl zzslVar2;
        int i25;
        int i26;
        int i27;
        T t12;
        Object valueOf;
        int ordinal;
        Object zze;
        T t13;
        int i28;
        int i29;
        int i30;
        boolean z11;
        int i31;
        int zzm;
        int i32;
        int i33;
        int i34;
        zzwn<T> zzwnVar2 = this;
        T t14 = t7;
        byte[] bArr3 = bArr;
        int i35 = i11;
        int i36 = i12;
        zzsl zzslVar3 = zzslVar;
        Unsafe unsafe2 = zzb;
        int i37 = i10;
        int i38 = 0;
        int i39 = 0;
        int i40 = 0;
        int i41 = -1;
        int i42 = 1048575;
        while (true) {
            if (i37 < i35) {
                int i43 = i37 + 1;
                byte b9 = bArr3[i37];
                if (b9 < 0) {
                    i18 = zzsm.zzk(b9, bArr3, i43, zzslVar3);
                    i17 = zzslVar3.zza;
                } else {
                    i17 = b9;
                    i18 = i43;
                }
                int i44 = i17 >>> 3;
                int i45 = i17 & 7;
                if (i44 > i41) {
                    zzx = zzwnVar2.zzy(i44, i39 / 3);
                } else {
                    zzx = zzwnVar2.zzx(i44);
                }
                if (zzx == -1) {
                    i19 = i18;
                    i20 = i17;
                    i21 = i40;
                    i22 = i44;
                    unsafe = unsafe2;
                    i23 = i36;
                    i24 = 0;
                    z10 = true;
                } else {
                    int i46 = zzwnVar2.zzc[zzx + 1];
                    int zzB = zzB(i46);
                    long j10 = i46 & 1048575;
                    int i47 = i17;
                    if (zzB <= 17) {
                        int i48 = zzwnVar2.zzc[zzx + 2];
                        int i49 = 1 << (i48 >>> 20);
                        int i50 = i48 & 1048575;
                        if (i50 != i42) {
                            if (i42 != 1048575) {
                                unsafe2.putInt(t14, i42, i40);
                            }
                            i40 = unsafe2.getInt(t14, i50);
                            i28 = i50;
                        } else {
                            i28 = i42;
                        }
                        int i51 = i40;
                        switch (zzB) {
                            case 0:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                z11 = true;
                                i31 = zzx;
                                i19 = i18;
                                if (i45 != 1) {
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i52 = i29;
                                    i21 = i51;
                                    i42 = i52;
                                    break;
                                } else {
                                    zzxy.zzo(t14, j10, Double.longBitsToDouble(zzsm.zzo(bArr3, i19)));
                                    i37 = i19 + 8;
                                    i40 = i51 | i49;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 1:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                i31 = zzx;
                                i19 = i18;
                                if (i45 != 5) {
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i522 = i29;
                                    i21 = i51;
                                    i42 = i522;
                                    break;
                                } else {
                                    zzxy.zzp(t14, j10, Float.intBitsToFloat(zzsm.zzb(bArr3, i19)));
                                    i37 = i19 + 4;
                                    i40 = i51 | i49;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 2:
                            case 3:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                i31 = zzx;
                                i19 = i18;
                                if (i45 != 0) {
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i5222 = i29;
                                    i21 = i51;
                                    i42 = i5222;
                                    break;
                                } else {
                                    zzm = zzsm.zzm(bArr3, i19, zzslVar3);
                                    unsafe2.putLong(t7, j10, zzslVar3.zzb);
                                    i40 = i51 | i49;
                                    i37 = zzm;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 4:
                            case 11:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                i31 = zzx;
                                i19 = i18;
                                if (i45 != 0) {
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i52222 = i29;
                                    i21 = i51;
                                    i42 = i52222;
                                    break;
                                } else {
                                    i37 = zzsm.zzj(bArr3, i19, zzslVar3);
                                    unsafe2.putInt(t14, j10, zzslVar3.zza);
                                    i40 = i51 | i49;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 5:
                            case 14:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                z11 = true;
                                i31 = zzx;
                                if (i45 != 1) {
                                    i19 = i18;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i522222 = i29;
                                    i21 = i51;
                                    i42 = i522222;
                                    break;
                                } else {
                                    unsafe2.putLong(t7, j10, zzsm.zzo(bArr3, i18));
                                    i37 = i18 + 8;
                                    i40 = i51 | i49;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 6:
                            case 13:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                i31 = zzx;
                                if (i45 != 5) {
                                    i19 = i18;
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i5222222 = i29;
                                    i21 = i51;
                                    i42 = i5222222;
                                    break;
                                } else {
                                    unsafe2.putInt(t14, j10, zzsm.zzb(bArr3, i18));
                                    i37 = i18 + 4;
                                    i40 = i51 | i49;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 7:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                i31 = zzx;
                                if (i45 != 0) {
                                    i19 = i18;
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i52222222 = i29;
                                    i21 = i51;
                                    i42 = i52222222;
                                    break;
                                } else {
                                    i37 = zzsm.zzm(bArr3, i18, zzslVar3);
                                    zzxy.zzm(t14, j10, zzslVar3.zzb != 0);
                                    i40 = i51 | i49;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 8:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                i31 = zzx;
                                if (i45 != 2) {
                                    i19 = i18;
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i522222222 = i29;
                                    i21 = i51;
                                    i42 = i522222222;
                                    break;
                                } else {
                                    if ((i46 & 536870912) == 0) {
                                        i37 = zzsm.zzg(bArr3, i18, zzslVar3);
                                    } else {
                                        i37 = zzsm.zzh(bArr3, i18, zzslVar3);
                                    }
                                    unsafe2.putObject(t14, j10, zzslVar3.zzc);
                                    i40 = i51 | i49;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 9:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                i31 = zzx;
                                if (i45 != 2) {
                                    i19 = i18;
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i5222222222 = i29;
                                    i21 = i51;
                                    i42 = i5222222222;
                                    break;
                                } else {
                                    i37 = zzsm.zzd(zzwnVar2.zzF(i31), bArr3, i18, i35, zzslVar3);
                                    if ((i51 & i49) == 0) {
                                        unsafe2.putObject(t14, j10, zzslVar3.zzc);
                                    } else {
                                        unsafe2.putObject(t14, j10, zzvi.zzg(unsafe2.getObject(t14, j10), zzslVar3.zzc));
                                    }
                                    i40 = i51 | i49;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 10:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                i31 = zzx;
                                if (i45 != 2) {
                                    i19 = i18;
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i52222222222 = i29;
                                    i21 = i51;
                                    i42 = i52222222222;
                                    break;
                                } else {
                                    i37 = zzsm.zza(bArr3, i18, zzslVar3);
                                    unsafe2.putObject(t14, j10, zzslVar3.zzc);
                                    i40 = i51 | i49;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 12:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                i31 = zzx;
                                if (i45 != 0) {
                                    i19 = i18;
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i522222222222 = i29;
                                    i21 = i51;
                                    i42 = i522222222222;
                                    break;
                                } else {
                                    i37 = zzsm.zzj(bArr3, i18, zzslVar3);
                                    int i53 = zzslVar3.zza;
                                    zzvd zzE = zzwnVar2.zzE(i31);
                                    if (zzE != null && !zzE.zza(i53)) {
                                        zzd(t7).zzh(i30, Long.valueOf(i53));
                                        i40 = i51;
                                        i39 = i31;
                                        i38 = i30;
                                        i42 = i29;
                                        i41 = i44;
                                        i36 = i12;
                                    } else {
                                        unsafe2.putInt(t14, j10, i53);
                                        i40 = i51 | i49;
                                        i39 = i31;
                                        i38 = i30;
                                        i42 = i29;
                                        i41 = i44;
                                        i36 = i12;
                                    }
                                }
                                break;
                            case 15:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                i31 = zzx;
                                if (i45 != 0) {
                                    i19 = i18;
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i5222222222222 = i29;
                                    i21 = i51;
                                    i42 = i5222222222222;
                                    break;
                                } else {
                                    i37 = zzsm.zzj(bArr3, i18, zzslVar3);
                                    unsafe2.putInt(t14, j10, zztj.zzs(zzslVar3.zza));
                                    i40 = i51 | i49;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            case 16:
                                if (i45 != 0) {
                                    i29 = i28;
                                    i30 = i47;
                                    i31 = zzx;
                                    i19 = i18;
                                    z11 = true;
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i52222222222222 = i29;
                                    i21 = i51;
                                    i42 = i52222222222222;
                                    break;
                                } else {
                                    zzslVar3 = zzslVar;
                                    zzm = zzsm.zzm(bArr3, i18, zzslVar3);
                                    i30 = i47;
                                    i29 = i28;
                                    i31 = zzx;
                                    unsafe2.putLong(t7, j10, zztj.zzt(zzslVar3.zzb));
                                    i40 = i51 | i49;
                                    i37 = zzm;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                            default:
                                zzslVar3 = zzslVar;
                                i29 = i28;
                                i30 = i47;
                                z11 = true;
                                i31 = zzx;
                                i19 = i18;
                                if (i45 != 3) {
                                    i23 = i12;
                                    z10 = z11;
                                    i24 = i31;
                                    unsafe = unsafe2;
                                    i20 = i30;
                                    i22 = i44;
                                    int i522222222222222 = i29;
                                    i21 = i51;
                                    i42 = i522222222222222;
                                    break;
                                } else {
                                    i37 = zzsm.zzc(zzwnVar2.zzF(i31), bArr, i19, i11, (i44 << 3) | 4, zzslVar);
                                    if ((i51 & i49) == 0) {
                                        unsafe2.putObject(t14, j10, zzslVar3.zzc);
                                    } else {
                                        unsafe2.putObject(t14, j10, zzvi.zzg(unsafe2.getObject(t14, j10), zzslVar3.zzc));
                                    }
                                    i40 = i51 | i49;
                                    bArr3 = bArr;
                                    i35 = i11;
                                    i39 = i31;
                                    i38 = i30;
                                    i42 = i29;
                                    i41 = i44;
                                    i36 = i12;
                                }
                        }
                    } else {
                        int i54 = zzx;
                        int i55 = i18;
                        if (zzB != 27) {
                            i21 = i40;
                            i32 = i42;
                            if (zzB <= 49) {
                                z10 = true;
                                i34 = i47;
                                i24 = i54;
                                i22 = i44;
                                unsafe = unsafe2;
                                i23 = i12;
                                i37 = zzw(t7, bArr, i55, i11, i47, i44, i45, i54, i46, zzB, j10, zzslVar);
                                if (i37 != i55) {
                                    t14 = t7;
                                    bArr3 = bArr;
                                    i38 = i34;
                                    i35 = i11;
                                    zzslVar3 = zzslVar;
                                    i36 = i23;
                                    i39 = i24;
                                    i40 = i21;
                                    i42 = i32;
                                    i41 = i22;
                                    unsafe2 = unsafe;
                                    zzwnVar2 = this;
                                } else {
                                    i20 = i34;
                                    i19 = i37;
                                    i42 = i32;
                                }
                            } else {
                                i23 = i12;
                                z10 = true;
                                i33 = i55;
                                i34 = i47;
                                i24 = i54;
                                unsafe = unsafe2;
                                i22 = i44;
                                if (zzB != 50) {
                                    i37 = zzu(t7, bArr, i33, i11, i34, i22, i45, i46, zzB, j10, i24, zzslVar);
                                    if (i37 != i33) {
                                        t14 = t7;
                                        bArr3 = bArr;
                                        i38 = i34;
                                        i35 = i11;
                                        zzslVar3 = zzslVar;
                                        i36 = i23;
                                        i39 = i24;
                                        i40 = i21;
                                        i42 = i32;
                                        i41 = i22;
                                        unsafe2 = unsafe;
                                        zzwnVar2 = this;
                                    } else {
                                        i20 = i34;
                                        i19 = i37;
                                        i42 = i32;
                                    }
                                } else if (i45 == 2) {
                                    i37 = zzt(t7, bArr, i33, i11, i24, j10, zzslVar);
                                    if (i37 != i33) {
                                        t14 = t7;
                                        bArr3 = bArr;
                                        i38 = i34;
                                        i35 = i11;
                                        zzslVar3 = zzslVar;
                                        i36 = i23;
                                        i39 = i24;
                                        i40 = i21;
                                        i42 = i32;
                                        i41 = i22;
                                        unsafe2 = unsafe;
                                        zzwnVar2 = this;
                                    } else {
                                        i20 = i34;
                                        i19 = i37;
                                        i42 = i32;
                                    }
                                }
                            }
                        } else if (i45 == 2) {
                            zzvh zzvhVar = (zzvh) unsafe2.getObject(t14, j10);
                            if (!zzvhVar.zzc()) {
                                int size = zzvhVar.size();
                                zzvhVar = zzvhVar.zzd(size == 0 ? 10 : size + size);
                                unsafe2.putObject(t14, j10, zzvhVar);
                            }
                            i37 = zzsm.zze(zzwnVar2.zzF(i54), i47, bArr, i55, i11, zzvhVar, zzslVar);
                            bArr3 = bArr;
                            i35 = i11;
                            i39 = i54;
                            i38 = i47;
                            i40 = i40;
                            i42 = i42;
                            i41 = i44;
                            i36 = i12;
                        } else {
                            i21 = i40;
                            i32 = i42;
                            i23 = i12;
                            z10 = true;
                            i33 = i55;
                            i34 = i47;
                            i24 = i54;
                            unsafe = unsafe2;
                            i22 = i44;
                        }
                        i20 = i34;
                        i19 = i33;
                        i42 = i32;
                    }
                }
                if (i20 != i23 || i23 == 0) {
                    int i56 = i23;
                    if (this.zzh) {
                        zzslVar2 = zzslVar;
                        if (zzslVar2.zzd != zzuj.zza()) {
                            zzwk zzwkVar = this.zzg;
                            zzxo<?, ?> zzxoVar = this.zzo;
                            i26 = i22;
                            zzux zzc = zzslVar2.zzd.zzc(zzwkVar, i26);
                            if (zzc == null) {
                                i37 = zzsm.zzi(i20, bArr, i19, i11, zzd(t7), zzslVar);
                                t13 = t7;
                                bArr2 = bArr;
                            } else {
                                ?? r13 = t7;
                                zzuv zzuvVar = (zzuv) r13;
                                zzuvVar.zzU();
                                zzuo<zzuw> zzuoVar = zzuvVar.zza;
                                zzye zzyeVar = zzc.zzd.zzc;
                                if (zzyeVar == zzye.zzn) {
                                    bArr2 = bArr;
                                    i19 = zzsm.zzj(bArr2, i19, zzslVar2);
                                    zzvc<?> zzvcVar = zzc.zzd.zza;
                                    if (zzyl.zzc(zzslVar2.zza) == null) {
                                        zzxp zzxpVar = zzuvVar.zzc;
                                        if (zzxpVar == zzxp.zzc()) {
                                            zzxpVar = zzxp.zze();
                                            zzuvVar.zzc = zzxpVar;
                                        }
                                        zzwz.zzD(i26, zzslVar2.zza, zzxpVar, zzxoVar);
                                        i37 = i19;
                                        t13 = r13;
                                    } else {
                                        valueOf = Integer.valueOf(zzslVar2.zza);
                                    }
                                } else {
                                    bArr2 = bArr;
                                    switch (zzyeVar.ordinal()) {
                                        case 0:
                                            i25 = i42;
                                            i27 = i11;
                                            valueOf = Double.valueOf(Double.longBitsToDouble(zzsm.zzo(bArr2, i19)));
                                            i19 += 8;
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if ((ordinal != 9 || ordinal == 10) && (zze = zzuoVar.zze(zzc.zzd)) != null) {
                                                valueOf = zzvi.zzg(zze, valueOf);
                                            }
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                        case 1:
                                            i25 = i42;
                                            i27 = i11;
                                            valueOf = Float.valueOf(Float.intBitsToFloat(zzsm.zzb(bArr2, i19)));
                                            i19 += 4;
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if (ordinal != 9) {
                                                break;
                                            }
                                            valueOf = zzvi.zzg(zze, valueOf);
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                        case 2:
                                        case 3:
                                            i25 = i42;
                                            i27 = i11;
                                            i19 = zzsm.zzm(bArr2, i19, zzslVar2);
                                            valueOf = Long.valueOf(zzslVar2.zzb);
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if (ordinal != 9) {
                                            }
                                            valueOf = zzvi.zzg(zze, valueOf);
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                        case 4:
                                        case 12:
                                            i25 = i42;
                                            i27 = i11;
                                            i19 = zzsm.zzj(bArr2, i19, zzslVar2);
                                            valueOf = Integer.valueOf(zzslVar2.zza);
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if (ordinal != 9) {
                                            }
                                            valueOf = zzvi.zzg(zze, valueOf);
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                        case 5:
                                        case 15:
                                            i25 = i42;
                                            i27 = i11;
                                            valueOf = Long.valueOf(zzsm.zzo(bArr2, i19));
                                            i19 += 8;
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if (ordinal != 9) {
                                            }
                                            valueOf = zzvi.zzg(zze, valueOf);
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                        case 6:
                                        case 14:
                                            i25 = i42;
                                            i27 = i11;
                                            valueOf = Integer.valueOf(zzsm.zzb(bArr2, i19));
                                            i19 += 4;
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if (ordinal != 9) {
                                            }
                                            valueOf = zzvi.zzg(zze, valueOf);
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                        case 7:
                                            i25 = i42;
                                            i27 = i11;
                                            i19 = zzsm.zzm(bArr2, i19, zzslVar2);
                                            valueOf = Boolean.valueOf(zzslVar2.zzb != 0 ? z10 : false);
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if (ordinal != 9) {
                                            }
                                            valueOf = zzvi.zzg(zze, valueOf);
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                        case 8:
                                            i25 = i42;
                                            i27 = i11;
                                            i19 = zzsm.zzg(bArr2, i19, zzslVar2);
                                            valueOf = zzslVar2.zzc;
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if (ordinal != 9) {
                                            }
                                            valueOf = zzvi.zzg(zze, valueOf);
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                        case 9:
                                            i25 = i42;
                                            i27 = i11;
                                            i19 = zzsm.zzc(zzwt.zza().zzb(zzc.zzc.getClass()), bArr, i19, i11, (i26 << 3) | 4, zzslVar);
                                            valueOf = zzslVar2.zzc;
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if (ordinal != 9) {
                                            }
                                            valueOf = zzvi.zzg(zze, valueOf);
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                        case 10:
                                            i19 = zzsm.zzd(zzwt.zza().zzb(zzc.zzc.getClass()), bArr2, i19, i11, zzslVar2);
                                            valueOf = zzslVar2.zzc;
                                            i25 = i42;
                                            i27 = i11;
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if (ordinal != 9) {
                                            }
                                            valueOf = zzvi.zzg(zze, valueOf);
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                        case 11:
                                            i19 = zzsm.zza(bArr2, i19, zzslVar2);
                                            valueOf = zzslVar2.zzc;
                                            break;
                                        case 13:
                                            throw new IllegalStateException("Shouldn't reach here.");
                                        case 16:
                                            i19 = zzsm.zzj(bArr2, i19, zzslVar2);
                                            valueOf = Integer.valueOf(zztj.zzs(zzslVar2.zza));
                                            break;
                                        case 17:
                                            i19 = zzsm.zzm(bArr2, i19, zzslVar2);
                                            valueOf = Long.valueOf(zztj.zzt(zzslVar2.zzb));
                                            break;
                                        default:
                                            i25 = i42;
                                            i27 = i11;
                                            valueOf = null;
                                            zzc.zza();
                                            ordinal = zzc.zzd.zzc.ordinal();
                                            if (ordinal != 9) {
                                            }
                                            valueOf = zzvi.zzg(zze, valueOf);
                                            zzuoVar.zzi(zzc.zzd, valueOf);
                                            i37 = i19;
                                            t12 = r13;
                                            i38 = i20;
                                            i41 = i26;
                                            t14 = t12;
                                            bArr3 = bArr2;
                                            i39 = i24;
                                            i40 = i21;
                                            i35 = i27;
                                            zzwnVar2 = this;
                                            i36 = i56;
                                            zzslVar3 = zzslVar2;
                                            unsafe2 = unsafe;
                                            i42 = i25;
                                            break;
                                    }
                                }
                                i25 = i42;
                                i27 = i11;
                                zzc.zza();
                                ordinal = zzc.zzd.zzc.ordinal();
                                if (ordinal != 9) {
                                }
                                valueOf = zzvi.zzg(zze, valueOf);
                                zzuoVar.zzi(zzc.zzd, valueOf);
                                i37 = i19;
                                t12 = r13;
                                i38 = i20;
                                i41 = i26;
                                t14 = t12;
                                bArr3 = bArr2;
                                i39 = i24;
                                i40 = i21;
                                i35 = i27;
                                zzwnVar2 = this;
                                i36 = i56;
                                zzslVar3 = zzslVar2;
                                unsafe2 = unsafe;
                                i42 = i25;
                            }
                            i25 = i42;
                            i27 = i11;
                            t12 = t13;
                            i38 = i20;
                            i41 = i26;
                            t14 = t12;
                            bArr3 = bArr2;
                            i39 = i24;
                            i40 = i21;
                            i35 = i27;
                            zzwnVar2 = this;
                            i36 = i56;
                            zzslVar3 = zzslVar2;
                            unsafe2 = unsafe;
                            i42 = i25;
                        } else {
                            t11 = t7;
                            bArr2 = bArr;
                        }
                    } else {
                        t11 = t7;
                        bArr2 = bArr;
                        zzslVar2 = zzslVar;
                    }
                    i25 = i42;
                    i26 = i22;
                    i27 = i11;
                    i37 = zzsm.zzi(i20, bArr, i19, i11, zzd(t7), zzslVar);
                    t12 = t11;
                    i38 = i20;
                    i41 = i26;
                    t14 = t12;
                    bArr3 = bArr2;
                    i39 = i24;
                    i40 = i21;
                    i35 = i27;
                    zzwnVar2 = this;
                    i36 = i56;
                    zzslVar3 = zzslVar2;
                    unsafe2 = unsafe;
                    i42 = i25;
                } else {
                    zzwnVar = this;
                    t10 = t7;
                    i37 = i19;
                    i15 = i42;
                    i38 = i20;
                    i13 = i23;
                    i40 = i21;
                    i16 = 1048575;
                    i14 = i11;
                }
            } else {
                int i57 = i42;
                unsafe = unsafe2;
                i13 = i36;
                i14 = i35;
                t10 = t14;
                zzwnVar = zzwnVar2;
                i15 = i57;
                i16 = 1048575;
            }
        }
        if (i15 != i16) {
            unsafe.putInt(t10, i15, i40);
        }
        for (int i58 = zzwnVar.zzl; i58 < zzwnVar.zzm; i58++) {
            zzwnVar.zzG(t10, zzwnVar.zzk[i58], null, zzwnVar.zzo);
        }
        if (i13 == 0) {
            if (i37 != i14) {
                throw zzvk.zzg();
            }
        } else if (i37 > i14 || i38 != i13) {
            throw zzvk.zzg();
        }
        return i37;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final T zze() {
        return (T) ((zzuz) this.zzg).zzb(4, null, null);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzf(T t7) {
        int i10;
        int i11 = this.zzl;
        while (true) {
            i10 = this.zzm;
            if (i11 >= i10) {
                break;
            }
            long zzC = zzC(this.zzk[i11]) & 1048575;
            Object zzf = zzxy.zzf(t7, zzC);
            if (zzf != null) {
                ((zzwe) zzf).zzc();
                zzxy.zzs(t7, zzC, zzf);
            }
            i11++;
        }
        int length = this.zzk.length;
        while (i10 < length) {
            this.zzn.zzb(t7, this.zzk[i10]);
            i10++;
        }
        this.zzo.zzm(t7);
        if (this.zzh) {
            this.zzp.zzf(t7);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzg(T t7, T t10) {
        t10.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzC = zzC(i10);
            long j10 = 1048575 & zzC;
            int i11 = this.zzc[i10];
            switch (zzB(zzC)) {
                case 0:
                    if (zzQ(t10, i10)) {
                        zzxy.zzo(t7, j10, zzxy.zza(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzQ(t10, i10)) {
                        zzxy.zzp(t7, j10, zzxy.zzb(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzQ(t10, i10)) {
                        zzxy.zzr(t7, j10, zzxy.zzd(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzQ(t10, i10)) {
                        zzxy.zzr(t7, j10, zzxy.zzd(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzQ(t10, i10)) {
                        zzxy.zzq(t7, j10, zzxy.zzc(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzQ(t10, i10)) {
                        zzxy.zzr(t7, j10, zzxy.zzd(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzQ(t10, i10)) {
                        zzxy.zzq(t7, j10, zzxy.zzc(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzQ(t10, i10)) {
                        zzxy.zzm(t7, j10, zzxy.zzw(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzQ(t10, i10)) {
                        zzxy.zzs(t7, j10, zzxy.zzf(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzJ(t7, t10, i10);
                    break;
                case 10:
                    if (zzQ(t10, i10)) {
                        zzxy.zzs(t7, j10, zzxy.zzf(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzQ(t10, i10)) {
                        zzxy.zzq(t7, j10, zzxy.zzc(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzQ(t10, i10)) {
                        zzxy.zzq(t7, j10, zzxy.zzc(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzQ(t10, i10)) {
                        zzxy.zzq(t7, j10, zzxy.zzc(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzQ(t10, i10)) {
                        zzxy.zzr(t7, j10, zzxy.zzd(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzQ(t10, i10)) {
                        zzxy.zzq(t7, j10, zzxy.zzc(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzQ(t10, i10)) {
                        zzxy.zzr(t7, j10, zzxy.zzd(t10, j10));
                        zzM(t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzJ(t7, t10, i10);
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
                    this.zzn.zzc(t7, t10, j10);
                    break;
                case 50:
                    zzwz.zzI(this.zzr, t7, t10, j10);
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
                    if (zzT(t10, i11, i10)) {
                        zzxy.zzs(t7, j10, zzxy.zzf(t10, j10));
                        zzN(t7, i11, i10);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzK(t7, t10, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzT(t10, i11, i10)) {
                        zzxy.zzs(t7, j10, zzxy.zzf(t10, j10));
                        zzN(t7, i11, i10);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzK(t7, t10, i10);
                    break;
            }
        }
        zzwz.zzF(this.zzo, t7, t10);
        if (this.zzh) {
            zzwz.zzE(this.zzp, t7, t10);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0085. Please report as an issue. */
    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzh(T t7, zzww zzwwVar, zzuj zzujVar) {
        Object zzd;
        zzujVar.getClass();
        zzxo zzxoVar = this.zzo;
        zzuk<?> zzukVar = this.zzp;
        zzuo<?> zzuoVar = null;
        Object obj = null;
        while (true) {
            try {
                int zzc = zzwwVar.zzc();
                int zzx = zzx(zzc);
                if (zzx < 0) {
                    if (zzc == Integer.MAX_VALUE) {
                        for (int i10 = this.zzl; i10 < this.zzm; i10++) {
                            zzG(t7, this.zzk[i10], obj, zzxoVar);
                        }
                        if (obj != null) {
                            zzxoVar.zzn(t7, obj);
                            return;
                        }
                        return;
                    }
                    if (!this.zzh) {
                        zzd = null;
                    } else {
                        zzd = zzukVar.zzd(zzujVar, this.zzg, zzc);
                    }
                    if (zzd != null) {
                        if (zzuoVar == null) {
                            zzuoVar = zzukVar.zzc(t7);
                        }
                        zzuo<?> zzuoVar2 = zzuoVar;
                        obj = zzukVar.zze(zzwwVar, zzd, zzujVar, zzuoVar2, obj, zzxoVar);
                        zzuoVar = zzuoVar2;
                    } else {
                        zzxoVar.zzq(zzwwVar);
                        if (obj == null) {
                            obj = zzxoVar.zzc(t7);
                        }
                        if (!zzxoVar.zzp(obj, zzwwVar)) {
                            for (int i11 = this.zzl; i11 < this.zzm; i11++) {
                                zzG(t7, this.zzk[i11], obj, zzxoVar);
                            }
                            if (obj != null) {
                                zzxoVar.zzn(t7, obj);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    int zzC = zzC(zzx);
                    try {
                        switch (zzB(zzC)) {
                            case 0:
                                zzxy.zzo(t7, zzC & 1048575, zzwwVar.zza());
                                zzM(t7, zzx);
                                break;
                            case 1:
                                zzxy.zzp(t7, zzC & 1048575, zzwwVar.zzb());
                                zzM(t7, zzx);
                                break;
                            case 2:
                                zzxy.zzr(t7, zzC & 1048575, zzwwVar.zzl());
                                zzM(t7, zzx);
                                break;
                            case 3:
                                zzxy.zzr(t7, zzC & 1048575, zzwwVar.zzo());
                                zzM(t7, zzx);
                                break;
                            case 4:
                                zzxy.zzq(t7, zzC & 1048575, zzwwVar.zzg());
                                zzM(t7, zzx);
                                break;
                            case 5:
                                zzxy.zzr(t7, zzC & 1048575, zzwwVar.zzk());
                                zzM(t7, zzx);
                                break;
                            case 6:
                                zzxy.zzq(t7, zzC & 1048575, zzwwVar.zzf());
                                zzM(t7, zzx);
                                break;
                            case 7:
                                zzxy.zzm(t7, zzC & 1048575, zzwwVar.zzS());
                                zzM(t7, zzx);
                                break;
                            case 8:
                                zzL(t7, zzC, zzwwVar);
                                zzM(t7, zzx);
                                break;
                            case 9:
                                if (zzQ(t7, zzx)) {
                                    long j10 = zzC & 1048575;
                                    zzxy.zzs(t7, j10, zzvi.zzg(zzxy.zzf(t7, j10), zzwwVar.zzu(zzF(zzx), zzujVar)));
                                    break;
                                } else {
                                    zzxy.zzs(t7, zzC & 1048575, zzwwVar.zzu(zzF(zzx), zzujVar));
                                    zzM(t7, zzx);
                                    break;
                                }
                            case 10:
                                zzxy.zzs(t7, zzC & 1048575, zzwwVar.zzq());
                                zzM(t7, zzx);
                                break;
                            case 11:
                                zzxy.zzq(t7, zzC & 1048575, zzwwVar.zzj());
                                zzM(t7, zzx);
                                break;
                            case 12:
                                int zze = zzwwVar.zze();
                                zzvd zzE = zzE(zzx);
                                if (zzE != null && !zzE.zza(zze)) {
                                    obj = zzwz.zzD(zzc, zze, obj, zzxoVar);
                                    break;
                                }
                                zzxy.zzq(t7, zzC & 1048575, zze);
                                zzM(t7, zzx);
                                break;
                            case 13:
                                zzxy.zzq(t7, zzC & 1048575, zzwwVar.zzh());
                                zzM(t7, zzx);
                                break;
                            case 14:
                                zzxy.zzr(t7, zzC & 1048575, zzwwVar.zzm());
                                zzM(t7, zzx);
                                break;
                            case 15:
                                zzxy.zzq(t7, zzC & 1048575, zzwwVar.zzi());
                                zzM(t7, zzx);
                                break;
                            case 16:
                                zzxy.zzr(t7, zzC & 1048575, zzwwVar.zzn());
                                zzM(t7, zzx);
                                break;
                            case 17:
                                if (zzQ(t7, zzx)) {
                                    long j11 = zzC & 1048575;
                                    zzxy.zzs(t7, j11, zzvi.zzg(zzxy.zzf(t7, j11), zzwwVar.zzs(zzF(zzx), zzujVar)));
                                    break;
                                } else {
                                    zzxy.zzs(t7, zzC & 1048575, zzwwVar.zzs(zzF(zzx), zzujVar));
                                    zzM(t7, zzx);
                                    break;
                                }
                            case 18:
                                zzwwVar.zzA(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 19:
                                zzwwVar.zzE(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 20:
                                zzwwVar.zzH(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 21:
                                zzwwVar.zzR(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 22:
                                zzwwVar.zzG(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 23:
                                zzwwVar.zzD(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 24:
                                zzwwVar.zzC(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 25:
                                zzwwVar.zzy(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 26:
                                if (zzP(zzC)) {
                                    zzwwVar.zzP(this.zzn.zza(t7, zzC & 1048575));
                                    break;
                                } else {
                                    zzwwVar.zzN(this.zzn.zza(t7, zzC & 1048575));
                                    break;
                                }
                            case 27:
                                zzwwVar.zzI(this.zzn.zza(t7, zzC & 1048575), zzF(zzx), zzujVar);
                                break;
                            case 28:
                                zzwwVar.zzz(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 29:
                                zzwwVar.zzQ(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 30:
                                List<Integer> zza2 = this.zzn.zza(t7, zzC & 1048575);
                                zzwwVar.zzB(zza2);
                                obj = zzwz.zzC(zzc, zza2, zzE(zzx), obj, zzxoVar);
                                break;
                            case 31:
                                zzwwVar.zzJ(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 32:
                                zzwwVar.zzK(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 33:
                                zzwwVar.zzL(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 34:
                                zzwwVar.zzM(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 35:
                                zzwwVar.zzA(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 36:
                                zzwwVar.zzE(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 37:
                                zzwwVar.zzH(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 38:
                                zzwwVar.zzR(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 39:
                                zzwwVar.zzG(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 40:
                                zzwwVar.zzD(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 41:
                                zzwwVar.zzC(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 42:
                                zzwwVar.zzy(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 43:
                                zzwwVar.zzQ(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 44:
                                List<Integer> zza3 = this.zzn.zza(t7, zzC & 1048575);
                                zzwwVar.zzB(zza3);
                                obj = zzwz.zzC(zzc, zza3, zzE(zzx), obj, zzxoVar);
                                break;
                            case 45:
                                zzwwVar.zzJ(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 46:
                                zzwwVar.zzK(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 47:
                                zzwwVar.zzL(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 48:
                                zzwwVar.zzM(this.zzn.zza(t7, zzC & 1048575));
                                break;
                            case 49:
                                zzwwVar.zzF(this.zzn.zza(t7, zzC & 1048575), zzF(zzx), zzujVar);
                                break;
                            case 50:
                                Object zzH = zzH(zzx);
                                long zzC2 = zzC(zzx) & 1048575;
                                Object zzf = zzxy.zzf(t7, zzC2);
                                if (zzf != null) {
                                    if (zzwf.zzb(zzf)) {
                                        Object zzb2 = zzwe.zza().zzb();
                                        zzwf.zzc(zzb2, zzf);
                                        zzxy.zzs(t7, zzC2, zzb2);
                                        zzf = zzb2;
                                    }
                                } else {
                                    zzf = zzwe.zza().zzb();
                                    zzxy.zzs(t7, zzC2, zzf);
                                }
                                throw null;
                                break;
                            case 51:
                                zzxy.zzs(t7, zzC & 1048575, Double.valueOf(zzwwVar.zza()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 52:
                                zzxy.zzs(t7, zzC & 1048575, Float.valueOf(zzwwVar.zzb()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 53:
                                zzxy.zzs(t7, zzC & 1048575, Long.valueOf(zzwwVar.zzl()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 54:
                                zzxy.zzs(t7, zzC & 1048575, Long.valueOf(zzwwVar.zzo()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 55:
                                zzxy.zzs(t7, zzC & 1048575, Integer.valueOf(zzwwVar.zzg()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 56:
                                zzxy.zzs(t7, zzC & 1048575, Long.valueOf(zzwwVar.zzk()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 57:
                                zzxy.zzs(t7, zzC & 1048575, Integer.valueOf(zzwwVar.zzf()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 58:
                                zzxy.zzs(t7, zzC & 1048575, Boolean.valueOf(zzwwVar.zzS()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 59:
                                zzL(t7, zzC, zzwwVar);
                                zzN(t7, zzc, zzx);
                                break;
                            case 60:
                                if (zzT(t7, zzc, zzx)) {
                                    long j12 = zzC & 1048575;
                                    zzxy.zzs(t7, j12, zzvi.zzg(zzxy.zzf(t7, j12), zzwwVar.zzu(zzF(zzx), zzujVar)));
                                } else {
                                    zzxy.zzs(t7, zzC & 1048575, zzwwVar.zzu(zzF(zzx), zzujVar));
                                    zzM(t7, zzx);
                                }
                                zzN(t7, zzc, zzx);
                                break;
                            case 61:
                                zzxy.zzs(t7, zzC & 1048575, zzwwVar.zzq());
                                zzN(t7, zzc, zzx);
                                break;
                            case 62:
                                zzxy.zzs(t7, zzC & 1048575, Integer.valueOf(zzwwVar.zzj()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 63:
                                int zze2 = zzwwVar.zze();
                                zzvd zzE2 = zzE(zzx);
                                if (zzE2 != null && !zzE2.zza(zze2)) {
                                    obj = zzwz.zzD(zzc, zze2, obj, zzxoVar);
                                    break;
                                }
                                zzxy.zzs(t7, zzC & 1048575, Integer.valueOf(zze2));
                                zzN(t7, zzc, zzx);
                                break;
                            case 64:
                                zzxy.zzs(t7, zzC & 1048575, Integer.valueOf(zzwwVar.zzh()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 65:
                                zzxy.zzs(t7, zzC & 1048575, Long.valueOf(zzwwVar.zzm()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 66:
                                zzxy.zzs(t7, zzC & 1048575, Integer.valueOf(zzwwVar.zzi()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 67:
                                zzxy.zzs(t7, zzC & 1048575, Long.valueOf(zzwwVar.zzn()));
                                zzN(t7, zzc, zzx);
                                break;
                            case 68:
                                zzxy.zzs(t7, zzC & 1048575, zzwwVar.zzs(zzF(zzx), zzujVar));
                                zzN(t7, zzc, zzx);
                                break;
                            default:
                                if (obj == null) {
                                    obj = zzxoVar.zzf();
                                }
                                if (!zzxoVar.zzp(obj, zzwwVar)) {
                                    for (int i12 = this.zzl; i12 < this.zzm; i12++) {
                                        zzG(t7, this.zzk[i12], obj, zzxoVar);
                                    }
                                    zzxoVar.zzn(t7, obj);
                                    return;
                                }
                                break;
                        }
                    } catch (zzvj unused) {
                        zzxoVar.zzq(zzwwVar);
                        if (obj == null) {
                            obj = zzxoVar.zzc(t7);
                        }
                        if (!zzxoVar.zzp(obj, zzwwVar)) {
                            for (int i13 = this.zzl; i13 < this.zzm; i13++) {
                                zzG(t7, this.zzk[i13], obj, zzxoVar);
                            }
                            if (obj != null) {
                                zzxoVar.zzn(t7, obj);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th2) {
                for (int i14 = this.zzl; i14 < this.zzm; i14++) {
                    zzG(t7, this.zzk[i14], obj, zzxoVar);
                }
                if (obj != null) {
                    zzxoVar.zzn(t7, obj);
                }
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzi(T t7, byte[] bArr, int i10, int i11, zzsl zzslVar) {
        if (this.zzj) {
            zzv(t7, bArr, i10, i11, zzslVar);
        } else {
            zzc(t7, bArr, i10, i11, 0, zzslVar);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzj(T t7, T t10) {
        boolean zzH;
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzC = zzC(i10);
            long j10 = zzC & 1048575;
            switch (zzB(zzC)) {
                case 0:
                    if (zzO(t7, t10, i10) && Double.doubleToLongBits(zzxy.zza(t7, j10)) == Double.doubleToLongBits(zzxy.zza(t10, j10))) {
                    }
                    return false;
                case 1:
                    if (zzO(t7, t10, i10) && Float.floatToIntBits(zzxy.zzb(t7, j10)) == Float.floatToIntBits(zzxy.zzb(t10, j10))) {
                    }
                    return false;
                case 2:
                    if (zzO(t7, t10, i10) && zzxy.zzd(t7, j10) == zzxy.zzd(t10, j10)) {
                    }
                    return false;
                case 3:
                    if (zzO(t7, t10, i10) && zzxy.zzd(t7, j10) == zzxy.zzd(t10, j10)) {
                    }
                    return false;
                case 4:
                    if (zzO(t7, t10, i10) && zzxy.zzc(t7, j10) == zzxy.zzc(t10, j10)) {
                    }
                    return false;
                case 5:
                    if (zzO(t7, t10, i10) && zzxy.zzd(t7, j10) == zzxy.zzd(t10, j10)) {
                    }
                    return false;
                case 6:
                    if (zzO(t7, t10, i10) && zzxy.zzc(t7, j10) == zzxy.zzc(t10, j10)) {
                    }
                    return false;
                case 7:
                    if (zzO(t7, t10, i10) && zzxy.zzw(t7, j10) == zzxy.zzw(t10, j10)) {
                    }
                    return false;
                case 8:
                    if (zzO(t7, t10, i10) && zzwz.zzH(zzxy.zzf(t7, j10), zzxy.zzf(t10, j10))) {
                    }
                    return false;
                case 9:
                    if (zzO(t7, t10, i10) && zzwz.zzH(zzxy.zzf(t7, j10), zzxy.zzf(t10, j10))) {
                    }
                    return false;
                case 10:
                    if (zzO(t7, t10, i10) && zzwz.zzH(zzxy.zzf(t7, j10), zzxy.zzf(t10, j10))) {
                    }
                    return false;
                case 11:
                    if (zzO(t7, t10, i10) && zzxy.zzc(t7, j10) == zzxy.zzc(t10, j10)) {
                    }
                    return false;
                case 12:
                    if (zzO(t7, t10, i10) && zzxy.zzc(t7, j10) == zzxy.zzc(t10, j10)) {
                    }
                    return false;
                case 13:
                    if (zzO(t7, t10, i10) && zzxy.zzc(t7, j10) == zzxy.zzc(t10, j10)) {
                    }
                    return false;
                case 14:
                    if (zzO(t7, t10, i10) && zzxy.zzd(t7, j10) == zzxy.zzd(t10, j10)) {
                    }
                    return false;
                case 15:
                    if (zzO(t7, t10, i10) && zzxy.zzc(t7, j10) == zzxy.zzc(t10, j10)) {
                    }
                    return false;
                case 16:
                    if (zzO(t7, t10, i10) && zzxy.zzd(t7, j10) == zzxy.zzd(t10, j10)) {
                    }
                    return false;
                case 17:
                    if (zzO(t7, t10, i10) && zzwz.zzH(zzxy.zzf(t7, j10), zzxy.zzf(t10, j10))) {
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
                    zzH = zzwz.zzH(zzxy.zzf(t7, j10), zzxy.zzf(t10, j10));
                    if (zzH) {
                        return false;
                    }
                case 50:
                    zzH = zzwz.zzH(zzxy.zzf(t7, j10), zzxy.zzf(t10, j10));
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
                    long zzz = zzz(i10) & 1048575;
                    if (zzxy.zzc(t7, zzz) == zzxy.zzc(t10, zzz) && zzwz.zzH(zzxy.zzf(t7, j10), zzxy.zzf(t10, j10))) {
                    }
                    return false;
                default:
            }
        }
        if (!this.zzo.zzd(t7).equals(this.zzo.zzd(t10))) {
            return false;
        }
        if (this.zzh) {
            return this.zzp.zzb(t7).equals(this.zzp.zzb(t10));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzk(T t7) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.zzl) {
            int i15 = this.zzk[i14];
            int i16 = this.zzc[i15];
            int zzC = zzC(i15);
            int i17 = this.zzc[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = zzb.getInt(t7, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                i10 = i12;
                i11 = i13;
            }
            if ((268435456 & zzC) != 0 && !zzR(t7, i15, i10, i11, i19)) {
                return false;
            }
            int zzB = zzB(zzC);
            if (zzB != 9 && zzB != 17) {
                if (zzB != 27) {
                    if (zzB != 60 && zzB != 68) {
                        if (zzB != 49) {
                            if (zzB == 50 && !((zzwe) zzxy.zzf(t7, zzC & 1048575)).isEmpty()) {
                                throw null;
                            }
                        }
                    } else if (zzT(t7, i16, i15) && !zzS(t7, zzC, zzF(i15))) {
                        return false;
                    }
                }
                List list = (List) zzxy.zzf(t7, zzC & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzwx zzF = zzF(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zzF.zzk(list.get(i20))) {
                            return false;
                        }
                    }
                }
            } else if (zzR(t7, i15, i10, i11, i19) && !zzS(t7, zzC, zzF(i15))) {
                return false;
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
        if (this.zzh && !this.zzp.zzb(t7).zzk()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0507  */
    @Override // com.google.android.gms.internal.gtm.zzwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzn(T t7, zztp zztpVar) {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, ?> entry;
        int length;
        int i10;
        if (this.zzj) {
            if (this.zzh) {
                zzuo<?> zzb2 = this.zzp.zzb(t7);
                if (!zzb2.zza.isEmpty()) {
                    it = zzb2.zzf();
                    entry = (Map.Entry) it.next();
                    length = this.zzc.length;
                    for (i10 = 0; i10 < length; i10 += 3) {
                        int zzC = zzC(i10);
                        int i11 = this.zzc[i10];
                        while (entry != null && this.zzp.zza(entry) <= i11) {
                            this.zzp.zzj(zztpVar, entry);
                            if (it.hasNext()) {
                                entry = (Map.Entry) it.next();
                            } else {
                                entry = null;
                            }
                        }
                        switch (zzB(zzC)) {
                            case 0:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzf(i11, zzxy.zza(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzo(i11, zzxy.zzb(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzt(i11, zzxy.zzd(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzK(i11, zzxy.zzd(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzr(i11, zzxy.zzc(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzm(i11, zzxy.zzd(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzk(i11, zzxy.zzc(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzb(i11, zzxy.zzw(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (zzQ(t7, i10)) {
                                    zzX(i11, zzxy.zzf(t7, zzC & 1048575), zztpVar);
                                    break;
                                } else {
                                    break;
                                }
                            case 9:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzv(i11, zzxy.zzf(t7, zzC & 1048575), zzF(i10));
                                    break;
                                } else {
                                    break;
                                }
                            case 10:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzd(i11, (zztd) zzxy.zzf(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 11:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzI(i11, zzxy.zzc(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzi(i11, zzxy.zzc(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzx(i11, zzxy.zzc(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzz(i11, zzxy.zzd(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzB(i11, zzxy.zzc(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzD(i11, zzxy.zzd(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (zzQ(t7, i10)) {
                                    zztpVar.zzq(i11, zzxy.zzf(t7, zzC & 1048575), zzF(i10));
                                    break;
                                } else {
                                    break;
                                }
                            case 18:
                                zzwz.zzL(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 19:
                                zzwz.zzP(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 20:
                                zzwz.zzS(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 21:
                                zzwz.zzaa(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 22:
                                zzwz.zzR(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 23:
                                zzwz.zzO(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 24:
                                zzwz.zzN(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 25:
                                zzwz.zzJ(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 26:
                                zzwz.zzY(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar);
                                break;
                            case 27:
                                zzwz.zzT(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, zzF(i10));
                                break;
                            case 28:
                                zzwz.zzK(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar);
                                break;
                            case 29:
                                zzwz.zzZ(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 30:
                                zzwz.zzM(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 31:
                                zzwz.zzU(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 32:
                                zzwz.zzV(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 33:
                                zzwz.zzW(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 34:
                                zzwz.zzX(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, false);
                                break;
                            case 35:
                                zzwz.zzL(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 36:
                                zzwz.zzP(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 37:
                                zzwz.zzS(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 38:
                                zzwz.zzaa(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 39:
                                zzwz.zzR(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 40:
                                zzwz.zzO(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 41:
                                zzwz.zzN(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 42:
                                zzwz.zzJ(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 43:
                                zzwz.zzZ(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 44:
                                zzwz.zzM(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 45:
                                zzwz.zzU(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 46:
                                zzwz.zzV(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 47:
                                zzwz.zzW(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 48:
                                zzwz.zzX(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, true);
                                break;
                            case 49:
                                zzwz.zzQ(this.zzc[i10], (List) zzxy.zzf(t7, zzC & 1048575), zztpVar, zzF(i10));
                                break;
                            case 50:
                                zzW(zztpVar, i11, zzxy.zzf(t7, zzC & 1048575), i10);
                                break;
                            case 51:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzf(i11, zzo(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 52:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzo(i11, zzp(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzt(i11, zzD(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzK(i11, zzD(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 55:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzr(i11, zzs(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 56:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzm(i11, zzD(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 57:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzk(i11, zzs(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 58:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzb(i11, zzU(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 59:
                                if (zzT(t7, i11, i10)) {
                                    zzX(i11, zzxy.zzf(t7, zzC & 1048575), zztpVar);
                                    break;
                                } else {
                                    break;
                                }
                            case 60:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzv(i11, zzxy.zzf(t7, zzC & 1048575), zzF(i10));
                                    break;
                                } else {
                                    break;
                                }
                            case 61:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzd(i11, (zztd) zzxy.zzf(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 62:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzI(i11, zzs(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 63:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzi(i11, zzs(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzx(i11, zzs(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 65:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzz(i11, zzD(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 66:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzB(i11, zzs(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 67:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzD(i11, zzD(t7, zzC & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 68:
                                if (zzT(t7, i11, i10)) {
                                    zztpVar.zzq(i11, zzxy.zzf(t7, zzC & 1048575), zzF(i10));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                    while (entry != null) {
                        this.zzp.zzj(zztpVar, entry);
                        if (it.hasNext()) {
                            entry = (Map.Entry) it.next();
                        } else {
                            entry = null;
                        }
                    }
                    zzxo<?, ?> zzxoVar = this.zzo;
                    zzxoVar.zzs(zzxoVar.zzd(t7), zztpVar);
                    return;
                }
            }
            it = null;
            entry = null;
            length = this.zzc.length;
            while (i10 < length) {
            }
            while (entry != null) {
            }
            zzxo<?, ?> zzxoVar2 = this.zzo;
            zzxoVar2.zzs(zzxoVar2.zzd(t7), zztpVar);
            return;
        }
        zzV(t7, zztpVar);
    }
}
