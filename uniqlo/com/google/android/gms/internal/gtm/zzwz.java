package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zzwz {
    private static final Class<?> zza;
    private static final zzxo<?, ?> zzb;
    private static final zzxo<?, ?> zzc;
    private static final zzxo<?, ?> zzd;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zza = cls;
        zzb = zzab(false);
        zzc = zzab(true);
        zzd = new zzxq();
    }

    public static zzxo<?, ?> zzA() {
        return zzc;
    }

    public static zzxo<?, ?> zzB() {
        return zzd;
    }

    public static <UT, UB> UB zzC(int i10, List<Integer> list, zzvd zzvdVar, UB ub2, zzxo<UT, UB> zzxoVar) {
        if (zzvdVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = list.get(i12).intValue();
                if (zzvdVar.zza(intValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    ub2 = (UB) zzD(i10, intValue, ub2, zzxoVar);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
                return ub2;
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!zzvdVar.zza(intValue2)) {
                    ub2 = (UB) zzD(i10, intValue2, ub2, zzxoVar);
                    it.remove();
                }
            }
        }
        return ub2;
    }

    public static <UT, UB> UB zzD(int i10, int i11, UB ub2, zzxo<UT, UB> zzxoVar) {
        if (ub2 == null) {
            ub2 = zzxoVar.zzf();
        }
        zzxoVar.zzl(ub2, i10, i11);
        return ub2;
    }

    public static <T, FT extends zzun<FT>> void zzE(zzuk<FT> zzukVar, T t7, T t10) {
        zzuo<FT> zzb2 = zzukVar.zzb(t10);
        if (!zzb2.zza.isEmpty()) {
            zzukVar.zzc(t7).zzh(zzb2);
        }
    }

    public static <T, UT, UB> void zzF(zzxo<UT, UB> zzxoVar, T t7, T t10) {
        zzxoVar.zzo(t7, zzxoVar.zze(zzxoVar.zzd(t7), zzxoVar.zzd(t10)));
    }

    public static void zzG(Class<?> cls) {
        Class<?> cls2;
        if (!zzuz.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static boolean zzH(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static <T> void zzI(zzwf zzwfVar, T t7, T t10, long j10) {
        zzxy.zzs(t7, j10, zzwf.zzc(zzxy.zzf(t7, j10), zzxy.zzf(t10, j10)));
    }

    public static void zzJ(int i10, List<Boolean> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzc(i10, list, z10);
        }
    }

    public static void zzK(int i10, List<zztd> list, zztp zztpVar) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zze(i10, list);
        }
    }

    public static void zzL(int i10, List<Double> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzg(i10, list, z10);
        }
    }

    public static void zzM(int i10, List<Integer> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzj(i10, list, z10);
        }
    }

    public static void zzN(int i10, List<Integer> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzl(i10, list, z10);
        }
    }

    public static void zzO(int i10, List<Long> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzn(i10, list, z10);
        }
    }

    public static void zzP(int i10, List<Float> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzp(i10, list, z10);
        }
    }

    public static void zzQ(int i10, List<?> list, zztp zztpVar, zzwx zzwxVar) {
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                zztpVar.zzq(i10, list.get(i11), zzwxVar);
            }
        }
    }

    public static void zzR(int i10, List<Integer> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzs(i10, list, z10);
        }
    }

    public static void zzS(int i10, List<Long> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzu(i10, list, z10);
        }
    }

    public static void zzT(int i10, List<?> list, zztp zztpVar, zzwx zzwxVar) {
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                zztpVar.zzv(i10, list.get(i11), zzwxVar);
            }
        }
    }

    public static void zzU(int i10, List<Integer> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzy(i10, list, z10);
        }
    }

    public static void zzV(int i10, List<Long> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzA(i10, list, z10);
        }
    }

    public static void zzW(int i10, List<Integer> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzC(i10, list, z10);
        }
    }

    public static void zzX(int i10, List<Long> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzE(i10, list, z10);
        }
    }

    public static void zzY(int i10, List<String> list, zztp zztpVar) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzH(i10, list);
        }
    }

    public static void zzZ(int i10, List<Integer> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzJ(i10, list, z10);
        }
    }

    public static int zza(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzto.zzD(i10 << 3) + 1) * size;
    }

    public static void zzaa(int i10, List<Long> list, zztp zztpVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zztpVar.zzL(i10, list, z10);
        }
    }

    private static zzxo<?, ?> zzab(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (zzxo) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static int zzb(List<?> list) {
        return list.size();
    }

    public static int zzc(int i10, List<zztd> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzC = zzto.zzC(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzC += zzto.zzu(list.get(i11));
        }
        return zzC;
    }

    public static int zzd(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzto.zzC(i10) * size) + zze(list);
    }

    public static int zze(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzto.zzx(zzvaVar.zze(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzto.zzx(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzf(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzto.zzD(i10 << 3) + 4) * size;
    }

    public static int zzg(List<?> list) {
        return list.size() * 4;
    }

    public static int zzh(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzto.zzD(i10 << 3) + 8) * size;
    }

    public static int zzi(List<?> list) {
        return list.size() * 8;
    }

    public static int zzj(int i10, List<zzwk> list, zzwx zzwxVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += zzto.zzv(i10, list.get(i12), zzwxVar);
        }
        return i11;
    }

    public static int zzk(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzto.zzC(i10) * size) + zzl(list);
    }

    public static int zzl(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzto.zzx(zzvaVar.zze(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzto.zzx(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzm(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzto.zzC(i10) * list.size()) + zzn(list);
    }

    public static int zzn(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzto.zzE(zzvzVar.zze(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzto.zzE(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzo(int i10, Object obj, zzwx zzwxVar) {
        if (obj instanceof zzvq) {
            int zzD = zzto.zzD(i10 << 3);
            int zza2 = ((zzvq) obj).zza();
            return zzto.zzD(zza2) + zza2 + zzD;
        }
        return zzto.zzA((zzwk) obj, zzwxVar) + zzto.zzD(i10 << 3);
    }

    public static int zzp(int i10, List<?> list, zzwx zzwxVar) {
        int zzA;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzC = zzto.zzC(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof zzvq) {
                zzA = zzto.zzy((zzvq) obj);
            } else {
                zzA = zzto.zzA((zzwk) obj, zzwxVar);
            }
            zzC = zzA + zzC;
        }
        return zzC;
    }

    public static int zzq(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzto.zzC(i10) * size) + zzr(list);
    }

    public static int zzr(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            i10 = 0;
            while (i11 < size) {
                int zze = zzvaVar.zze(i11);
                i10 += zzto.zzD((zze >> 31) ^ (zze + zze));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                int intValue = list.get(i11).intValue();
                i10 += zzto.zzD((intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
        }
        return i10;
    }

    public static int zzs(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzto.zzC(i10) * size) + zzt(list);
    }

    public static int zzt(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            i10 = 0;
            while (i11 < size) {
                long zze = zzvzVar.zze(i11);
                i10 += zzto.zzE((zze >> 63) ^ (zze + zze));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                long longValue = list.get(i11).longValue();
                i10 += zzto.zzE((longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
        }
        return i10;
    }

    public static int zzu(int i10, List<?> list) {
        int zzB;
        int zzB2;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int zzC = zzto.zzC(i10) * size;
        if (list instanceof zzvs) {
            zzvs zzvsVar = (zzvs) list;
            while (i11 < size) {
                Object zzf = zzvsVar.zzf(i11);
                if (zzf instanceof zztd) {
                    zzB2 = zzto.zzu((zztd) zzf);
                } else {
                    zzB2 = zzto.zzB((String) zzf);
                }
                zzC = zzB2 + zzC;
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj instanceof zztd) {
                    zzB = zzto.zzu((zztd) obj);
                } else {
                    zzB = zzto.zzB((String) obj);
                }
                zzC = zzB + zzC;
                i11++;
            }
        }
        return zzC;
    }

    public static int zzv(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzto.zzC(i10) * size) + zzw(list);
    }

    public static int zzw(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzto.zzD(zzvaVar.zze(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzto.zzD(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzx(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzto.zzC(i10) * size) + zzy(list);
    }

    public static int zzy(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzto.zzE(zzvzVar.zze(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzto.zzE(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static zzxo<?, ?> zzz() {
        return zzb;
    }
}
