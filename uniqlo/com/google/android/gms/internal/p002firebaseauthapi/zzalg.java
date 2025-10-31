package com.google.android.gms.internal.p002firebaseauthapi;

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
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzalg<T> implements zzalv<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzamp.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzalc zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzalk zzn;
    private final zzakm zzo;
    private final zzamo<?, ?> zzp;
    private final zzajm<?> zzq;
    private final zzakz zzr;

    private zzalg(int[] iArr, Object[] objArr, int i10, int i11, zzalc zzalcVar, boolean z10, int[] iArr2, int i12, int i13, zzalk zzalkVar, zzakm zzakmVar, zzamo<?, ?> zzamoVar, zzajm<?> zzajmVar, zzakz zzakzVar) {
        boolean z11;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzi = zzalcVar instanceof zzajy;
        if (zzajmVar != null && zzajmVar.zza(zzalcVar)) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.zzh = z11;
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i12;
        this.zzm = i13;
        this.zzn = zzalkVar;
        this.zzo = zzakmVar;
        this.zzp = zzamoVar;
        this.zzq = zzajmVar;
        this.zzg = zzalcVar;
        this.zzr = zzakzVar;
    }

    private static <T> double zza(T t7, long j10) {
        return ((Double) zzamp.zze(t7, j10)).doubleValue();
    }

    private static <T> float zzb(T t7, long j10) {
        return ((Float) zzamp.zze(t7, j10)).floatValue();
    }

    private static <T> int zzc(T t7, long j10) {
        return ((Integer) zzamp.zze(t7, j10)).intValue();
    }

    private static <T> long zzd(T t7, long j10) {
        return ((Long) zzamp.zze(t7, j10)).longValue();
    }

    private final zzalv zze(int i10) {
        int i11 = (i10 / 3) << 1;
        zzalv zzalvVar = (zzalv) this.zzd[i11];
        if (zzalvVar != null) {
            return zzalvVar;
        }
        zzalv<T> zza2 = zzalr.zza().zza((Class) this.zzd[i11 + 1]);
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
    private static int zza(byte[] bArr, int i10, int i11, zzamw zzamwVar, Class<?> cls, zzaik zzaikVar) {
        switch (zzalj.zza[zzamwVar.ordinal()]) {
            case 1:
                int zzd = zzail.zzd(bArr, i10, zzaikVar);
                zzaikVar.zzc = Boolean.valueOf(zzaikVar.zzb != 0);
                return zzd;
            case 2:
                return zzail.zza(bArr, i10, zzaikVar);
            case 3:
                zzaikVar.zzc = Double.valueOf(zzail.zza(bArr, i10));
                return i10 + 8;
            case 4:
            case 5:
                zzaikVar.zzc = Integer.valueOf(zzail.zzc(bArr, i10));
                return i10 + 4;
            case 6:
            case 7:
                zzaikVar.zzc = Long.valueOf(zzail.zzd(bArr, i10));
                return i10 + 8;
            case 8:
                zzaikVar.zzc = Float.valueOf(zzail.zzb(bArr, i10));
                return i10 + 4;
            case 9:
            case 10:
            case 11:
                int zzc = zzail.zzc(bArr, i10, zzaikVar);
                zzaikVar.zzc = Integer.valueOf(zzaikVar.zza);
                return zzc;
            case 12:
            case 13:
                int zzd2 = zzail.zzd(bArr, i10, zzaikVar);
                zzaikVar.zzc = Long.valueOf(zzaikVar.zzb);
                return zzd2;
            case 14:
                return zzail.zza(zzalr.zza().zza((Class) cls), bArr, i10, i11, zzaikVar);
            case 15:
                int zzc2 = zzail.zzc(bArr, i10, zzaikVar);
                zzaikVar.zzc = Integer.valueOf(zzajb.zze(zzaikVar.zza));
                return zzc2;
            case 16:
                int zzd3 = zzail.zzd(bArr, i10, zzaikVar);
                zzaikVar.zzc = Long.valueOf(zzajb.zza(zzaikVar.zzb));
                return zzd3;
            case 17:
                return zzail.zzb(bArr, i10, zzaikVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final int zzc(int i10) {
        return this.zzc[i10 + 1];
    }

    private final zzakd zzd(int i10) {
        return (zzakd) this.zzd[((i10 / 3) << 1) + 1];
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
        if (obj instanceof zzajy) {
            return ((zzajy) obj).zzu();
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001b. Please report as an issue. */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalv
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
                    zza2 = zzakb.zza(Double.doubleToLongBits(zzamp.zza(t7, j10)));
                    i12 = zza2 + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    zza2 = Float.floatToIntBits(zzamp.zzb(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    zza2 = zzakb.zza(zzamp.zzd(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    zza2 = zzakb.zza(zzamp.zzd(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 4:
                    i11 = i12 * 53;
                    zzc = zzamp.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 5:
                    i10 = i12 * 53;
                    zza2 = zzakb.zza(zzamp.zzd(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 6:
                    i11 = i12 * 53;
                    zzc = zzamp.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 7:
                    i10 = i12 * 53;
                    zza2 = zzakb.zza(zzamp.zzh(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 8:
                    i10 = i12 * 53;
                    zza2 = ((String) zzamp.zze(t7, j10)).hashCode();
                    i12 = zza2 + i10;
                    break;
                case 9:
                    Object zze = zzamp.zze(t7, j10);
                    if (zze != null) {
                        i15 = zze.hashCode();
                    }
                    i12 = (i12 * 53) + i15;
                    break;
                case 10:
                    i10 = i12 * 53;
                    zza2 = zzamp.zze(t7, j10).hashCode();
                    i12 = zza2 + i10;
                    break;
                case 11:
                    i11 = i12 * 53;
                    zzc = zzamp.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 12:
                    i11 = i12 * 53;
                    zzc = zzamp.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 13:
                    i11 = i12 * 53;
                    zzc = zzamp.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 14:
                    i10 = i12 * 53;
                    zza2 = zzakb.zza(zzamp.zzd(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 15:
                    i11 = i12 * 53;
                    zzc = zzamp.zzc(t7, j10);
                    i12 = i11 + zzc;
                    break;
                case 16:
                    i10 = i12 * 53;
                    zza2 = zzakb.zza(zzamp.zzd(t7, j10));
                    i12 = zza2 + i10;
                    break;
                case 17:
                    Object zze2 = zzamp.zze(t7, j10);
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
                    zza2 = zzamp.zze(t7, j10).hashCode();
                    i12 = zza2 + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    zza2 = zzamp.zze(t7, j10).hashCode();
                    i12 = zza2 + i10;
                    break;
                case 51:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzakb.zza(Double.doubleToLongBits(zza(t7, j10)));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = Float.floatToIntBits(zzb(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzakb.zza(zzd(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzakb.zza(zzd(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzakb.zza(zzd(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzakb.zza(zze(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = ((String) zzamp.zze(t7, j10)).hashCode();
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzamp.zze(t7, j10).hashCode();
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzamp.zze(t7, j10).hashCode();
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzakb.zza(zzd(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i11 = i12 * 53;
                        zzc = zzc(t7, j10);
                        i12 = i11 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzakb.zza(zzd(t7, j10));
                        i12 = zza2 + i10;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzc((zzalg<T>) t7, i14, i13)) {
                        i10 = i12 * 53;
                        zza2 = zzamp.zze(t7, j10).hashCode();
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

    public static zzamn zzc(Object obj) {
        zzajy zzajyVar = (zzajy) obj;
        zzamn zzamnVar = zzajyVar.zzb;
        if (zzamnVar != zzamn.zzc()) {
            return zzamnVar;
        }
        zzamn zzd = zzamn.zzd();
        zzajyVar.zzb = zzd;
        return zzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalv
    public final void zzd(T t7) {
        if (zzg(t7)) {
            if (t7 instanceof zzajy) {
                zzajy zzajyVar = (zzajy) t7;
                zzajyVar.zzb(a.e.API_PRIORITY_OTHER);
                zzajyVar.zza = 0;
                zzajyVar.zzt();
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
                    } else if (zzc((zzalg<T>) t7, this.zzc[i10], i10)) {
                        zze(i10).zzd(zzb.getObject(t7, j10));
                    }
                }
                if (zzc((zzalg<T>) t7, i10)) {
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
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.firebase-auth-api.zzalv] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.firebase-auth-api.zzalv] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalv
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
            if (((268435456 & zzc) != 0) && !zza((zzalg<T>) t7, i15, i10, i11, i19)) {
                return false;
            }
            int i20 = (267386880 & zzc) >>> 20;
            if (i20 != 9 && i20 != 17) {
                if (i20 != 27) {
                    if (i20 == 60 || i20 == 68) {
                        if (zzc((zzalg<T>) t7, i16, i15) && !zza((Object) t7, zzc, zze(i15))) {
                            return false;
                        }
                    } else if (i20 != 49) {
                        if (i20 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzd = this.zzr.zzd(zzamp.zze(t7, zzc & 1048575));
                            if (!zzd.isEmpty()) {
                                if (this.zzr.zza(zzf(i15)).zzc.zzb() == zzand.MESSAGE) {
                                    Iterator<?> it = zzd.values().iterator();
                                    ?? r1 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Object next = it.next();
                                        r1 = r1;
                                        if (r1 == 0) {
                                            r1 = zzalr.zza().zza((Class) next.getClass());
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
                List list = (List) zzamp.zze(t7, zzc & 1048575);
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
            } else if (zza((zzalg<T>) t7, i15, i10, i11, i19) && !zza((Object) t7, zzc, zze(i15))) {
                return false;
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
    }

    private final boolean zzc(T t7, T t10, int i10) {
        return zzc((zzalg<T>) t7, i10) == zzc((zzalg<T>) t10, i10);
    }

    private final boolean zzc(T t7, int i10) {
        int zzb2 = zzb(i10);
        long j10 = zzb2 & 1048575;
        if (j10 != 1048575) {
            return (zzamp.zzc(t7, j10) & (1 << (zzb2 >>> 20))) != 0;
        }
        int zzc = zzc(i10);
        long j11 = zzc & 1048575;
        switch ((zzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzamp.zza(t7, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzamp.zzb(t7, j11)) != 0;
            case 2:
                return zzamp.zzd(t7, j11) != 0;
            case 3:
                return zzamp.zzd(t7, j11) != 0;
            case 4:
                return zzamp.zzc(t7, j11) != 0;
            case 5:
                return zzamp.zzd(t7, j11) != 0;
            case 6:
                return zzamp.zzc(t7, j11) != 0;
            case 7:
                return zzamp.zzh(t7, j11);
            case 8:
                Object zze = zzamp.zze(t7, j11);
                if (zze instanceof String) {
                    return !((String) zze).isEmpty();
                }
                if (zze instanceof zzaip) {
                    return !zzaip.zza.equals(zze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzamp.zze(t7, j11) != null;
            case 10:
                return !zzaip.zza.equals(zzamp.zze(t7, j11));
            case 11:
                return zzamp.zzc(t7, j11) != 0;
            case 12:
                return zzamp.zzc(t7, j11) != 0;
            case 13:
                return zzamp.zzc(t7, j11) != 0;
            case 14:
                return zzamp.zzd(t7, j11) != 0;
            case 15:
                return zzamp.zzc(t7, j11) != 0;
            case 16:
                return zzamp.zzd(t7, j11) != 0;
            case 17:
                return zzamp.zze(t7, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x005a. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v19 */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalv
    public final int zza(T t7) {
        int i10;
        int i11;
        int i12;
        boolean z10;
        int zza2;
        int zza3;
        int zzd;
        int zzd2;
        int zzi;
        int zzj;
        int zza4;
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
            if (i18 >= zzajs.zza.zza()) {
                zzajs.zzb.zza();
            }
            int i22 = i12;
            switch (i18) {
                case 0:
                    z10 = r92;
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzajg.zza(i19, 0.0d);
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    z10 = r92;
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzajg.zza(i19, 0.0f);
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    z10 = r92;
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzajg.zzb(i19, unsafe.getLong(t7, j10));
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    z10 = r92;
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzajg.zze(i19, unsafe.getLong(t7, j10));
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    z10 = r92;
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzajg.zzd(i19, unsafe.getInt(t7, j10));
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    z10 = r92;
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza2 = zzajg.zza(i19, 0L);
                        i16 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        z10 = false;
                        zza2 = zzajg.zzc(i19, 0);
                        i16 += zza2;
                        break;
                    }
                    z10 = false;
                    break;
                case 7:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza3 = zzajg.zza(i19, true);
                        i16 += zza3;
                    }
                    z10 = false;
                    break;
                case 8:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        Object object = unsafe.getObject(t7, j10);
                        if (object instanceof zzaip) {
                            zza3 = zzajg.zza(i19, (zzaip) object);
                        } else {
                            zza3 = zzajg.zza(i19, (String) object);
                        }
                        i16 += zza3;
                    }
                    z10 = false;
                    break;
                case 9:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        i16 += zzalx.zza(i19, unsafe.getObject(t7, j10), (zzalv<?>) zze(i15));
                    }
                    z10 = false;
                    break;
                case 10:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza3 = zzajg.zza(i19, (zzaip) unsafe.getObject(t7, j10));
                        i16 += zza3;
                    }
                    z10 = false;
                    break;
                case 11:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza3 = zzajg.zzg(i19, unsafe.getInt(t7, j10));
                        i16 += zza3;
                    }
                    z10 = false;
                    break;
                case 12:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza3 = zzajg.zzb(i19, unsafe.getInt(t7, j10));
                        i16 += zza3;
                    }
                    z10 = false;
                    break;
                case 13:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        i16 += zzajg.zze(i19, 0);
                    }
                    z10 = false;
                    break;
                case 14:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza3 = zzajg.zzc(i19, 0L);
                        i16 += zza3;
                    }
                    z10 = false;
                    break;
                case 15:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza3 = zzajg.zzf(i19, unsafe.getInt(t7, j10));
                        i16 += zza3;
                    }
                    z10 = false;
                    break;
                case 16:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza3 = zzajg.zzd(i19, unsafe.getLong(t7, j10));
                        i16 += zza3;
                    }
                    z10 = false;
                    break;
                case 17:
                    if (zza((zzalg<T>) t7, i15, i10, i11, i22)) {
                        zza3 = zzajg.zza(i19, (zzalc) unsafe.getObject(t7, j10), zze(i15));
                        i16 += zza3;
                    }
                    z10 = false;
                    break;
                case 18:
                    zzd = zzalx.zzd(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 19:
                    zzd = zzalx.zzc(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 20:
                    zzd = zzalx.zzf(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 21:
                    zzd = zzalx.zzj(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 22:
                    zzd = zzalx.zze(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 23:
                    zzd = zzalx.zzd(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 24:
                    zzd = zzalx.zzc(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 25:
                    zzd = zzalx.zza(i19, (List<?>) unsafe.getObject(t7, j10), (boolean) r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 26:
                    zzd = zzalx.zzb(i19, (List) unsafe.getObject(t7, j10));
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 27:
                    zzd = zzalx.zzb(i19, (List<?>) unsafe.getObject(t7, j10), (zzalv<?>) zze(i15));
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 28:
                    zzd = zzalx.zza(i19, (List<zzaip>) unsafe.getObject(t7, j10));
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 29:
                    zzd = zzalx.zzi(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 30:
                    zzd = zzalx.zzb(i19, (List<Integer>) unsafe.getObject(t7, j10), (boolean) r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 31:
                    zzd = zzalx.zzc(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 32:
                    zzd = zzalx.zzd(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 33:
                    zzd = zzalx.zzg(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 34:
                    zzd = zzalx.zzh(i19, (List) unsafe.getObject(t7, j10), r92);
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 35:
                    zzd2 = zzalx.zzd((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 36:
                    zzd2 = zzalx.zzc((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 37:
                    zzd2 = zzalx.zzf((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 38:
                    zzd2 = zzalx.zzj((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 39:
                    zzd2 = zzalx.zze((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 40:
                    zzd2 = zzalx.zzd((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 41:
                    zzd2 = zzalx.zzc((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 42:
                    zzd2 = zzalx.zza((List<?>) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 43:
                    zzd2 = zzalx.zzi((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 44:
                    zzd2 = zzalx.zzb((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 45:
                    zzd2 = zzalx.zzc((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 46:
                    zzd2 = zzalx.zzd((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 47:
                    zzd2 = zzalx.zzg((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 48:
                    zzd2 = zzalx.zzh((List) unsafe.getObject(t7, j10));
                    if (zzd2 > 0) {
                        zzi = zzajg.zzi(i19);
                        zzj = zzajg.zzj(zzd2);
                        i16 += zzj + zzi + zzd2;
                    }
                    z10 = r92;
                    break;
                case 49:
                    zzd = zzalx.zza(i19, (List<zzalc>) unsafe.getObject(t7, j10), (zzalv<?>) zze(i15));
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 50:
                    zzd = this.zzr.zza(i19, unsafe.getObject(t7, j10), zzf(i15));
                    i16 += zzd;
                    z10 = r92;
                    break;
                case 51:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zza(i19, 0.0d);
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 52:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zza(i19, 0.0f);
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 53:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zzb(i19, zzd(t7, j10));
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 54:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zze(i19, zzd(t7, j10));
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 55:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zzd(i19, zzc(t7, j10));
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 56:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zza(i19, 0L);
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 57:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zzc(i19, (int) r92);
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 58:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zza(i19, true);
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 59:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        Object object2 = unsafe.getObject(t7, j10);
                        if (object2 instanceof zzaip) {
                            zza4 = zzajg.zza(i19, (zzaip) object2);
                        } else {
                            zza4 = zzajg.zza(i19, (String) object2);
                        }
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 60:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zzd = zzalx.zza(i19, unsafe.getObject(t7, j10), (zzalv<?>) zze(i15));
                        i16 += zzd;
                    }
                    z10 = r92;
                    break;
                case 61:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zza(i19, (zzaip) unsafe.getObject(t7, j10));
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 62:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zzg(i19, zzc(t7, j10));
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 63:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zzb(i19, zzc(t7, j10));
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 64:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zze(i19, (int) r92);
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 65:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zzc(i19, 0L);
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 66:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zzf(i19, zzc(t7, j10));
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 67:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zzd(i19, zzd(t7, j10));
                        i16 += zza4;
                    }
                    z10 = r92;
                    break;
                case 68:
                    if (zzc((zzalg<T>) t7, i19, i15)) {
                        zza4 = zzajg.zza(i19, (zzalc) unsafe.getObject(t7, j10), zze(i15));
                        i16 += zza4;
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
        zzamo<?, ?> zzamoVar = this.zzp;
        int zza5 = i16 + zzamoVar.zza((zzamo<?, ?>) zzamoVar.zzd(t7));
        if (!this.zzh) {
            return zza5;
        }
        zzajr<?> zza6 = this.zzq.zza(t7);
        int zza7 = zza6.zza.zza();
        for (int i24 = i23; i24 < zza7; i24++) {
            Map.Entry<?, Object> zza8 = zza6.zza.zza(i24);
            i23 += zzajr.zza((zzajt<?>) zza8.getKey(), zza8.getValue());
        }
        for (Map.Entry<?, Object> entry : zza6.zza.zzb()) {
            i23 += zzajr.zza((zzajt<?>) entry.getKey(), entry.getValue());
        }
        return zza5 + i23;
    }

    private static <T> boolean zze(T t7, long j10) {
        return ((Boolean) zzamp.zze(t7, j10)).booleanValue();
    }

    private final boolean zzc(T t7, int i10, int i11) {
        return zzamp.zzc(t7, (long) (zzb(i11) & 1048575)) == i10;
    }

    private final int zzb(int i10) {
        return this.zzc[i10 + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t7, T t10, int i10) {
        int i11 = this.zzc[i10];
        if (zzc((zzalg<T>) t10, i11, i10)) {
            long zzc = zzc(i10) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t10, zzc);
            if (object != null) {
                zzalv zze = zze(i10);
                if (!zzc((zzalg<T>) t7, i11, i10)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t7, zzc, object);
                    } else {
                        Object zza2 = zze.zza();
                        zze.zza(zza2, object);
                        unsafe.putObject(t7, zzc, zza2);
                    }
                    zzb((zzalg<T>) t7, i11, i10);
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
        zzamp.zza((Object) t7, j10, (1 << (zzb2 >>> 20)) | zzamp.zzc(t7, j10));
    }

    private final void zzb(T t7, int i10, int i11) {
        zzamp.zza((Object) t7, zzb(i11) & 1048575, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzalx.zza(com.google.android.gms.internal.p002firebaseauthapi.zzamp.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzamp.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzalx.zza(com.google.android.gms.internal.p002firebaseauthapi.zzamp.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzamp.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzalx.zza(com.google.android.gms.internal.p002firebaseauthapi.zzamp.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzamp.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzalx.zza(com.google.android.gms.internal.p002firebaseauthapi.zzamp.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzamp.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzh(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzh(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0154, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0178, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018b, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
    
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzb(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.p002firebaseauthapi.zzamp.zzb(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bf, code lost:
    
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.p002firebaseauthapi.zzamp.zza(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.p002firebaseauthapi.zzamp.zza(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzalx.zza(com.google.android.gms.internal.p002firebaseauthapi.zzamp.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzamp.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c5 A[LOOP:0: B:2:0x0005->B:86:0x01c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c4 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalv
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
                        z10 = zzalx.zza(zzamp.zze(t7, j10), zzamp.zze(t10, j10));
                        if (z10) {
                        }
                        break;
                    case 50:
                        z10 = zzalx.zza(zzamp.zze(t7, j10), zzamp.zze(t10, j10));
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
                        if (zzamp.zzc(t7, zzb2) == zzamp.zzc(t10, zzb2)) {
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
    
        throw com.google.android.gms.internal.p002firebaseauthapi.zzakf.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0d59, code lost:
    
        if (r6 >= r11.zzm) goto L650;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0d5b, code lost:
    
        r3 = (com.google.android.gms.internal.p002firebaseauthapi.zzamn) zza((java.lang.Object) r32, r11.zzk[r6], (int) r3, (com.google.android.gms.internal.p002firebaseauthapi.zzamo<UT, int>) r11.zzp, (java.lang.Object) r32);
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
    
        throw com.google.android.gms.internal.p002firebaseauthapi.zzakf.zzg();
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
    
        throw com.google.android.gms.internal.p002firebaseauthapi.zzakf.zzg();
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
    public final int zza(T t7, byte[] bArr, int i10, int i11, int i12, zzaik zzaikVar) {
        Unsafe unsafe;
        int i13;
        zzalg<T> zzalgVar;
        int i14;
        int zza2;
        int i15;
        zzalg<T> zzalgVar2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        zzaik zzaikVar2;
        int i21;
        zzaik zzaikVar3;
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
        zzaik zzaikVar4;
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
        zzakc zzakcVar;
        int i40;
        zzaik zzaikVar5;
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
        zzaik zzaikVar6;
        int i51;
        int i52;
        Unsafe unsafe7;
        zzakc zzakcVar2;
        int i53;
        zzaik zzaikVar7;
        int i54;
        int i55;
        zzaik zzaikVar8;
        zzakc zzakcVar3;
        int zza4;
        zzalg<T> zzalgVar3 = this;
        T t10 = t7;
        byte[] bArr2 = bArr;
        int i56 = i11;
        int i57 = i12;
        zzaik zzaikVar9 = zzaikVar;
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
                    int zza5 = zzail.zza(b9, bArr2, i64, zzaikVar9);
                    i14 = zzaikVar9.zza;
                    i64 = zza5;
                } else {
                    i14 = b9;
                }
                int i65 = i14 >>> 3;
                int i66 = i14 & 7;
                if (i65 > i62) {
                    zza2 = (i65 < zzalgVar3.zze || i65 > zzalgVar3.zzf) ? -1 : zzalgVar3.zza(i65, i59 / 3);
                } else {
                    zza2 = zzalgVar3.zza(i65);
                }
                int i67 = zza2;
                if (i67 != -1) {
                    int[] iArr = zzalgVar3.zzc;
                    int i68 = iArr[i67 + 1];
                    int i69 = (i68 & 267386880) >>> 20;
                    int i70 = i64;
                    int i71 = i14;
                    long j10 = i68 & 1048575;
                    if (i69 > 17) {
                        i18 = i61;
                        i19 = i63;
                        zzaik zzaikVar10 = zzaikVar9;
                        int i72 = i71;
                        Unsafe unsafe9 = unsafe8;
                        if (i69 != 27) {
                            if (i69 > 49) {
                                Unsafe unsafe10 = unsafe9;
                                i59 = i67;
                                i32 = i70;
                                int i73 = i72;
                                if (i69 != 50) {
                                    zzaikVar2 = zzaikVar10;
                                    unsafe = unsafe10;
                                    t10 = t7;
                                    Unsafe unsafe11 = zzb;
                                    long j11 = iArr[i59 + 2] & 1048575;
                                    switch (i69) {
                                        case 51:
                                            zzalgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 1) {
                                                unsafe11.putObject(t10, j10, Double.valueOf(zzail.zza(bArr2, i34)));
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
                                                    zzaikVar9 = zzaikVar2;
                                                    i62 = i75;
                                                    i59 = i20;
                                                    i60 = i74;
                                                    i61 = i18;
                                                    i63 = i19;
                                                    unsafe8 = unsafe;
                                                    zzalgVar3 = zzalgVar2;
                                                    i57 = i12;
                                                }
                                            }
                                            i58 = i34;
                                            if (i58 != i34) {
                                            }
                                        case 52:
                                            zzalgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 5) {
                                                unsafe11.putObject(t10, j10, Float.valueOf(zzail.zzb(bArr2, i34)));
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
                                            zzalgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                zzd = zzail.zzd(bArr2, i34, zzaikVar2);
                                                unsafe11.putObject(t10, j10, Long.valueOf(zzaikVar2.zzb));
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
                                            zzalgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                zzd = zzail.zzc(bArr2, i34, zzaikVar2);
                                                unsafe11.putObject(t10, j10, Integer.valueOf(zzaikVar2.zza));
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
                                            zzalgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 1) {
                                                unsafe11.putObject(t10, j10, Long.valueOf(zzail.zzd(bArr2, i34)));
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
                                            zzalgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 5) {
                                                unsafe11.putObject(t10, j10, Integer.valueOf(zzail.zzc(bArr2, i34)));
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
                                            zzalgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                zzd = zzail.zzd(bArr2, i34, zzaikVar2);
                                                unsafe11.putObject(t10, j10, Boolean.valueOf(zzaikVar2.zzb != 0));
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
                                            zzalgVar2 = this;
                                            i34 = i32;
                                            i20 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 2) {
                                                int zzc = zzail.zzc(bArr2, i34, zzaikVar2);
                                                int i76 = zzaikVar2.zza;
                                                if (i76 == 0) {
                                                    unsafe11.putObject(t10, j10, "");
                                                } else {
                                                    if ((i68 & 536870912) != 0 && !zzamt.zzc(bArr2, zzc, zzc + i76)) {
                                                        throw zzakf.zzd();
                                                    }
                                                    unsafe11.putObject(t10, j10, new String(bArr2, zzc, i76, zzakb.zza));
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
                                            zzalgVar2 = this;
                                            i36 = i32;
                                            i37 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 2) {
                                                Object zza6 = zzalgVar2.zza((zzalg<T>) t10, i16, i37);
                                                int zza7 = zzail.zza(zza6, zzalgVar2.zze(i37), bArr, i36, i11, zzaikVar);
                                                zzalgVar2.zza((zzalg<T>) t10, i16, i37, zza6);
                                                i58 = zza7;
                                                i20 = i37;
                                                i34 = i36;
                                                i16 = i16;
                                                zzalgVar2 = zzalgVar2;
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
                                            zzalgVar2 = this;
                                            i36 = i32;
                                            i37 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 2) {
                                                zza3 = zzail.zza(bArr2, i36, zzaikVar2);
                                                unsafe11.putObject(t10, j10, zzaikVar2.zzc);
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
                                            zzalgVar2 = this;
                                            i36 = i32;
                                            i37 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                zza3 = zzail.zzc(bArr2, i36, zzaikVar2);
                                                int i77 = zzaikVar2.zza;
                                                zzakd zzd2 = zzalgVar2.zzd(i37);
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
                                            zzalgVar2 = this;
                                            i36 = i32;
                                            i37 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                zza3 = zzail.zzc(bArr2, i36, zzaikVar2);
                                                unsafe11.putObject(t10, j10, Integer.valueOf(zzajb.zze(zzaikVar2.zza)));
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
                                            zzalgVar2 = this;
                                            i36 = i32;
                                            i37 = i59;
                                            i16 = i65;
                                            i17 = i73;
                                            if (i66 == 0) {
                                                int zzd3 = zzail.zzd(bArr2, i36, zzaikVar2);
                                                unsafe11.putObject(t10, j10, Long.valueOf(zzajb.zza(zzaikVar2.zzb)));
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
                                                zzalgVar2 = this;
                                                i16 = i65;
                                                Object zza8 = zzalgVar2.zza((zzalg<T>) t10, i16, i59);
                                                i58 = zzail.zza(zza8, zzalgVar2.zze(i59), bArr, i32, i11, (i73 & (-8)) | 4, zzaikVar);
                                                zzalgVar2.zza((zzalg<T>) t10, i16, i59, zza8);
                                                i20 = i59;
                                                i34 = i32;
                                                i17 = i73;
                                                if (i58 != i34) {
                                                }
                                            }
                                            break;
                                        default:
                                            zzalgVar2 = this;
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
                                    Object zzf = zzalgVar3.zzf(i59);
                                    zzaikVar4 = zzaikVar10;
                                    t10 = t7;
                                    Object object = unsafe12.getObject(t10, j10);
                                    if (zzalgVar3.zzr.zzf(object)) {
                                        Object zzb2 = zzalgVar3.zzr.zzb(zzf);
                                        zzalgVar3.zzr.zza(zzb2, object);
                                        unsafe12.putObject(t10, j10, zzb2);
                                        object = zzb2;
                                    }
                                    zzakx<?, ?> zza9 = zzalgVar3.zzr.zza(zzf);
                                    Map<?, ?> zze = zzalgVar3.zzr.zze(object);
                                    int zzc2 = zzail.zzc(bArr2, i32, zzaikVar4);
                                    int i78 = zzaikVar4.zza;
                                    if (i78 >= 0 && i78 <= i11 - zzc2) {
                                        int i79 = zzc2 + i78;
                                        Object obj2 = zza9.zzb;
                                        Object obj3 = zza9.zzd;
                                        Object obj4 = obj2;
                                        while (zzc2 < i79) {
                                            int i80 = zzc2 + 1;
                                            byte b10 = bArr2[zzc2];
                                            if (b10 < 0) {
                                                i80 = zzail.zza(b10, bArr2, i80, zzaikVar4);
                                                b10 = zzaikVar4.zza;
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
                                                    zzc2 = zza(bArr, i80, i11, zza9.zza, (Class<?>) null, zzaikVar);
                                                    obj4 = zzaikVar4.zzc;
                                                    i79 = i38;
                                                    obj3 = obj5;
                                                    i73 = i39;
                                                    unsafe10 = unsafe3;
                                                }
                                            } else if (i81 == 2) {
                                                if (i82 == zza9.zzc.zza()) {
                                                    zzc2 = zza(bArr, i80, i11, zza9.zzc, zza9.zzd.getClass(), zzaikVar);
                                                    obj3 = zzaikVar4.zzc;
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
                                                zzc2 = zzail.zza(b10, bArr2, i80, i11, zzaikVar4);
                                                i79 = i38;
                                                obj4 = obj;
                                                i73 = i39;
                                                unsafe10 = unsafe3;
                                            }
                                            obj3 = obj5;
                                            zzc2 = zzail.zza(b10, bArr2, i80, i11, zzaikVar4);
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
                                                zzalgVar2 = this;
                                                i15 = i12;
                                                i21 = i83;
                                                zzaikVar2 = zzaikVar4;
                                                i20 = i59;
                                                i16 = i65;
                                                i17 = i33;
                                            } else {
                                                i57 = i12;
                                                i58 = i83;
                                                zzaikVar9 = zzaikVar4;
                                                i56 = i11;
                                                i62 = i65;
                                                i61 = i18;
                                                i60 = i33;
                                                i63 = i19;
                                                unsafe8 = unsafe;
                                                zzalgVar3 = this;
                                            }
                                        } else {
                                            throw zzakf.zzg();
                                        }
                                    }
                                } else {
                                    i33 = i73;
                                    zzaikVar4 = zzaikVar10;
                                    unsafe = unsafe10;
                                    t10 = t7;
                                    zzalgVar2 = this;
                                    i15 = i12;
                                    i21 = i32;
                                    zzaikVar2 = zzaikVar4;
                                    i20 = i59;
                                    i16 = i65;
                                    i17 = i33;
                                }
                            } else {
                                long j12 = i68;
                                Unsafe unsafe13 = zzb;
                                zzakc zzakcVar4 = (zzakc) unsafe13.getObject(t10, j10);
                                if (zzakcVar4.zzc()) {
                                    unsafe4 = unsafe9;
                                    zzakcVar = zzakcVar4;
                                } else {
                                    unsafe4 = unsafe9;
                                    zzakcVar = zzakcVar4.zza(zzakcVar4.size() << 1);
                                    unsafe13.putObject(t10, j10, zzakcVar);
                                }
                                switch (i69) {
                                    case 18:
                                    case 35:
                                        i40 = i12;
                                        i59 = i67;
                                        zzaikVar5 = zzaikVar10;
                                        i41 = i70;
                                        i42 = i72;
                                        unsafe5 = unsafe4;
                                        i43 = i11;
                                        if (i66 == 2) {
                                            zzaji zzajiVar = (zzaji) zzakcVar;
                                            i44 = zzail.zzc(bArr2, i41, zzaikVar5);
                                            int i84 = zzaikVar5.zza;
                                            int i85 = i44 + i84;
                                            if (i85 <= bArr2.length) {
                                                zzajiVar.zzc((i84 / 8) + zzajiVar.size());
                                                while (i44 < i85) {
                                                    zzajiVar.zza(zzail.zza(bArr2, i44));
                                                    i44 += 8;
                                                }
                                                if (i44 != i85) {
                                                    throw zzakf.zzj();
                                                }
                                            } else {
                                                throw zzakf.zzj();
                                            }
                                        } else {
                                            if (i66 == 1) {
                                                zzaji zzajiVar2 = (zzaji) zzakcVar;
                                                zzajiVar2.zza(zzail.zza(bArr2, i41));
                                                i44 = i41 + 8;
                                                while (i44 < i43) {
                                                    int zzc3 = zzail.zzc(bArr2, i44, zzaikVar5);
                                                    if (i42 == zzaikVar5.zza) {
                                                        zzajiVar2.zza(zzail.zza(bArr2, zzc3));
                                                        i44 = zzc3 + 8;
                                                    }
                                                }
                                            }
                                            i45 = i41;
                                            if (i45 == i41) {
                                                i21 = i45;
                                                zzalgVar2 = zzalgVar3;
                                                i15 = i40;
                                                i20 = i59;
                                                unsafe = unsafe5;
                                                i17 = i42;
                                                zzaikVar2 = zzaikVar5;
                                                i16 = i65;
                                                t10 = t7;
                                                break;
                                            } else {
                                                i58 = i45;
                                                i57 = i40;
                                                unsafe8 = unsafe5;
                                                i60 = i42;
                                                i56 = i43;
                                                zzaikVar9 = zzaikVar5;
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
                                        zzaikVar5 = zzaikVar10;
                                        i41 = i70;
                                        i42 = i72;
                                        unsafe5 = unsafe4;
                                        i43 = i11;
                                        if (i66 == 2) {
                                            zzajx zzajxVar = (zzajx) zzakcVar;
                                            i44 = zzail.zzc(bArr2, i41, zzaikVar5);
                                            int i86 = zzaikVar5.zza;
                                            int i87 = i44 + i86;
                                            if (i87 <= bArr2.length) {
                                                zzajxVar.zzc((i86 / 4) + zzajxVar.size());
                                                while (i44 < i87) {
                                                    zzajxVar.zza(zzail.zzb(bArr2, i44));
                                                    i44 += 4;
                                                }
                                                if (i44 != i87) {
                                                    throw zzakf.zzj();
                                                }
                                            } else {
                                                throw zzakf.zzj();
                                            }
                                        } else {
                                            if (i66 == 5) {
                                                zzajx zzajxVar2 = (zzajx) zzakcVar;
                                                zzajxVar2.zza(zzail.zzb(bArr2, i41));
                                                i44 = i41 + 4;
                                                while (i44 < i43) {
                                                    int zzc4 = zzail.zzc(bArr2, i44, zzaikVar5);
                                                    if (i42 == zzaikVar5.zza) {
                                                        zzajxVar2.zza(zzail.zzb(bArr2, zzc4));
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
                                        zzaikVar5 = zzaikVar10;
                                        i41 = i70;
                                        i42 = i72;
                                        unsafe5 = unsafe4;
                                        i43 = i11;
                                        if (i66 == 2) {
                                            zzakr zzakrVar = (zzakr) zzakcVar;
                                            i44 = zzail.zzc(bArr2, i41, zzaikVar5);
                                            int i88 = zzaikVar5.zza + i44;
                                            while (i44 < i88) {
                                                i44 = zzail.zzd(bArr2, i44, zzaikVar5);
                                                zzakrVar.zza(zzaikVar5.zzb);
                                            }
                                            if (i44 != i88) {
                                                throw zzakf.zzj();
                                            }
                                        } else {
                                            if (i66 == 0) {
                                                zzakr zzakrVar2 = (zzakr) zzakcVar;
                                                i44 = zzail.zzd(bArr2, i41, zzaikVar5);
                                                zzakrVar2.zza(zzaikVar5.zzb);
                                                while (i44 < i43) {
                                                    int zzc5 = zzail.zzc(bArr2, i44, zzaikVar5);
                                                    if (i42 == zzaikVar5.zza) {
                                                        i44 = zzail.zzd(bArr2, zzc5, zzaikVar5);
                                                        zzakrVar2.zza(zzaikVar5.zzb);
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
                                        zzaikVar5 = zzaikVar10;
                                        i46 = i70;
                                        i42 = i72;
                                        unsafe6 = unsafe4;
                                        i43 = i11;
                                        i47 = i12;
                                        if (i66 == 2) {
                                            i45 = zzail.zza(bArr2, i46, (zzakc<?>) zzakcVar, zzaikVar5);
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
                                                i44 = zzail.zza(i42, bArr, i41, i11, (zzakc<?>) zzakcVar, zzaikVar);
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
                                        zzaikVar5 = zzaikVar10;
                                        i46 = i70;
                                        i42 = i72;
                                        unsafe6 = unsafe4;
                                        i43 = i11;
                                        i47 = i12;
                                        if (i66 == 2) {
                                            zzakr zzakrVar3 = (zzakr) zzakcVar;
                                            i45 = zzail.zzc(bArr2, i46, zzaikVar5);
                                            int i89 = zzaikVar5.zza;
                                            int i90 = i45 + i89;
                                            if (i90 <= bArr2.length) {
                                                zzakrVar3.zzc((i89 / 8) + zzakrVar3.size());
                                                while (i45 < i90) {
                                                    zzakrVar3.zza(zzail.zzd(bArr2, i45));
                                                    i45 += 8;
                                                }
                                                if (i45 != i90) {
                                                    throw zzakf.zzj();
                                                }
                                                i41 = i46;
                                                i40 = i47;
                                                unsafe5 = unsafe6;
                                                if (i45 == i41) {
                                                }
                                            } else {
                                                throw zzakf.zzj();
                                            }
                                        } else {
                                            if (i66 == 1) {
                                                zzakr zzakrVar4 = (zzakr) zzakcVar;
                                                zzakrVar4.zza(zzail.zzd(bArr2, i46));
                                                i48 = i46 + 8;
                                                while (i48 < i43) {
                                                    int zzc6 = zzail.zzc(bArr2, i48, zzaikVar5);
                                                    if (i42 == zzaikVar5.zza) {
                                                        zzakrVar4.zza(zzail.zzd(bArr2, zzc6));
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
                                        zzaikVar5 = zzaikVar10;
                                        i46 = i70;
                                        i42 = i72;
                                        unsafe6 = unsafe4;
                                        i43 = i11;
                                        i47 = i12;
                                        if (i66 == 2) {
                                            zzajz zzajzVar = (zzajz) zzakcVar;
                                            i45 = zzail.zzc(bArr2, i46, zzaikVar5);
                                            int i91 = zzaikVar5.zza;
                                            int i92 = i45 + i91;
                                            if (i92 <= bArr2.length) {
                                                zzajzVar.zzd((i91 / 4) + zzajzVar.size());
                                                while (i45 < i92) {
                                                    zzajzVar.zzc(zzail.zzc(bArr2, i45));
                                                    i45 += 4;
                                                }
                                                if (i45 != i92) {
                                                    throw zzakf.zzj();
                                                }
                                                i41 = i46;
                                                i40 = i47;
                                                unsafe5 = unsafe6;
                                                if (i45 == i41) {
                                                }
                                            } else {
                                                throw zzakf.zzj();
                                            }
                                        } else {
                                            if (i66 == 5) {
                                                zzajz zzajzVar2 = (zzajz) zzakcVar;
                                                zzajzVar2.zzc(zzail.zzc(bArr2, i46));
                                                i48 = i46 + 4;
                                                while (i48 < i43) {
                                                    int zzc7 = zzail.zzc(bArr2, i48, zzaikVar5);
                                                    if (i42 == zzaikVar5.zza) {
                                                        zzajzVar2.zzc(zzail.zzc(bArr2, zzc7));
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
                                        zzaikVar5 = zzaikVar10;
                                        i46 = i70;
                                        i42 = i72;
                                        unsafe6 = unsafe4;
                                        i43 = i11;
                                        i47 = i12;
                                        if (i66 == 2) {
                                            zzain zzainVar = (zzain) zzakcVar;
                                            i45 = zzail.zzc(bArr2, i46, zzaikVar5);
                                            int i93 = zzaikVar5.zza + i45;
                                            while (i45 < i93) {
                                                i45 = zzail.zzd(bArr2, i45, zzaikVar5);
                                                zzainVar.zza(zzaikVar5.zzb != 0);
                                            }
                                            if (i45 != i93) {
                                                throw zzakf.zzj();
                                            }
                                        } else {
                                            if (i66 == 0) {
                                                zzain zzainVar2 = (zzain) zzakcVar;
                                                i45 = zzail.zzd(bArr2, i46, zzaikVar5);
                                                zzainVar2.zza(zzaikVar5.zzb != 0);
                                                while (i45 < i43) {
                                                    int zzc8 = zzail.zzc(bArr2, i45, zzaikVar5);
                                                    if (i42 == zzaikVar5.zza) {
                                                        i45 = zzail.zzd(bArr2, zzc8, zzaikVar5);
                                                        zzainVar2.zza(zzaikVar5.zzb != 0);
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
                                        zzaikVar5 = zzaikVar10;
                                        i46 = i70;
                                        i42 = i72;
                                        unsafe6 = unsafe4;
                                        i43 = i11;
                                        i47 = i12;
                                        if (i66 == 2) {
                                            if ((j12 & 536870912) == 0) {
                                                i45 = zzail.zzc(bArr2, i46, zzaikVar5);
                                                int i94 = zzaikVar5.zza;
                                                if (i94 < 0) {
                                                    throw zzakf.zzf();
                                                }
                                                if (i94 == 0) {
                                                    zzakcVar.add("");
                                                } else {
                                                    zzakcVar.add(new String(bArr2, i45, i94, zzakb.zza));
                                                    i45 += i94;
                                                }
                                                while (i45 < i43) {
                                                    int zzc9 = zzail.zzc(bArr2, i45, zzaikVar5);
                                                    if (i42 == zzaikVar5.zza) {
                                                        i45 = zzail.zzc(bArr2, zzc9, zzaikVar5);
                                                        int i95 = zzaikVar5.zza;
                                                        if (i95 < 0) {
                                                            throw zzakf.zzf();
                                                        }
                                                        if (i95 == 0) {
                                                            zzakcVar.add("");
                                                        } else {
                                                            zzakcVar.add(new String(bArr2, i45, i95, zzakb.zza));
                                                            i45 += i95;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i45 = zzail.zzc(bArr2, i46, zzaikVar5);
                                                int i96 = zzaikVar5.zza;
                                                if (i96 < 0) {
                                                    throw zzakf.zzf();
                                                }
                                                if (i96 == 0) {
                                                    zzakcVar.add("");
                                                } else {
                                                    int i97 = i45 + i96;
                                                    if (zzamt.zzc(bArr2, i45, i97)) {
                                                        zzakcVar.add(new String(bArr2, i45, i96, zzakb.zza));
                                                        i45 = i97;
                                                    } else {
                                                        throw zzakf.zzd();
                                                    }
                                                }
                                                while (i45 < i43) {
                                                    int zzc10 = zzail.zzc(bArr2, i45, zzaikVar5);
                                                    if (i42 == zzaikVar5.zza) {
                                                        i45 = zzail.zzc(bArr2, zzc10, zzaikVar5);
                                                        int i98 = zzaikVar5.zza;
                                                        if (i98 < 0) {
                                                            throw zzakf.zzf();
                                                        }
                                                        if (i98 == 0) {
                                                            zzakcVar.add("");
                                                        } else {
                                                            int i99 = i45 + i98;
                                                            if (zzamt.zzc(bArr2, i45, i99)) {
                                                                zzakcVar.add(new String(bArr2, i45, i98, zzakb.zza));
                                                                i45 = i99;
                                                            } else {
                                                                throw zzakf.zzd();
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
                                        zzaikVar6 = zzaikVar10;
                                        i51 = i70;
                                        i52 = i72;
                                        unsafe7 = unsafe4;
                                        if (i66 == 2) {
                                            zzaikVar5 = zzaikVar6;
                                            int zzb3 = zzail.zzb(zzalgVar3.zze(i50), i52, bArr, i51, i11, zzakcVar, zzaikVar);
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
                                        zzaikVar5 = zzaikVar6;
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
                                        zzakc zzakcVar5 = zzakcVar;
                                        i50 = i67;
                                        zzaikVar6 = zzaikVar10;
                                        i51 = i70;
                                        i52 = i72;
                                        unsafe7 = unsafe4;
                                        if (i66 == 2) {
                                            int zzc11 = zzail.zzc(bArr2, i51, zzaikVar6);
                                            int i100 = zzaikVar6.zza;
                                            if (i100 >= 0) {
                                                if (i100 > bArr2.length - zzc11) {
                                                    throw zzakf.zzj();
                                                }
                                                if (i100 == 0) {
                                                    zzakcVar2 = zzakcVar5;
                                                    zzakcVar2.add(zzaip.zza);
                                                } else {
                                                    zzakcVar2 = zzakcVar5;
                                                    zzakcVar2.add(zzaip.zza(bArr2, zzc11, i100));
                                                    zzc11 += i100;
                                                }
                                                while (zzc11 < i49) {
                                                    int zzc12 = zzail.zzc(bArr2, zzc11, zzaikVar6);
                                                    if (i52 == zzaikVar6.zza) {
                                                        zzc11 = zzail.zzc(bArr2, zzc12, zzaikVar6);
                                                        int i101 = zzaikVar6.zza;
                                                        if (i101 >= 0) {
                                                            if (i101 > bArr2.length - zzc11) {
                                                                throw zzakf.zzj();
                                                            }
                                                            if (i101 == 0) {
                                                                zzakcVar2.add(zzaip.zza);
                                                            } else {
                                                                zzakcVar2.add(zzaip.zza(bArr2, zzc11, i101));
                                                                zzc11 += i101;
                                                            }
                                                        } else {
                                                            throw zzakf.zzf();
                                                        }
                                                    } else {
                                                        i45 = zzc11;
                                                        zzaikVar5 = zzaikVar6;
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
                                                zzaikVar5 = zzaikVar6;
                                                i42 = i52;
                                                i43 = i49;
                                                unsafe5 = unsafe7;
                                                i41 = i51;
                                                i59 = i50;
                                                if (i45 == i41) {
                                                }
                                            } else {
                                                throw zzakf.zzf();
                                            }
                                        }
                                        zzaikVar5 = zzaikVar6;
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
                                        zzaikVar7 = zzaikVar10;
                                        i54 = i70;
                                        i55 = i72;
                                        if (i66 == 2) {
                                            i40 = i12;
                                            zzaikVar8 = zzaikVar7;
                                            zza4 = zzail.zza(bArr2, i54, (zzakc<?>) zzakcVar, zzaikVar7);
                                            i50 = i53;
                                            i49 = i11;
                                            i51 = i54;
                                            zzakcVar3 = zzakcVar;
                                            unsafe7 = unsafe4;
                                        } else {
                                            if (i66 == 0) {
                                                zzaikVar8 = zzaikVar7;
                                                i50 = i53;
                                                i49 = i11;
                                                i51 = i54;
                                                i40 = i12;
                                                zzakcVar3 = zzakcVar;
                                                unsafe7 = unsafe4;
                                                zza4 = zzail.zza(i55, bArr, i54, i11, (zzakc<?>) zzakcVar, zzaikVar);
                                            }
                                            i40 = i12;
                                            zzaikVar5 = zzaikVar7;
                                            i59 = i53;
                                            i41 = i54;
                                            i42 = i55;
                                            unsafe5 = unsafe4;
                                            i43 = i11;
                                            i45 = i41;
                                            if (i45 == i41) {
                                            }
                                        }
                                        zzalx.zza(t7, i65, zzakcVar3, zzalgVar3.zzd(i50), null, zzalgVar3.zzp);
                                        zzaikVar5 = zzaikVar8;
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
                                        zzaikVar7 = zzaikVar10;
                                        i54 = i70;
                                        i55 = i72;
                                        if (i66 == 2) {
                                            zzajz zzajzVar3 = (zzajz) zzakcVar;
                                            i45 = zzail.zzc(bArr2, i54, zzaikVar7);
                                            int i102 = zzaikVar7.zza + i45;
                                            while (i45 < i102) {
                                                i45 = zzail.zzc(bArr2, i45, zzaikVar7);
                                                zzajzVar3.zzc(zzajb.zze(zzaikVar7.zza));
                                            }
                                            if (i45 != i102) {
                                                throw zzakf.zzj();
                                            }
                                        } else {
                                            if (i66 == 0) {
                                                zzajz zzajzVar4 = (zzajz) zzakcVar;
                                                i45 = zzail.zzc(bArr2, i54, zzaikVar7);
                                                zzajzVar4.zzc(zzajb.zze(zzaikVar7.zza));
                                                while (i45 < i11) {
                                                    int zzc13 = zzail.zzc(bArr2, i45, zzaikVar7);
                                                    if (i55 == zzaikVar7.zza) {
                                                        i45 = zzail.zzc(bArr2, zzc13, zzaikVar7);
                                                        zzajzVar4.zzc(zzajb.zze(zzaikVar7.zza));
                                                    }
                                                }
                                            }
                                            i40 = i12;
                                            zzaikVar5 = zzaikVar7;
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
                                        zzaikVar5 = zzaikVar7;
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
                                        zzaikVar7 = zzaikVar10;
                                        i54 = i70;
                                        if (i66 == 2) {
                                            zzakr zzakrVar5 = (zzakr) zzakcVar;
                                            i45 = zzail.zzc(bArr2, i54, zzaikVar7);
                                            int i103 = zzaikVar7.zza + i45;
                                            while (i45 < i103) {
                                                i45 = zzail.zzd(bArr2, i45, zzaikVar7);
                                                zzakrVar5.zza(zzajb.zza(zzaikVar7.zzb));
                                            }
                                            if (i45 != i103) {
                                                throw zzakf.zzj();
                                            }
                                            i40 = i12;
                                            zzaikVar5 = zzaikVar7;
                                            i59 = i53;
                                            i43 = i11;
                                            i41 = i54;
                                            i42 = i72;
                                            unsafe5 = unsafe4;
                                            if (i45 == i41) {
                                            }
                                        } else if (i66 == 0) {
                                            zzakr zzakrVar6 = (zzakr) zzakcVar;
                                            i45 = zzail.zzd(bArr2, i54, zzaikVar7);
                                            zzakrVar6.zza(zzajb.zza(zzaikVar7.zzb));
                                            while (true) {
                                                if (i45 < i11) {
                                                    int zzc14 = zzail.zzc(bArr2, i45, zzaikVar7);
                                                    i55 = i72;
                                                    if (i55 == zzaikVar7.zza) {
                                                        i45 = zzail.zzd(bArr2, zzc14, zzaikVar7);
                                                        zzakrVar6.zza(zzajb.zza(zzaikVar7.zzb));
                                                        i72 = i55;
                                                    }
                                                } else {
                                                    i55 = i72;
                                                }
                                            }
                                            i40 = i12;
                                            zzaikVar5 = zzaikVar7;
                                            i59 = i53;
                                            i41 = i54;
                                            i42 = i55;
                                            unsafe5 = unsafe4;
                                            i43 = i11;
                                            if (i45 == i41) {
                                            }
                                        } else {
                                            i40 = i12;
                                            zzaikVar5 = zzaikVar7;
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
                                            zzaikVar7 = zzaikVar10;
                                            i45 = zzail.zza(zzalgVar3.zze(i67), i72, bArr, i54, i11, (zzakc<?>) zzakcVar, zzaikVar);
                                            i40 = i12;
                                            zzaikVar5 = zzaikVar7;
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
                                        zzaikVar5 = zzaikVar10;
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
                            zzakc zzakcVar6 = (zzakc) unsafe9.getObject(t10, j10);
                            if (!zzakcVar6.zzc()) {
                                int size = zzakcVar6.size();
                                zzakcVar6 = zzakcVar6.zza(size == 0 ? 10 : size << 1);
                                unsafe9.putObject(t10, j10, zzakcVar6);
                            }
                            i58 = zzail.zzb(zzalgVar3.zze(i67), i72, bArr, i70, i11, zzakcVar6, zzaikVar);
                            zzaikVar9 = zzaikVar10;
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
                            zzaikVar4 = zzaikVar10;
                            i33 = i72;
                            zzalgVar2 = this;
                            i15 = i12;
                            i21 = i32;
                            zzaikVar2 = zzaikVar4;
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
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 1) {
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    zzamp.zza(t10, j10, zzail.zza(bArr2, i23));
                                    i27 = i23 + 8;
                                    i30 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 1:
                                i24 = i11;
                                i57 = i12;
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 5) {
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    zzamp.zza((Object) t10, j10, zzail.zzb(bArr2, i23));
                                    i27 = i23 + 4;
                                    i30 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 2:
                            case 3:
                                i28 = i12;
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 0) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    int zzd4 = zzail.zzd(bArr2, i23, zzaikVar3);
                                    unsafe2.putLong(t7, j10, zzaikVar3.zzb);
                                    i29 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i11;
                                    i58 = zzd4;
                                    i57 = i28;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i61 = i29;
                                }
                            case 4:
                            case 11:
                                i24 = i11;
                                i28 = i12;
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 0) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    i27 = zzail.zzc(bArr2, i23, zzaikVar3);
                                    unsafe2.putInt(t10, j10, zzaikVar3.zza);
                                    i30 = i18 | i105;
                                    i57 = i28;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 5:
                            case 14:
                                i28 = i12;
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 1) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    unsafe2.putLong(t7, j10, zzail.zzd(bArr2, i23));
                                    i27 = i23 + 8;
                                    i30 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i11;
                                    i57 = i28;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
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
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 5) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    unsafe2.putInt(t10, j10, zzail.zzc(bArr2, i23));
                                    i27 = i23 + 4;
                                    i30 = i18 | i105;
                                    i57 = i28;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 7:
                                i24 = i11;
                                i28 = i12;
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 0) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    i27 = zzail.zzd(bArr2, i23, zzaikVar3);
                                    zzamp.zzc(t10, j10, zzaikVar3.zzb != 0);
                                    i30 = i18 | i105;
                                    i57 = i28;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 8:
                                i24 = i11;
                                i28 = i12;
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 2) {
                                    i57 = i28;
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    if (zzg(i68)) {
                                        i27 = zzail.zzb(bArr2, i23, zzaikVar3);
                                    } else {
                                        i27 = zzail.zzc(bArr2, i23, zzaikVar3);
                                        int i108 = zzaikVar3.zza;
                                        if (i108 < 0) {
                                            throw zzakf.zzf();
                                        }
                                        if (i108 == 0) {
                                            zzaikVar3.zzc = "";
                                        } else {
                                            zzaikVar3.zzc = new String(bArr2, i27, i108, zzakb.zza);
                                            i27 += i108;
                                        }
                                    }
                                    unsafe2.putObject(t10, j10, zzaikVar3.zzc);
                                    i30 = i18 | i105;
                                    i57 = i28;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 9:
                                i57 = i12;
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i31 = i71;
                                i23 = i70;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 2) {
                                    i25 = i31;
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    Object zza10 = zzalgVar3.zza((zzalg<T>) t10, i22);
                                    i25 = i31;
                                    i27 = zzail.zza(zza10, zzalgVar3.zze(i22), bArr, i23, i11, zzaikVar);
                                    zzalgVar3.zza((zzalg<T>) t10, i22, zza10);
                                    i30 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i11;
                                    i57 = i57;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 10:
                                i57 = i12;
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i31 = i71;
                                i23 = i70;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 2) {
                                    i25 = i31;
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    i27 = zzail.zza(bArr2, i23, zzaikVar3);
                                    unsafe2.putObject(t10, j10, zzaikVar3.zzc);
                                    i30 = i18 | i105;
                                    i60 = i31;
                                    unsafe8 = unsafe2;
                                    i56 = i11;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
                                    i62 = i26;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 12:
                                i57 = i12;
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 0) {
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    int zzc15 = zzail.zzc(bArr2, i23, zzaikVar3);
                                    int i109 = zzaikVar3.zza;
                                    zzakd zzd5 = zzalgVar3.zzd(i22);
                                    if (((i68 & Integer.MIN_VALUE) != 0) && zzd5 != null && !zzd5.zza(i109)) {
                                        zzc(t7).zza(i25, Long.valueOf(i109));
                                        i60 = i25;
                                        unsafe8 = unsafe2;
                                        i56 = i11;
                                        i59 = i22;
                                        zzaikVar9 = zzaikVar3;
                                        i62 = i26;
                                        i61 = i18;
                                        i63 = i19;
                                    } else {
                                        unsafe2.putInt(t10, j10, i109);
                                        i60 = i25;
                                        unsafe8 = unsafe2;
                                        i56 = i11;
                                        i59 = i22;
                                        zzaikVar9 = zzaikVar3;
                                        i62 = i26;
                                        i63 = i19;
                                        i61 = i18 | i105;
                                    }
                                    i58 = zzc15;
                                }
                            case 15:
                                i24 = i11;
                                i57 = i12;
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                if (i66 != 0) {
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    i27 = zzail.zzc(bArr2, i23, zzaikVar3);
                                    unsafe2.putInt(t10, j10, zzajb.zze(zzaikVar3.zza));
                                    i30 = i18 | i105;
                                    unsafe8 = unsafe2;
                                    i56 = i24;
                                    i59 = i22;
                                    zzaikVar9 = zzaikVar3;
                                    i62 = i26;
                                    i60 = i25;
                                    i63 = i19;
                                    i58 = i27;
                                    i61 = i30;
                                }
                            case 16:
                                if (i66 != 0) {
                                    zzaikVar3 = zzaikVar9;
                                    unsafe2 = unsafe8;
                                    i22 = i67;
                                    i26 = i65;
                                    i23 = i70;
                                    i57 = i12;
                                    i25 = i71;
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    int zzd6 = zzail.zzd(bArr2, i70, zzaikVar9);
                                    unsafe8.putLong(t7, j10, zzajb.zza(zzaikVar9.zzb));
                                    i29 = i18 | i105;
                                    unsafe8 = unsafe8;
                                    i56 = i11;
                                    i57 = i12;
                                    i59 = i67;
                                    zzaikVar9 = zzaikVar9;
                                    i62 = i65;
                                    i60 = i71;
                                    i63 = i19;
                                    i58 = zzd6;
                                    i61 = i29;
                                }
                            case 17:
                                if (i66 != 3) {
                                    i57 = i12;
                                    zzaikVar3 = zzaikVar9;
                                    i22 = i67;
                                    i23 = i70;
                                    i25 = i71;
                                    i26 = i65;
                                    unsafe2 = unsafe8;
                                    i15 = i57;
                                    zzalgVar2 = zzalgVar3;
                                    unsafe = unsafe2;
                                    i21 = i23;
                                    i20 = i22;
                                    zzaikVar2 = zzaikVar3;
                                    i16 = i26;
                                    i17 = i25;
                                    break;
                                } else {
                                    Object zza11 = zzalgVar3.zza((zzalg<T>) t10, i67);
                                    i58 = zzail.zza(zza11, zzalgVar3.zze(i67), bArr, i70, i11, (i65 << 3) | 4, zzaikVar);
                                    zzalgVar3.zza((zzalg<T>) t10, i67, zza11);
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
                                zzaikVar3 = zzaikVar9;
                                i22 = i67;
                                i23 = i70;
                                i25 = i71;
                                i26 = i65;
                                unsafe2 = unsafe8;
                                i15 = i57;
                                zzalgVar2 = zzalgVar3;
                                unsafe = unsafe2;
                                i21 = i23;
                                i20 = i22;
                                zzaikVar2 = zzaikVar3;
                                i16 = i26;
                                i17 = i25;
                                break;
                        }
                    }
                } else {
                    unsafe = unsafe8;
                    i15 = i57;
                    zzalgVar2 = zzalgVar3;
                    i16 = i65;
                    i17 = i14;
                    i18 = i61;
                    i19 = i63;
                    i20 = 0;
                    zzaikVar2 = zzaikVar9;
                    i21 = i64;
                }
                if (i17 != i15 || i15 == 0) {
                    if (zzalgVar2.zzh && zzaikVar2.zzd != zzajk.zza) {
                        int i110 = i17;
                        i58 = zzail.zza(i17, bArr, i21, i11, t7, zzalgVar2.zzg, zzalgVar2.zzp, zzaikVar);
                        bArr2 = bArr;
                        i62 = i16;
                        zzaikVar9 = zzaikVar2;
                        i59 = i20;
                        i60 = i110;
                        i61 = i18;
                        i63 = i19;
                        i56 = i11;
                        zzalgVar3 = zzalgVar2;
                        i57 = i15;
                    } else {
                        int i111 = i17;
                        int i112 = i16;
                        zzalg<T> zzalgVar4 = zzalgVar2;
                        i58 = zzail.zza(i111, bArr, i21, i11, zzc(t7), zzaikVar);
                        bArr2 = bArr;
                        i56 = i11;
                        zzaikVar9 = zzaikVar2;
                        i57 = i15;
                        i62 = i112;
                        zzalgVar3 = zzalgVar4;
                        i59 = i20;
                        i60 = i111;
                        i61 = i18;
                        i63 = i19;
                    }
                    unsafe8 = unsafe;
                } else {
                    i58 = i21;
                    i13 = i15;
                    zzalgVar = zzalgVar2;
                    i60 = i17;
                    i61 = i18;
                    i63 = i19;
                }
            } else {
                unsafe = unsafe8;
                i13 = i57;
                zzalgVar = zzalgVar3;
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
    public static <T> zzalg<T> zza(Class<T> cls, zzala zzalaVar, zzalk zzalkVar, zzakm zzakmVar, zzamo<?, ?> zzamoVar, zzajm<?> zzajmVar, zzakz zzakzVar) {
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
        zzalt zzaltVar;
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
        if (zzalaVar instanceof zzalt) {
            zzalt zzaltVar2 = (zzalt) zzalaVar;
            String zzd = zzaltVar2.zzd();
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
            Object[] zze = zzaltVar2.zze();
            Class<?> cls2 = zzaltVar2.zza().getClass();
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
                        if (i88 == 12 && (zzaltVar2.zzb().equals(zzalo.PROTO2) || (charAt24 & 2048) != 0)) {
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
                            zzaltVar = zzaltVar2;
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
                    zzaltVar = zzaltVar2;
                    i29 = (int) unsafe.objectFieldOffset(zza4);
                    i30 = i89;
                } else {
                    int i93 = i15 + 1;
                    Field zza5 = zza(cls2, (String) zze[i15]);
                    if (i82 == 9 || i82 == 17) {
                        zzaltVar = zzaltVar2;
                        objArr[((i72 / 3) << 1) + 1] = zza5.getType();
                    } else {
                        if (i82 == 27 || i82 == 49) {
                            zzaltVar = zzaltVar2;
                            i33 = i93 + 1;
                            objArr[((i72 / 3) << 1) + 1] = zze[i93];
                        } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                            zzaltVar = zzaltVar2;
                            if (zzaltVar2.zzb() == zzalo.PROTO2 || (charAt24 & 2048) != 0) {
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
                                zzaltVar = zzaltVar2;
                                i27 = i97;
                                i70 = i94;
                            } else {
                                i70 = i94;
                                zzaltVar = zzaltVar2;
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
                            zzaltVar = zzaltVar2;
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
                zzaltVar2 = zzaltVar;
                length = i25;
                zzd = str;
                i14 = i84;
                i15 = i28;
                c10 = 55296;
            }
            return new zzalg<>(iArr3, objArr, i14, i13, zzaltVar2.zza(), false, iArr, i12, i69, zzalkVar, zzakmVar, zzamoVar, zzajmVar, zzakzVar);
        }
        throw new NoSuchMethodError();
    }

    private final <UT, UB> UB zza(Object obj, int i10, UB ub2, zzamo<UT, UB> zzamoVar, Object obj2) {
        zzakd zzd;
        int i11 = this.zzc[i10];
        Object zze = zzamp.zze(obj, zzc(i10) & 1048575);
        return (zze == null || (zzd = zzd(i10)) == null) ? ub2 : (UB) zza(i10, i11, this.zzr.zze(zze), zzd, (zzakd) ub2, (zzamo<UT, zzakd>) zzamoVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i10, int i11, Map<K, V> map, zzakd zzakdVar, UB ub2, zzamo<UT, UB> zzamoVar, Object obj) {
        zzakx<?, ?> zza2 = this.zzr.zza(zzf(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzakdVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = zzamoVar.zzc(obj);
                }
                zzaiu zzc = zzaip.zzc(zzaku.zza(zza2, next.getKey(), next.getValue()));
                try {
                    zzaku.zza(zzc.zzb(), zza2, next.getKey(), next.getValue());
                    zzamoVar.zza((zzamo<UT, UB>) ub2, i11, zzc.zza());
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
        zzalv zze = zze(i10);
        long zzc = zzc(i10) & 1048575;
        if (!zzc((zzalg<T>) t7, i10)) {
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
        zzalv zze = zze(i11);
        if (!zzc((zzalg<T>) t7, i10, i11)) {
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalv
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalv
    public final void zza(T t7, T t10) {
        zzf(t7);
        t10.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzc = zzc(i10);
            long j10 = 1048575 & zzc;
            int i11 = this.zzc[i10];
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza(t7, j10, zzamp.zza(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzb(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzd(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzd(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzc(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzd(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzc(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zzc(t7, j10, zzamp.zzh(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza(t7, j10, zzamp.zze(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zza(t7, t10, i10);
                    break;
                case 10:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza(t7, j10, zzamp.zze(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzc(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzc(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzc(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzd(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzc(t10, j10));
                        zzb((zzalg<T>) t7, i10);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzc((zzalg<T>) t10, i10)) {
                        zzamp.zza((Object) t7, j10, zzamp.zzd(t10, j10));
                        zzb((zzalg<T>) t7, i10);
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
                    zzalx.zza(this.zzr, t7, t10, j10);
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
                    if (zzc((zzalg<T>) t10, i11, i10)) {
                        zzamp.zza(t7, j10, zzamp.zze(t10, j10));
                        zzb((zzalg<T>) t7, i11, i10);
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
                    if (zzc((zzalg<T>) t10, i11, i10)) {
                        zzamp.zza(t7, j10, zzamp.zze(t10, j10));
                        zzb((zzalg<T>) t7, i11, i10);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t7, t10, i10);
                    break;
            }
        }
        zzalx.zza(this.zzp, t7, t10);
        if (this.zzh) {
            zzalx.zza(this.zzq, t7, t10);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x00c0. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:219:0x065f A[LOOP:3: B:217:0x065b->B:219:0x065f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0629 A[Catch: all -> 0x0299, TryCatch #6 {all -> 0x0299, blocks: (B:201:0x05fa, B:35:0x0624, B:37:0x0629, B:38:0x062e, B:29:0x00ce, B:52:0x00e0, B:54:0x00f2, B:56:0x0104, B:58:0x0115, B:60:0x0126, B:62:0x0130, B:65:0x0137, B:66:0x013d, B:68:0x014a, B:70:0x015b, B:72:0x0168, B:74:0x0179, B:76:0x0184, B:78:0x0195, B:80:0x01a6, B:82:0x01b7, B:84:0x01c8, B:86:0x01d9, B:88:0x01ea, B:90:0x01fb, B:92:0x020d, B:94:0x021d, B:95:0x023e, B:96:0x0227, B:98:0x022f, B:100:0x024f, B:102:0x0261, B:104:0x026f, B:106:0x027d, B:108:0x028b), top: B:200:0x05fa }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0634 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.android.gms.internal.firebase-auth-api.zzals] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t7, zzals zzalsVar, zzajk zzajkVar) {
        zzamo zzamoVar;
        T t10;
        int i10;
        zzamo zzamoVar2;
        T t11;
        zzajm<?> zzajmVar;
        zzajk zzajkVar2;
        Object obj;
        Object obj2;
        T t12 = t7;
        zzajk zzajkVar3 = zzajkVar;
        zzajkVar.getClass();
        zzf(t7);
        zzamo zzamoVar3 = this.zzp;
        zzajm<?> zzajmVar2 = this.zzq;
        Object obj3 = null;
        zzajr<?> zzajrVar = null;
        while (true) {
            try {
                int zzc = zzalsVar.zzc();
                int zza2 = zza(zzc);
                if (zza2 < 0) {
                    if (zzc == Integer.MAX_VALUE) {
                        for (int i11 = this.zzl; i11 < this.zzm; i11++) {
                            obj3 = zza((Object) t7, this.zzk[i11], (int) obj3, (zzamo<UT, int>) zzamoVar3, (Object) t7);
                        }
                        if (obj3 != null) {
                            zzamoVar3.zzb((Object) t12, (T) obj3);
                            return;
                        }
                        return;
                    }
                    try {
                        Object zza3 = !this.zzh ? null : zzajmVar2.zza(zzajkVar3, this.zzg, zzc);
                        if (zza3 != null) {
                            zzajr<?> zzb2 = zzajrVar == null ? zzajmVar2.zzb(t12) : zzajrVar;
                            zzamoVar2 = zzamoVar3;
                            t11 = t12;
                            try {
                                obj3 = zzajmVar2.zza(t7, zzalsVar, zza3, zzajkVar, zzb2, obj3, zzamoVar2);
                                zzajrVar = zzb2;
                            } catch (Throwable th2) {
                                th = th2;
                                t10 = t11;
                                zzamoVar = zzamoVar2;
                                while (i10 < this.zzm) {
                                }
                                if (obj3 != null) {
                                }
                                throw th;
                            }
                        } else {
                            zzamoVar2 = zzamoVar3;
                            t11 = t12;
                            zzamoVar2.zza((zzals) zzalsVar);
                            if (obj3 == null) {
                                obj3 = zzamoVar2.zzc(t11);
                            }
                            if (!zzamoVar2.zza((zzamo) obj3, (zzals) zzalsVar, 0)) {
                                int i12 = this.zzl;
                                while (i12 < this.zzm) {
                                    zzamo zzamoVar4 = zzamoVar2;
                                    obj3 = zza((Object) t7, this.zzk[i12], (int) obj3, (zzamo<UT, int>) zzamoVar4, (Object) t7);
                                    i12++;
                                    t11 = t11;
                                    zzamoVar2 = zzamoVar4;
                                }
                                Object obj4 = t11;
                                zzamo zzamoVar5 = zzamoVar2;
                                if (obj3 != null) {
                                    zzamoVar5.zzb(obj4, obj3);
                                    return;
                                }
                                return;
                            }
                        }
                        t12 = t11;
                        zzamoVar3 = zzamoVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        zzamoVar = zzamoVar3;
                        t10 = t12;
                    }
                } else {
                    zzamoVar = zzamoVar3;
                    t10 = t12;
                    try {
                        int zzc2 = zzc(zza2);
                        switch ((267386880 & zzc2) >>> 20) {
                            case 0:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza(t10, zzc2 & 1048575, zzalsVar.zza());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 1:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzb());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 2:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzl());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 3:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzo());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 4:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzg());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 5:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzk());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 6:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzf());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 7:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zzc(t10, zzc2 & 1048575, zzalsVar.zzs());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 8:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zza((Object) t10, zzc2, (zzals) zzalsVar);
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 9:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalc zzalcVar = (zzalc) zza((zzalg<T>) t10, zza2);
                                zzalsVar.zzb(zzalcVar, zze(zza2), zzajkVar2);
                                zza((zzalg<T>) t10, zza2, zzalcVar);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 10:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza(t10, zzc2 & 1048575, zzalsVar.zzp());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 11:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzj());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 12:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                int zze = zzalsVar.zze();
                                zzakd zzd = zzd(zza2);
                                if (zzd != null && !zzd.zza(zze)) {
                                    obj3 = zzalx.zza(t10, zzc, zze, obj2, zzamoVar);
                                    zzamoVar3 = zzamoVar;
                                    zzajmVar2 = zzajmVar;
                                    zzajkVar3 = zzajkVar2;
                                    t12 = t10;
                                    break;
                                }
                                zzamp.zza((Object) t10, zzc2 & 1048575, zze);
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 13:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzh());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 14:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzm());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 15:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzi());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 16:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzamp.zza((Object) t10, zzc2 & 1048575, zzalsVar.zzn());
                                zzb((zzalg<T>) t10, zza2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 17:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalc zzalcVar2 = (zzalc) zza((zzalg<T>) t10, zza2);
                                zzalsVar.zza(zzalcVar2, zze(zza2), zzajkVar2);
                                zza((zzalg<T>) t10, zza2, zzalcVar2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 18:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzc(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 19:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzg(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 20:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzi(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 21:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzq(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 22:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzh(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 23:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzf(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 24:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zze(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 25:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zza(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 26:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                if (zzg(zzc2)) {
                                    zzalsVar.zzo(this.zzo.zza(t10, zzc2 & 1048575));
                                } else {
                                    zzalsVar.zzn(this.zzo.zza(t10, zzc2 & 1048575));
                                }
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 27:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzb(this.zzo.zza(t10, zzc2 & 1048575), zze(zza2), zzajkVar2);
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 28:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzb(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 29:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzp(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 30:
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                List zza4 = this.zzo.zza(t10, zzc2 & 1048575);
                                zzalsVar.zzd(zza4);
                                obj3 = zzalx.zza(t7, zzc, zza4, zzd(zza2), obj3, zzamoVar);
                                zzamoVar3 = zzamoVar;
                                zzajmVar2 = zzajmVar;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                break;
                            case 31:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzj(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 32:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzk(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 33:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzl(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 34:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzm(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 35:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzc(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 36:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzg(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 37:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzi(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 38:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzq(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 39:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzh(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 40:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzf(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 41:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zze(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 42:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zza(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 43:
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzalsVar.zzp(this.zzo.zza(t10, zzc2 & 1048575));
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 44:
                                List zza5 = this.zzo.zza(t10, zzc2 & 1048575);
                                zzalsVar.zzd(zza5);
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                obj3 = zzalx.zza(t7, zzc, zza5, zzd(zza2), obj3, zzamoVar);
                                zzamoVar3 = zzamoVar;
                                zzajmVar2 = zzajmVar;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                break;
                            case 45:
                                zzalsVar.zzj(this.zzo.zza(t10, zzc2 & 1048575));
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 46:
                                zzalsVar.zzk(this.zzo.zza(t10, zzc2 & 1048575));
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 47:
                                zzalsVar.zzl(this.zzo.zza(t10, zzc2 & 1048575));
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 48:
                                zzalsVar.zzm(this.zzo.zza(t10, zzc2 & 1048575));
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 49:
                                zzalsVar.zza(this.zzo.zza(t10, zzc2 & 1048575), zze(zza2), zzajkVar3);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 50:
                                Object zzf = zzf(zza2);
                                long zzc3 = zzc(zza2) & 1048575;
                                Object zze2 = zzamp.zze(t10, zzc3);
                                if (zze2 == null) {
                                    zze2 = this.zzr.zzb(zzf);
                                    zzamp.zza(t10, zzc3, zze2);
                                } else if (this.zzr.zzf(zze2)) {
                                    Object zzb3 = this.zzr.zzb(zzf);
                                    this.zzr.zza(zzb3, zze2);
                                    zzamp.zza(t10, zzc3, zzb3);
                                    zze2 = zzb3;
                                }
                                zzalsVar.zza(this.zzr.zze(zze2), this.zzr.zza(zzf), zzajkVar3);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 51:
                                zzamp.zza(t10, zzc2 & 1048575, Double.valueOf(zzalsVar.zza()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 52:
                                zzamp.zza(t10, zzc2 & 1048575, Float.valueOf(zzalsVar.zzb()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 53:
                                zzamp.zza(t10, zzc2 & 1048575, Long.valueOf(zzalsVar.zzl()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 54:
                                zzamp.zza(t10, zzc2 & 1048575, Long.valueOf(zzalsVar.zzo()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 55:
                                zzamp.zza(t10, zzc2 & 1048575, Integer.valueOf(zzalsVar.zzg()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 56:
                                zzamp.zza(t10, zzc2 & 1048575, Long.valueOf(zzalsVar.zzk()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 57:
                                zzamp.zza(t10, zzc2 & 1048575, Integer.valueOf(zzalsVar.zzf()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 58:
                                zzamp.zza(t10, zzc2 & 1048575, Boolean.valueOf(zzalsVar.zzs()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 59:
                                zza((Object) t10, zzc2, (zzals) zzalsVar);
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 60:
                                zzalc zzalcVar3 = (zzalc) zza((zzalg<T>) t10, zzc, zza2);
                                zzalsVar.zzb(zzalcVar3, zze(zza2), zzajkVar3);
                                zza((zzalg<T>) t10, zzc, zza2, zzalcVar3);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 61:
                                zzamp.zza(t10, zzc2 & 1048575, zzalsVar.zzp());
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 62:
                                zzamp.zza(t10, zzc2 & 1048575, Integer.valueOf(zzalsVar.zzj()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 63:
                                int zze3 = zzalsVar.zze();
                                zzakd zzd2 = zzd(zza2);
                                if (zzd2 != null && !zzd2.zza(zze3)) {
                                    obj3 = zzalx.zza(t10, zzc, zze3, obj3, zzamoVar);
                                    t12 = t10;
                                    zzamoVar3 = zzamoVar;
                                    break;
                                }
                                zzamp.zza(t10, zzc2 & 1048575, Integer.valueOf(zze3));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 64:
                                zzamp.zza(t10, zzc2 & 1048575, Integer.valueOf(zzalsVar.zzh()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 65:
                                zzamp.zza(t10, zzc2 & 1048575, Long.valueOf(zzalsVar.zzm()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 66:
                                zzamp.zza(t10, zzc2 & 1048575, Integer.valueOf(zzalsVar.zzi()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 67:
                                zzamp.zza(t10, zzc2 & 1048575, Long.valueOf(zzalsVar.zzn()));
                                zzb((zzalg<T>) t10, zzc, zza2);
                                obj2 = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                zzajmVar2 = zzajmVar;
                                obj3 = obj2;
                                zzajkVar3 = zzajkVar2;
                                t12 = t10;
                                zzamoVar3 = zzamoVar;
                                break;
                            case 68:
                                try {
                                    zzalc zzalcVar4 = (zzalc) zza((zzalg<T>) t10, zzc, zza2);
                                    zzalsVar.zza(zzalcVar4, zze(zza2), zzajkVar3);
                                    zza((zzalg<T>) t10, zzc, zza2, zzalcVar4);
                                    obj2 = obj3;
                                    zzajmVar = zzajmVar2;
                                    zzajkVar2 = zzajkVar3;
                                    zzajmVar2 = zzajmVar;
                                    obj3 = obj2;
                                    zzajkVar3 = zzajkVar2;
                                    t12 = t10;
                                    zzamoVar3 = zzamoVar;
                                } catch (zzake unused) {
                                    obj = obj3;
                                    zzajmVar = zzajmVar2;
                                    zzajkVar2 = zzajkVar3;
                                    obj3 = obj;
                                    zzamoVar.zza((zzals) zzalsVar);
                                    if (obj3 == null) {
                                    }
                                    if (!zzamoVar.zza((zzamo) obj3, (zzals) zzalsVar, 0)) {
                                    }
                                    zzamoVar3 = zzamoVar;
                                    zzajmVar2 = zzajmVar;
                                    zzajkVar3 = zzajkVar2;
                                    t12 = t10;
                                }
                                break;
                            default:
                                obj = obj3;
                                zzajmVar = zzajmVar2;
                                zzajkVar2 = zzajkVar3;
                                if (obj == null) {
                                    try {
                                        obj3 = zzamoVar.zzc(t10);
                                    } catch (zzake unused2) {
                                        obj3 = obj;
                                        zzamoVar.zza((zzals) zzalsVar);
                                        if (obj3 == null) {
                                        }
                                        if (!zzamoVar.zza((zzamo) obj3, (zzals) zzalsVar, 0)) {
                                        }
                                        zzamoVar3 = zzamoVar;
                                        zzajmVar2 = zzajmVar;
                                        zzajkVar3 = zzajkVar2;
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
                                        if (!zzamoVar.zza((zzamo) obj3, (zzals) zzalsVar, 0)) {
                                            for (int i13 = this.zzl; i13 < this.zzm; i13++) {
                                                obj3 = zza((Object) t7, this.zzk[i13], (int) obj3, (zzamo<UT, int>) zzamoVar, (Object) t7);
                                            }
                                            if (obj3 != null) {
                                                zzamoVar.zzb((Object) t10, (T) obj3);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (zzake unused3) {
                                        zzamoVar.zza((zzals) zzalsVar);
                                        if (obj3 == null) {
                                            obj3 = zzamoVar.zzc(t10);
                                        }
                                        if (!zzamoVar.zza((zzamo) obj3, (zzals) zzalsVar, 0)) {
                                            for (int i14 = this.zzl; i14 < this.zzm; i14++) {
                                                obj3 = zza((Object) t7, this.zzk[i14], (int) obj3, (zzamo<UT, int>) zzamoVar, (Object) t7);
                                            }
                                            if (obj3 != null) {
                                                zzamoVar.zzb((Object) t10, (T) obj3);
                                                return;
                                            }
                                            return;
                                        }
                                        zzamoVar3 = zzamoVar;
                                        zzajmVar2 = zzajmVar;
                                        zzajkVar3 = zzajkVar2;
                                        t12 = t10;
                                    }
                                    zzamoVar3 = zzamoVar;
                                    zzajmVar2 = zzajmVar;
                                    zzajkVar3 = zzajkVar2;
                                    t12 = t10;
                                } catch (Throwable th5) {
                                    th = th5;
                                    while (i10 < this.zzm) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
                                break;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        for (i10 = this.zzl; i10 < this.zzm; i10++) {
                            obj3 = zza((Object) t7, this.zzk[i10], (int) obj3, (zzamo<UT, int>) zzamoVar, (Object) t7);
                        }
                        if (obj3 != null) {
                            zzamoVar.zzb((Object) t10, (T) obj3);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                zzamoVar = zzamoVar3;
                t10 = t12;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalv
    public final void zza(T t7, byte[] bArr, int i10, int i11, zzaik zzaikVar) {
        zza((zzalg<T>) t7, bArr, i10, i11, 0, zzaikVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t7, T t10, int i10) {
        if (zzc((zzalg<T>) t10, i10)) {
            long zzc = zzc(i10) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t10, zzc);
            if (object != null) {
                zzalv zze = zze(i10);
                if (!zzc((zzalg<T>) t7, i10)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t7, zzc, object);
                    } else {
                        Object zza2 = zze.zza();
                        zze.zza(zza2, object);
                        unsafe.putObject(t7, zzc, zza2);
                    }
                    zzb((zzalg<T>) t7, i10);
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

    private final void zza(Object obj, int i10, zzals zzalsVar) {
        if (zzg(i10)) {
            zzamp.zza(obj, i10 & 1048575, zzalsVar.zzr());
        } else if (this.zzi) {
            zzamp.zza(obj, i10 & 1048575, zzalsVar.zzq());
        } else {
            zzamp.zza(obj, i10 & 1048575, zzalsVar.zzp());
        }
    }

    private final void zza(T t7, int i10, Object obj) {
        zzb.putObject(t7, zzc(i10) & 1048575, obj);
        zzb((zzalg<T>) t7, i10);
    }

    private final void zza(T t7, int i10, int i11, Object obj) {
        zzb.putObject(t7, zzc(i11) & 1048575, obj);
        zzb((zzalg<T>) t7, i10, i11);
    }

    private final <K, V> void zza(zzanf zzanfVar, int i10, Object obj, int i11) {
        if (obj != null) {
            zzanfVar.zza(i10, this.zzr.zza(zzf(i11)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i10, Object obj, zzanf zzanfVar) {
        if (obj instanceof String) {
            zzanfVar.zza(i10, (String) obj);
        } else {
            zzanfVar.zza(i10, (zzaip) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:320:0x05b5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0b8e  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t7, zzanf zzanfVar) {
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
        zzanf zzanfVar2 = zzanfVar;
        int i17 = 267386880;
        int i18 = 1048575;
        if (zzanfVar.zza() == 2) {
            zza(this.zzp, t7, zzanfVar2);
            if (this.zzh) {
                zzajr<?> zza2 = this.zzq.zza(t7);
                if (!zza2.zza.isEmpty()) {
                    it3 = zza2.zzc();
                    entry4 = (Map.Entry) it3.next();
                    for (length2 = this.zzc.length - 3; length2 >= 0; length2 -= 3) {
                        int zzc = zzc(length2);
                        int i19 = this.zzc[length2];
                        while (entry4 != null && this.zzq.zza(entry4) > i19) {
                            this.zzq.zza(zzanfVar2, entry4);
                            entry4 = it3.hasNext() ? (Map.Entry) it3.next() : null;
                        }
                        switch ((zzc & 267386880) >>> 20) {
                            case 0:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zza(i19, zzamp.zza(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zza(i19, zzamp.zzb(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zzb(i19, zzamp.zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zze(i19, zzamp.zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zzc(i19, zzamp.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zza(i19, zzamp.zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zzb(i19, zzamp.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zza(i19, zzamp.zzh(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zza(i19, zzamp.zze(t7, zzc & 1048575), zzanfVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 9:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zzb(i19, zzamp.zze(t7, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 10:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zza(i19, (zzaip) zzamp.zze(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 11:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zzf(i19, zzamp.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zza(i19, zzamp.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zzd(i19, zzamp.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zzc(i19, zzamp.zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zze(i19, zzamp.zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zzd(i19, zzamp.zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (zzc((zzalg<T>) t7, length2)) {
                                    zzanfVar2.zza(i19, zzamp.zze(t7, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 18:
                                zzalx.zzb(this.zzc[length2], (List<Double>) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 19:
                                zzalx.zzf(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 20:
                                zzalx.zzh(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 21:
                                zzalx.zzn(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 22:
                                zzalx.zzg(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 23:
                                zzalx.zze(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 24:
                                zzalx.zzd(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 25:
                                zzalx.zza(this.zzc[length2], (List<Boolean>) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 26:
                                zzalx.zzb(this.zzc[length2], (List<String>) zzamp.zze(t7, zzc & 1048575), zzanfVar2);
                                break;
                            case 27:
                                zzalx.zzb(this.zzc[length2], (List<?>) zzamp.zze(t7, zzc & 1048575), zzanfVar2, (zzalv<?>) zze(length2));
                                break;
                            case 28:
                                zzalx.zza(this.zzc[length2], (List<zzaip>) zzamp.zze(t7, zzc & 1048575), zzanfVar2);
                                break;
                            case 29:
                                zzalx.zzm(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 30:
                                zzalx.zzc(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 31:
                                zzalx.zzi(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 32:
                                zzalx.zzj(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 33:
                                zzalx.zzk(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 34:
                                zzalx.zzl(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, false);
                                break;
                            case 35:
                                zzalx.zzb(this.zzc[length2], (List<Double>) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 36:
                                zzalx.zzf(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 37:
                                zzalx.zzh(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 38:
                                zzalx.zzn(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 39:
                                zzalx.zzg(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 40:
                                zzalx.zze(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 41:
                                zzalx.zzd(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 42:
                                zzalx.zza(this.zzc[length2], (List<Boolean>) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 43:
                                zzalx.zzm(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 44:
                                zzalx.zzc(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 45:
                                zzalx.zzi(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 46:
                                zzalx.zzj(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 47:
                                zzalx.zzk(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 48:
                                zzalx.zzl(this.zzc[length2], (List) zzamp.zze(t7, zzc & 1048575), zzanfVar2, true);
                                break;
                            case 49:
                                zzalx.zza(this.zzc[length2], (List<?>) zzamp.zze(t7, zzc & 1048575), zzanfVar2, (zzalv<?>) zze(length2));
                                break;
                            case 50:
                                zza(zzanfVar2, i19, zzamp.zze(t7, zzc & 1048575), length2);
                                break;
                            case 51:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zza(i19, zza(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 52:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zza(i19, zzb(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zzb(i19, zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zze(i19, zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 55:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zzc(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 56:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zza(i19, zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 57:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zzb(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 58:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zza(i19, zze(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 59:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zza(i19, zzamp.zze(t7, zzc & 1048575), zzanfVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 60:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zzb(i19, zzamp.zze(t7, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 61:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zza(i19, (zzaip) zzamp.zze(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 62:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zzf(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 63:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zza(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zzd(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 65:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zzc(i19, zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 66:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zze(i19, zzc(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 67:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zzd(i19, zzd(t7, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 68:
                                if (zzc((zzalg<T>) t7, i19, length2)) {
                                    zzanfVar2.zza(i19, zzamp.zze(t7, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                    while (entry4 != null) {
                        this.zzq.zza(zzanfVar2, entry4);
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
            zzajr<?> zza3 = this.zzq.zza(t7);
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
                        this.zzq.zza(zzanfVar2, entry2);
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zza(i22, zzamp.zza(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zza(i22, zzamp.zzb(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zzb(i22, unsafe.getLong(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zze(i22, unsafe.getLong(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zzc(i22, unsafe.getInt(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zza(i22, unsafe.getLong(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zzb(i22, unsafe.getInt(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zza(i22, zzamp.zzh(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zza(i22, unsafe.getObject(t7, j10), zzanfVar2);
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zzb(i22, unsafe.getObject(t7, j10), zze(i16));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zza(i22, (zzaip) unsafe.getObject(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zzf(i22, unsafe.getInt(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zza(i22, unsafe.getInt(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zzd(i22, unsafe.getInt(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zzc(i22, unsafe.getLong(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i14, i12, i13)) {
                                zzanfVar2.zze(i22, unsafe.getInt(t7, j10));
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
                            if (zza((zzalg<T>) t7, i16, i11, i12, i13)) {
                                zzanfVar2.zzd(i22, unsafe.getLong(t7, j10));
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
                            if (zza((zzalg<T>) t7, i10, i11, i12, i13)) {
                                zzanfVar2 = zzanfVar;
                                zzanfVar2.zza(i22, unsafe.getObject(t7, j10), zze(i16));
                            } else {
                                zzanfVar2 = zzanfVar;
                            }
                            i14 = i11;
                            break;
                        case 18:
                            z11 = false;
                            zzalx.zzb(this.zzc[i10], (List<Double>) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 19:
                            z11 = false;
                            zzalx.zzf(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 20:
                            z11 = false;
                            zzalx.zzh(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 21:
                            z11 = false;
                            zzalx.zzn(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 22:
                            z11 = false;
                            zzalx.zzg(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 23:
                            z11 = false;
                            zzalx.zze(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 24:
                            z11 = false;
                            zzalx.zzd(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 25:
                            z11 = false;
                            zzalx.zza(this.zzc[i10], (List<Boolean>) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 26:
                            zzalx.zzb(this.zzc[i10], (List<String>) unsafe2.getObject(t7, j10), zzanfVar2);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 27:
                            zzalx.zzb(this.zzc[i10], (List<?>) unsafe2.getObject(t7, j10), zzanfVar2, (zzalv<?>) zze(i10));
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 28:
                            zzalx.zza(this.zzc[i10], (List<zzaip>) unsafe2.getObject(t7, j10), zzanfVar2);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 29:
                            z11 = false;
                            zzalx.zzm(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 30:
                            z11 = false;
                            zzalx.zzc(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 31:
                            z11 = false;
                            zzalx.zzi(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 32:
                            z11 = false;
                            zzalx.zzj(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 33:
                            z11 = false;
                            zzalx.zzk(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 34:
                            z11 = false;
                            zzalx.zzl(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, false);
                            i14 = i11;
                            entry3 = entry2;
                            z10 = z11;
                            i15 = length;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 35:
                            zzalx.zzb(this.zzc[i10], (List<Double>) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 36:
                            zzalx.zzf(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 37:
                            zzalx.zzh(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 38:
                            zzalx.zzn(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 39:
                            zzalx.zzg(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 40:
                            zzalx.zze(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 41:
                            zzalx.zzd(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 42:
                            zzalx.zza(this.zzc[i10], (List<Boolean>) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 43:
                            zzalx.zzm(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 44:
                            zzalx.zzc(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 45:
                            zzalx.zzi(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 46:
                            zzalx.zzj(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 47:
                            zzalx.zzk(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 48:
                            zzalx.zzl(this.zzc[i10], (List) unsafe2.getObject(t7, j10), zzanfVar2, true);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 49:
                            zzalx.zza(this.zzc[i10], (List<?>) unsafe2.getObject(t7, j10), zzanfVar2, (zzalv<?>) zze(i10));
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 50:
                            zza(zzanfVar2, i22, unsafe2.getObject(t7, j10), i10);
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 51:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zza(i22, zza(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 52:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zza(i22, zzb(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 53:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zzb(i22, zzd(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 54:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zze(i22, zzd(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 55:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zzc(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 56:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zza(i22, zzd(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 57:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zzb(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 58:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zza(i22, zze(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 59:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zza(i22, unsafe2.getObject(t7, j10), zzanfVar2);
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 60:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zzb(i22, unsafe2.getObject(t7, j10), zze(i10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 61:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zza(i22, (zzaip) unsafe2.getObject(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 62:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zzf(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 63:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zza(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 64:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zzd(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 65:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zzc(i22, zzd(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 66:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zze(i22, zzc(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 67:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zzd(i22, zzd(t7, j10));
                            }
                            i14 = i11;
                            entry3 = entry2;
                            i15 = length;
                            z10 = false;
                            i16 = i10;
                            unsafe = unsafe2;
                            break;
                        case 68:
                            if (zzc((zzalg<T>) t7, i22, i10)) {
                                zzanfVar2.zza(i22, unsafe2.getObject(t7, j10), zze(i10));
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
                    this.zzq.zza(zzanfVar2, entry);
                    entry = it4.hasNext() ? (Map.Entry) it4.next() : null;
                }
                zza(this.zzp, t7, zzanfVar2);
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
        zza(this.zzp, t7, zzanfVar2);
    }

    private static <UT, UB> void zza(zzamo<UT, UB> zzamoVar, T t7, zzanf zzanfVar) {
        zzamoVar.zzb((zzamo<UT, UB>) zzamoVar.zzd(t7), zzanfVar);
    }

    private final boolean zza(T t7, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return zzc((zzalg<T>) t7, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i10, zzalv zzalvVar) {
        return zzalvVar.zze(zzamp.zze(obj, i10 & 1048575));
    }
}
