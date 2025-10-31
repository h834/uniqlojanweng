package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzajt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzajr<T extends zzajt<T>> {
    private static final zzajr<?> zzb = new zzajr<>(true);
    final zzalw<T, Object> zza;
    private boolean zzc;
    private boolean zzd;

    private zzajr() {
        this.zza = new zzalz();
    }

    public static int zza(zzamw zzamwVar, int i10, Object obj) {
        int zzi = zzajg.zzi(i10);
        if (zzamwVar == zzamw.zzj) {
            zzakb.zza((zzalc) obj);
            zzi <<= 1;
        }
        return zzi + zza(zzamwVar, obj);
    }

    public static <T extends zzajt<T>> zzajr<T> zzb() {
        return (zzajr<T>) zzb;
    }

    public final /* synthetic */ Object clone() {
        zzajr zzajrVar = new zzajr();
        int zza = this.zza.zza();
        for (int i10 = 0; i10 < zza; i10++) {
            Map.Entry<T, Object> zza2 = this.zza.zza(i10);
            zzajrVar.zzb(zza2.getKey(), zza2.getValue());
        }
        for (Map.Entry<T, Object> entry : this.zza.zzb()) {
            zzajrVar.zzb(entry.getKey(), entry.getValue());
        }
        zzajrVar.zzd = this.zzd;
        return zzajrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzajr)) {
            return false;
        }
        return this.zza.equals(((zzajr) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> zzc() {
        if (this.zza.isEmpty()) {
            return Collections.emptyIterator();
        }
        if (this.zzd) {
            return new zzaki(this.zza.zzc().iterator());
        }
        return this.zza.zzc().iterator();
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        if (this.zza.isEmpty()) {
            return Collections.emptyIterator();
        }
        if (this.zzd) {
            return new zzaki(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    public final void zze() {
        if (this.zzc) {
            return;
        }
        int zza = this.zza.zza();
        for (int i10 = 0; i10 < zza; i10++) {
            Object value = this.zza.zza(i10).getValue();
            if (value instanceof zzajy) {
                ((zzajy) value).zzs();
            }
        }
        Iterator<Map.Entry<T, Object>> it = this.zza.zzb().iterator();
        while (it.hasNext()) {
            Object value2 = it.next().getValue();
            if (value2 instanceof zzajy) {
                ((zzajy) value2).zzs();
            }
        }
        this.zza.zzd();
        this.zzc = true;
    }

    public final boolean zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        int zza = this.zza.zza();
        for (int i10 = 0; i10 < zza; i10++) {
            if (!zzc(this.zza.zza(i10))) {
                return false;
            }
        }
        Iterator<Map.Entry<T, Object>> it = this.zza.zzb().iterator();
        while (it.hasNext()) {
            if (!zzc(it.next())) {
                return false;
            }
        }
        return true;
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        zzalc zze;
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof zzakg;
        if (key.zze()) {
            if (!z10) {
                Object zza = zza((zzajr<T>) key);
                List list = (List) value;
                int size = list.size();
                if (zza == null) {
                    zza = new ArrayList(size);
                }
                List list2 = (List) zza;
                for (int i10 = 0; i10 < size; i10++) {
                    list2.add(zza(list.get(i10)));
                }
                this.zza.zza((zzalw<T, Object>) key, (T) zza);
                return;
            }
            throw new IllegalStateException("Lazy fields can not be repeated");
        }
        if (key.zzc() != zzand.MESSAGE) {
            if (!z10) {
                this.zza.zza((zzalw<T, Object>) key, (T) zza(value));
                return;
            }
            throw new IllegalStateException("Lazy fields must be message-valued");
        }
        Object zza2 = zza((zzajr<T>) key);
        if (zza2 == null) {
            this.zza.zza((zzalw<T, Object>) key, (T) zza(value));
            if (z10) {
                this.zzd = true;
                return;
            }
            return;
        }
        if (!z10) {
            if (zza2 instanceof zzall) {
                zze = key.zza((zzall) zza2, (zzall) value);
            } else {
                zze = key.zza(((zzalc) zza2).zzr(), (zzalc) value).zze();
            }
            this.zza.zza((zzalw<T, Object>) key, (T) zze);
            return;
        }
        throw new NoSuchMethodError();
    }

    private zzajr(zzalw<T, Object> zzalwVar) {
        this.zza = zzalwVar;
        zze();
    }

    private static int zza(zzamw zzamwVar, Object obj) {
        switch (zzajq.zzb[zzamwVar.ordinal()]) {
            case 1:
                return zzajg.zza(((Double) obj).doubleValue());
            case 2:
                return zzajg.zza(((Float) obj).floatValue());
            case 3:
                return zzajg.zzd(((Long) obj).longValue());
            case 4:
                return zzajg.zzg(((Long) obj).longValue());
            case 5:
                return zzajg.zze(((Integer) obj).intValue());
            case 6:
                return zzajg.zzc(((Long) obj).longValue());
            case 7:
                return zzajg.zzd(((Integer) obj).intValue());
            case 8:
                return zzajg.zza(((Boolean) obj).booleanValue());
            case 9:
                return zzajg.zza((zzalc) obj);
            case 10:
                if (obj instanceof zzakg) {
                    return zzajg.zza((zzakg) obj);
                }
                return zzajg.zzb((zzalc) obj);
            case 11:
                if (obj instanceof zzaip) {
                    return zzajg.zza((zzaip) obj);
                }
                return zzajg.zza((String) obj);
            case 12:
                if (obj instanceof zzaip) {
                    return zzajg.zza((zzaip) obj);
                }
                return zzajg.zza((byte[]) obj);
            case 13:
                return zzajg.zzj(((Integer) obj).intValue());
            case 14:
                return zzajg.zzg(((Integer) obj).intValue());
            case 15:
                return zzajg.zze(((Long) obj).longValue());
            case 16:
                return zzajg.zzh(((Integer) obj).intValue());
            case 17:
                return zzajg.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzaka) {
                    return zzajg.zzc(((zzaka) obj).zza());
                }
                return zzajg.zzc(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if ((r6 instanceof com.google.android.gms.internal.p002firebaseauthapi.zzakg) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0029, code lost:
    
        if ((r6 instanceof com.google.android.gms.internal.p002firebaseauthapi.zzaka) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0032, code lost:
    
        if ((r6 instanceof byte[]) == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void zzc(T t7, Object obj) {
        boolean z10;
        zzamw zzb2 = t7.zzb();
        zzakb.zza(obj);
        switch (zzajq.zza[zzb2.zzb().ordinal()]) {
            case 1:
                z10 = obj instanceof Integer;
                break;
            case 2:
                z10 = obj instanceof Long;
                break;
            case 3:
                z10 = obj instanceof Float;
                break;
            case 4:
                z10 = obj instanceof Double;
                break;
            case 5:
                z10 = obj instanceof Boolean;
                break;
            case 6:
                z10 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof zzaip)) {
                    break;
                }
                z10 = true;
                break;
            case 8:
                if (!(obj instanceof Integer)) {
                    break;
                }
                z10 = true;
                break;
            case 9:
                if (!(obj instanceof zzalc)) {
                    break;
                }
                z10 = true;
                break;
            default:
                z10 = false;
                break;
        }
        if (!z10) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t7.zza()), t7.zzb().zzb(), obj.getClass().getName()));
        }
    }

    private zzajr(boolean z10) {
        this(new zzalz());
        zze();
    }

    private static <T extends zzajt<T>> boolean zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() != zzand.MESSAGE) {
            return true;
        }
        if (key.zze()) {
            List list = (List) entry.getValue();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!zzb(list.get(i10))) {
                    return false;
                }
            }
            return true;
        }
        return zzb(entry.getValue());
    }

    private final void zzb(T t7, Object obj) {
        if (t7.zze()) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj2 = list.get(i10);
                    zzc(t7, obj2);
                    arrayList.add(obj2);
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            zzc(t7, obj);
        }
        if (obj instanceof zzakg) {
            this.zzd = true;
        }
        this.zza.zza((zzalw<T, Object>) t7, (T) obj);
    }

    public static int zza(zzajt<?> zzajtVar, Object obj) {
        zzamw zzb2 = zzajtVar.zzb();
        int zza = zzajtVar.zza();
        if (zzajtVar.zze()) {
            List list = (List) obj;
            int size = list.size();
            int i10 = 0;
            if (!zzajtVar.zzd()) {
                int i11 = 0;
                while (i10 < size) {
                    i11 += zza(zzb2, zza, list.get(i10));
                    i10++;
                }
                return i11;
            }
            if (list.isEmpty()) {
                return 0;
            }
            int i12 = 0;
            while (i10 < size) {
                i12 += zza(zzb2, list.get(i10));
                i10++;
            }
            return zzajg.zzj(i12) + zzajg.zzi(zza) + i12;
        }
        return zza(zzb2, zza, obj);
    }

    private static boolean zzb(Object obj) {
        if (obj instanceof zzale) {
            return ((zzale) obj).zzj();
        }
        if (obj instanceof zzakg) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public final int zza() {
        int zza = this.zza.zza();
        int i10 = 0;
        for (int i11 = 0; i11 < zza; i11++) {
            i10 += zza((Map.Entry) this.zza.zza(i11));
        }
        Iterator<Map.Entry<T, Object>> it = this.zza.zzb().iterator();
        while (it.hasNext()) {
            i10 += zza((Map.Entry) it.next());
        }
        return i10;
    }

    private static int zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() == zzand.MESSAGE && !key.zze() && !key.zzd()) {
            if (value instanceof zzakg) {
                return zzajg.zza(entry.getKey().zza(), (zzakg) value);
            }
            return zzajg.zza(entry.getKey().zza(), (zzalc) value);
        }
        return zza((zzajt<?>) key, value);
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzall) {
            return ((zzall) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private final Object zza(T t7) {
        Object obj = this.zza.get(t7);
        if (!(obj instanceof zzakg)) {
            return obj;
        }
        throw new NoSuchMethodError();
    }

    public final void zza(zzajr<T> zzajrVar) {
        int zza = zzajrVar.zza.zza();
        for (int i10 = 0; i10 < zza; i10++) {
            zzb((Map.Entry) zzajrVar.zza.zza(i10));
        }
        Iterator<Map.Entry<T, Object>> it = zzajrVar.zza.zzb().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    public static void zza(zzajg zzajgVar, zzamw zzamwVar, int i10, Object obj) {
        if (zzamwVar == zzamw.zzj) {
            zzalc zzalcVar = (zzalc) obj;
            zzakb.zza(zzalcVar);
            zzajgVar.zzk(i10, 3);
            zzalcVar.zza(zzajgVar);
            zzajgVar.zzk(i10, 4);
            return;
        }
        zzajgVar.zzk(i10, zzamwVar.zza());
        switch (zzajq.zzb[zzamwVar.ordinal()]) {
            case 1:
                zzajgVar.zzb(((Double) obj).doubleValue());
                return;
            case 2:
                zzajgVar.zzb(((Float) obj).floatValue());
                return;
            case 3:
                zzajgVar.zzj(((Long) obj).longValue());
                return;
            case 4:
                zzajgVar.zzj(((Long) obj).longValue());
                return;
            case 5:
                zzajgVar.zzl(((Integer) obj).intValue());
                return;
            case 6:
                zzajgVar.zzh(((Long) obj).longValue());
                return;
            case 7:
                zzajgVar.zzk(((Integer) obj).intValue());
                return;
            case 8:
                zzajgVar.zzb(((Boolean) obj).booleanValue());
                return;
            case 9:
                ((zzalc) obj).zza(zzajgVar);
                return;
            case 10:
                zzajgVar.zzc((zzalc) obj);
                return;
            case 11:
                if (obj instanceof zzaip) {
                    zzajgVar.zzb((zzaip) obj);
                    return;
                } else {
                    zzajgVar.zzb((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof zzaip) {
                    zzajgVar.zzb((zzaip) obj);
                    return;
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzajgVar.zzb(bArr, 0, bArr.length);
                    return;
                }
            case 13:
                zzajgVar.zzn(((Integer) obj).intValue());
                return;
            case 14:
                zzajgVar.zzk(((Integer) obj).intValue());
                return;
            case 15:
                zzajgVar.zzh(((Long) obj).longValue());
                return;
            case 16:
                zzajgVar.zzm(((Integer) obj).intValue());
                return;
            case 17:
                zzajgVar.zzi(((Long) obj).longValue());
                return;
            case 18:
                if (obj instanceof zzaka) {
                    zzajgVar.zzl(((zzaka) obj).zza());
                    return;
                } else {
                    zzajgVar.zzl(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }
}
