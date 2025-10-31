package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzmm {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zznb zzc;
    private static final zznb zzd;

    static {
        Class<?> cls;
        Class<?> cls2;
        zznb zznbVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                zznbVar = (zznb) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        zzc = zznbVar;
        zzd = new zznd();
    }

    public static void zzA(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzu(i10, list, z10);
        }
    }

    public static void zzB(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzy(i10, list, z10);
        }
    }

    public static void zzC(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzA(i10, list, z10);
        }
    }

    public static void zzD(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzC(i10, list, z10);
        }
    }

    public static void zzE(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzE(i10, list, z10);
        }
    }

    public static void zzF(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzJ(i10, list, z10);
        }
    }

    public static void zzG(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzL(i10, list, z10);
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

    public static int zza(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzjg.zzy(zzktVar.zze(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzjg.zzy(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzb(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjg.zzx(i10 << 3) + 4) * size;
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjg.zzx(i10 << 3) + 8) * size;
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzjg.zzy(zzktVar.zze(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzjg.zzy(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzg(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzjg.zzy(zzlmVar.zze(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzjg.zzy(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzh(int i10, Object obj, zzmk zzmkVar) {
        int i11 = i10 << 3;
        if (obj instanceof zzli) {
            int zzx = zzjg.zzx(i11);
            int zza2 = ((zzli) obj).zza();
            return zzjg.zzx(zza2) + zza2 + zzx;
        }
        return zzjg.zzv((zzlx) obj, zzmkVar) + zzjg.zzx(i11);
    }

    public static int zzi(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            i10 = 0;
            while (i11 < size) {
                int zze = zzktVar.zze(i11);
                i10 += zzjg.zzx((zze >> 31) ^ (zze + zze));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                int intValue = ((Integer) list.get(i11)).intValue();
                i10 += zzjg.zzx((intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
        }
        return i10;
    }

    public static int zzj(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            i10 = 0;
            while (i11 < size) {
                long zze = zzlmVar.zze(i11);
                i10 += zzjg.zzy((zze >> 63) ^ (zze + zze));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                long longValue = ((Long) list.get(i11)).longValue();
                i10 += zzjg.zzy((longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
        }
        return i10;
    }

    public static int zzk(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzjg.zzx(zzktVar.zze(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzjg.zzx(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static int zzl(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzjg.zzy(zzlmVar.zze(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzjg.zzy(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static zznb zzm() {
        return zzc;
    }

    public static zznb zzn() {
        return zzd;
    }

    public static Object zzo(Object obj, int i10, List list, zzkw zzkwVar, Object obj2, zznb zznbVar) {
        if (zzkwVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = ((Integer) list.get(i12)).intValue();
                if (zzkwVar.zza(intValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    obj2 = zzp(obj, i10, intValue, obj2, zznbVar);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = ((Integer) it.next()).intValue();
                if (!zzkwVar.zza(intValue2)) {
                    obj2 = zzp(obj, i10, intValue2, obj2, zznbVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    public static Object zzp(Object obj, int i10, int i11, Object obj2, zznb zznbVar) {
        if (obj2 == null) {
            obj2 = zznbVar.zzc(obj);
        }
        zznbVar.zzl(obj2, i10, i11);
        return obj2;
    }

    public static void zzq(zzke zzkeVar, Object obj, Object obj2) {
        zzki zzb2 = zzkeVar.zzb(obj2);
        if (!zzb2.zza.isEmpty()) {
            zzkeVar.zzc(obj).zzh(zzb2);
        }
    }

    public static void zzr(zznb zznbVar, Object obj, Object obj2) {
        zznbVar.zzo(obj, zznbVar.zze(zznbVar.zzd(obj), zznbVar.zzd(obj2)));
    }

    public static void zzs(Class cls) {
        Class cls2;
        if (!zzks.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzt(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzc(i10, list, z10);
        }
    }

    public static void zzu(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzg(i10, list, z10);
        }
    }

    public static void zzv(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzj(i10, list, z10);
        }
    }

    public static void zzw(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzl(i10, list, z10);
        }
    }

    public static void zzx(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzn(i10, list, z10);
        }
    }

    public static void zzy(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzp(i10, list, z10);
        }
    }

    public static void zzz(int i10, List list, zzno zznoVar, boolean z10) {
        if (list != null && !list.isEmpty()) {
            zznoVar.zzs(i10, list, z10);
        }
    }
}
