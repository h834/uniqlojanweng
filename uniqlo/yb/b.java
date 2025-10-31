package yb;

import com.google.android.gms.internal.measurement.zzfo;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f36774a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f36775b;

    /* renamed from: c, reason: collision with root package name */
    public Long f36776c;

    /* renamed from: d, reason: collision with root package name */
    public Long f36777d;

    public b(String str, int i10) {
    }

    public static Boolean b(Boolean bool, boolean z10) {
        boolean z11;
        if (bool == null) {
            return null;
        }
        if (bool.booleanValue() != z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    public static Boolean c(String str, zzfo.zzf zzfVar, w0 w0Var) {
        String zze;
        List<String> zzf;
        String str2;
        int i10;
        com.google.android.gms.common.internal.r.j(zzfVar);
        if (str == null || !zzfVar.zzj() || zzfVar.zzb() == zzfo.zzf.zzb.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        zzfo.zzf.zzb zzb = zzfVar.zzb();
        zzfo.zzf.zzb zzbVar = zzfo.zzf.zzb.IN_LIST;
        if (zzb == zzbVar) {
            if (zzfVar.zza() == 0) {
                return null;
            }
        } else if (!zzfVar.zzi()) {
            return null;
        }
        zzfo.zzf.zzb zzb2 = zzfVar.zzb();
        boolean zzg = zzfVar.zzg();
        if (!zzg && zzb2 != zzfo.zzf.zzb.REGEXP && zzb2 != zzbVar) {
            zze = zzfVar.zze().toUpperCase(Locale.ENGLISH);
        } else {
            zze = zzfVar.zze();
        }
        if (zzfVar.zza() == 0) {
            zzf = null;
        } else {
            zzf = zzfVar.zzf();
            if (!zzg) {
                ArrayList arrayList = new ArrayList(zzf.size());
                Iterator<String> it = zzf.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                }
                zzf = Collections.unmodifiableList(arrayList);
            }
        }
        zzfo.zzf.zzb zzbVar2 = zzfo.zzf.zzb.REGEXP;
        if (zzb2 == zzbVar2) {
            str2 = zze;
        } else {
            str2 = null;
        }
        if (zzb2 == zzfo.zzf.zzb.IN_LIST) {
            if (zzf == null || zzf.isEmpty()) {
                return null;
            }
        } else if (zze == null) {
            return null;
        }
        if (!zzg && zzb2 != zzbVar2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (j6.f37060a[zzb2.ordinal()]) {
            case 1:
                if (str2 == null) {
                    return null;
                }
                if (zzg) {
                    i10 = 0;
                } else {
                    i10 = 66;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str2, i10).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    w0Var.f37407r.b("Invalid regular expression in REGEXP audience filter. expression", str2);
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(zze));
            case 3:
                return Boolean.valueOf(str.endsWith(zze));
            case 4:
                return Boolean.valueOf(str.contains(zze));
            case 5:
                return Boolean.valueOf(str.equals(zze));
            case 6:
                if (zzf == null) {
                    return null;
                }
                return Boolean.valueOf(zzf.contains(str));
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0080, code lost:
    
        if (r3 != null) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Boolean d(BigDecimal bigDecimal, zzfo.zzd zzdVar, double d5) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        com.google.android.gms.common.internal.r.j(zzdVar);
        if (zzdVar.zzh() && zzdVar.zza() != zzfo.zzd.zzb.UNKNOWN_COMPARISON_TYPE) {
            zzfo.zzd.zzb zza = zzdVar.zza();
            zzfo.zzd.zzb zzbVar = zzfo.zzd.zzb.BETWEEN;
            if (zza == zzbVar) {
                if (!zzdVar.zzl() || !zzdVar.zzk()) {
                    return null;
                }
            } else if (!zzdVar.zzi()) {
                return null;
            }
            zzfo.zzd.zzb zza2 = zzdVar.zza();
            if (zzdVar.zza() == zzbVar) {
                if (a6.R(zzdVar.zzf()) && a6.R(zzdVar.zze())) {
                    try {
                        BigDecimal bigDecimal5 = new BigDecimal(zzdVar.zzf());
                        bigDecimal4 = new BigDecimal(zzdVar.zze());
                        bigDecimal3 = bigDecimal5;
                        bigDecimal2 = null;
                    } catch (NumberFormatException unused) {
                    }
                }
                return null;
            }
            if (!a6.R(zzdVar.zzd())) {
                return null;
            }
            try {
                bigDecimal2 = new BigDecimal(zzdVar.zzd());
                bigDecimal3 = null;
                bigDecimal4 = null;
            } catch (NumberFormatException unused2) {
            }
            if (zza2 == zzbVar) {
                if (bigDecimal3 == null) {
                    return null;
                }
            }
            int i10 = j6.f37061b[zza2.ordinal()];
            boolean z10 = false;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4 || bigDecimal3 == null) {
                            return null;
                        }
                        if (bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0) {
                            z10 = true;
                        }
                        return Boolean.valueOf(z10);
                    }
                    if (bigDecimal2 != null) {
                        if (d5 != 0.0d) {
                            if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d5).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d5).multiply(new BigDecimal(2)))) < 0) {
                                z10 = true;
                            }
                            return Boolean.valueOf(z10);
                        }
                        if (bigDecimal.compareTo(bigDecimal2) == 0) {
                            z10 = true;
                        }
                        return Boolean.valueOf(z10);
                    }
                } else if (bigDecimal2 != null) {
                    if (bigDecimal.compareTo(bigDecimal2) > 0) {
                        z10 = true;
                    }
                    return Boolean.valueOf(z10);
                }
            } else if (bigDecimal2 != null) {
                if (bigDecimal.compareTo(bigDecimal2) < 0) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            }
        }
        return null;
    }

    public abstract int a();

    public abstract boolean e();

    public abstract boolean f();
}
