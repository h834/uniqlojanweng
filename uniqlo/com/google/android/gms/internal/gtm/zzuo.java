package com.google.android.gms.internal.gtm;

import com.google.android.gms.internal.gtm.zzun;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzuo<T extends zzun<T>> {
    private static final zzuo zzb = new zzuo(true);
    final zzxk<T, Object> zza = new zzxa(16);
    private boolean zzc;
    private boolean zzd;

    private zzuo() {
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0023. Please report as an issue. */
    public static int zza(zzun<?> zzunVar, Object obj) {
        zzye zzd = zzunVar.zzd();
        int zza = zzunVar.zza();
        zzunVar.zzg();
        int zzC = zzto.zzC(zza);
        if (zzd == zzye.zzj) {
            zzvi.zzi((zzwk) obj);
            zzC += zzC;
        }
        zzyf zzyfVar = zzyf.INT;
        int i10 = 4;
        switch (zzd.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                i10 = 8;
                return zzC + i10;
            case 1:
                ((Float) obj).floatValue();
                return zzC + i10;
            case 2:
                i10 = zzto.zzE(((Long) obj).longValue());
                return zzC + i10;
            case 3:
                i10 = zzto.zzE(((Long) obj).longValue());
                return zzC + i10;
            case 4:
                i10 = zzto.zzx(((Integer) obj).intValue());
                return zzC + i10;
            case 5:
                ((Long) obj).longValue();
                i10 = 8;
                return zzC + i10;
            case 6:
                ((Integer) obj).intValue();
                return zzC + i10;
            case 7:
                ((Boolean) obj).booleanValue();
                i10 = 1;
                return zzC + i10;
            case 8:
                i10 = obj instanceof zztd ? zzto.zzu((zztd) obj) : zzto.zzB((String) obj);
                return zzC + i10;
            case 9:
                i10 = zzto.zzw((zzwk) obj);
                return zzC + i10;
            case 10:
                i10 = obj instanceof zzvp ? zzto.zzy((zzvp) obj) : zzto.zzz((zzwk) obj);
                return zzC + i10;
            case 11:
                i10 = obj instanceof zztd ? zzto.zzu((zztd) obj) : zzto.zzt((byte[]) obj);
                return zzC + i10;
            case 12:
                i10 = zzto.zzD(((Integer) obj).intValue());
                return zzC + i10;
            case 13:
                i10 = obj instanceof zzvb ? zzto.zzx(((zzvb) obj).zza()) : zzto.zzx(((Integer) obj).intValue());
                return zzC + i10;
            case 14:
                ((Integer) obj).intValue();
                return zzC + i10;
            case 15:
                ((Long) obj).longValue();
                i10 = 8;
                return zzC + i10;
            case 16:
                int intValue = ((Integer) obj).intValue();
                i10 = zzto.zzD((intValue >> 31) ^ (intValue + intValue));
                return zzC + i10;
            case 17:
                long longValue = ((Long) obj).longValue();
                i10 = zzto.zzE((longValue >> 63) ^ (longValue + longValue));
                return zzC + i10;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static <T extends zzun<T>> zzuo<T> zzd() {
        return zzb;
    }

    private static Object zzl(Object obj) {
        if (obj instanceof zzwp) {
            return ((zzwp) obj).zzc();
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            return bArr2;
        }
        return obj;
    }

    private final void zzm(Map.Entry<T, Object> entry) {
        zzwk zzC;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (!(value instanceof zzvp)) {
            key.zzg();
            if (key.zze() == zzyf.MESSAGE) {
                Object zze = zze(key);
                if (zze == null) {
                    this.zza.put(key, zzl(value));
                    return;
                }
                if (zze instanceof zzwp) {
                    zzC = key.zzc((zzwp) zze, (zzwp) value);
                } else {
                    zzwj zzap = ((zzwk) zze).zzap();
                    key.zzb(zzap, (zzwk) value);
                    zzC = zzap.zzC();
                }
                this.zza.put(key, zzC);
                return;
            }
            this.zza.put(key, zzl(value));
            return;
        }
        throw null;
    }

    private static <T extends zzun<T>> boolean zzn(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zze() == zzyf.MESSAGE) {
            key.zzg();
            Object value = entry.getValue();
            if (value instanceof zzwk) {
                if (!((zzwk) value).zzas()) {
                    return false;
                }
            } else {
                if (value instanceof zzvp) {
                    return true;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        }
        return true;
    }

    private static final int zzo(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zze() == zzyf.MESSAGE) {
            key.zzg();
            key.zzf();
            if (value instanceof zzvp) {
                int zza = entry.getKey().zza();
                int zzD = zzto.zzD(8);
                int zza2 = ((zzvp) value).zza();
                return zzto.zzD(zza2) + zza2 + zzto.zzD(24) + zzto.zzD(zza) + zzto.zzD(16) + zzD + zzD;
            }
            int zza3 = entry.getKey().zza();
            int zzD2 = zzto.zzD(8);
            return zzto.zzz((zzwk) value) + zzto.zzD(24) + zzto.zzD(zza3) + zzto.zzD(16) + zzD2 + zzD2;
        }
        return zza(key, value);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzuo)) {
            return false;
        }
        return this.zza.equals(((zzuo) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzb() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.zza.zzb(); i11++) {
            i10 += zzo(this.zza.zzg(i11));
        }
        Iterator<Map.Entry<T, Object>> it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            i10 += zzo(it.next());
        }
        return i10;
    }

    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzuo<T> clone() {
        zzuo<T> zzuoVar = new zzuo<>();
        for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
            Map.Entry<T, Object> zzg = this.zza.zzg(i10);
            zzuoVar.zzi(zzg.getKey(), zzg.getValue());
        }
        for (Map.Entry<T, Object> entry : this.zza.zzc()) {
            zzuoVar.zzi(entry.getKey(), entry.getValue());
        }
        zzuoVar.zzd = this.zzd;
        return zzuoVar;
    }

    public final Object zze(T t7) {
        Object obj = this.zza.get(t7);
        if (!(obj instanceof zzvp)) {
            return obj;
        }
        throw null;
    }

    public final Iterator<Map.Entry<T, Object>> zzf() {
        if (this.zzd) {
            return new zzvo(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzc) {
            return;
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzh(zzuo<T> zzuoVar) {
        for (int i10 = 0; i10 < zzuoVar.zza.zzb(); i10++) {
            zzm(zzuoVar.zza.zzg(i10));
        }
        Iterator<Map.Entry<T, Object>> it = zzuoVar.zza.zzc().iterator();
        while (it.hasNext()) {
            zzm(it.next());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        if ((r7 instanceof com.google.android.gms.internal.gtm.zzvb) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0033, code lost:
    
        if ((r7 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if ((r7 instanceof com.google.android.gms.internal.gtm.zzvp) == false) goto L32;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0017. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzi(T t7, Object obj) {
        boolean z10;
        t7.zzg();
        t7.zzd();
        zzvi.zze(obj);
        zzye zzyeVar = zzye.zza;
        zzyf zzyfVar = zzyf.INT;
        switch (r0.zza()) {
            case INT:
                z10 = obj instanceof Integer;
                break;
            case LONG:
                z10 = obj instanceof Long;
                break;
            case FLOAT:
                z10 = obj instanceof Float;
                break;
            case DOUBLE:
                z10 = obj instanceof Double;
                break;
            case BOOLEAN:
                z10 = obj instanceof Boolean;
                break;
            case STRING:
                z10 = obj instanceof String;
                break;
            case BYTE_STRING:
                if (!(obj instanceof zztd)) {
                    break;
                }
                if (obj instanceof zzvp) {
                    this.zzd = true;
                }
                this.zza.put(t7, obj);
                return;
            case ENUM:
                if (!(obj instanceof Integer)) {
                    break;
                }
                if (obj instanceof zzvp) {
                }
                this.zza.put(t7, obj);
                return;
            case MESSAGE:
                if (!(obj instanceof zzwk)) {
                    break;
                }
                if (obj instanceof zzvp) {
                }
                this.zza.put(t7, obj);
                return;
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t7.zza()), t7.zzd().zza(), obj.getClass().getName()));
        }
    }

    public final boolean zzj() {
        return this.zzc;
    }

    public final boolean zzk() {
        for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
            if (!zzn(this.zza.zzg(i10))) {
                return false;
            }
        }
        Iterator<Map.Entry<T, Object>> it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            if (!zzn(it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzuo(boolean z10) {
        zzg();
        zzg();
    }
}
