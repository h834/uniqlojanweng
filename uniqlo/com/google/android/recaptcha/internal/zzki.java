package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzki {
    private static final zzki zzb = new zzki(true);
    final zzmu zza = new zzmn(16);
    private boolean zzc;
    private boolean zzd;

    private zzki() {
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x002d. Please report as an issue. */
    public static int zza(zzkh zzkhVar, Object obj) {
        int zzd;
        int zzx;
        zznm zzd2 = zzkhVar.zzd();
        int zza = zzkhVar.zza();
        zzkhVar.zzg();
        int zzx2 = zzjg.zzx(zza << 3);
        if (zzd2 == zznm.zzj) {
            zzlx zzlxVar = (zzlx) obj;
            byte[] bArr = zzla.zzb;
            if (!(zzlxVar instanceof zzih)) {
                zzx2 += zzx2;
            } else {
                throw null;
            }
        }
        zznn zznnVar = zznn.INT;
        int i10 = 4;
        switch (zzd2.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                i10 = 8;
                return zzx2 + i10;
            case 1:
                ((Float) obj).floatValue();
                return zzx2 + i10;
            case 2:
                i10 = zzjg.zzy(((Long) obj).longValue());
                return zzx2 + i10;
            case 3:
                i10 = zzjg.zzy(((Long) obj).longValue());
                return zzx2 + i10;
            case 4:
                i10 = zzjg.zzy(((Integer) obj).intValue());
                return zzx2 + i10;
            case 5:
                ((Long) obj).longValue();
                i10 = 8;
                return zzx2 + i10;
            case 6:
                ((Integer) obj).intValue();
                return zzx2 + i10;
            case 7:
                ((Boolean) obj).booleanValue();
                i10 = 1;
                return zzx2 + i10;
            case 8:
                if (obj instanceof zziv) {
                    zzd = ((zziv) obj).zzd();
                    zzx = zzjg.zzx(zzd);
                    i10 = zzx + zzd;
                    return zzx2 + i10;
                }
                i10 = zzjg.zzw((String) obj);
                return zzx2 + i10;
            case 9:
                i10 = ((zzlx) obj).zzn();
                return zzx2 + i10;
            case 10:
                if (obj instanceof zzlh) {
                    zzd = ((zzlh) obj).zza();
                    zzx = zzjg.zzx(zzd);
                    i10 = zzx + zzd;
                    return zzx2 + i10;
                }
                i10 = zzjg.zzu((zzlx) obj);
                return zzx2 + i10;
            case 11:
                if (obj instanceof zziv) {
                    zzd = ((zziv) obj).zzd();
                    zzx = zzjg.zzx(zzd);
                } else {
                    zzd = ((byte[]) obj).length;
                    zzx = zzjg.zzx(zzd);
                }
                i10 = zzx + zzd;
                return zzx2 + i10;
            case 12:
                i10 = zzjg.zzx(((Integer) obj).intValue());
                return zzx2 + i10;
            case 13:
                i10 = obj instanceof zzku ? zzjg.zzy(((zzku) obj).zza()) : zzjg.zzy(((Integer) obj).intValue());
                return zzx2 + i10;
            case 14:
                ((Integer) obj).intValue();
                return zzx2 + i10;
            case 15:
                ((Long) obj).longValue();
                i10 = 8;
                return zzx2 + i10;
            case 16:
                int intValue = ((Integer) obj).intValue();
                i10 = zzjg.zzx((intValue >> 31) ^ (intValue + intValue));
                return zzx2 + i10;
            case 17:
                long longValue = ((Long) obj).longValue();
                i10 = zzjg.zzy((longValue >> 63) ^ (longValue + longValue));
                return zzx2 + i10;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static zzki zzd() {
        return zzb;
    }

    private static Object zzl(Object obj) {
        if (obj instanceof zzmc) {
            return ((zzmc) obj).zzd();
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

    private final void zzm(Map.Entry entry) {
        zzlx zzj;
        zzkh zzkhVar = (zzkh) entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof zzlh;
        zzkhVar.zzg();
        if (zzkhVar.zze() == zznn.MESSAGE) {
            Object zze = zze(zzkhVar);
            if (zze == null) {
                this.zza.put(zzkhVar, zzl(value));
                if (z10) {
                    this.zzd = true;
                    return;
                }
                return;
            }
            if (!z10) {
                if (zze instanceof zzmc) {
                    zzj = zzkhVar.zzc((zzmc) zze, (zzmc) value);
                } else {
                    zzlw zzab = ((zzlx) zze).zzab();
                    zzkhVar.zzb(zzab, (zzlx) value);
                    zzj = zzab.zzj();
                }
                this.zza.put(zzkhVar, zzj);
                return;
            }
            throw null;
        }
        if (!z10) {
            this.zza.put(zzkhVar, zzl(value));
            return;
        }
        throw new IllegalStateException("Lazy fields must be message-valued");
    }

    private static boolean zzn(Map.Entry entry) {
        zzkh zzkhVar = (zzkh) entry.getKey();
        if (zzkhVar.zze() != zznn.MESSAGE) {
            return true;
        }
        zzkhVar.zzg();
        Object value = entry.getValue();
        if (value instanceof zzly) {
            return ((zzly) value).zzo();
        }
        if (value instanceof zzlh) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzo(Map.Entry entry) {
        zzkh zzkhVar = (zzkh) entry.getKey();
        Object value = entry.getValue();
        if (zzkhVar.zze() == zznn.MESSAGE) {
            zzkhVar.zzg();
            zzkhVar.zzf();
            if (value instanceof zzlh) {
                int zza = ((zzkh) entry.getKey()).zza();
                int zzx = zzjg.zzx(8);
                int zzx2 = zzjg.zzx(zza) + zzjg.zzx(16);
                int zzx3 = zzjg.zzx(24);
                int zza2 = ((zzlh) value).zza();
                return zzx + zzx + zzx2 + zzjg.zzx(zza2) + zza2 + zzx3;
            }
            int zza3 = ((zzkh) entry.getKey()).zza();
            int zzx4 = zzjg.zzx(8);
            int zzx5 = zzjg.zzx(zza3) + zzjg.zzx(16);
            return zzx4 + zzx4 + zzx5 + zzjg.zzu((zzlx) value) + zzjg.zzx(24);
        }
        return zza(zzkhVar, value);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzki)) {
            return false;
        }
        return this.zza.equals(((zzki) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzb() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.zza.zzb(); i11++) {
            i10 += zzo(this.zza.zzg(i11));
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            i10 += zzo((Map.Entry) it.next());
        }
        return i10;
    }

    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzki clone() {
        zzki zzkiVar = new zzki();
        for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
            Map.Entry zzg = this.zza.zzg(i10);
            zzkiVar.zzi((zzkh) zzg.getKey(), zzg.getValue());
        }
        for (Map.Entry entry : this.zza.zzc()) {
            zzkiVar.zzi((zzkh) entry.getKey(), entry.getValue());
        }
        zzkiVar.zzd = this.zzd;
        return zzkiVar;
    }

    public final Object zze(zzkh zzkhVar) {
        Object obj = this.zza.get(zzkhVar);
        if (!(obj instanceof zzlh)) {
            return obj;
        }
        throw null;
    }

    public final Iterator zzf() {
        if (this.zzd) {
            return new zzlg(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    public final void zzg() {
        if (!this.zzc) {
            for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
                Map.Entry zzg = this.zza.zzg(i10);
                if (zzg.getValue() instanceof zzks) {
                    ((zzks) zzg.getValue()).zzD();
                }
            }
            this.zza.zza();
            this.zzc = true;
        }
    }

    public final void zzh(zzki zzkiVar) {
        for (int i10 = 0; i10 < zzkiVar.zza.zzb(); i10++) {
            zzm(zzkiVar.zza.zzg(i10));
        }
        Iterator it = zzkiVar.zza.zzc().iterator();
        while (it.hasNext()) {
            zzm((Map.Entry) it.next());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if ((r7 instanceof com.google.android.recaptcha.internal.zzku) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        if ((r7 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if ((r7 instanceof com.google.android.recaptcha.internal.zzlh) == false) goto L32;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0019. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzi(zzkh zzkhVar, Object obj) {
        boolean z10;
        zzkhVar.zzg();
        zzkhVar.zzd();
        byte[] bArr = zzla.zzb;
        obj.getClass();
        zznm zznmVar = zznm.zza;
        zznn zznnVar = zznn.INT;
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
                if (!(obj instanceof zziv)) {
                    break;
                }
                if (obj instanceof zzlh) {
                    this.zzd = true;
                }
                this.zza.put(zzkhVar, obj);
                return;
            case ENUM:
                if (!(obj instanceof Integer)) {
                    break;
                }
                if (obj instanceof zzlh) {
                }
                this.zza.put(zzkhVar, obj);
                return;
            case MESSAGE:
                if (!(obj instanceof zzlx)) {
                    break;
                }
                if (obj instanceof zzlh) {
                }
                this.zza.put(zzkhVar, obj);
                return;
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzkhVar.zza()), zzkhVar.zzd().zza(), obj.getClass().getName()));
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
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            if (!zzn((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzki(boolean z10) {
        zzg();
        zzg();
    }
}
