package com.google.android.gms.internal.measurement;

import a2.p;
import com.google.android.gms.common.api.a;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.2 */
/* loaded from: classes.dex */
public final class zzlg<T> implements zzlu<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzml.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlc zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzlk zzn;
    private final zzkm zzo;
    private final zzmk<?, ?> zzp;
    private final zzji<?> zzq;
    private final zzkv zzr;

    private zzlg(int[] iArr, Object[] objArr, int i10, int i11, zzlc zzlcVar, boolean z10, int[] iArr2, int i12, int i13, zzlk zzlkVar, zzkm zzkmVar, zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzkv zzkvVar) {
        boolean z11;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzi = zzlcVar instanceof zzjt;
        if (zzjiVar != null && zzjiVar.zza(zzlcVar)) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.zzh = z11;
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i12;
        this.zzm = i13;
        this.zzn = zzlkVar;
        this.zzo = zzkmVar;
        this.zzp = zzmkVar;
        this.zzq = zzjiVar;
        this.zzg = zzlcVar;
        this.zzr = zzkvVar;
    }

    private static <T> double zza(T t7, long j10) {
        return ((Double) zzml.zze(t7, j10)).doubleValue();
    }

    private static <T> float zzb(T t7, long j10) {
        return ((Float) zzml.zze(t7, j10)).floatValue();
    }

    private static <T> int zzc(T t7, long j10) {
        return ((Integer) zzml.zze(t7, j10)).intValue();
    }

    private static <T> long zzd(T t7, long j10) {
        return ((Long) zzml.zze(t7, j10)).longValue();
    }

    private final zzlu zze(int i10) {
        int i11 = (i10 / 3) << 1;
        zzlu zzluVar = (zzlu) this.zzd[i11];
        if (zzluVar != null) {
            return zzluVar;
        }
        zzlu<T> zza2 = zzlq.zza().zza((Class) this.zzd[i11 + 1]);
        this.zzd[i11] = zza2;
        return zza2;
    }

    private final Object zzf(int i10) {
        return this.zzd[(i10 / 3) << 1];
    }

    private static boolean zzg(int i10) {
        return (i10 & 536870912) != 0;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
    private static int zza(byte[] bArr, int i10, int i11, zzms zzmsVar, Class<?> cls, zzij zzijVar) {
        switch (zzlf.zza[zzmsVar.ordinal()]) {
            case 1:
                int zzd = zzig.zzd(bArr, i10, zzijVar);
                zzijVar.zzc = Boolean.valueOf(zzijVar.zzb != 0);
                return zzd;
            case 2:
                return zzig.zza(bArr, i10, zzijVar);
            case 3:
                zzijVar.zzc = Double.valueOf(zzig.zza(bArr, i10));
                return i10 + 8;
            case 4:
            case 5:
                zzijVar.zzc = Integer.valueOf(zzig.zzc(bArr, i10));
                return i10 + 4;
            case 6:
            case 7:
                zzijVar.zzc = Long.valueOf(zzig.zzd(bArr, i10));
                return i10 + 8;
            case 8:
                zzijVar.zzc = Float.valueOf(zzig.zzb(bArr, i10));
                return i10 + 4;
            case 9:
            case 10:
            case 11:
                int zzc = zzig.zzc(bArr, i10, zzijVar);
                zzijVar.zzc = Integer.valueOf(zzijVar.zza);
                return zzc;
            case 12:
            case 13:
                int zzd2 = zzig.zzd(bArr, i10, zzijVar);
                zzijVar.zzc = Long.valueOf(zzijVar.zzb);
                return zzd2;
            case 14:
                return zzig.zza(zzlq.zza().zza((Class) cls), bArr, i10, i11, zzijVar);
            case 15:
                int zzc2 = zzig.zzc(bArr, i10, zzijVar);
                zzijVar.zzc = Integer.valueOf(zziw.zza(zzijVar.zza));
                return zzc2;
            case 16:
                int zzd3 = zzig.zzd(bArr, i10, zzijVar);
                zzijVar.zzc = Long.valueOf(zziw.zza(zzijVar.zzb));
                return zzd3;
            case 17:
                return zzig.zzb(bArr, i10, zzijVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final int zzc(int i10) {
        return this.zzc[i10 + 1];
    }

    private final zzjx zzd(int i10) {
        return (zzjx) this.zzd[((i10 / 3) << 1) + 1];
    }

    private static void zzf(Object obj) {
        if (!zzg(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzjt) {
            return ((zzjt) obj).zzco();
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001b. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zzb(T t7) {
        int i10;
        int zza2;
        int i11;
        int zzc;
        int length = this.zzc.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int zzc2 = zzc(i13);
            int i14 = this.zzc[i13];
            long j10 = 1048575 & zzc2;
            int i15 = 37;
            switch ((zzc2 & 267386880) >>> 20) {
                case 0:
                    i10 = i12 * 53;
                    zza2 = zzjv.zza(Double.doubleToLongBits(zzml.zza(t7, j10)));
                    i12 = zza2 + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    zza2 = Float.floatToIntBits(zzml.zzb(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    zza2 = zzjv.zza(zzml.zzd(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    zza2 = zzjv.zza(zzml.zzd(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 4:
                    i11 = i12 * 53;
                    zzc = zzml.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 5:
                    i10 = i12 * 53;
                    zza2 = zzjv.zza(zzml.zzd(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 6:
                    i11 = i12 * 53;
                    zzc = zzml.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 7:
                    i10 = i12 * 53;
                    zza2 = zzjv.zza(zzml.zzh(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 8:
                    i10 = i12 * 53;
                    zza2 = ((String) zzml.zze(t7, j10)).hashCode();
                    i12 = zza2 + i10;
                    break;
                case 9:
                    Object zze = zzml.zze(t7, j10);
                    if (zze != null) {
                        i15 = zze.hashCode();
                    }
                    i12 = (i12 * 53) + i15;
                    break;
                case 10:
                    i10 = i12 * 53;
                    zza2 = zzml.zze(t7, j10).hashCode();
                    i12 = zza2 + i10;
                    break;
                case 11:
                    i11 = i12 * 53;
                    zzc = zzml.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 12:
                    i11 = i12 * 53;
                    zzc = zzml.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 13:
                    i11 = i12 * 53;
                    zzc = zzml.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 14:
                    i10 = i12 * 53;
                    zza2 = zzjv.zza(zzml.zzd(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 15:
                    i11 = i12 * 53;
                    zzc = zzml.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 16:
                    i10 = i12 * 53;
                    zza2 = zzjv.zza(zzml.zzd(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 17:
                    Object zze2 = zzml.zze(t7, j10);
                    if (zze2 != null) {
                        i15 = zze2.hashCode();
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
                    zza2 = zzml.zze(t7, j10).hashCode();
                    i12 = zza2 + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    zza2 = zzml.zze(t7, j10).hashCode();
                    i12 = zza2 + i10;
                    break;
                case 51:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzjv.zza(Double.doubleToLongBits(zza(t7, j10)));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = Float.floatToIntBits(zzb(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzjv.zza(zzd(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzjv.zza(zzd(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzjv.zza(zzd(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzjv.zza(zze(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = ((String) zzml.zze(t7, j10)).hashCode();
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzml.zze(t7, j10).hashCode();
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzml.zze(t7, j10).hashCode();
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzjv.zza(zzd(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzjv.zza(zzd(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzc((zzlg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzml.zze(t7, j10).hashCode();
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = this.zzp.zzd(t7).hashCode() + (i12 * 53);
        return this.zzh ? (hashCode * 53) + this.zzq.zza(t7).hashCode() : hashCode;
    }

    public static zzmj zzc(Object obj) {
        zzjt zzjtVar = (zzjt) obj;
        zzmj zzmjVar = zzjtVar.zzb;
        if (zzmjVar != zzmj.zzc()) {
            return zzmjVar;
        }
        zzmj zzd = zzmj.zzd();
        zzjtVar.zzb = zzd;
        return zzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzd(T t7) {
        if (zzg(t7)) {
            if (t7 instanceof zzjt) {
                zzjt zzjtVar = (zzjt) t7;
                zzjtVar.zzc(a.e.API_PRIORITY_OTHER);
                zzjtVar.zza = 0;
                zzjtVar.zzcm();
            }
            int length = this.zzc.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int zzc = zzc(i10);
                long j10 = 1048575 & zzc;
                int i11 = (zzc & 267386880) >>> 20;
                if (i11 != 9) {
                    if (i11 != 60 && i11 != 68) {
                        switch (i11) {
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
                                this.zzo.zzb(t7, j10);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t7, j10);
                                if (object != null) {
                                    unsafe.putObject(t7, j10, this.zzr.zzc(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzc((zzlg<T>) t7, this.zzc[i10], i10)) {
                        zze(i10).zzd(zzb.getObject(t7, j10));
                    }
                }
                if (zzc((zzlg<T>) t7, i10)) {
                    zze(i10).zzd(zzb.getObject(t7, j10));
                }
            }
            this.zzp.zzf(t7);
            if (this.zzh) {
                this.zzq.zzc(t7);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzlu] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzlu] */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zze(T t7) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            boolean z10 = true;
            if (i14 >= this.zzl) {
                return !this.zzh || this.zzq.zza(t7).zzg();
            }
            int i15 = this.zzk[i14];
            int i16 = this.zzc[i15];
            int zzc = zzc(i15);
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
            if (((268435456 & zzc) != 0) && !zza((zzlg<T>) t7, i15, i10, i11, i19)) {
                return false;
            }
            int i20 = (267386880 & zzc) >>> 20;
            if (i20 != 9 && i20 != 17) {
                if (i20 != 27) {
                    if (i20 == 60 || i20 == 68) {
                        if (zzc((zzlg<T>) t7, i16, i15) && !zza((Object) t7, zzc, zze(i15))) {
                            return false;
                        }
                    } else if (i20 != 49) {
                        if (i20 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzd = this.zzr.zzd(zzml.zze(t7, zzc & 1048575));
                            if (!zzd.isEmpty()) {
                                if (this.zzr.zza(zzf(i15)).zzc.zzb() == zzmz.MESSAGE) {
                                    Iterator<?> it = zzd.values().iterator();
                                    ?? r1 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Object next = it.next();
                                        r1 = r1;
                                        if (r1 == 0) {
                                            r1 = zzlq.zza().zza((Class) next.getClass());
                                        }
                                        if (!r1.zze(next)) {
                                            z10 = false;
                                            break;
                                        }
                                    }
                                }
                            }
                            if (!z10) {
                                return false;
                            }
                        }
                    }
                }
                List list = (List) zzml.zze(t7, zzc & 1048575);
                if (!list.isEmpty()) {
                    ?? zze = zze(i15);
                    int i21 = 0;
                    while (true) {
                        if (i21 >= list.size()) {
                            break;
                        }
                        if (!zze.zze(list.get(i21))) {
                            z10 = false;
                            break;
                        }
                        i21++;
                    }
                }
                if (!z10) {
                    return false;
                }
            } else if (zza((zzlg<T>) t7, i15, i10, i11, i19) && !zza((Object) t7, zzc, zze(i15))) {
                return false;
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
    }

    private final boolean zzc(T t7, T t10, int i10) {
        return zzc((zzlg<T>) t7, i10) == zzc((zzlg<T>) t10, i10);
    }

    private final boolean zzc(T t7, int i10) {
        int zzb2 = zzb(i10);
        long j10 = zzb2 & 1048575;
        if (j10 != 1048575) {
            return (zzml.zzc(t7, j10) & (1 << (zzb2 >>> 20))) != 0;
        }
        int zzc = zzc(i10);
        long j11 = zzc & 1048575;
        switch ((zzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzml.zza(t7, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzml.zzb(t7, j11)) != 0;
            case 2:
                return zzml.zzd(t7, j11) != 0;
            case 3:
                return zzml.zzd(t7, j11) != 0;
            case 4:
                return zzml.zzc(t7, j11) != 0;
            case 5:
                return zzml.zzd(t7, j11) != 0;
            case 6:
                return zzml.zzc(t7, j11) != 0;
            case 7:
                return zzml.zzh(t7, j11);
            case 8:
                Object zze = zzml.zze(t7, j11);
                if (zze instanceof String) {
                    return !((String) zze).isEmpty();
                }
                if (zze instanceof zzik) {
                    return !zzik.zza.equals(zze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzml.zze(t7, j11) != null;
            case 10:
                return !zzik.zza.equals(zzml.zze(t7, j11));
            case 11:
                return zzml.zzc(t7, j11) != 0;
            case 12:
                return zzml.zzc(t7, j11) != 0;
            case 13:
                return zzml.zzc(t7, j11) != 0;
            case 14:
                return zzml.zzd(t7, j11) != 0;
            case 15:
                return zzml.zzc(t7, j11) != 0;
            case 16:
                return zzml.zzd(t7, j11) != 0;
            case 17:
                return zzml.zze(t7, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x005a. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v19 */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zza(T t7) {
        int i10;
        int i11;
        int i12;
        boolean z10;
        int zza2;
        int zzb2;
        int zzd;
        int zzd2;
        int zzi;
        int zzj;
        int zza3;
        Unsafe unsafe = zzb;
        ?? r92 = 0;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1048575;
        while (i15 < this.zzc.length) {
            int zzc = zzc(i15);
            int i18 = (267386880 & zzc) >>> 20;
            int[] iArr = this.zzc;
            int i19 = iArr[i15];
            int i20 = iArr[i15 + 2];
            int i21 = i20 & i13;
            if (i18 <= 17) {
                if (i21 != i17) {
                    i14 = i21 == i13 ? r92 : unsafe.getInt(t7, i21);
                    i17 = i21;
                }
                i10 = i17;
                i11 = i14;
                i12 = 1 << (i20 >>> 20);
            } else {
                i10 = i17;
                i11 = i14;
                i12 = r92;
            }
            long j10 = zzc & i13;
            if (i18 >= zzjn.zza.zza()) {
                zzjn.zzb.zza();
            }
            int i22 = i12;
            switch (i18) {
                case 0:
                    z10 = r92;
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzjc.zza(i19, 0.0d);
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    z10 = r92;
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzjc.zza(i19, 0.0f);
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    z10 = r92;
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzjc.zzd(i19, unsafe.getLong(t7, j10));
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    z10 = r92;
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzjc.zzg(i19, unsafe.getLong(t7, j10));
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    z10 = r92;
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzjc.zzg(i19, unsafe.getInt(t7, j10));
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    z10 = r92;
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzjc.zzc(i19, 0L);
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        z10 = false;
                        zza2 = zzjc.zzf(i19, 0);
                        i16 += zza2;
                        break;
                    }
                    z10 = false;
                    break;
                case 7:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zzb2 = zzjc.zzb(i19, true);
                        i16 += zzb2;
                    }
                    z10 = false;
                    break;
                case 8:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        Object object = unsafe.getObject(t7, j10);
                        if (object instanceof zzik) {
                            zzb2 = zzjc.zzc(i19, (zzik) object);
                        } else {
                            zzb2 = zzjc.zzb(i19, (String) object);
                        }
                        i16 += zzb2;
                    }
                    z10 = false;
                    break;
                case 9:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        i16 += zzlw.zza(i19, unsafe.getObject(t7, j10), (zzlu<?>) zze(i15));
                    }
                    z10 = false;
                    break;
                case 10:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zzb2 = zzjc.zzc(i19, (zzik) unsafe.getObject(t7, j10));
                        i16 += zzb2;
                    }
                    z10 = false;
                    break;
                case 11:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zzb2 = zzjc.zzj(i19, unsafe.getInt(t7, j10));
                        i16 += zzb2;
                    }
                    z10 = false;
                    break;
                case 12:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zzb2 = zzjc.zze(i19, unsafe.getInt(t7, j10));
                        i16 += zzb2;
                    }
                    z10 = false;
                    break;
                case 13:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        i16 += zzjc.zzh(i19, 0);
                    }
                    z10 = false;
                    break;
                case 14:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zzb2 = zzjc.zze(i19, 0L);
                        i16 += zzb2;
                    }
                    z10 = false;
                    break;
                case 15:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zzb2 = zzjc.zzi(i19, unsafe.getInt(t7, j10));
                        i16 += zzb2;
                    }
                    z10 = false;
                    break;
                case 16:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zzb2 = zzjc.zzf(i19, unsafe.getLong(t7, j10));
                        i16 += zzb2;
                    }
                    z10 = false;
                    break;
                case 17:
                    if (zza((zzlg<T>) t7, i15, i10, i11, i22)) {
                        zzb2 = zzjc.zzb(i19, (zzlc) unsafe.getObject(t7, j10), zze(i15));
                        i16 += zzb2;
                    }
                    z10 = false;
                    break;
                case 18:
                    zzd = zzlw.zzd(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 19:
                    zzd = zzlw.zzc(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 20:
                    zzd = zzlw.zzf(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 21:
                    zzd = zzlw.zzj(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 22:
                    zzd = zzlw.zze(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 23:
                    zzd = zzlw.zzd(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 24:
                    zzd = zzlw.zzc(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 25:
                    zzd = zzlw.zza(i19, (List<?>) unsafe.getObject(t7, j10), (boolean) r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 26:
                    zzd = zzlw.zzb(i19, (List) unsafe.getObject(t7, j10));
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 27:
                    zzd = zzlw.zzb(i19, (List<?>) unsafe.getObject(t7, j10), (zzlu<?>) zze(i15));
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 28:
                    zzd = zzlw.zza(i19, (List<zzik>) unsafe.getObject(t7, j10));
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 29:
                    zzd = zzlw.zzi(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 30:
                    zzd = zzlw.zzb(i19, (List<Integer>) unsafe.getObject(t7, j10), (boolean) r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 31:
                    zzd = zzlw.zzc(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 32:
                    zzd = zzlw.zzd(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 33:
                    zzd = zzlw.zzg(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 34:
                    zzd = zzlw.zzh(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 35:
                    zzd2 = zzlw.zzd((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 36:
                    zzd2 = zzlw.zzc((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 37:
                    zzd2 = zzlw.zzf((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 38:
                    zzd2 = zzlw.zzj((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 39:
                    zzd2 = zzlw.zze((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 40:
                    zzd2 = zzlw.zzd((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 41:
                    zzd2 = zzlw.zzc((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 42:
                    zzd2 = zzlw.zza((List<?>) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 43:
                    zzd2 = zzlw.zzi((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 44:
                    zzd2 = zzlw.zzb((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 45:
                    zzd2 = zzlw.zzc((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 46:
                    zzd2 = zzlw.zzd((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 47:
                    zzd2 = zzlw.zzg((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 48:
                    zzd2 = zzlw.zzh((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i19);
                        zzj = zzjc.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 49:
                    zzd = zzlw.zza(i19, (List<zzlc>) unsafe.getObject(t7, j10), (zzlu<?>) zze(i15));
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 50:
                    zzd = this.zzr.zza(i19, unsafe.getObject(t7, j10), zzf(i15));
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 51:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zza(i19, 0.0d);
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 52:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zza(i19, 0.0f);
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 53:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzd(i19, zzd(t7, j10));
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 54:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzg(i19, zzd(t7, j10));
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 55:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzg(i19, zzc(t7, j10));
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 56:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzc(i19, 0L);
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 57:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzf(i19, (int) r92);
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 58:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzb(i19, true);
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 59:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        Object object2 = unsafe.getObject(t7, j10);
                        if (object2 instanceof zzik) {
                            zza3 = zzjc.zzc(i19, (zzik) object2);
                        } else {
                            zza3 = zzjc.zzb(i19, (String) object2);
                        }
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 60:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zzd = zzlw.zza(i19, unsafe.getObject(t7, j10), (zzlu<?>) zze(i15));
                        i16 += zzd;
                    }
                    z10 = r92;
                    break;
                case 61:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzc(i19, (zzik) unsafe.getObject(t7, j10));
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 62:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzj(i19, zzc(t7, j10));
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 63:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zze(i19, zzc(t7, j10));
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 64:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzh(i19, (int) r92);
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 65:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zze(i19, 0L);
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 66:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzi(i19, zzc(t7, j10));
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 67:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzf(i19, zzd(t7, j10));
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                case 68:
                    if (zzc((zzlg<T>) t7, i19, i15)) {
                        zza3 = zzjc.zzb(i19, (zzlc) unsafe.getObject(t7, j10), zze(i15));
                        i16 += zza3;
                    }
                    z10 = r92;
                    break;
                default:
                    z10 = r92;
                    break;
            }
            i15 += 3;
            i17 = i10;
            r92 = z10;
            i14 = i11;
            i13 = 1048575;
        }
        int i23 = r92;
        zzmk<?, ?> zzmkVar = this.zzp;
        int zza4 = i16 + zzmkVar.zza((zzmk<?, ?>) zzmkVar.zzd(t7));
        if (!this.zzh) {
            return zza4;
        }
        zzjm<?> zza5 = this.zzq.zza(t7);
        int zza6 = zza5.zza.zza();
        for (int i24 = i23; i24 < zza6; i24++) {
            Map.Entry<?, Object> zza7 = zza5.zza.zza(i24);
            i23 += zzjm.zza((zzjo<?>) zza7.getKey(), zza7.getValue());
        }
        for (Map.Entry<?, Object> entry : zza5.zza.zzb()) {
            i23 += zzjm.zza((zzjo<?>) entry.getKey(), entry.getValue());
        }
        return zza4 + i23;
    }

    private static <T> boolean zze(T t7, long j10) {
        return ((Boolean) zzml.zze(t7, j10)).booleanValue();
    }

    private final boolean zzc(T t7, int i10, int i11) {
        return zzml.zzc(t7, (long) (zzb(i11) & 1048575)) == i10;
    }

    private final int zzb(int i10) {
        return this.zzc[i10 + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t7, T t10, int i10) {
        int i11 = this.zzc[i10];
        if (zzc((zzlg<T>) t10, i11, i10)) {
            long zzc = zzc(i10) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t10, zzc);
            if (object != null) {
                zzlu zze = zze(i10);
                if (!zzc((zzlg<T>) t7, i11, i10)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t7, zzc, object);
                    } else {
                        Object zza2 = zze.zza();
                        zze.zza(zza2, object);
                        unsafe.putObject(t7, zzc, zza2);
                    }
                    zzb((zzlg<T>) t7, i11, i10);
                    return;
                }
                Object object2 = unsafe.getObject(t7, zzc);
                if (!zzg(object2)) {
                    Object zza3 = zze.zza();
                    zze.zza(zza3, object2);
                    unsafe.putObject(t7, zzc, zza3);
                    object2 = zza3;
                }
                zze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i10] + " is present but null: " + String.valueOf(t10));
        }
    }

    private final void zzb(T t7, int i10) {
        int zzb2 = zzb(i10);
        long j10 = 1048575 & zzb2;
        if (j10 == 1048575) {
            return;
        }
        zzml.zza((Object) t7, j10, (1 << (zzb2 >>> 20)) | zzml.zzc(t7, j10));
    }

    private final void zzb(T t7, int i10, int i11) {
        zzml.zza((Object) t7, zzb(i11) & 1048575, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (com.google.android.gms.internal.measurement.zzlw.zza(com.google.android.gms.internal.measurement.zzml.zze(r10, r6), com.google.android.gms.internal.measurement.zzml.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:
    
        if (com.google.android.gms.internal.measurement.zzlw.zza(com.google.android.gms.internal.measurement.zzml.zze(r10, r6), com.google.android.gms.internal.measurement.zzml.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
    
        if (com.google.android.gms.internal.measurement.zzlw.zza(com.google.android.gms.internal.measurement.zzml.zze(r10, r6), com.google.android.gms.internal.measurement.zzml.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
    
        if (com.google.android.gms.internal.measurement.zzlw.zza(com.google.android.gms.internal.measurement.zzml.zze(r10, r6), com.google.android.gms.internal.measurement.zzml.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzh(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzh(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0154, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0178, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018b, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
    
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.zzml.zzb(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.zzml.zzb(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bf, code lost:
    
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.zzml.zza(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.zzml.zza(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (com.google.android.gms.internal.measurement.zzlw.zza(com.google.android.gms.internal.measurement.zzml.zze(r10, r6), com.google.android.gms.internal.measurement.zzml.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c5 A[LOOP:0: B:2:0x0005->B:86:0x01c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c4 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzb(T t7, T t10) {
        int length = this.zzc.length;
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 < length) {
                int zzc = zzc(i10);
                long j10 = zzc & 1048575;
                switch ((zzc & 267386880) >>> 20) {
                    case 0:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                            return false;
                        }
                        i10 += 3;
                    case 1:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 2:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 3:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 4:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 5:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 6:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 7:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 8:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 9:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 10:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 11:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 12:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 13:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 14:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 15:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 16:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    case 17:
                        if (zzc(t7, t10, i10)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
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
                        z10 = zzlw.zza(zzml.zze(t7, j10), zzml.zze(t10, j10));
                        if (z10) {
                        }
                        break;
                    case 50:
                        z10 = zzlw.zza(zzml.zze(t7, j10), zzml.zze(t10, j10));
                        if (z10) {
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
                        long zzb2 = zzb(i10) & 1048575;
                        if (zzml.zzc(t7, zzb2) == zzml.zzc(t10, zzb2)) {
                            break;
                        }
                        z10 = false;
                        if (z10) {
                        }
                        break;
                    default:
                        if (z10) {
                        }
                        break;
                }
            } else {
                if (!this.zzp.zzd(t7).equals(this.zzp.zzd(t10))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzq.zza(t7).equals(this.zzq.zza(t10));
                }
                return true;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0d4a, code lost:
    
        if (r13 == 1048575) goto L532;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0d4c, code lost:
    
        r28.putInt(r15, r13, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0d52, code lost:
    
        r6 = r11.zzl;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0a7d, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkb.zzi();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0d59, code lost:
    
        if (r6 >= r11.zzm) goto L650;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0d5b, code lost:
    
        r3 = (com.google.android.gms.internal.measurement.zzmj) zza((java.lang.Object) r32, r11.zzk[r6], (int) r3, (com.google.android.gms.internal.measurement.zzmk<UT, int>) r11.zzp, (java.lang.Object) r32);
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0d71, code lost:
    
        if (r3 == null) goto L538;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0d73, code lost:
    
        r11.zzp.zzb((java.lang.Object) r15, (T) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0d78, code lost:
    
        if (r8 != 0) goto L544;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0d7c, code lost:
    
        if (r7 != r35) goto L542;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0d83, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkb.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0d8a, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0d86, code lost:
    
        if (r7 > r35) goto L548;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0d88, code lost:
    
        if (r10 != r8) goto L548;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0d8f, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkb.zzg();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x0426. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:458:0x0aa5. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:557:0x00af. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0952 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0943 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0d29 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0cbe A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v59, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(T t7, byte[] bArr, int i10, int i11, int i12, zzij zzijVar) {
        Unsafe unsafe;
        int i13;
        zzlg<T> zzlgVar;
        int i14;
        int zza2;
        int i15;
        zzlg<T> zzlgVar2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        zzij zzijVar2;
        int i21;
        zzij zzijVar3;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Unsafe unsafe2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        zzij zzijVar4;
        int i33;
        int i34;
        int i35;
        int zzd;
        int i36;
        int i37;
        int zza3;
        int i38;
        int i39;
        Object obj;
        Unsafe unsafe3;
        Unsafe unsafe4;
        zzkc zzkcVar;
        int i40;
        zzij zzijVar5;
        int i41;
        int i42;
        Unsafe unsafe5;
        int i43;
        int i44;
        int i45;
        int i46;
        Unsafe unsafe6;
        int i47;
        int i48;
        int i49;
        int i50;
        zzij zzijVar6;
        int i51;
        int i52;
        Unsafe unsafe7;
        zzkc zzkcVar2;
        int i53;
        zzij zzijVar7;
        int i54;
        int i55;
        zzij zzijVar8;
        zzkc zzkcVar3;
        int zza4;
        zzlg<T> zzlgVar3 = this;
        T t10 = t7;
        byte[] bArr2 = bArr;
        int i56 = i11;
        int i57 = i12;
        zzij zzijVar9 = zzijVar;
        zzf(t7);
        Unsafe unsafe8 = zzb;
        int i58 = i10;
        int i59 = 0;
        int i60 = 0;
        int i61 = 0;
        int i62 = -1;
        int i63 = 1048575;
        while (true) {
            if (i58 < i56) {
                int i64 = i58 + 1;
                byte b9 = bArr2[i58];
                if (b9 < 0) {
                    int zza5 = zzig.zza(b9, bArr2, i64, zzijVar9);
                    i14 = zzijVar9.zza;
                    i64 = zza5;
                } else {
                    i14 = b9;
                }
                int i65 = i14 >>> 3;
                int i66 = i14 & 7;
                if (i65 > i62) {
                    zza2 = (i65 < zzlgVar3.zze || i65 > zzlgVar3.zzf) ? -1 : zzlgVar3.zza(i65, i59 / 3);
                } else {
                    zza2 = zzlgVar3.zza(i65);
                }
                int i67 = zza2;
                if (i67 != -1) {
                    int[] iArr = zzlgVar3.zzc;
                    int i68 = iArr[i67 + 1];
                    int i69 = (i68 & 267386880) >>> 20;
                    int i70 = i64;
                    int i71 = i14;
                    long j10 = i68 & 1048575;
                    if (i69 > 17) {
                        i18 = i61;
                        i19 = i63;
                        zzij zzijVar10 = zzijVar9;
                        int i72 = i71;
                        Unsafe unsafe9 = unsafe8;
                        if (i69 != 27) {
                            if (i69 > 49) {
                                Unsafe unsafe10 = unsafe9;
                                i59 = i67;
                                i32 = i70;
                                int i73 = i72;
                                if (i69 != 50) {
                                    zzijVar2 = zzijVar10;
                                    unsafe = unsafe10;
                                    t10 = t7;
                                    Unsafe unsafe11 = zzb;
                                    long j11 = iArr[i59 + 2] & 1048575;
                                    switch (i69) {
                                        case 51:
                                            zzlgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 1) {
                                                unsafe11.putObject(t10, j10, Double.valueOf(zzig.zza(bArr2, i34)));
                                                i35 = i34 + 8;
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = i35;
                                                if (i58 != i34) {
                                                    i15 = i12;
                                                    i21 = i58;
                                                    break;
                                                } else {
                                                    int i74 = i17;
                                                    int i75 = i16;
                                                    bArr2 = bArr;
                                                    i56 = i11;
                                                    zzijVar9 = zzijVar2;
                                                    i62 = i75;
                                                    i59 = i20;
                                                    i60 = i74;
                                                    i61 = i18;
                                                    i63 = i19;
                                                    unsafe8 = unsafe;
                                                    zzlgVar3 = zzlgVar2;
                                                    i57 = i12;
                                                }
                                            }
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                        case 52:
                                            zzlgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 5) {
                                                unsafe11.putObject(t10, j10, Float.valueOf(zzig.zzb(bArr2, i34)));
                                                i35 = i34 + 4;
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = i35;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            zzlgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                zzd = zzig.zzd(bArr2, i34, zzijVar2);
                                                unsafe11.putObject(t10, j10, Long.valueOf(zzijVar2.zzb));
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = zzd;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            zzlgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                zzd = zzig.zzc(bArr2, i34, zzijVar2);
                                                unsafe11.putObject(t10, j10, Integer.valueOf(zzijVar2.zza));
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = zzd;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            zzlgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 1) {
                                                unsafe11.putObject(t10, j10, Long.valueOf(zzig.zzd(bArr2, i34)));
                                                i35 = i34 + 8;
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = i35;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            zzlgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 5) {
                                                unsafe11.putObject(t10, j10, Integer.valueOf(zzig.zzc(bArr2, i34)));
                                                i35 = i34 + 4;
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = i35;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 58:
                                            zzlgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                zzd = zzig.zzd(bArr2, i34, zzijVar2);
                                                unsafe11.putObject(t10, j10, Boolean.valueOf(zzijVar2.zzb != 0));
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = zzd;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 59:
                                            zzlgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 2) {
                                                int zzc = zzig.zzc(bArr2, i34, zzijVar2);
                                                int i76 = zzijVar2.zza;
                                                if (i76 == 0) {
                                                    unsafe11.putObject(t10, j10, "");
                                                } else {
                                                    if ((i68 & 536870912) != 0 && !zzmp.zzc(bArr2, zzc, zzc + i76)) {
                                                        throw zzkb.zzd();
                                                    }
                                                    unsafe11.putObject(t10, j10, new String(bArr2, zzc, i76, zzjv.zza));
                                                    zzc += i76;
                                                }
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = zzc;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 60:
                                            zzlgVar2 = this;
                                            i36 = i32;
                                            i37 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 2) {
                                                Object zza6 = zzlgVar2.zza((zzlg<T>) t10, i16, i37);
                                                int zza7 = zzig.zza(zza6, zzlgVar2.zze(i37), bArr, i36, i11, zzijVar);
                                                zzlgVar2.zza((zzlg<T>) t10, i16, i37, zza6);
                                                i58 = zza7;
                                                i20 = i37;
                                                i34 = i36;
                                                i16 = i16;
                                                zzlgVar2 = zzlgVar2;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i20 = i37;
                                            i34 = i36;
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 61:
                                            zzlgVar2 = this;
                                            i36 = i32;
                                            i37 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 2) {
                                                zza3 = zzig.zza(bArr2, i36, zzijVar2);
                                                unsafe11.putObject(t10, j10, zzijVar2.zzc);
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = zza3;
                                                i20 = i37;
                                                i34 = i36;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i20 = i37;
                                            i34 = i36;
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 63:
                                            zzlgVar2 = this;
                                            i36 = i32;
                                            i37 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                zza3 = zzig.zzc(bArr2, i36, zzijVar2);
                                                int i77 = zzijVar2.zza;
                                                zzjx zzd2 = zzlgVar2.zzd(i37);
                                                if (zzd2 != null && !zzd2.zza(i77)) {
                                                    zzc(t7).zza(i17, Long.valueOf(i77));
                                                } else {
                                                    unsafe11.putObject(t10, j10, Integer.valueOf(i77));
                                                    unsafe11.putInt(t10, j11, i16);
                                                }
                                                i58 = zza3;
                                                i20 = i37;
                                                i34 = i36;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i20 = i37;
                                            i34 = i36;
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 66:
                                            zzlgVar2 = this;
                                            i36 = i32;
                                            i37 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                zza3 = zzig.zzc(bArr2, i36, zzijVar2);
                                                unsafe11.putObject(t10, j10, Integer.valueOf(zziw.zza(zzijVar2.zza)));
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = zza3;
                                                i20 = i37;
                                                i34 = i36;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i20 = i37;
                                            i34 = i36;
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 67:
                                            zzlgVar2 = this;
                                            i36 = i32;
                                            i37 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                int zzd3 = zzig.zzd(bArr2, i36, zzijVar2);
                                                unsafe11.putObject(t10, j10, Long.valueOf(zziw.zza(zzijVar2.zzb)));
                                                unsafe11.putInt(t10, j11, i16);
                                                i58 = zzd3;
                                                i20 = i37;
                                                i34 = i36;
                                                if (i58 != i34) {
                                                }
                                            }
                                            i20 = i37;
                                            i34 = i36;
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                        case 68:
                                            if (i66 == 3) {
                                                zzlgVar2 = this;
                                                i16 = i65;
                                                Object zza8 = zzlgVar2.zza((zzlg<T>) t10, i16, i59);
                                                i58 = zzig.zza(zza8, zzlgVar2.zze(i59), bArr, i32, i11, (i73 & (-8)) | 4, zzijVar);
                                                zzlgVar2.zza((zzlg<T>) t10, i16, i59, zza8);
                                                i20 = i59;
                                                i34 = i32;
                                                i17 = i73;
                                                if (i58 != i34) {
                                                }
                                            }
                                            break;
                                        default:
                                            zzlgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                            break;
                                    }
                                } else if (i66 == 2) {
                                    Unsafe unsafe12 = zzb;
                                    Object zzf = zzlgVar3.zzf(i59);
                                    zzijVar4 = zzijVar10;
                                    t10 = t7;
                                    Object object = unsafe12.getObject(t10, j10);
                                    if (zzlgVar3.zzr.zzf(object)) {
                                        Object zzb2 = zzlgVar3.zzr.zzb(zzf);
                                        zzlgVar3.zzr.zza(zzb2, object);
                                        unsafe12.putObject(t10, j10, zzb2);
                                        object = zzb2;
                                    }
                                    zzkt<?, ?> zza9 = zzlgVar3.zzr.zza(zzf);
                                    Map<?, ?> zze = zzlgVar3.zzr.zze(object);
                                    int zzc2 = zzig.zzc(bArr2, i32, zzijVar4);
                                    int i78 = zzijVar4.zza;
                                    if (i78 >= 0 && i78 <= i11 - zzc2) {
                                        int i79 = zzc2 + i78;
                                        Object obj2 = zza9.zzb;
                                        Object obj3 = zza9.zzd;
                                        Object obj4 = obj2;
                                        while (zzc2 < i79) {
                                            int i80 = zzc2 + 1;
                                            byte b10 = bArr2[zzc2];
                                            if (b10 < 0) {
                                                i80 = zzig.zza(b10, bArr2, i80, zzijVar4);
                                                b10 = zzijVar4.zza;
                                            }
                                            Object obj5 = obj3;
                                            int i81 = b10 >>> 3;
                                            Object obj6 = obj4;
                                            int i82 = b10 & 7;
                                            if (i81 == 1) {
                                                i38 = i79;
                                                i39 = i73;
                                                obj = obj6;
                                                unsafe3 = unsafe10;
                                                if (i82 == zza9.zza.zza()) {
                                                    zzc2 = zza(bArr, i80, i11, zza9.zza, (Class<?>) null, zzijVar);
                                                    obj4 = zzijVar4.zzc;
                                                    i79 = i38;
                                                    obj3 = obj5;
                                                    i73 = i39;
                                                    unsafe10 = unsafe3;
                                                }
                                            } else if (i81 == 2) {
                                                if (i82 == zza9.zzc.zza()) {
                                                    zzc2 = zza(bArr, i80, i11, zza9.zzc, zza9.zzd.getClass(), zzijVar);
                                                    obj3 = zzijVar4.zzc;
                                                    i79 = i79;
                                                    obj4 = obj6;
                                                    i73 = i73;
                                                } else {
                                                    i38 = i79;
                                                    i39 = i73;
                                                    obj = obj6;
                                                    unsafe3 = unsafe10;
                                                }
                                            } else {
                                                obj3 = obj5;
                                                i38 = i79;
                                                i39 = i73;
                                                obj = obj6;
                                                unsafe3 = unsafe10;
                                                zzc2 = zzig.zza(b10, bArr2, i80, i11, zzijVar4);
                                                i79 = i38;
                                                obj4 = obj;
                                                i73 = i39;
                                                unsafe10 = unsafe3;
                                            }
                                            obj3 = obj5;
                                            zzc2 = zzig.zza(b10, bArr2, i80, i11, zzijVar4);
                                            i79 = i38;
                                            obj4 = obj;
                                            i73 = i39;
                                            unsafe10 = unsafe3;
                                        }
                                        int i83 = i79;
                                        i33 = i73;
                                        unsafe = unsafe10;
                                        Object obj7 = obj4;
                                        if (zzc2 == i83) {
                                            zze.put(obj7, obj3);
                                            if (i83 == i32) {
                                                zzlgVar2 = this;
                                                i15 = i12;
                                                i21 = i83;
                                                zzijVar2 = zzijVar4;
                                                i20 = i59;
                                                i16 = i65;
                                                i17 = i33;
                                            } else {
                                                i57 = i12;
                                                i58 = i83;
                                                zzijVar9 = zzijVar4;
                                                i56 = i11;
                                                i62 = i65;
                                                i61 = i18;
                                                i60 = i33;
                                                i63 = i19;
                                                unsafe8 = unsafe;
                                                zzlgVar3 = this;
                                            }
                                        } else {
                                            throw zzkb.zzg();
                                        }
                                    }
                                } else {
                                    i33 = i73;
                                    zzijVar4 = zzijVar10;
                                    unsafe = unsafe10;
                                    t10 = t7;
                                    zzlgVar2 = this;
                                    i15 = i12;
                                    i21 = i32;
                                    zzijVar2 = zzijVar4;
                                    i20 = i59;
                                    i16 = i65;
                                    i17 = i33;
                                }
                            } else {
                                long j12 = i68;
                                Unsafe unsafe13 = zzb;
                                zzkc zzkcVar4 = (zzkc) unsafe13.getObject(t10, j10);
                                if (zzkcVar4.zzc()) {
                                    unsafe4 = unsafe9;
                                    zzkcVar = zzkcVar4;
                                } else {
                                    unsafe4 = unsafe9;
                                    zzkcVar = zzkcVar4.zza(zzkcVar4.size() << 1);
                                    unsafe13.putObject(t10, j10, zzkcVar);
                                }
                                switch (i69) {
                                    case 18:
                                    case 35:
                                        i40 = i12;
                                        i59 = i67;
                                        zzijVar5 = zzijVar10;
                                        i41 = i70;
                                        i42 = i72;
                                        unsafe5 = unsafe4;
                                        i43 = i11;
                                        if (i66 == 2) {
                                            zzje zzjeVar = (zzje) zzkcVar;
                                            i44 = zzig.zzc(bArr2, i41, zzijVar5);
                                            int i84 = zzijVar5.zza;
                                            int i85 = i44 + i84;
                                            if (i85 <= bArr2.length) {
                                                zzjeVar.zzc((i84 / 8) + zzjeVar.size());
                                                while (i44 < i85) {
                                                    zzjeVar.zza(zzig.zza(bArr2, i44));
                                                    i44 += 8;
                                                }
                                                if (i44 != i85) {
                                                    throw zzkb.zzi();
                                                }
                                            } else {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i66 == 1) {
                                                zzje zzjeVar2 = (zzje) zzkcVar;
                                                zzjeVar2.zza(zzig.zza(bArr2, i41));
                                                i44 = i41 + 8;
                                                while (i44 < i43) {
                                                    int zzc3 = zzig.zzc(bArr2, i44, zzijVar5);
                                                    if (i42 == zzijVar5.zza) {
                                                        zzjeVar2.zza(zzig.zza(bArr2, zzc3));
                                                        i44 = zzc3 + 8;
                                                    }
                                                }
                                            }
                                            i45 = i41;
                                            if (i45 == i41) {
                                                i21 = i45;
                                                zzlgVar2 = zzlgVar3;
                                                i15 = i40;
                                                i20 = i59;
                                                unsafe = unsafe5;
                                                i17 = i42;
                                                zzijVar2 = zzijVar5;
                                                i16 = i65;
                                                t10 = t7;
                                                break;
                                            } else {
                                                i58 = i45;
                                                i57 = i40;
                                                unsafe8 = unsafe5;
                                                i60 = i42;
                                                i56 = i43;
                                                zzijVar9 = zzijVar5;
                                                i62 = i65;
                                                i61 = i18;
                                                i63 = i19;
                                                t10 = t7;
                                            }
                                        }
                                        i45 = i44;
                                        if (i45 == i41) {
                                        }
                                    case 19:
                                    case 36:
                                        i40 = i12;
                                        i59 = i67;
                                        zzijVar5 = zzijVar10;
                                        i41 = i70;
                                        i42 = i72;
                                        unsafe5 = unsafe4;
                                        i43 = i11;
                                        if (i66 == 2) {
                                            zzjs zzjsVar = (zzjs) zzkcVar;
                                            i44 = zzig.zzc(bArr2, i41, zzijVar5);
                                            int i86 = zzijVar5.zza;
                                            int i87 = i44 + i86;
                                            if (i87 <= bArr2.length) {
                                                zzjsVar.zzc((i86 / 4) + zzjsVar.size());
                                                while (i44 < i87) {
                                                    zzjsVar.zza(zzig.zzb(bArr2, i44));
                                                    i44 += 4;
                                                }
                                                if (i44 != i87) {
                                                    throw zzkb.zzi();
                                                }
                                            } else {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i66 == 5) {
                                                zzjs zzjsVar2 = (zzjs) zzkcVar;
                                                zzjsVar2.zza(zzig.zzb(bArr2, i41));
                                                i44 = i41 + 4;
                                                while (i44 < i43) {
                                                    int zzc4 = zzig.zzc(bArr2, i44, zzijVar5);
                                                    if (i42 == zzijVar5.zza) {
                                                        zzjsVar2.zza(zzig.zzb(bArr2, zzc4));
                                                        i44 = zzc4 + 4;
                                                    }
                                                }
                                            }
                                            i45 = i41;
                                            if (i45 == i41) {
                                            }
                                        }
                                        i45 = i44;
                                        if (i45 == i41) {
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i40 = i12;
                                        i59 = i67;
                                        zzijVar5 = zzijVar10;
                                        i41 = i70;
                                        i42 = i72;
                                        unsafe5 = unsafe4;
                                        i43 = i11;
                                        if (i66 == 2) {
                                            zzkn zzknVar = (zzkn) zzkcVar;
                                            i44 = zzig.zzc(bArr2, i41, zzijVar5);
                                            int i88 = zzijVar5.zza + i44;
                                            while (i44 < i88) {
                                                i44 = zzig.zzd(bArr2, i44, zzijVar5);
                                                zzknVar.zza(zzijVar5.zzb);
                                            }
                                            if (i44 != i88) {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i66 == 0) {
                                                zzkn zzknVar2 = (zzkn) zzkcVar;
                                                i44 = zzig.zzd(bArr2, i41, zzijVar5);
                                                zzknVar2.zza(zzijVar5.zzb);
                                                while (i44 < i43) {
                                                    int zzc5 = zzig.zzc(bArr2, i44, zzijVar5);
                                                    if (i42 == zzijVar5.zza) {
                                                        i44 = zzig.zzd(bArr2, zzc5, zzijVar5);
                                                        zzknVar2.zza(zzijVar5.zzb);
                                                    }
                                                }
                                            }
                                            i45 = i41;
                                            if (i45 == i41) {
                                            }
                                        }
                                        i45 = i44;
                                        if (i45 == i41) {
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i59 = i67;
                                        zzijVar5 = zzijVar10;
                                        i46 = i70;
                                        i42 = i72;
                                        unsafe6 = unsafe4;
                                        i43 = i11;
                                        i47 = i12;
                                        if (i66 == 2) {
                                            i45 = zzig.zza(bArr2, i46, (zzkc<?>) zzkcVar, zzijVar5);
                                            i41 = i46;
                                            i40 = i47;
                                            unsafe5 = unsafe6;
                                            if (i45 == i41) {
                                            }
                                        } else {
                                            if (i66 == 0) {
                                                i41 = i46;
                                                i40 = i47;
                                                unsafe5 = unsafe6;
                                                i44 = zzig.zza(i42, bArr, i41, i11, (zzkc<?>) zzkcVar, zzijVar);
                                                i45 = i44;
                                                if (i45 == i41) {
                                                }
                                            }
                                            i41 = i46;
                                            i40 = i47;
                                            unsafe5 = unsafe6;
                                            i45 = i41;
                                            if (i45 == i41) {
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i59 = i67;
                                        zzijVar5 = zzijVar10;
                                        i46 = i70;
                                        i42 = i72;
                                        unsafe6 = unsafe4;
                                        i43 = i11;
                                        i47 = i12;
                                        if (i66 == 2) {
                                            zzkn zzknVar3 = (zzkn) zzkcVar;
                                            i45 = zzig.zzc(bArr2, i46, zzijVar5);
                                            int i89 = zzijVar5.zza;
                                            int i90 = i45 + i89;
                                            if (i90 <= bArr2.length) {
                                                zzknVar3.zzd((i89 / 8) + zzknVar3.size());
                                                while (i45 < i90) {
                                                    zzknVar3.zza(zzig.zzd(bArr2, i45));
                                                    i45 += 8;
                                                }
                                                if (i45 != i90) {
                                                    throw zzkb.zzi();
                                                }
                                                i41 = i46;
                                                i40 = i47;
                                                unsafe5 = unsafe6;
                                                if (i45 == i41) {
                                                }
                                            } else {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i66 == 1) {
                                                zzkn zzknVar4 = (zzkn) zzkcVar;
                                                zzknVar4.zza(zzig.zzd(bArr2, i46));
                                                i48 = i46 + 8;
                                                while (i48 < i43) {
                                                    int zzc6 = zzig.zzc(bArr2, i48, zzijVar5);
                                                    if (i42 == zzijVar5.zza) {
                                                        zzknVar4.zza(zzig.zzd(bArr2, zzc6));
                                                        i48 = zzc6 + 8;
                                                    } else {
                                                        i41 = i46;
                                                        i40 = i47;
                                                        i45 = i48;
                                                        unsafe5 = unsafe6;
                                                        if (i45 == i41) {
                                                        }
                                                    }
                                                }
                                                i41 = i46;
                                                i40 = i47;
                                                i45 = i48;
                                                unsafe5 = unsafe6;
                                                if (i45 == i41) {
                                                }
                                            }
                                            i41 = i46;
                                            i40 = i47;
                                            unsafe5 = unsafe6;
                                            i45 = i41;
                                            if (i45 == i41) {
                                            }
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i59 = i67;
                                        zzijVar5 = zzijVar10;
                                        i46 = i70;
                                        i42 = i72;
                                        unsafe6 = unsafe4;
                                        i43 = i11;
                                        i47 = i12;
                                        if (i66 == 2) {
                                            zzjw zzjwVar = (zzjw) zzkcVar;
                                            i45 = zzig.zzc(bArr2, i46, zzijVar5);
                                            int i91 = zzijVar5.zza;
                                            int i92 = i45 + i91;
                                            if (i92 <= bArr2.length) {
                                                zzjwVar.zze((i91 / 4) + zzjwVar.size());
                                                while (i45 < i92) {
                                                    zzjwVar.zzd(zzig.zzc(bArr2, i45));
                                                    i45 += 4;
                                                }
                                                if (i45 != i92) {
                                                    throw zzkb.zzi();
                                                }
                                                i41 = i46;
                                                i40 = i47;
                                                unsafe5 = unsafe6;
                                                if (i45 == i41) {
                                                }
                                            } else {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i66 == 5) {
                                                zzjw zzjwVar2 = (zzjw) zzkcVar;
                                                zzjwVar2.zzd(zzig.zzc(bArr2, i46));
                                                i48 = i46 + 4;
                                                while (i48 < i43) {
                                                    int zzc7 = zzig.zzc(bArr2, i48, zzijVar5);
                                                    if (i42 == zzijVar5.zza) {
                                                        zzjwVar2.zzd(zzig.zzc(bArr2, zzc7));
                                                        i48 = zzc7 + 4;
                                                    } else {
                                                        i41 = i46;
                                                        i40 = i47;
                                                        i45 = i48;
                                                        unsafe5 = unsafe6;
                                                        if (i45 == i41) {
                                                        }
                                                    }
                                                }
                                                i41 = i46;
                                                i40 = i47;
                                                i45 = i48;
                                                unsafe5 = unsafe6;
                                                if (i45 == i41) {
                                                }
                                            }
                                            i41 = i46;
                                            i40 = i47;
                                            unsafe5 = unsafe6;
                                            i45 = i41;
                                            if (i45 == i41) {
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i59 = i67;
                                        zzijVar5 = zzijVar10;
                                        i46 = i70;
                                        i42 = i72;
                                        unsafe6 = unsafe4;
                                        i43 = i11;
                                        i47 = i12;
                                        if (i66 == 2) {
                                            zzii zziiVar = (zzii) zzkcVar;
                                            i45 = zzig.zzc(bArr2, i46, zzijVar5);
                                            int i93 = zzijVar5.zza + i45;
                                            while (i45 < i93) {
                                                i45 = zzig.zzd(bArr2, i45, zzijVar5);
                                                zziiVar.zza(zzijVar5.zzb != 0);
                                            }
                                            if (i45 != i93) {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i66 == 0) {
                                                zzii zziiVar2 = (zzii) zzkcVar;
                                                i45 = zzig.zzd(bArr2, i46, zzijVar5);
                                                zziiVar2.zza(zzijVar5.zzb != 0);
                                                while (i45 < i43) {
                                                    int zzc8 = zzig.zzc(bArr2, i45, zzijVar5);
                                                    if (i42 == zzijVar5.zza) {
                                                        i45 = zzig.zzd(bArr2, zzc8, zzijVar5);
                                                        zziiVar2.zza(zzijVar5.zzb != 0);
                                                    }
                                                }
                                            }
                                            i41 = i46;
                                            i40 = i47;
                                            unsafe5 = unsafe6;
                                            i45 = i41;
                                            if (i45 == i41) {
                                            }
                                        }
                                        i41 = i46;
                                        i40 = i47;
                                        unsafe5 = unsafe6;
                                        if (i45 == i41) {
                                        }
                                        break;
                                    case 26:
                                        i59 = i67;
                                        zzijVar5 = zzijVar10;
                                        i46 = i70;
                                        i42 = i72;
                                        unsafe6 = unsafe4;
                                        i43 = i11;
                                        i47 = i12;
                                        if (i66 == 2) {
                                            if ((j12 & 536870912) == 0) {
                                                i45 = zzig.zzc(bArr2, i46, zzijVar5);
                                                int i94 = zzijVar5.zza;
                                                if (i94 < 0) {
                                                    throw zzkb.zzf();
                                                }
                                                if (i94 == 0) {
                                                    zzkcVar.add("");
                                                } else {
                                                    zzkcVar.add(new String(bArr2, i45, i94, zzjv.zza));
                                                    i45 += i94;
                                                }
                                                while (i45 < i43) {
                                                    int zzc9 = zzig.zzc(bArr2, i45, zzijVar5);
                                                    if (i42 == zzijVar5.zza) {
                                                        i45 = zzig.zzc(bArr2, zzc9, zzijVar5);
                                                        int i95 = zzijVar5.zza;
                                                        if (i95 < 0) {
                                                            throw zzkb.zzf();
                                                        }
                                                        if (i95 == 0) {
                                                            zzkcVar.add("");
                                                        } else {
                                                            zzkcVar.add(new String(bArr2, i45, i95, zzjv.zza));
                                                            i45 += i95;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i45 = zzig.zzc(bArr2, i46, zzijVar5);
                                                int i96 = zzijVar5.zza;
                                                if (i96 < 0) {
                                                    throw zzkb.zzf();
                                                }
                                                if (i96 == 0) {
                                                    zzkcVar.add("");
                                                } else {
                                                    int i97 = i45 + i96;
                                                    if (zzmp.zzc(bArr2, i45, i97)) {
                                                        zzkcVar.add(new String(bArr2, i45, i96, zzjv.zza));
                                                        i45 = i97;
                                                    } else {
                                                        throw zzkb.zzd();
                                                    }
                                                }
                                                while (i45 < i43) {
                                                    int zzc10 = zzig.zzc(bArr2, i45, zzijVar5);
                                                    if (i42 == zzijVar5.zza) {
                                                        i45 = zzig.zzc(bArr2, zzc10, zzijVar5);
                                                        int i98 = zzijVar5.zza;
                                                        if (i98 < 0) {
                                                            throw zzkb.zzf();
                                                        }
                                                        if (i98 == 0) {
                                                            zzkcVar.add("");
                                                        } else {
                                                            int i99 = i45 + i98;
                                                            if (zzmp.zzc(bArr2, i45, i99)) {
                                                                zzkcVar.add(new String(bArr2, i45, i98, zzjv.zza));
                                                                i45 = i99;
                                                            } else {
                                                                throw zzkb.zzd();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i41 = i46;
                                            i40 = i47;
                                            unsafe5 = unsafe6;
                                            if (i45 == i41) {
                                            }
                                        }
                                        i41 = i46;
                                        i40 = i47;
                                        unsafe5 = unsafe6;
                                        i45 = i41;
                                        if (i45 == i41) {
                                        }
                                        break;
                                    case 27:
                                        i40 = i12;
                                        i49 = i11;
                                        i50 = i67;
                                        zzijVar6 = zzijVar10;
                                        i51 = i70;
                                        i52 = i72;
                                        unsafe7 = unsafe4;
                                        if (i66 == 2) {
                                            zzijVar5 = zzijVar6;
                                            int zzb3 = zzig.zzb(zzlgVar3.zze(i50), i52, bArr, i51, i11, zzkcVar, zzijVar);
                                            i43 = i49;
                                            i59 = i50;
                                            i40 = i40;
                                            unsafe5 = unsafe7;
                                            i42 = i52;
                                            i45 = zzb3;
                                            i41 = i51;
                                            if (i45 == i41) {
                                            }
                                        }
                                        zzijVar5 = zzijVar6;
                                        i42 = i52;
                                        i43 = i49;
                                        unsafe5 = unsafe7;
                                        i41 = i51;
                                        i59 = i50;
                                        i45 = i41;
                                        if (i45 == i41) {
                                        }
                                        break;
                                    case 28:
                                        i40 = i12;
                                        i49 = i11;
                                        zzkc zzkcVar5 = zzkcVar;
                                        i50 = i67;
                                        zzijVar6 = zzijVar10;
                                        i51 = i70;
                                        i52 = i72;
                                        unsafe7 = unsafe4;
                                        if (i66 == 2) {
                                            int zzc11 = zzig.zzc(bArr2, i51, zzijVar6);
                                            int i100 = zzijVar6.zza;
                                            if (i100 >= 0) {
                                                if (i100 > bArr2.length - zzc11) {
                                                    throw zzkb.zzi();
                                                }
                                                if (i100 == 0) {
                                                    zzkcVar2 = zzkcVar5;
                                                    zzkcVar2.add(zzik.zza);
                                                } else {
                                                    zzkcVar2 = zzkcVar5;
                                                    zzkcVar2.add(zzik.zza(bArr2, zzc11, i100));
                                                    zzc11 += i100;
                                                }
                                                while (zzc11 < i49) {
                                                    int zzc12 = zzig.zzc(bArr2, zzc11, zzijVar6);
                                                    if (i52 == zzijVar6.zza) {
                                                        zzc11 = zzig.zzc(bArr2, zzc12, zzijVar6);
                                                        int i101 = zzijVar6.zza;
                                                        if (i101 >= 0) {
                                                            if (i101 > bArr2.length - zzc11) {
                                                                throw zzkb.zzi();
                                                            }
                                                            if (i101 == 0) {
                                                                zzkcVar2.add(zzik.zza);
                                                            } else {
                                                                zzkcVar2.add(zzik.zza(bArr2, zzc11, i101));
                                                                zzc11 += i101;
                                                            }
                                                        } else {
                                                            throw zzkb.zzf();
                                                        }
                                                    } else {
                                                        i45 = zzc11;
                                                        zzijVar5 = zzijVar6;
                                                        i42 = i52;
                                                        i43 = i49;
                                                        unsafe5 = unsafe7;
                                                        i41 = i51;
                                                        i59 = i50;
                                                        if (i45 == i41) {
                                                        }
                                                    }
                                                }
                                                i45 = zzc11;
                                                zzijVar5 = zzijVar6;
                                                i42 = i52;
                                                i43 = i49;
                                                unsafe5 = unsafe7;
                                                i41 = i51;
                                                i59 = i50;
                                                if (i45 == i41) {
                                                }
                                            } else {
                                                throw zzkb.zzf();
                                            }
                                        }
                                        zzijVar5 = zzijVar6;
                                        i42 = i52;
                                        i43 = i49;
                                        unsafe5 = unsafe7;
                                        i41 = i51;
                                        i59 = i50;
                                        i45 = i41;
                                        if (i45 == i41) {
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i53 = i67;
                                        zzijVar7 = zzijVar10;
                                        i54 = i70;
                                        i55 = i72;
                                        if (i66 == 2) {
                                            i40 = i12;
                                            zzijVar8 = zzijVar7;
                                            zza4 = zzig.zza(bArr2, i54, (zzkc<?>) zzkcVar, zzijVar7);
                                            i50 = i53;
                                            i49 = i11;
                                            i51 = i54;
                                            zzkcVar3 = zzkcVar;
                                            unsafe7 = unsafe4;
                                        } else {
                                            if (i66 == 0) {
                                                zzijVar8 = zzijVar7;
                                                i50 = i53;
                                                i49 = i11;
                                                i51 = i54;
                                                i40 = i12;
                                                zzkcVar3 = zzkcVar;
                                                unsafe7 = unsafe4;
                                                zza4 = zzig.zza(i55, bArr, i54, i11, (zzkc<?>) zzkcVar, zzijVar);
                                            }
                                            i40 = i12;
                                            zzijVar5 = zzijVar7;
                                            i59 = i53;
                                            i41 = i54;
                                            i42 = i55;
                                            unsafe5 = unsafe4;
                                            i43 = i11;
                                            i45 = i41;
                                            if (i45 == i41) {
                                            }
                                        }
                                        zzlw.zza(t7, i65, zzkcVar3, zzlgVar3.zzd(i50), null, zzlgVar3.zzp);
                                        zzijVar5 = zzijVar8;
                                        i42 = i55;
                                        i45 = zza4;
                                        i43 = i49;
                                        unsafe5 = unsafe7;
                                        i41 = i51;
                                        i59 = i50;
                                        if (i45 == i41) {
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i53 = i67;
                                        zzijVar7 = zzijVar10;
                                        i54 = i70;
                                        i55 = i72;
                                        if (i66 == 2) {
                                            zzjw zzjwVar3 = (zzjw) zzkcVar;
                                            i45 = zzig.zzc(bArr2, i54, zzijVar7);
                                            int i102 = zzijVar7.zza + i45;
                                            while (i45 < i102) {
                                                i45 = zzig.zzc(bArr2, i45, zzijVar7);
                                                zzjwVar3.zzd(zziw.zza(zzijVar7.zza));
                                            }
                                            if (i45 != i102) {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i66 == 0) {
                                                zzjw zzjwVar4 = (zzjw) zzkcVar;
                                                i45 = zzig.zzc(bArr2, i54, zzijVar7);
                                                zzjwVar4.zzd(zziw.zza(zzijVar7.zza));
                                                while (i45 < i11) {
                                                    int zzc13 = zzig.zzc(bArr2, i45, zzijVar7);
                                                    if (i55 == zzijVar7.zza) {
                                                        i45 = zzig.zzc(bArr2, zzc13, zzijVar7);
                                                        zzjwVar4.zzd(zziw.zza(zzijVar7.zza));
                                                    }
                                                }
                                            }
                                            i40 = i12;
                                            zzijVar5 = zzijVar7;
                                            i59 = i53;
                                            i41 = i54;
                                            i42 = i55;
                                            unsafe5 = unsafe4;
                                            i43 = i11;
                                            i45 = i41;
                                            if (i45 == i41) {
                                            }
                                        }
                                        i40 = i12;
                                        zzijVar5 = zzijVar7;
                                        i59 = i53;
                                        i41 = i54;
                                        i42 = i55;
                                        unsafe5 = unsafe4;
                                        i43 = i11;
                                        if (i45 == i41) {
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        i53 = i67;
                                        zzijVar7 = zzijVar10;
                                        i54 = i70;
                                        if (i66 == 2) {
                                            zzkn zzknVar5 = (zzkn) zzkcVar;
                                            i45 = zzig.zzc(bArr2, i54, zzijVar7);
                                            int i103 = zzijVar7.zza + i45;
                                            while (i45 < i103) {
                                                i45 = zzig.zzd(bArr2, i45, zzijVar7);
                                                zzknVar5.zza(zziw.zza(zzijVar7.zzb));
                                            }
                                            if (i45 != i103) {
                                                throw zzkb.zzi();
                                            }
                                            i40 = i12;
                                            zzijVar5 = zzijVar7;
                                            i59 = i53;
                                            i43 = i11;
                                            i41 = i54;
                                            i42 = i72;
                                            unsafe5 = unsafe4;
                                            if (i45 == i41) {
                                            }
                                        } else if (i66 == 0) {
                                            zzkn zzknVar6 = (zzkn) zzkcVar;
                                            i45 = zzig.zzd(bArr2, i54, zzijVar7);
                                            zzknVar6.zza(zziw.zza(zzijVar7.zzb));
                                            while (true) {
                                                if (i45 < i11) {
                                                    int zzc14 = zzig.zzc(bArr2, i45, zzijVar7);
                                                    i55 = i72;
                                                    if (i55 == zzijVar7.zza) {
                                                        i45 = zzig.zzd(bArr2, zzc14, zzijVar7);
                                                        zzknVar6.zza(zziw.zza(zzijVar7.zzb));
                                                        i72 = i55;
                                                    }
                                                } else {
                                                    i55 = i72;
                                                }
                                            }
                                            i40 = i12;
                                            zzijVar5 = zzijVar7;
                                            i59 = i53;
                                            i41 = i54;
                                            i42 = i55;
                                            unsafe5 = unsafe4;
                                            i43 = i11;
                                            if (i45 == i41) {
                                            }
                                        } else {
                                            i40 = i12;
                                            zzijVar5 = zzijVar7;
                                            i59 = i53;
                                            i43 = i11;
                                            i41 = i54;
                                            i42 = i72;
                                            unsafe5 = unsafe4;
                                            i45 = i41;
                                            if (i45 == i41) {
                                            }
                                        }
                                        break;
                                    case 49:
                                        if (i66 == 3) {
                                            i54 = i70;
                                            i53 = i67;
                                            zzijVar7 = zzijVar10;
                                            i45 = zzig.zza(zzlgVar3.zze(i67), i72, bArr, i54, i11, (zzkc<?>) zzkcVar, zzijVar);
                                            i40 = i12;
                                            zzijVar5 = zzijVar7;
                                            i59 = i53;
                                            i43 = i11;
                                            i41 = i54;
                                            i42 = i72;
                                            unsafe5 = unsafe4;
                                            if (i45 == i41) {
                                            }
                                        }
                                        break;
                                    default:
                                        i40 = i12;
                                        i59 = i67;
                                        zzijVar5 = zzijVar10;
                                        i41 = i70;
                                        i42 = i72;
                                        unsafe5 = unsafe4;
                                        i43 = i11;
                                        i45 = i41;
                                        if (i45 == i41) {
                                        }
                                        break;
                                }
                            }
                        } else if (i66 == 2) {
                            zzkc zzkcVar6 = (zzkc) unsafe9.getObject(t10, j10);
                            if (!zzkcVar6.zzc()) {
                                int size = zzkcVar6.size();
                                zzkcVar6 = zzkcVar6.zza(size == 0 ? 10 : size << 1);
                                unsafe9.putObject(t10, j10, zzkcVar6);
                            }
                            i58 = zzig.zzb(zzlgVar3.zze(i67), i72, bArr, i70, i11, zzkcVar6, zzijVar);
                            zzijVar9 = zzijVar10;
                            i59 = i67;
                            i56 = i11;
                            unsafe8 = unsafe9;
                            i62 = i65;
                            i60 = i72;
                            i61 = i18;
                            i63 = i19;
                            i57 = i12;
                        } else {
                            unsafe = unsafe9;
                            i32 = i70;
                            i59 = i67;
                            zzijVar4 = zzijVar10;
                            i33 = i72;
                            zzlgVar2 = this;
                            i15 = i12;
                            i21 = i32;
                            zzijVar2 = zzijVar4;
                            i20 = i59;
                            i16 = i65;
                            i17 = i33;
                        }
                    } else {
                        int i104 = iArr[i67 + 2];
                        int i105 = 1 << (i104 >>> 20);
                        int i106 = 1048575;
                        int i107 = i104 & 1048575;
                        if (i107 != i63) {
                            if (i63 != 1048575) {
                                unsafe8.putInt(t10, i63, i61);
                                i106 = 1048575;
                            }
                            i19 = i107;
                            i18 = i107 == i106 ? 0 : unsafe8.getInt(t10, i107);
                        } else {
                            i18 = i61;
                            i19 = i63;
                        }
                        switch (i69) {
                            case 0:
                                i24 = i11;
                                i57 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 1) {
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    zzml.zza(t10, j10, zzig.zza(bArr2, i23));
                                    i27 = i23 + 8;
                                    i30 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 1:
                                i24 = i11;
                                i57 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 5) {
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    zzml.zza((Object) t10, j10, zzig.zzb(bArr2, i23));
                                    i27 = i23 + 4;
                                    i30 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 2:
                            case 3:
                                i28 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 0) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    int zzd4 = zzig.zzd(bArr2, i23, zzijVar3);
                                    unsafe2.putLong(t7, j10, zzijVar3.zzb);
                                    i29 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i11;
                                    i58 = zzd4;
                                    i57 = i28;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i61 = i29;
                                }
                            case 4:
                            case 11:
                                i24 = i11;
                                i28 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 0) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    i27 = zzig.zzc(bArr2, i23, zzijVar3);
                                    unsafe2.putInt(t10, j10, zzijVar3.zza);
                                    i30 = i18 | i105;
                                    i57 = i28;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 5:
                            case 14:
                                i28 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 1) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    unsafe2.putLong(t7, j10, zzig.zzd(bArr2, i23));
                                    i27 = i23 + 8;
                                    i30 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i11;
                                    i57 = i28;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 6:
                            case 13:
                                i24 = i11;
                                i28 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 5) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    unsafe2.putInt(t10, j10, zzig.zzc(bArr2, i23));
                                    i27 = i23 + 4;
                                    i30 = i18 | i105;
                                    i57 = i28;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 7:
                                i24 = i11;
                                i28 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 0) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    i27 = zzig.zzd(bArr2, i23, zzijVar3);
                                    zzml.zzc(t10, j10, zzijVar3.zzb != 0);
                                    i30 = i18 | i105;
                                    i57 = i28;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 8:
                                i24 = i11;
                                i28 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 2) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    if (zzg(i68)) {
                                        i27 = zzig.zzb(bArr2, i23, zzijVar3);
                                    } else {
                                        i27 = zzig.zzc(bArr2, i23, zzijVar3);
                                        int i108 = zzijVar3.zza;
                                        if (i108 < 0) {
                                            throw zzkb.zzf();
                                        }
                                        if (i108 == 0) {
                                            zzijVar3.zzc = "";
                                        } else {
                                            zzijVar3.zzc = new String(bArr2, i27, i108, zzjv.zza);
                                            i27 += i108;
                                        }
                                    }
                                    unsafe2.putObject(t10, j10, zzijVar3.zzc);
                                    i30 = i18 | i105;
                                    i57 = i28;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 9:
                                i57 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i31 = i71;
                                i23 = i70;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 2) {
                                    i25 = i31;
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    Object zza10 = zzlgVar3.zza((zzlg<T>) t10, i22);
                                    i25 = i31;
                                    i27 = zzig.zza(zza10, zzlgVar3.zze(i22), bArr, i23, i11, zzijVar);
                                    zzlgVar3.zza((zzlg<T>) t10, i22, zza10);
                                    i30 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i11;
                                    i57 = i57;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 10:
                                i57 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i31 = i71;
                                i23 = i70;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 2) {
                                    i25 = i31;
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    i27 = zzig.zza(bArr2, i23, zzijVar3);
                                    unsafe2.putObject(t10, j10, zzijVar3.zzc);
                                    i30 = i18 | i105;
                                    i60 = i31;
                                    unsafe8 = unsafe2;
                                    i56 = i11;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 12:
                                i57 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 0) {
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    int zzc15 = zzig.zzc(bArr2, i23, zzijVar3);
                                    int i109 = zzijVar3.zza;
                                    zzjx zzd5 = zzlgVar3.zzd(i22);
                                    if (((i68 & Integer.MIN_VALUE) != 0) && zzd5 != null && !zzd5.zza(i109)) {
                                        zzc(t7).zza(i25, Long.valueOf(i109));
                                        i60 = i25;
                                        unsafe8 = unsafe2;
                                        i56 = i11;
                                        i59 = i22;
                                        zzijVar9 = zzijVar3;
                                        i62 = i26;
                                        i61 = i18;
                                        i63 = i19;
                                    } else {
                                        unsafe2.putInt(t10, j10, i109);
                                        i60 = i25;
                                        unsafe8 = unsafe2;
                                        i56 = i11;
                                        i59 = i22;
                                        zzijVar9 = zzijVar3;
                                        i62 = i26;
                                        i63 = i19;
                                        i61 = i18 | i105;
                                    }
                                    i58 = zzc15;
                                }
                            case 15:
                                i24 = i11;
                                i57 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 0) {
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    i27 = zzig.zzc(bArr2, i23, zzijVar3);
                                    unsafe2.putInt(t10, j10, zziw.zza(zzijVar3.zza));
                                    i30 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzijVar9 = zzijVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 16:
                                if (i66 != 0) {
                                    zzijVar3 = zzijVar9;
                                    unsafe2 = unsafe8;
                                    i22 = i67;
                                    i26 = i65;
                                    i23 = i70;
                                    i57 = i12;
                                    i25 = i71;
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    int zzd6 = zzig.zzd(bArr2, i70, zzijVar9);
                                    unsafe8.putLong(t7, j10, zziw.zza(zzijVar9.zzb));
                                    i29 = i18 | i105;
                                    unsafe8 = unsafe8;
                                    i56 = i11;
                                    i57 = i12;
                                    i59 = i67;
                                    zzijVar9 = zzijVar9;
                                    i62 = i65;
                                    i60 = i71;
                                    i63 = i19;
                                    i58 = zzd6;
                                    i61 = i29;
                                }
                            case 17:
                                if (i66 != 3) {
                                    i57 = i12;
                                    zzijVar3 = zzijVar9;
                                    i22 = i67;
                                    i23 = i70;
                                    i25 = i71;
                                    i26 = i65;
                                    unsafe2 = unsafe8;
                                    i15 = i57;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzijVar2 = zzijVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    Object zza11 = zzlgVar3.zza((zzlg<T>) t10, i67);
                                    i58 = zzig.zza(zza11, zzlgVar3.zze(i67), bArr, i70, i11, (i65 << 3) | 4, zzijVar);
                                    zzlgVar3.zza((zzlg<T>) t10, i67, zza11);
                                    i61 = i18 | i105;
                                    i60 = i71;
                                    i59 = i67;
                                    i62 = i65;
                                    i63 = i19;
                                    i56 = i11;
                                    i57 = i12;
                                }
                            default:
                                i57 = i12;
                                zzijVar3 = zzijVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                i15 = i57;
                                zzlgVar2 = zzlgVar3;
                                unsafe = unsafe2;
                                i21 = i23;
                                i20 = i22;
                                zzijVar2 = zzijVar3;
                                i16 = i26;
                                i17 = i25;
                                break;
                        }
                    }
                } else {
                    unsafe = unsafe8;
                    i15 = i57;
                    zzlgVar2 = zzlgVar3;
                    i16 = i65;
                    i17 = i14;
                    i18 = i61;
                    i19 = i63;
                    i20 = 0;
                    zzijVar2 = zzijVar9;
                    i21 = i64;
                }
                if (i17 != i15 || i15 == 0) {
                    if (zzlgVar2.zzh && zzijVar2.zzd != zzjg.zza) {
                        int i110 = i17;
                        i58 = zzig.zza(i17, bArr, i21, i11, t7, zzlgVar2.zzg, zzlgVar2.zzp, zzijVar);
                        bArr2 = bArr;
                        i62 = i16;
                        zzijVar9 = zzijVar2;
                        i59 = i20;
                        i60 = i110;
                        i61 = i18;
                        i63 = i19;
                        i56 = i11;
                        zzlgVar3 = zzlgVar2;
                        i57 = i15;
                    } else {
                        int i111 = i17;
                        int i112 = i16;
                        zzlg<T> zzlgVar4 = zzlgVar2;
                        i58 = zzig.zza(i111, bArr, i21, i11, zzc(t7), zzijVar);
                        bArr2 = bArr;
                        i56 = i11;
                        zzijVar9 = zzijVar2;
                        i57 = i15;
                        i62 = i112;
                        zzlgVar3 = zzlgVar4;
                        i59 = i20;
                        i60 = i111;
                        i61 = i18;
                        i63 = i19;
                    }
                    unsafe8 = unsafe;
                } else {
                    i58 = i21;
                    i13 = i15;
                    zzlgVar = zzlgVar2;
                    i60 = i17;
                    i61 = i18;
                    i63 = i19;
                }
            } else {
                unsafe = unsafe8;
                i13 = i57;
                zzlgVar = zzlgVar3;
            }
        }
    }

    private final int zza(int i10) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zza(i10, 0);
    }

    private final int zza(int i10, int i11) {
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

    /* JADX WARN: Removed duplicated region for block: B:110:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> zzlg<T> zza(Class<T> cls, zzla zzlaVar, zzlk zzlkVar, zzkm zzkmVar, zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzkv zzkvVar) {
        int i10;
        int charAt;
        int charAt2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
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
        zzls zzlsVar;
        int i27;
        int objectFieldOffset;
        int i28;
        String str;
        boolean z10;
        int i29;
        int i30;
        int i31;
        Field zza2;
        int i32;
        char charAt11;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field zza3;
        Object obj2;
        Field zza4;
        int i36;
        char charAt12;
        int i37;
        char charAt13;
        int i38;
        char charAt14;
        int i39;
        char charAt15;
        if (zzlaVar instanceof zzls) {
            zzls zzlsVar2 = (zzls) zzlaVar;
            String zzd = zzlsVar2.zzd();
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
            int charAt16 = zzd.charAt(i10);
            if (charAt16 >= 55296) {
                int i42 = charAt16 & 8191;
                int i43 = 13;
                while (true) {
                    i39 = i41 + 1;
                    charAt15 = zzd.charAt(i41);
                    if (charAt15 < 55296) {
                        break;
                    }
                    i42 |= (charAt15 & 8191) << i43;
                    i43 += 13;
                    i41 = i39;
                }
                charAt16 = i42 | (charAt15 << i43);
                i41 = i39;
            }
            if (charAt16 == 0) {
                i15 = 0;
                charAt = 0;
                charAt2 = 0;
                i14 = 0;
                i13 = 0;
                i12 = 0;
                iArr = zza;
                i11 = 0;
            } else {
                int i44 = i41 + 1;
                int charAt17 = zzd.charAt(i41);
                if (charAt17 >= 55296) {
                    int i45 = charAt17 & 8191;
                    int i46 = 13;
                    while (true) {
                        i23 = i44 + 1;
                        charAt10 = zzd.charAt(i44);
                        if (charAt10 < 55296) {
                            break;
                        }
                        i45 |= (charAt10 & 8191) << i46;
                        i46 += 13;
                        i44 = i23;
                    }
                    charAt17 = i45 | (charAt10 << i46);
                    i44 = i23;
                }
                int i47 = i44 + 1;
                int charAt18 = zzd.charAt(i44);
                if (charAt18 >= 55296) {
                    int i48 = charAt18 & 8191;
                    int i49 = 13;
                    while (true) {
                        i22 = i47 + 1;
                        charAt9 = zzd.charAt(i47);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i48 |= (charAt9 & 8191) << i49;
                        i49 += 13;
                        i47 = i22;
                    }
                    charAt18 = i48 | (charAt9 << i49);
                    i47 = i22;
                }
                int i50 = i47 + 1;
                int charAt19 = zzd.charAt(i47);
                if (charAt19 >= 55296) {
                    int i51 = charAt19 & 8191;
                    int i52 = 13;
                    while (true) {
                        i21 = i50 + 1;
                        charAt8 = zzd.charAt(i50);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i51 |= (charAt8 & 8191) << i52;
                        i52 += 13;
                        i50 = i21;
                    }
                    charAt19 = i51 | (charAt8 << i52);
                    i50 = i21;
                }
                int i53 = i50 + 1;
                int charAt20 = zzd.charAt(i50);
                if (charAt20 >= 55296) {
                    int i54 = charAt20 & 8191;
                    int i55 = 13;
                    while (true) {
                        i20 = i53 + 1;
                        charAt7 = zzd.charAt(i53);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i54 |= (charAt7 & 8191) << i55;
                        i55 += 13;
                        i53 = i20;
                    }
                    charAt20 = i54 | (charAt7 << i55);
                    i53 = i20;
                }
                int i56 = i53 + 1;
                charAt = zzd.charAt(i53);
                if (charAt >= 55296) {
                    int i57 = charAt & 8191;
                    int i58 = 13;
                    while (true) {
                        i19 = i56 + 1;
                        charAt6 = zzd.charAt(i56);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i57 |= (charAt6 & 8191) << i58;
                        i58 += 13;
                        i56 = i19;
                    }
                    charAt = i57 | (charAt6 << i58);
                    i56 = i19;
                }
                int i59 = i56 + 1;
                charAt2 = zzd.charAt(i56);
                if (charAt2 >= 55296) {
                    int i60 = charAt2 & 8191;
                    int i61 = 13;
                    while (true) {
                        i18 = i59 + 1;
                        charAt5 = zzd.charAt(i59);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i60 |= (charAt5 & 8191) << i61;
                        i61 += 13;
                        i59 = i18;
                    }
                    charAt2 = i60 | (charAt5 << i61);
                    i59 = i18;
                }
                int i62 = i59 + 1;
                int charAt21 = zzd.charAt(i59);
                if (charAt21 >= 55296) {
                    int i63 = charAt21 & 8191;
                    int i64 = 13;
                    while (true) {
                        i17 = i62 + 1;
                        charAt4 = zzd.charAt(i62);
                        if (charAt4 < 55296) {
                            break;
                        }
                        i63 |= (charAt4 & 8191) << i64;
                        i64 += 13;
                        i62 = i17;
                    }
                    charAt21 = i63 | (charAt4 << i64);
                    i62 = i17;
                }
                int i65 = i62 + 1;
                int charAt22 = zzd.charAt(i62);
                if (charAt22 >= 55296) {
                    int i66 = charAt22 & 8191;
                    int i67 = 13;
                    while (true) {
                        i16 = i65 + 1;
                        charAt3 = zzd.charAt(i65);
                        if (charAt3 < 55296) {
                            break;
                        }
                        i66 |= (charAt3 & 8191) << i67;
                        i67 += 13;
                        i65 = i16;
                    }
                    charAt22 = i66 | (charAt3 << i67);
                    i65 = i16;
                }
                int[] iArr2 = new int[charAt22 + charAt2 + charAt21];
                int i68 = (charAt17 << 1) + charAt18;
                i11 = charAt17;
                i12 = charAt22;
                i41 = i65;
                i13 = charAt20;
                i14 = charAt19;
                i15 = i68;
                iArr = iArr2;
            }
            Unsafe unsafe = zzb;
            Object[] zze = zzlsVar2.zze();
            Class<?> cls2 = zzlsVar2.zza().getClass();
            int[] iArr3 = new int[charAt * 3];
            Object[] objArr = new Object[charAt << 1];
            int i69 = i12 + charAt2;
            int i70 = i12;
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
                        charAt14 = zzd.charAt(i76);
                        if (charAt14 < c10) {
                            break;
                        }
                        i75 |= (charAt14 & 8191) << i77;
                        i77 += 13;
                        i76 = i38;
                    }
                    charAt23 = i75 | (charAt14 << i77);
                    i24 = i38;
                } else {
                    i24 = i74;
                }
                int i78 = i24 + 1;
                int charAt24 = zzd.charAt(i24);
                if (charAt24 >= c10) {
                    int i79 = charAt24 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i37 = i80 + 1;
                        charAt13 = zzd.charAt(i80);
                        i25 = length;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i79 |= (charAt13 & 8191) << i81;
                        i81 += 13;
                        i80 = i37;
                        length = i25;
                    }
                    charAt24 = i79 | (charAt13 << i81);
                    i26 = i37;
                } else {
                    i25 = length;
                    i26 = i78;
                }
                int i82 = charAt24 & 255;
                int i83 = i13;
                if ((charAt24 & 1024) != 0) {
                    iArr[i73] = i72;
                    i73++;
                }
                int i84 = i14;
                if (i82 >= 51) {
                    int i85 = i26 + 1;
                    int charAt25 = zzd.charAt(i26);
                    char c11 = 55296;
                    if (charAt25 >= 55296) {
                        int i86 = charAt25 & 8191;
                        int i87 = 13;
                        while (true) {
                            i36 = i85 + 1;
                            charAt12 = zzd.charAt(i85);
                            if (charAt12 < c11) {
                                break;
                            }
                            i86 |= (charAt12 & 8191) << i87;
                            i87 += 13;
                            i85 = i36;
                            c11 = 55296;
                        }
                        charAt25 = i86 | (charAt12 << i87);
                        i85 = i36;
                    }
                    int i88 = i82 - 51;
                    int i89 = i85;
                    if (i88 != 9 && i88 != 17) {
                        if (i88 == 12 && (zzlsVar2.zzb().equals(zzln.PROTO2) || (charAt24 & 2048) != 0)) {
                            i34 = 1;
                            i35 = i15 + 1;
                            objArr[((i72 / 3) << 1) + 1] = zze[i15];
                        } else {
                            i34 = 1;
                            int i90 = charAt25 << i34;
                            obj = zze[i90];
                            if (!(obj instanceof Field)) {
                                zza3 = (Field) obj;
                            } else {
                                zza3 = zza(cls2, (String) obj);
                                zze[i90] = zza3;
                            }
                            int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zza3);
                            int i91 = i90 + 1;
                            obj2 = zze[i91];
                            int i92 = i15;
                            if (!(obj2 instanceof Field)) {
                                zza4 = (Field) obj2;
                            } else {
                                zza4 = zza(cls2, (String) obj2);
                                zze[i91] = zza4;
                            }
                            str = zzd;
                            objectFieldOffset = objectFieldOffset2;
                            i28 = i92;
                            i31 = 0;
                            z10 = true;
                            zzlsVar = zzlsVar2;
                            i29 = (int) unsafe.objectFieldOffset(zza4);
                            i30 = i89;
                        }
                    } else {
                        i34 = 1;
                        i35 = i15 + 1;
                        objArr[((i72 / 3) << 1) + 1] = zze[i15];
                    }
                    i15 = i35;
                    int i902 = charAt25 << i34;
                    obj = zze[i902];
                    if (!(obj instanceof Field)) {
                    }
                    int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zza3);
                    int i912 = i902 + 1;
                    obj2 = zze[i912];
                    int i922 = i15;
                    if (!(obj2 instanceof Field)) {
                    }
                    str = zzd;
                    objectFieldOffset = objectFieldOffset22;
                    i28 = i922;
                    i31 = 0;
                    z10 = true;
                    zzlsVar = zzlsVar2;
                    i29 = (int) unsafe.objectFieldOffset(zza4);
                    i30 = i89;
                } else {
                    int i93 = i15 + 1;
                    Field zza5 = zza(cls2, (String) zze[i15]);
                    if (i82 == 9 || i82 == 17) {
                        zzlsVar = zzlsVar2;
                        objArr[((i72 / 3) << 1) + 1] = zza5.getType();
                    } else {
                        if (i82 == 27 || i82 == 49) {
                            zzlsVar = zzlsVar2;
                            i33 = i93 + 1;
                            objArr[((i72 / 3) << 1) + 1] = zze[i93];
                        } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                            zzlsVar = zzlsVar2;
                            if (zzlsVar2.zzb() == zzln.PROTO2 || (charAt24 & 2048) != 0) {
                                i33 = i93 + 1;
                                objArr[((i72 / 3) << 1) + 1] = zze[i93];
                            }
                        } else if (i82 == 50) {
                            int i94 = i70 + 1;
                            iArr[i70] = i72;
                            int i95 = (i72 / 3) << 1;
                            int i96 = i93 + 1;
                            objArr[i95] = zze[i93];
                            if ((charAt24 & 2048) != 0) {
                                int i97 = i96 + 1;
                                objArr[i95 + 1] = zze[i96];
                                zzlsVar = zzlsVar2;
                                i27 = i97;
                                i70 = i94;
                            } else {
                                i70 = i94;
                                zzlsVar = zzlsVar2;
                                i27 = i96;
                            }
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zza5);
                            if (((charAt24 & 4096) != 0) || i82 > 17) {
                                i28 = i27;
                                str = zzd;
                                z10 = true;
                                i29 = 1048575;
                                i30 = i26;
                                i31 = 0;
                            } else {
                                i30 = i26 + 1;
                                int charAt26 = zzd.charAt(i26);
                                if (charAt26 >= 55296) {
                                    int i98 = charAt26 & 8191;
                                    int i99 = 13;
                                    while (true) {
                                        i32 = i30 + 1;
                                        charAt11 = zzd.charAt(i30);
                                        if (charAt11 < 55296) {
                                            break;
                                        }
                                        i98 |= (charAt11 & 8191) << i99;
                                        i99 += 13;
                                        i30 = i32;
                                    }
                                    charAt26 = i98 | (charAt11 << i99);
                                    i30 = i32;
                                }
                                z10 = true;
                                int i100 = (charAt26 / 32) + (i11 << 1);
                                Object obj3 = zze[i100];
                                i28 = i27;
                                if (obj3 instanceof Field) {
                                    zza2 = (Field) obj3;
                                } else {
                                    zza2 = zza(cls2, (String) obj3);
                                    zze[i100] = zza2;
                                }
                                str = zzd;
                                i29 = (int) unsafe.objectFieldOffset(zza2);
                                i31 = charAt26 % 32;
                            }
                            if (i82 >= 18 && i82 <= 49) {
                                iArr[i71] = objectFieldOffset;
                                i71++;
                            }
                        } else {
                            zzlsVar = zzlsVar2;
                        }
                        i27 = i33;
                        objectFieldOffset = (int) unsafe.objectFieldOffset(zza5);
                        if ((charAt24 & 4096) != 0) {
                        }
                        i28 = i27;
                        str = zzd;
                        z10 = true;
                        i29 = 1048575;
                        i30 = i26;
                        i31 = 0;
                        if (i82 >= 18) {
                            iArr[i71] = objectFieldOffset;
                            i71++;
                        }
                    }
                    i27 = i93;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zza5);
                    if ((charAt24 & 4096) != 0) {
                    }
                    i28 = i27;
                    str = zzd;
                    z10 = true;
                    i29 = 1048575;
                    i30 = i26;
                    i31 = 0;
                    if (i82 >= 18) {
                    }
                }
                int i101 = i72 + 1;
                iArr3[i72] = charAt23;
                int i102 = i101 + 1;
                iArr3[i101] = (i82 << 20) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | objectFieldOffset;
                i72 = i102 + 1;
                iArr3[i102] = i29 | (i31 << 20);
                i41 = i30;
                i13 = i83;
                zzlsVar2 = zzlsVar;
                length = i25;
                zzd = str;
                i14 = i84;
                i15 = i28;
                c10 = 55296;
            }
            return new zzlg<>(iArr3, objArr, i14, i13, zzlsVar2.zza(), false, iArr, i12, i69, zzlkVar, zzkmVar, zzmkVar, zzjiVar, zzkvVar);
        }
        throw new NoSuchMethodError();
    }

    private final <UT, UB> UB zza(Object obj, int i10, UB ub2, zzmk<UT, UB> zzmkVar, Object obj2) {
        zzjx zzd;
        int i11 = this.zzc[i10];
        Object zze = zzml.zze(obj, zzc(i10) & 1048575);
        return (zze == null || (zzd = zzd(i10)) == null) ? ub2 : (UB) zza(i10, i11, this.zzr.zze(zze), zzd, (zzjx) ub2, (zzmk<UT, zzjx>) zzmkVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i10, int i11, Map<K, V> map, zzjx zzjxVar, UB ub2, zzmk<UT, UB> zzmkVar, Object obj) {
        zzkt<?, ?> zza2 = this.zzr.zza(zzf(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzjxVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = zzmkVar.zzc(obj);
                }
                zzit zzc = zzik.zzc(zzku.zza(zza2, next.getKey(), next.getValue()));
                try {
                    zzku.zza(zzc.zzb(), zza2, next.getKey(), next.getValue());
                    zzmkVar.zza((zzmk<UT, UB>) ub2, i11, zzc.zza());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t7, int i10) {
        zzlu zze = zze(i10);
        long zzc = zzc(i10) & 1048575;
        if (!zzc((zzlg<T>) t7, i10)) {
            return zze.zza();
        }
        Object object = zzb.getObject(t7, zzc);
        if (zzg(object)) {
            return object;
        }
        Object zza2 = zze.zza();
        if (object != null) {
            zze.zza(zza2, object);
        }
        return zza2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t7, int i10, int i11) {
        zzlu zze = zze(i11);
        if (!zzc((zzlg<T>) t7, i10, i11)) {
            return zze.zza();
        }
        Object object = zzb.getObject(t7, zzc(i11) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object zza2 = zze.zza();
        if (object != null) {
            zze.zza(zza2, object);
        }
        return zza2;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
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

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t7, T t10) {
        zzf(t7);
        t10.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzc = zzc(i10);
            long j10 = 1048575 & zzc;
            int i11 = this.zzc[i10];
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza(t7, j10, zzml.zza(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzb(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzd(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzd(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzc(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzd(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzc(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zzc(t7, j10, zzml.zzh(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza(t7, j10, zzml.zze(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zza(t7, t10, i10);
                    break;
                case 10:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza(t7, j10, zzml.zze(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzc(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzc(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzc(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzd(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzc(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzc((zzlg<T>) t10, i10)) {
                        zzml.zza((Object) t7, j10, zzml.zzd(t10, j10));
                        zzb((zzlg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zza(t7, t10, i10);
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
                    this.zzo.zza(t7, t10, j10);
                    break;
                case 50:
                    zzlw.zza(this.zzr, t7, t10, j10);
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
                    if (zzc((zzlg<T>) t10, i11, i10)) {
                        zzml.zza(t7, j10, zzml.zze(t10, j10));
                        zzb((zzlg<T>) t7, i11, i10);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzb(t7, t10, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc((zzlg<T>) t10, i11, i10)) {
                        zzml.zza(t7, j10, zzml.zze(t10, j10));
                        zzb((zzlg<T>) t7, i11, i10);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t7, t10, i10);
                    break;
            }
        }
        zzlw.zza(this.zzp, t7, t10);
        if (this.zzh) {
            zzlw.zza(this.zzq, t7, t10);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x00c0. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:218:0x065f A[LOOP:3: B:216:0x065b->B:218:0x065f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0629 A[Catch: all -> 0x0299, TryCatch #5 {all -> 0x0299, blocks: (B:201:0x05fa, B:35:0x0624, B:37:0x0629, B:38:0x062e, B:29:0x00ce, B:52:0x00e0, B:54:0x00f2, B:56:0x0104, B:58:0x0115, B:60:0x0126, B:62:0x0130, B:65:0x0137, B:66:0x013d, B:68:0x014a, B:70:0x015b, B:72:0x0168, B:74:0x0179, B:76:0x0184, B:78:0x0195, B:80:0x01a6, B:82:0x01b7, B:84:0x01c8, B:86:0x01d9, B:88:0x01ea, B:90:0x01fb, B:92:0x020d, B:94:0x021d, B:95:0x023e, B:96:0x0227, B:98:0x022f, B:100:0x024f, B:102:0x0261, B:104:0x026f, B:106:0x027d, B:108:0x028b), top: B:200:0x05fa }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0634 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.android.gms.internal.measurement.zzlr] */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t7, zzlr zzlrVar, zzjg zzjgVar) {
        zzmk zzmkVar;
        T t10;
        int i10;
        zzmk zzmkVar2;
        T t11;
        zzji<?> zzjiVar;
        zzjg zzjgVar2;
        Object obj;
        Object obj2;
        T t12 = t7;
        zzjg zzjgVar3 = zzjgVar;
        zzjgVar.getClass();
        zzf(t7);
        zzmk zzmkVar3 = this.zzp;
        zzji<?> zzjiVar2 = this.zzq;
        Object obj3 = null;
        zzjm<?> zzjmVar = null;
        while (true) {
            try {
                int zzc = zzlrVar.zzc();
                int zza2 = zza(zzc);
                if (zza2 < 0) {
                    if (zzc == Integer.MAX_VALUE) {
                        for (int i11 = this.zzl; i11 < this.zzm; i11++) {
                            obj3 = zza((Object) t7, this.zzk[i11], (int) obj3, (zzmk<UT, int>) zzmkVar3, (Object) t7);
                        }
                        if (obj3 != null) {
                            zzmkVar3.zzb((Object) t12, (T) obj3);
                            return;
                        }
                        return;
                    }
                    try {
                        Object zza3 = !this.zzh ? null : zzjiVar2.zza(zzjgVar3, this.zzg, zzc);
                        if (zza3 != null) {
                            zzjm<?> zzb2 = zzjmVar == null ? zzjiVar2.zzb(t12) : zzjmVar;
                            zzmkVar2 = zzmkVar3;
                            t11 = t12;
                            try {
                                obj3 = zzjiVar2.zza(t7, zzlrVar, zza3, zzjgVar, zzb2, obj3, zzmkVar2);
                                zzjmVar = zzb2;
                            } catch (Throwable th2) {
                                th = th2;
                                t10 = t11;
                                zzmkVar = zzmkVar2;
                                while (i10 < this.zzm) {
                                }
                                if (obj3 != null) {
                                }
                                throw th;
                            }
                        } else {
                            zzmkVar2 = zzmkVar3;
                            t11 = t12;
                            zzmkVar2.zza((zzlr) zzlrVar);
                            if (obj3 == null) {
                                obj3 = zzmkVar2.zzc(t11);
                            }
                            if (!zzmkVar2.zza((zzmk) obj3, (zzlr) zzlrVar, 0)) {
                                int i12 = this.zzl;
                                while (i12 < this.zzm) {
                                    zzmk zzmkVar4 = zzmkVar2;
                                    obj3 = zza((Object) t7, this.zzk[i12], (int) obj3, (zzmk<UT, int>) zzmkVar4, (Object) t7);
                                    i12++;
                                    t11 = t11;
                                    zzmkVar2 = zzmkVar4;
                                }
                                Object obj4 = t11;
                                zzmk zzmkVar5 = zzmkVar2;
                                if (obj3 != null) {
                                    zzmkVar5.zzb(obj4, obj3);
                                    return;
                                }
                                return;
                            }
                        }
                        t12 = t11;
                        zzmkVar3 = zzmkVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        zzmkVar = zzmkVar3;
                        t10 = t12;
                    }
                } else {
                    zzmkVar = zzmkVar3;
                    t10 = t12;
                    try {
                        int zzc2 = zzc(zza2);
                        switch ((267386880 & zzc2) >>> 20) {
                            case 0:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza(t10, zzc2 & 1048575, zzlrVar.zza());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 1:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzb());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 2:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzl());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 3:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzo());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 4:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzg());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 5:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzk());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 6:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzf());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 7:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zzc(t10, zzc2 & 1048575, zzlrVar.zzs());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 8:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zza((Object) t10, zzc2, (zzlr) zzlrVar);
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 9:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlc zzlcVar = (zzlc) zza((zzlg<T>) t10, zza2);
                                zzlrVar.zzb(zzlcVar, zze(zza2), zzjgVar2);
                                zza((zzlg<T>) t10, zza2, zzlcVar);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 10:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza(t10, zzc2 & 1048575, zzlrVar.zzp());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 11:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzj());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 12:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                int zze = zzlrVar.zze();
                                zzjx zzd = zzd(zza2);
                                if (zzd != null && !zzd.zza(zze)) {
                                    obj3 = zzlw.zza(t10, zzc, zze, obj2, zzmkVar);
                                    zzmkVar3 = zzmkVar;
                                    zzjiVar2 = zzjiVar;
                                    zzjgVar3 = zzjgVar2;
                                    t12 = t10;
                                    break;
                                }
                                zzml.zza((Object) t10, zzc2 & 1048575, zze);
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 13:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzh());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 14:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzm());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 15:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzi());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 16:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t10, zzc2 & 1048575, zzlrVar.zzn());
                                zzb((zzlg<T>) t10, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 17:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlc zzlcVar2 = (zzlc) zza((zzlg<T>) t10, zza2);
                                zzlrVar.zza(zzlcVar2, zze(zza2), zzjgVar2);
                                zza((zzlg<T>) t10, zza2, zzlcVar2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 18:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzc(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 19:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzg(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 20:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzi(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 21:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzq(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 22:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzh(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 23:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzf(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 24:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zze(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 25:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zza(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 26:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                if (zzg(zzc2)) {
                                    zzlrVar.zzo(this.zzo.zza(t10, zzc2 & 1048575));
                                } else {
                                    zzlrVar.zzn(this.zzo.zza(t10, zzc2 & 1048575));
                                }
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 27:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzb(this.zzo.zza(t10, zzc2 & 1048575), zze(zza2), zzjgVar2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 28:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzb(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 29:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzp(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 30:
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                List zza4 = this.zzo.zza(t10, zzc2 & 1048575);
                                zzlrVar.zzd(zza4);
                                obj3 = zzlw.zza(t7, zzc, zza4, zzd(zza2), obj3, zzmkVar);
                                zzmkVar3 = zzmkVar;
                                zzjiVar2 = zzjiVar;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                break;
                            case 31:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzj(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 32:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzk(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 33:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzl(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 34:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzm(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 35:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzc(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 36:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzg(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 37:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzi(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 38:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzq(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 39:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzh(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 40:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzf(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 41:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zze(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 42:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zza(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 43:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzp(this.zzo.zza(t10, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 44:
                                List zza5 = this.zzo.zza(t10, zzc2 & 1048575);
                                zzlrVar.zzd(zza5);
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                obj3 = zzlw.zza(t7, zzc, zza5, zzd(zza2), obj3, zzmkVar);
                                zzmkVar3 = zzmkVar;
                                zzjiVar2 = zzjiVar;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                break;
                            case 45:
                                zzlrVar.zzj(this.zzo.zza(t10, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 46:
                                zzlrVar.zzk(this.zzo.zza(t10, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 47:
                                zzlrVar.zzl(this.zzo.zza(t10, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 48:
                                zzlrVar.zzm(this.zzo.zza(t10, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 49:
                                zzlrVar.zza(this.zzo.zza(t10, zzc2 & 1048575), zze(zza2), zzjgVar3);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 50:
                                Object zzf = zzf(zza2);
                                long zzc3 = zzc(zza2) & 1048575;
                                Object zze2 = zzml.zze(t10, zzc3);
                                if (zze2 == null) {
                                    zze2 = this.zzr.zzb(zzf);
                                    zzml.zza(t10, zzc3, zze2);
                                } else if (this.zzr.zzf(zze2)) {
                                    Object zzb3 = this.zzr.zzb(zzf);
                                    this.zzr.zza(zzb3, zze2);
                                    zzml.zza(t10, zzc3, zzb3);
                                    zze2 = zzb3;
                                }
                                zzlrVar.zza(this.zzr.zze(zze2), this.zzr.zza(zzf), zzjgVar3);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 51:
                                zzml.zza(t10, zzc2 & 1048575, Double.valueOf(zzlrVar.zza()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 52:
                                zzml.zza(t10, zzc2 & 1048575, Float.valueOf(zzlrVar.zzb()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 53:
                                zzml.zza(t10, zzc2 & 1048575, Long.valueOf(zzlrVar.zzl()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 54:
                                zzml.zza(t10, zzc2 & 1048575, Long.valueOf(zzlrVar.zzo()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 55:
                                zzml.zza(t10, zzc2 & 1048575, Integer.valueOf(zzlrVar.zzg()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 56:
                                zzml.zza(t10, zzc2 & 1048575, Long.valueOf(zzlrVar.zzk()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 57:
                                zzml.zza(t10, zzc2 & 1048575, Integer.valueOf(zzlrVar.zzf()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 58:
                                zzml.zza(t10, zzc2 & 1048575, Boolean.valueOf(zzlrVar.zzs()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 59:
                                zza((Object) t10, zzc2, (zzlr) zzlrVar);
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 60:
                                zzlc zzlcVar3 = (zzlc) zza((zzlg<T>) t10, zzc, zza2);
                                zzlrVar.zzb(zzlcVar3, zze(zza2), zzjgVar3);
                                zza((zzlg<T>) t10, zzc, zza2, zzlcVar3);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 61:
                                zzml.zza(t10, zzc2 & 1048575, zzlrVar.zzp());
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 62:
                                zzml.zza(t10, zzc2 & 1048575, Integer.valueOf(zzlrVar.zzj()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 63:
                                int zze3 = zzlrVar.zze();
                                zzjx zzd2 = zzd(zza2);
                                if (zzd2 != null && !zzd2.zza(zze3)) {
                                    obj3 = zzlw.zza(t10, zzc, zze3, obj3, zzmkVar);
                                    t12 = t10;
                                    zzmkVar3 = zzmkVar;
                                    break;
                                }
                                zzml.zza(t10, zzc2 & 1048575, Integer.valueOf(zze3));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 64:
                                zzml.zza(t10, zzc2 & 1048575, Integer.valueOf(zzlrVar.zzh()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 65:
                                zzml.zza(t10, zzc2 & 1048575, Long.valueOf(zzlrVar.zzm()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 66:
                                zzml.zza(t10, zzc2 & 1048575, Integer.valueOf(zzlrVar.zzi()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 67:
                                zzml.zza(t10, zzc2 & 1048575, Long.valueOf(zzlrVar.zzn()));
                                zzb((zzlg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 68:
                                try {
                                    zzlc zzlcVar4 = (zzlc) zza((zzlg<T>) t10, zzc, zza2);
                                    zzlrVar.zza(zzlcVar4, zze(zza2), zzjgVar3);
                                    zza((zzlg<T>) t10, zzc, zza2, zzlcVar4);
                                    obj2 = obj3;
                                    zzjiVar = zzjiVar2;
                                    zzjgVar2 = zzjgVar3;
                                    zzjiVar2 = zzjiVar;
                                    obj3 = obj2;
                                    zzjgVar3 = zzjgVar2;
                                    t12 = t10;
                                    zzmkVar3 = zzmkVar;
                                } catch (zzke unused) {
                                    obj = obj3;
                                    zzjiVar = zzjiVar2;
                                    zzjgVar2 = zzjgVar3;
                                    obj3 = obj;
                                    zzmkVar.zza((zzlr) zzlrVar);
                                    if (obj3 == null) {
                                        obj3 = zzmkVar.zzc(t10);
                                    }
                                    if (!zzmkVar.zza((zzmk) obj3, (zzlr) zzlrVar, 0)) {
                                        for (int i13 = this.zzl; i13 < this.zzm; i13++) {
                                            obj3 = zza((Object) t7, this.zzk[i13], (int) obj3, (zzmk<UT, int>) zzmkVar, (Object) t7);
                                        }
                                        if (obj3 != null) {
                                            zzmkVar.zzb((Object) t10, (T) obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    zzmkVar3 = zzmkVar;
                                    zzjiVar2 = zzjiVar;
                                    zzjgVar3 = zzjgVar2;
                                    t12 = t10;
                                }
                            default:
                                obj = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                if (obj == null) {
                                    try {
                                        obj3 = zzmkVar.zzc(t10);
                                    } catch (zzke unused2) {
                                        obj3 = obj;
                                        zzmkVar.zza((zzlr) zzlrVar);
                                        if (obj3 == null) {
                                        }
                                        if (!zzmkVar.zza((zzmk) obj3, (zzlr) zzlrVar, 0)) {
                                        }
                                        zzmkVar3 = zzmkVar;
                                        zzjiVar2 = zzjiVar;
                                        zzjgVar3 = zzjgVar2;
                                        t12 = t10;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        obj3 = obj;
                                        while (i10 < this.zzm) {
                                        }
                                        if (obj3 != null) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    obj3 = obj;
                                }
                                try {
                                    try {
                                        if (!zzmkVar.zza((zzmk) obj3, (zzlr) zzlrVar, 0)) {
                                            for (int i14 = this.zzl; i14 < this.zzm; i14++) {
                                                obj3 = zza((Object) t7, this.zzk[i14], (int) obj3, (zzmk<UT, int>) zzmkVar, (Object) t7);
                                            }
                                            if (obj3 != null) {
                                                zzmkVar.zzb((Object) t10, (T) obj3);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        while (i10 < this.zzm) {
                                        }
                                        if (obj3 != null) {
                                        }
                                        throw th;
                                    }
                                } catch (zzke unused3) {
                                    zzmkVar.zza((zzlr) zzlrVar);
                                    if (obj3 == null) {
                                    }
                                    if (!zzmkVar.zza((zzmk) obj3, (zzlr) zzlrVar, 0)) {
                                    }
                                    zzmkVar3 = zzmkVar;
                                    zzjiVar2 = zzjiVar;
                                    zzjgVar3 = zzjgVar2;
                                    t12 = t10;
                                }
                                zzmkVar3 = zzmkVar;
                                zzjiVar2 = zzjiVar;
                                zzjgVar3 = zzjgVar2;
                                t12 = t10;
                                break;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        for (i10 = this.zzl; i10 < this.zzm; i10++) {
                            obj3 = zza((Object) t7, this.zzk[i10], (int) obj3, (zzmk<UT, int>) zzmkVar, (Object) t7);
                        }
                        if (obj3 != null) {
                            zzmkVar.zzb((Object) t10, (T) obj3);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                zzmkVar = zzmkVar3;
                t10 = t12;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t7, byte[] bArr, int i10, int i11, zzij zzijVar) {
        zza((zzlg<T>) t7, bArr, i10, i11, 0, zzijVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t7, T t10, int i10) {
        if (zzc((zzlg<T>) t10, i10)) {
            long zzc = zzc(i10) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t10, zzc);
            if (object != null) {
                zzlu zze = zze(i10);
                if (!zzc((zzlg<T>) t7, i10)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t7, zzc, object);
                    } else {
                        Object zza2 = zze.zza();
                        zze.zza(zza2, object);
                        unsafe.putObject(t7, zzc, zza2);
                    }
                    zzb((zzlg<T>) t7, i10);
                    return;
                }
                Object object2 = unsafe.getObject(t7, zzc);
                if (!zzg(object2)) {
                    Object zza3 = zze.zza();
                    zze.zza(zza3, object2);
                    unsafe.putObject(t7, zzc, zza3);
                    object2 = zza3;
                }
                zze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i10] + " is present but null: " + String.valueOf(t10));
        }
    }

    private final void zza(Object obj, int i10, zzlr zzlrVar) {
        if (zzg(i10)) {
            zzml.zza(obj, i10 & 1048575, zzlrVar.zzr());
        } else if (this.zzi) {
            zzml.zza(obj, i10 & 1048575, zzlrVar.zzq());
        } else {
            zzml.zza(obj, i10 & 1048575, zzlrVar.zzp());
        }
    }

    private final void zza(T t7, int i10, Object obj) {
        zzb.putObject(t7, zzc(i10) & 1048575, obj);
        zzb((zzlg<T>) t7, i10);
    }

    private final void zza(T t7, int i10, int i11, Object obj) {
        zzb.putObject(t7, zzc(i11) & 1048575, obj);
        zzb((zzlg<T>) t7, i10, i11);
    }

    private final <K, V> void zza(zznb zznbVar, int i10, Object obj, int i11) {
        if (obj != null) {
            zznbVar.zza(i10, this.zzr.zza(zzf(i11)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i10, Object obj, zznb zznbVar) {
        if (obj instanceof String) {
            zznbVar.zza(i10, (String) obj);
        } else {
            zznbVar.zza(i10, (zzik) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:320:0x05b5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0b8e  */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t7, zznb zznbVar) {
        Map.Entry<?, ?> entry;
        Iterator<Map.Entry<?, Object>> it;
        int length;
        int i10;
        Iterator<Map.Entry<?, Object>> it2;
        int i11;
        Map.Entry<?, ?> entry2;
        int i12;
        int i13;
        int i14;
        Map.Entry<?, ?> entry3;
        int i15;
        boolean z10;
        int i16;
        Unsafe unsafe;
        boolean z11;
        Iterator<Map.Entry<?, Object>> it3;
        Map.Entry<?, ?> entry4;
        int length2;
        zznb zznbVar2 = zznbVar;
        int i17 = 267386880;
        int i18 = 1048575;
        if (zznbVar.zza() == 2) {
            zza(this.zzp, t7, zznbVar2);
            if (this.zzh) {
                zzjm<?> zza2 = this.zzq.zza(t7);
                if (!zza2.zza.isEmpty()) {
                    it3 = zza2.zzc();
                    entry4 = (Map.Entry) it3.next();
                    for (length2 = this.zzc.length - 3; length2 >= 0; length2 -= 3) {
                        int zzc = zzc(length2);
                        int i19 = this.zzc[length2];
                        while (entry4 != null && this.zzq.zza(entry4) > i19) {
                            this.zzq.zza(zznbVar2, entry4);
                            entry4 = it3.hasNext() ? (Map.Entry) it3.next() : null;
                        }
                        switch ((zzc & 267386880) >>> 20) {
                            case 0:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zza(i19, zzml.zza(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zza(i19, zzml.zzb(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zzb(i19, zzml.zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zze(i19, zzml.zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zzc(i19, zzml.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zza(i19, zzml.zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zzb(i19, zzml.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zza(i19, zzml.zzh(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zza(i19, zzml.zze(t7, zzc & 1048575), zznbVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 9:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zzb(i19, zzml.zze(t7, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 10:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zza(i19, (zzik) zzml.zze(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 11:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zzf(i19, zzml.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zza(i19, zzml.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zzd(i19, zzml.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zzc(i19, zzml.zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zze(i19, zzml.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zzd(i19, zzml.zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (zzc((zzlg<T>) t7, length2)) {
                                    zznbVar2.zza(i19, zzml.zze(t7, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 18:
                                zzlw.zzb(this.zzc[length2], (List<Double>) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 19:
                                zzlw.zzf(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 20:
                                zzlw.zzh(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 21:
                                zzlw.zzn(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 22:
                                zzlw.zzg(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 23:
                                zzlw.zze(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 24:
                                zzlw.zzd(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 25:
                                zzlw.zza(this.zzc[length2], (List<Boolean>) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 26:
                                zzlw.zzb(this.zzc[length2], (List<String>) zzml.zze(t7, zzc & 1048575), zznbVar2);
                                break;
                            case 27:
                                zzlw.zzb(this.zzc[length2], (List<?>) zzml.zze(t7, zzc & 1048575), zznbVar2, (zzlu<?>) zze(length2));
                                break;
                            case 28:
                                zzlw.zza(this.zzc[length2], (List<zzik>) zzml.zze(t7, zzc & 1048575), zznbVar2);
                                break;
                            case 29:
                                zzlw.zzm(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 30:
                                zzlw.zzc(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 31:
                                zzlw.zzi(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 32:
                                zzlw.zzj(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 33:
                                zzlw.zzk(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 34:
                                zzlw.zzl(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, false);
                                break;
                            case 35:
                                zzlw.zzb(this.zzc[length2], (List<Double>) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 36:
                                zzlw.zzf(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 37:
                                zzlw.zzh(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 38:
                                zzlw.zzn(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 39:
                                zzlw.zzg(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 40:
                                zzlw.zze(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 41:
                                zzlw.zzd(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 42:
                                zzlw.zza(this.zzc[length2], (List<Boolean>) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 43:
                                zzlw.zzm(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 44:
                                zzlw.zzc(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 45:
                                zzlw.zzi(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 46:
                                zzlw.zzj(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 47:
                                zzlw.zzk(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 48:
                                zzlw.zzl(this.zzc[length2], (List) zzml.zze(t7, zzc & 1048575), zznbVar2, true);
                                break;
                            case 49:
                                zzlw.zza(this.zzc[length2], (List<?>) zzml.zze(t7, zzc & 1048575), zznbVar2, (zzlu<?>) zze(length2));
                                break;
                            case 50:
                                zza(zznbVar2, i19, zzml.zze(t7, zzc & 1048575), length2);
                                break;
                            case 51:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zza(i19, zza(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 52:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zza(i19, zzb(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zzb(i19, zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zze(i19, zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 55:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zzc(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 56:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zza(i19, zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 57:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zzb(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 58:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zza(i19, zze(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 59:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zza(i19, zzml.zze(t7, zzc & 1048575), zznbVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 60:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zzb(i19, zzml.zze(t7, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 61:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zza(i19, (zzik) zzml.zze(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 62:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zzf(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 63:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zza(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zzd(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 65:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zzc(i19, zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 66:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zze(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 67:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zzd(i19, zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 68:
                                if (zzc((zzlg<T>) t7, i19, length2)) {
                                    zznbVar2.zza(i19, zzml.zze(t7, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                    while (entry4 != null) {
                        this.zzq.zza(zznbVar2, entry4);
                        entry4 = it3.hasNext() ? (Map.Entry) it3.next() : null;
                    }
                    return;
                }
            }
            it3 = null;
            entry4 = null;
            while (length2 >= 0) {
            }
            while (entry4 != null) {
            }
            return;
        }
        if (this.zzh) {
            zzjm<?> zza3 = this.zzq.zza(t7);
            if (!zza3.zza.isEmpty()) {
                Iterator<Map.Entry<?, Object>> zzd = zza3.zzd();
                entry = (Map.Entry) zzd.next();
                it = zzd;
                length = this.zzc.length;
                Unsafe unsafe2 = zzb;
                int i20 = 0;
                i10 = 0;
                int i21 = 1048575;
                while (i10 < length) {
                    int zzc2 = zzc(i10);
                    int[] iArr = this.zzc;
                    int i22 = iArr[i10];
                    int i23 = (zzc2 & i17) >>> 20;
                    if (i23 <= 17) {
                        int i24 = iArr[i10 + 2];
                        int i25 = i24 & i18;
                        if (i25 != i21) {
                            if (i25 == i18) {
                                it2 = it;
                                i20 = 0;
                            } else {
                                it2 = it;
                                i20 = unsafe2.getInt(t7, i25);
                            }
                            i21 = i25;
                        } else {
                            it2 = it;
                        }
                        entry2 = entry;
                        i12 = i20;
                        i13 = 1 << (i24 >>> 20);
                        i11 = i21;
                    } else {
                        it2 = it;
                        i11 = i21;
                        entry2 = entry;
                        i12 = i20;
                        i13 = 0;
                    }
                    while (entry2 != null && this.zzq.zza(entry2) <= i22) {
                        this.zzq.zza(zznbVar2, entry2);
                        entry2 = it2.hasNext() ? (Map.Entry) it2.next() : null;
                    }
                    long j10 = zzc2 & 1048575;
                    switch (i23) {
                        case 0:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zza(i22, zzml.zza(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zza(i22, zzml.zzb(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zzb(i22, unsafe.getLong(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zze(i22, unsafe.getLong(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zzc(i22, unsafe.getInt(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zza(i22, unsafe.getLong(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zzb(i22, unsafe.getInt(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zza(i22, zzml.zzh(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zza(i22, unsafe.getObject(t7, j10), zznbVar2);
                                break;
                            } else {
                                break;
                            }
                        case 9:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zzb(i22, unsafe.getObject(t7, j10), zze(i16));
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zza(i22, (zzik) unsafe.getObject(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zzf(i22, unsafe.getInt(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zza(i22, unsafe.getInt(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zzd(i22, unsafe.getInt(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zzc(i22, unsafe.getLong(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i16, i14, i12, i13)) {
                                zznbVar2.zze(i22, unsafe.getInt(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            i14 = i11;
                            if (zza((zzlg<T>) t7, i16, i11, i12, i13)) {
                                zznbVar2.zzd(i22, unsafe.getLong(t7, j10));
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            z10 = false;
                            entry3 = entry2;
                            i16 = i10;
                            i15 = length;
                            unsafe = unsafe2;
                            if (zza((zzlg<T>) t7, i10, i11, i12, i13)) {
                                zznbVar2 = zznbVar;
                                zznbVar2.zza(i22, unsafe.getObject(t7, j10), zze(i16));
                            } else {
                                zznbVar2 = zznbVar;
                            }
                            i14 = i11;
                            break;
                        case 18:
                            z11 = false;
                            zzlw.zzb(this.zzc[i10], (List<Double>) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 19:
                            z11 = false;
                            zzlw.zzf(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 20:
                            z11 = false;
                            zzlw.zzh(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 21:
                            z11 = false;
                            zzlw.zzn(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 22:
                            z11 = false;
                            zzlw.zzg(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 23:
                            z11 = false;
                            zzlw.zze(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 24:
                            z11 = false;
                            zzlw.zzd(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 25:
                            z11 = false;
                            zzlw.zza(this.zzc[i10], (List<Boolean>) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 26:
                            zzlw.zzb(this.zzc[i10], (List<String>) unsafe2.getObject(t7, j10), zznbVar2);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 27:
                            zzlw.zzb(this.zzc[i10], (List<?>) unsafe2.getObject(t7, j10), zznbVar2, (zzlu<?>) zze(i10));
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 28:
                            zzlw.zza(this.zzc[i10], (List<zzik>) unsafe2.getObject(t7, j10), zznbVar2);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 29:
                            z11 = false;
                            zzlw.zzm(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 30:
                            z11 = false;
                            zzlw.zzc(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 31:
                            z11 = false;
                            zzlw.zzi(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 32:
                            z11 = false;
                            zzlw.zzj(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 33:
                            z11 = false;
                            zzlw.zzk(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 34:
                            z11 = false;
                            zzlw.zzl(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 35:
                            zzlw.zzb(this.zzc[i10], (List<Double>) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 36:
                            zzlw.zzf(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 37:
                            zzlw.zzh(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 38:
                            zzlw.zzn(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 39:
                            zzlw.zzg(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 40:
                            zzlw.zze(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 41:
                            zzlw.zzd(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 42:
                            zzlw.zza(this.zzc[i10], (List<Boolean>) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 43:
                            zzlw.zzm(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 44:
                            zzlw.zzc(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 45:
                            zzlw.zzi(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 46:
                            zzlw.zzj(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 47:
                            zzlw.zzk(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 48:
                            zzlw.zzl(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zznbVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 49:
                            zzlw.zza(this.zzc[i10], (List<?>) unsafe2.getObject(t7, j10), zznbVar2, (zzlu<?>) zze(i10));
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 50:
                            zza(zznbVar2, i22, unsafe2.getObject(t7, j10), i10);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 51:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zza(i22, zza(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 52:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zza(i22, zzb(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 53:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zzb(i22, zzd(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 54:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zze(i22, zzd(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 55:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zzc(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 56:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zza(i22, zzd(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 57:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zzb(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 58:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zza(i22, zze(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 59:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zza(i22, unsafe2.getObject(t7, j10), zznbVar2);
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 60:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zzb(i22, unsafe2.getObject(t7, j10), zze(i10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 61:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zza(i22, (zzik) unsafe2.getObject(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 62:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zzf(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 63:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zza(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 64:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zzd(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 65:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zzc(i22, zzd(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 66:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zze(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 67:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zzd(i22, zzd(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 68:
                            if (zzc((zzlg<T>) t7, i22, i10)) {
                                zznbVar2.zza(i22, unsafe2.getObject(t7, j10), zze(i10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        default:
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                    }
                    i10 = i16 + 3;
                    i20 = i12;
                    unsafe2 = unsafe;
                    i18 = 1048575;
                    it = it2;
                    entry = entry3;
                    length = i15;
                    i21 = i14;
                    i17 = 267386880;
                }
                Iterator<Map.Entry<?, Object>> it4 = it;
                while (entry != null) {
                    this.zzq.zza(zznbVar2, entry);
                    entry = it4.hasNext() ? (Map.Entry) it4.next() : null;
                }
                zza(this.zzp, t7, zznbVar2);
            }
        }
        entry = null;
        it = null;
        length = this.zzc.length;
        Unsafe unsafe22 = zzb;
        int i202 = 0;
        i10 = 0;
        int i212 = 1048575;
        while (i10 < length) {
        }
        Iterator<Map.Entry<?, Object>> it42 = it;
        while (entry != null) {
        }
        zza(this.zzp, t7, zznbVar2);
    }

    private static <UT, UB> void zza(zzmk<UT, UB> zzmkVar, T t7, zznb zznbVar) {
        zzmkVar.zzb((zzmk<UT, UB>) zzmkVar.zzd(t7), zznbVar);
    }

    private final boolean zza(T t7, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return zzc((zzlg<T>) t7, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i10, zzlu zzluVar) {
        return zzluVar.zze(zzml.zze(obj, i10 & 1048575));
    }
}
