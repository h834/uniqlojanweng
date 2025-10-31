package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzalx {
    private static final zzamo<?, ?> zza = new zzamq();

    public static int zza(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzajg.zza(i10, true) * size;
    }

    public static int zzb(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajg.zzi(i10) * size) + zzb(list);
    }

    public static int zzc(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzajg.zzc(i10, 0) * size;
    }

    public static int zzd(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzajg.zza(i10, 0L) * size;
    }

    public static int zze(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajg.zzi(i10) * size) + zze(list);
    }

    public static int zzf(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzajg.zzi(i10) * list.size()) + zzf(list);
    }

    public static int zzg(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajg.zzi(i10) * size) + zzg(list);
    }

    public static int zzh(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajg.zzi(i10) * size) + zzh(list);
    }

    public static int zzi(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajg.zzi(i10) * size) + zzi(list);
    }

    public static int zzj(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajg.zzi(i10) * size) + zzj(list);
    }

    public static void zzk(int i10, List<Integer> list, zzanf zzanfVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zzanfVar.zzk(i10, list, z10);
        }
    }

    public static void zzl(int i10, List<Long> list, zzanf zzanfVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zzanfVar.zzl(i10, list, z10);
        }
    }

    public static void zzm(int i10, List<Integer> list, zzanf zzanfVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zzanfVar.zzm(i10, list, z10);
        }
    }

    public static void zzn(int i10, List<Long> list, zzanf zzanfVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zzanfVar.zzn(i10, list, z10);
        }
    }

    public static int zza(List<?> list) {
        return list.size();
    }

    public static int zzc(List<?> list) {
        return list.size() << 2;
    }

    public static int zzd(List<?> list) {
        return list.size() << 3;
    }

    public static int zza(int i10, List<zzaip> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzi = zzajg.zzi(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzi += zzajg.zza(list.get(i11));
        }
        return zzi;
    }

    public static int zzb(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzc(zzajzVar.zzb(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzc(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static void zzc(int i10, List<Integer> list, zzanf zzanfVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzc(i10, list, z10);
    }

    public static void zzd(int i10, List<Integer> list, zzanf zzanfVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzd(i10, list, z10);
    }

    public static int zze(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zze(zzajzVar.zzb(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zze(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzf(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzakr) {
            zzakr zzakrVar = (zzakr) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzd(zzakrVar.zzb(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzd(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzg(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzh(zzajzVar.zzb(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzh(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzh(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzakr) {
            zzakr zzakrVar = (zzakr) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzf(zzakrVar.zzb(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzf(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzi(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzj(zzajzVar.zzb(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzj(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzj(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzakr) {
            zzakr zzakrVar = (zzakr) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzg(zzakrVar.zzb(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzajg.zzg(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zza(int i10, List<zzalc> list, zzalv<?> zzalvVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += zzajg.zza(i10, list.get(i12), zzalvVar);
        }
        return i11;
    }

    public static int zzb(int i10, List<?> list, zzalv<?> zzalvVar) {
        int zza2;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzi = zzajg.zzi(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof zzakk) {
                zza2 = zzajg.zza((zzakk) obj);
            } else {
                zza2 = zzajg.zza((zzalc) obj, zzalvVar);
            }
            zzi = zza2 + zzi;
        }
        return zzi;
    }

    public static void zze(int i10, List<Long> list, zzanf zzanfVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zze(i10, list, z10);
    }

    public static void zzf(int i10, List<Float> list, zzanf zzanfVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzf(i10, list, z10);
    }

    public static void zzg(int i10, List<Integer> list, zzanf zzanfVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzg(i10, list, z10);
    }

    public static void zzh(int i10, List<Long> list, zzanf zzanfVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzh(i10, list, z10);
    }

    public static void zzi(int i10, List<Integer> list, zzanf zzanfVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzi(i10, list, z10);
    }

    public static void zzj(int i10, List<Long> list, zzanf zzanfVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzj(i10, list, z10);
    }

    public static int zza(int i10, Object obj, zzalv<?> zzalvVar) {
        if (obj instanceof zzakk) {
            return zzajg.zzb(i10, (zzakk) obj);
        }
        return zzajg.zzb(i10, (zzalc) obj, zzalvVar);
    }

    public static zzamo<?, ?> zza() {
        return zza;
    }

    public static <UT, UB> UB zza(Object obj, int i10, List<Integer> list, zzakd zzakdVar, UB ub2, zzamo<UT, UB> zzamoVar) {
        if (zzakdVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = list.get(i12).intValue();
                if (zzakdVar.zza(intValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    ub2 = (UB) zza(obj, i10, intValue, ub2, zzamoVar);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!zzakdVar.zza(intValue2)) {
                    ub2 = (UB) zza(obj, i10, intValue2, ub2, zzamoVar);
                    it.remove();
                }
            }
        }
        return ub2;
    }

    public static int zzb(int i10, List<?> list) {
        int zza2;
        int zza3;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int zzi = zzajg.zzi(i10) * size;
        if (list instanceof zzakn) {
            zzakn zzaknVar = (zzakn) list;
            while (i11 < size) {
                Object zza4 = zzaknVar.zza(i11);
                if (zza4 instanceof zzaip) {
                    zza3 = zzajg.zza((zzaip) zza4);
                } else {
                    zza3 = zzajg.zza((String) zza4);
                }
                zzi = zza3 + zzi;
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj instanceof zzaip) {
                    zza2 = zzajg.zza((zzaip) obj);
                } else {
                    zza2 = zzajg.zza((String) obj);
                }
                zzi = zza2 + zzi;
                i11++;
            }
        }
        return zzi;
    }

    public static <UT, UB> UB zza(Object obj, int i10, int i11, UB ub2, zzamo<UT, UB> zzamoVar) {
        if (ub2 == null) {
            ub2 = zzamoVar.zzc(obj);
        }
        zzamoVar.zzb(ub2, i10, i11);
        return ub2;
    }

    public static void zzb(int i10, List<Double> list, zzanf zzanfVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzb(i10, list, z10);
    }

    public static <T, FT extends zzajt<FT>> void zza(zzajm<FT> zzajmVar, T t7, T t10) {
        zzajr<FT> zza2 = zzajmVar.zza(t10);
        if (zza2.zza.isEmpty()) {
            return;
        }
        zzajmVar.zzb(t7).zza(zza2);
    }

    public static void zzb(int i10, List<?> list, zzanf zzanfVar, zzalv<?> zzalvVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzb(i10, list, (zzalv) zzalvVar);
    }

    public static void zzb(int i10, List<String> list, zzanf zzanfVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzb(i10, list);
    }

    public static <T> void zza(zzakz zzakzVar, T t7, T t10, long j10) {
        zzamp.zza(t7, j10, zzakzVar.zza(zzamp.zze(t7, j10), zzamp.zze(t10, j10)));
    }

    public static <T, UT, UB> void zza(zzamo<UT, UB> zzamoVar, T t7, T t10) {
        zzamoVar.zzc(t7, zzamoVar.zza(zzamoVar.zzd(t7), zzamoVar.zzd(t10)));
    }

    public static void zza(Class<?> cls) {
        zzajy.class.isAssignableFrom(cls);
    }

    public static void zza(int i10, List<Boolean> list, zzanf zzanfVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zza(i10, list, z10);
    }

    public static void zza(int i10, List<zzaip> list, zzanf zzanfVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zza(i10, list);
    }

    public static void zza(int i10, List<?> list, zzanf zzanfVar, zzalv<?> zzalvVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zza(i10, list, (zzalv) zzalvVar);
    }

    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
