package yb;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zzad;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfy;
import com.google.android.gms.internal.measurement.zzgu;
import com.google.android.gms.internal.measurement.zzhj;
import com.google.android.gms.internal.measurement.zzhk;
import com.google.android.gms.internal.measurement.zzjg;
import com.google.android.gms.internal.measurement.zzjt;
import com.google.android.gms.internal.measurement.zzlb;
import com.google.android.gms.internal.measurement.zzov;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzpo;
import com.google.android.gms.internal.measurement.zzpu;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class a6 extends o5 {
    public a6(s5 s5Var) {
        super(s5Var);
    }

    public static HashMap A(Bundle bundle, boolean z10) {
        boolean z11;
        HashMap hashMap = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z12 = obj instanceof Parcelable[];
            if (!z12 && !(obj instanceof ArrayList) && !(obj instanceof Bundle)) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                if (z10) {
                    ArrayList arrayList = new ArrayList();
                    if (z12) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(A((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj2 = arrayList2.get(i10);
                            i10++;
                            if (obj2 instanceof Bundle) {
                                arrayList.add(A((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(A((Bundle) obj, false));
                    }
                    hashMap.put(str, arrayList);
                }
            } else if (obj != null) {
                hashMap.put(str, obj);
            }
        }
        return hashMap;
    }

    public static z C(zzad zzadVar) {
        String str;
        Object obj;
        Bundle s10 = s(zzadVar.zzc(), true);
        if (s10.containsKey("_o") && (obj = s10.get("_o")) != null) {
            str = obj.toString();
        } else {
            str = "app";
        }
        String str2 = str;
        String p10 = nd.d.p(zzadVar.zzb(), mp.t.f23589y0, mp.t.A0);
        if (p10 == null) {
            p10 = zzadVar.zzb();
        }
        return new z(p10, new y(s10), str2, zzadVar.zza());
    }

    public static void E(Uri.Builder builder, String str, String str2, Set<String> set) {
        if (!set.contains(str) && !TextUtils.isEmpty(str2)) {
            builder.appendQueryParameter(str, str2);
        }
    }

    public static void F(Uri.Builder builder, String[] strArr, Bundle bundle, Set<String> set) {
        for (String str : strArr) {
            String[] split = str.split(",");
            String str2 = split[0];
            String str3 = split[split.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                E(builder, str3, string, set);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void G(zzfy.zzf.zza zzaVar, String str, Long l10) {
        List<zzfy.zzh> zzf = zzaVar.zzf();
        int i10 = 0;
        while (true) {
            if (i10 < zzf.size()) {
                if (str.equals(zzf.get(i10).zzg())) {
                    break;
                } else {
                    i10++;
                }
            } else {
                i10 = -1;
                break;
            }
        }
        zzfy.zzh.zza zza = zzfy.zzh.zze().zza(str);
        if (l10 instanceof Long) {
            zza.zza(l10.longValue());
        } else if (l10 instanceof String) {
            zza.zzb((String) l10);
        } else if (l10 instanceof Double) {
            zza.zza(((Double) l10).doubleValue());
        }
        if (i10 >= 0) {
            zzaVar.zza(i10, zza);
        } else {
            zzaVar.zza(zza);
        }
    }

    public static void I(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
    }

    public static void K(StringBuilder sb2, int i10, String str, zzfo.zzd zzdVar) {
        if (zzdVar == null) {
            return;
        }
        I(sb2, i10);
        sb2.append(str);
        sb2.append(" {\n");
        if (zzdVar.zzh()) {
            L(sb2, i10, "comparison_type", zzdVar.zza().name());
        }
        if (zzdVar.zzj()) {
            L(sb2, i10, "match_as_float", Boolean.valueOf(zzdVar.zzg()));
        }
        if (zzdVar.zzi()) {
            L(sb2, i10, "comparison_value", zzdVar.zzd());
        }
        if (zzdVar.zzl()) {
            L(sb2, i10, "min_comparison_value", zzdVar.zzf());
        }
        if (zzdVar.zzk()) {
            L(sb2, i10, "max_comparison_value", zzdVar.zze());
        }
        I(sb2, i10);
        sb2.append("}\n");
    }

    public static void L(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj == null) {
            return;
        }
        I(sb2, i10 + 1);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    public static void N(StringBuilder sb2, String str, zzfy.zzm zzmVar) {
        Integer num;
        Integer num2;
        Long l10;
        if (zzmVar == null) {
            return;
        }
        I(sb2, 3);
        sb2.append(str);
        sb2.append(" {\n");
        if (zzmVar.zzb() != 0) {
            I(sb2, 4);
            sb2.append("results: ");
            int i10 = 0;
            for (Long l11 : zzmVar.zzi()) {
                int i11 = i10 + 1;
                if (i10 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l11);
                i10 = i11;
            }
            sb2.append('\n');
        }
        if (zzmVar.zzd() != 0) {
            I(sb2, 4);
            sb2.append("status: ");
            int i12 = 0;
            for (Long l12 : zzmVar.zzk()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l12);
                i12 = i13;
            }
            sb2.append('\n');
        }
        if (zzmVar.zza() != 0) {
            I(sb2, 4);
            sb2.append("dynamic_filter_timestamps: {");
            int i14 = 0;
            for (zzfy.zze zzeVar : zzmVar.zzh()) {
                int i15 = i14 + 1;
                if (i14 != 0) {
                    sb2.append(", ");
                }
                if (zzeVar.zzf()) {
                    num2 = Integer.valueOf(zzeVar.zza());
                } else {
                    num2 = null;
                }
                sb2.append(num2);
                sb2.append(":");
                if (zzeVar.zze()) {
                    l10 = Long.valueOf(zzeVar.zzb());
                } else {
                    l10 = null;
                }
                sb2.append(l10);
                i14 = i15;
            }
            sb2.append("}\n");
        }
        if (zzmVar.zzc() != 0) {
            I(sb2, 4);
            sb2.append("sequence_filter_timestamps: {");
            int i16 = 0;
            for (zzfy.zzn zznVar : zzmVar.zzj()) {
                int i17 = i16 + 1;
                if (i16 != 0) {
                    sb2.append(", ");
                }
                if (zznVar.zzf()) {
                    num = Integer.valueOf(zznVar.zzb());
                } else {
                    num = null;
                }
                sb2.append(num);
                sb2.append(": [");
                Iterator<Long> it = zznVar.zze().iterator();
                int i18 = 0;
                while (it.hasNext()) {
                    long longValue = it.next().longValue();
                    int i19 = i18 + 1;
                    if (i18 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(longValue);
                    i18 = i19;
                }
                sb2.append("]");
                i16 = i17;
            }
            sb2.append("}\n");
        }
        I(sb2, 3);
        sb2.append("}\n");
    }

    public static boolean O(int i10, List list) {
        if (i10 < (list.size() << 6)) {
            if (((1 << (i10 % 64)) & ((Long) list.get(i10 / 64)).longValue()) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.os.Bundle[], java.io.Serializable] */
    public static Serializable Q(zzfy.zzf zzfVar, String str) {
        zzfy.zzh v4 = v(zzfVar, str);
        if (v4 != null) {
            if (v4.zzn()) {
                return v4.zzh();
            }
            if (v4.zzl()) {
                return Long.valueOf(v4.zzd());
            }
            if (v4.zzj()) {
                return Double.valueOf(v4.zza());
            }
            if (v4.zzc() > 0) {
                return T(v4.zzi());
            }
            return null;
        }
        return null;
    }

    public static boolean R(String str) {
        if (str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310) {
            return true;
        }
        return false;
    }

    public static Bundle[] T(List<zzfy.zzh> list) {
        ArrayList arrayList = new ArrayList();
        for (zzfy.zzh zzhVar : list) {
            if (zzhVar != null) {
                Bundle bundle = new Bundle();
                for (zzfy.zzh zzhVar2 : zzhVar.zzi()) {
                    if (zzhVar2.zzn()) {
                        bundle.putString(zzhVar2.zzg(), zzhVar2.zzh());
                    } else if (zzhVar2.zzl()) {
                        bundle.putLong(zzhVar2.zzg(), zzhVar2.zzd());
                    } else if (zzhVar2.zzj()) {
                        bundle.putDouble(zzhVar2.zzg(), zzhVar2.zza());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static int p(zzfy.zzk.zza zzaVar, String str) {
        if (zzaVar == null) {
            return -1;
        }
        for (int i10 = 0; i10 < zzaVar.zzd(); i10++) {
            if (str.equals(zzaVar.zzk(i10).zzg())) {
                return i10;
            }
        }
        return -1;
    }

    public static Bundle r(List<zzfy.zzh> list) {
        Bundle bundle = new Bundle();
        for (zzfy.zzh zzhVar : list) {
            String zzg = zzhVar.zzg();
            if (zzhVar.zzj()) {
                bundle.putDouble(zzg, zzhVar.zza());
            } else if (zzhVar.zzk()) {
                bundle.putFloat(zzg, zzhVar.zzb());
            } else if (zzhVar.zzn()) {
                bundle.putString(zzg, zzhVar.zzh());
            } else if (zzhVar.zzl()) {
                bundle.putLong(zzg, zzhVar.zzd());
            }
        }
        return bundle;
    }

    public static Bundle s(Map map, boolean z10) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof ArrayList) {
                if (z10) {
                    ArrayList arrayList = (ArrayList) obj;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        arrayList2.add(s((Map) obj2, false));
                    }
                    bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
                }
            } else {
                bundle.putString(str, obj.toString());
            }
        }
        return bundle;
    }

    public static zzfy.zzh v(zzfy.zzf zzfVar, String str) {
        for (zzfy.zzh zzhVar : zzfVar.zzh()) {
            if (zzhVar.zzg().equals(str)) {
                return zzhVar;
            }
        }
        return null;
    }

    public static zzlb w(zzjt.zzb zzbVar, byte[] bArr) {
        zzjg zza = zzjg.zza();
        if (zza != null) {
            return zzbVar.zza(bArr, zza);
        }
        return zzbVar.zza(bArr);
    }

    public static String y(boolean z10, boolean z11, boolean z12) {
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("Dynamic ");
        }
        if (z11) {
            sb2.append("Sequence ");
        }
        if (z12) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    public static ArrayList z(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            long j10 = 0;
            for (int i11 = 0; i11 < 64; i11++) {
                int i12 = (i10 << 6) + i11;
                if (i12 < bitSet.length()) {
                    if (bitSet.get(i12)) {
                        j10 |= 1 << i11;
                    }
                }
            }
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    public final List<Long> B(List<Long> list, List<Integer> list2) {
        int i10;
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                zzj().f37407r.b("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    zzj().f37407r.c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i11 = size2;
            i10 = size;
            size = i11;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i10);
    }

    public final m5 D(String str, zzfy.zzk.zza zzaVar, zzfy.zzf.zza zzaVar2, String str2) {
        int indexOf;
        if (!zzpn.zza() || !e().v(str, b0.G0)) {
            return null;
        }
        ((mp.t) zzb()).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        String[] split = e().s(str, b0.g0).split(",");
        HashSet hashSet = new HashSet(split.length);
        for (String str3 : split) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                throw new IllegalArgumentException("duplicate element: " + ((Object) str3));
            }
        }
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        r5 r5Var = this.f37204c.f37286r;
        String D = r5Var.l().D(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(r5Var.e().s(str, b0.Z));
        if (!TextUtils.isEmpty(D)) {
            builder.authority(D + "." + r5Var.e().s(str, b0.f36779a0));
        } else {
            builder.authority(r5Var.e().s(str, b0.f36779a0));
        }
        builder.path(r5Var.e().s(str, b0.f36782b0));
        E(builder, "gmp_app_id", zzaVar.zzx(), unmodifiableSet);
        E(builder, "gmp_version", "106000", unmodifiableSet);
        String zzu = zzaVar.zzu();
        e e10 = e();
        k0<Boolean> k0Var = b0.J0;
        if (e10.v(str, k0Var) && l().G(str)) {
            zzu = "";
        }
        E(builder, "app_instance_id", zzu, unmodifiableSet);
        E(builder, "rdid", zzaVar.zzz(), unmodifiableSet);
        E(builder, "bundle_id", zzaVar.zzt(), unmodifiableSet);
        String zze = zzaVar2.zze();
        String p10 = nd.d.p(zze, mp.t.A0, mp.t.f23589y0);
        if (!TextUtils.isEmpty(p10)) {
            zze = p10;
        }
        E(builder, "app_event_name", zze, unmodifiableSet);
        E(builder, "app_version", String.valueOf(zzaVar.zzb()), unmodifiableSet);
        String zzy = zzaVar.zzy();
        if (e().v(str, k0Var) && l().H(str) && !TextUtils.isEmpty(zzy) && (indexOf = zzy.indexOf(".")) != -1) {
            zzy = zzy.substring(0, indexOf);
        }
        E(builder, "os_version", zzy, unmodifiableSet);
        E(builder, "timestamp", String.valueOf(zzaVar2.zzc()), unmodifiableSet);
        String str4 = "1";
        if (zzaVar.zzad()) {
            E(builder, "lat", "1", unmodifiableSet);
        }
        E(builder, "privacy_sandbox_version", String.valueOf(zzaVar.zza()), unmodifiableSet);
        E(builder, "trigger_uri_source", "1", unmodifiableSet);
        E(builder, "trigger_uri_timestamp", String.valueOf(currentTimeMillis), unmodifiableSet);
        E(builder, "request_uuid", str2, unmodifiableSet);
        List<zzfy.zzh> zzf = zzaVar2.zzf();
        Bundle bundle = new Bundle();
        for (zzfy.zzh zzhVar : zzf) {
            String zzg = zzhVar.zzg();
            if (zzhVar.zzj()) {
                bundle.putString(zzg, String.valueOf(zzhVar.zza()));
            } else if (zzhVar.zzk()) {
                bundle.putString(zzg, String.valueOf(zzhVar.zzb()));
            } else if (zzhVar.zzn()) {
                bundle.putString(zzg, zzhVar.zzh());
            } else if (zzhVar.zzl()) {
                bundle.putString(zzg, String.valueOf(zzhVar.zzd()));
            }
        }
        F(builder, e().s(str, b0.f36793f0).split("\\|"), bundle, unmodifiableSet);
        List<zzfy.zzo> zzab = zzaVar.zzab();
        Bundle bundle2 = new Bundle();
        for (zzfy.zzo zzoVar : zzab) {
            String zzg2 = zzoVar.zzg();
            if (zzoVar.zzi()) {
                bundle2.putString(zzg2, String.valueOf(zzoVar.zza()));
            } else if (zzoVar.zzj()) {
                bundle2.putString(zzg2, String.valueOf(zzoVar.zzb()));
            } else if (zzoVar.zzm()) {
                bundle2.putString(zzg2, zzoVar.zzh());
            } else if (zzoVar.zzk()) {
                bundle2.putString(zzg2, String.valueOf(zzoVar.zzc()));
            }
        }
        F(builder, e().s(str, b0.e0).split("\\|"), bundle2, unmodifiableSet);
        if (!zzaVar.zzac()) {
            str4 = "0";
        }
        E(builder, "dma", str4, unmodifiableSet);
        if (!zzaVar.zzw().isEmpty()) {
            E(builder, "dma_cps", zzaVar.zzw(), unmodifiableSet);
        }
        if (e().v(null, b0.L0) && zzaVar.zzae()) {
            zzfy.zza zzg3 = zzaVar.zzg();
            if (!zzg3.zzh().isEmpty()) {
                E(builder, "dl_gclid", zzg3.zzh(), unmodifiableSet);
            }
            if (!zzg3.zzg().isEmpty()) {
                E(builder, "dl_gbraid", zzg3.zzg(), unmodifiableSet);
            }
            if (!zzg3.zzf().isEmpty()) {
                E(builder, "dl_gs", zzg3.zzf(), unmodifiableSet);
            }
            if (zzg3.zza() > 0) {
                E(builder, "dl_ss_ts", String.valueOf(zzg3.zza()), unmodifiableSet);
            }
            if (!zzg3.zzk().isEmpty()) {
                E(builder, "mr_gclid", zzg3.zzk(), unmodifiableSet);
            }
            if (!zzg3.zzj().isEmpty()) {
                E(builder, "mr_gbraid", zzg3.zzj(), unmodifiableSet);
            }
            if (!zzg3.zzi().isEmpty()) {
                E(builder, "mr_gs", zzg3.zzi(), unmodifiableSet);
            }
            if (zzg3.zzb() > 0) {
                E(builder, "mr_click_ts", String.valueOf(zzg3.zzb()), unmodifiableSet);
            }
        }
        return new m5(builder.build().toString(), currentTimeMillis, 1);
    }

    public final void H(zzfy.zzh.zza zzaVar, Object obj) {
        zzaVar.zze().zzc().zzb().zzd();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            ArrayList arrayList = new ArrayList();
            for (Bundle bundle : (Bundle[]) obj) {
                if (bundle != null) {
                    zzfy.zzh.zza zze = zzfy.zzh.zze();
                    for (String str : bundle.keySet()) {
                        zzfy.zzh.zza zza = zzfy.zzh.zze().zza(str);
                        Object obj2 = bundle.get(str);
                        if (obj2 instanceof Long) {
                            zza.zza(((Long) obj2).longValue());
                        } else if (obj2 instanceof String) {
                            zza.zzb((String) obj2);
                        } else if (obj2 instanceof Double) {
                            zza.zza(((Double) obj2).doubleValue());
                        }
                        zze.zza(zza);
                    }
                    if (zze.zza() > 0) {
                        arrayList.add((zzfy.zzh) ((zzjt) zze.zzai()));
                    }
                }
            }
            zzaVar.zza(arrayList);
            return;
        }
        zzj().f37404i.b("Ignoring invalid (type) event param value", obj);
    }

    public final void J(StringBuilder sb2, int i10, zzfo.zzc zzcVar) {
        if (zzcVar == null) {
            return;
        }
        I(sb2, i10);
        sb2.append("filter {\n");
        if (zzcVar.zzg()) {
            L(sb2, i10, "complement", Boolean.valueOf(zzcVar.zzf()));
        }
        if (zzcVar.zzi()) {
            L(sb2, i10, "param_name", f().f(zzcVar.zze()));
        }
        if (zzcVar.zzj()) {
            int i11 = i10 + 1;
            zzfo.zzf zzd = zzcVar.zzd();
            if (zzd != null) {
                I(sb2, i11);
                sb2.append("string_filter");
                sb2.append(" {\n");
                if (zzd.zzj()) {
                    L(sb2, i11, "match_type", zzd.zzb().name());
                }
                if (zzd.zzi()) {
                    L(sb2, i11, "expression", zzd.zze());
                }
                if (zzd.zzh()) {
                    L(sb2, i11, "case_sensitive", Boolean.valueOf(zzd.zzg()));
                }
                if (zzd.zza() > 0) {
                    I(sb2, i11 + 1);
                    sb2.append("expression_list {\n");
                    for (String str : zzd.zzf()) {
                        I(sb2, i11 + 2);
                        sb2.append(str);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                I(sb2, i11);
                sb2.append("}\n");
            }
        }
        if (zzcVar.zzh()) {
            K(sb2, i10 + 1, "number_filter", zzcVar.zzc());
        }
        I(sb2, i10);
        sb2.append("}\n");
    }

    public final void M(StringBuilder sb2, int i10, List<zzfy.zzh> list) {
        String str;
        String str2;
        Long l10;
        if (list == null) {
            return;
        }
        int i11 = i10 + 1;
        for (zzfy.zzh zzhVar : list) {
            if (zzhVar != null) {
                I(sb2, i11);
                sb2.append("param {\n");
                Double d5 = null;
                if (zzhVar.zzm()) {
                    str = f().f(zzhVar.zzg());
                } else {
                    str = null;
                }
                L(sb2, i11, "name", str);
                if (zzhVar.zzn()) {
                    str2 = zzhVar.zzh();
                } else {
                    str2 = null;
                }
                L(sb2, i11, "string_value", str2);
                if (zzhVar.zzl()) {
                    l10 = Long.valueOf(zzhVar.zzd());
                } else {
                    l10 = null;
                }
                L(sb2, i11, "int_value", l10);
                if (zzhVar.zzj()) {
                    d5 = Double.valueOf(zzhVar.zza());
                }
                L(sb2, i11, "double_value", d5);
                if (zzhVar.zzc() > 0) {
                    M(sb2, i11, zzhVar.zzi());
                }
                I(sb2, i11);
                sb2.append("}\n");
            }
        }
    }

    public final boolean P(long j10, long j11) {
        if (j10 != 0 && j11 > 0) {
            ((mp.t) zzb()).getClass();
            if (Math.abs(System.currentTimeMillis() - j10) <= j11) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final byte[] S(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            zzj().f37404i.b("Failed to gzip content", e10);
            throw e10;
        }
    }

    public final byte[] U(byte[] bArr) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = gZIPInputStream.read(bArr2);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e10) {
            zzj().f37404i.b("Failed to ungzip content", e10);
            throw e10;
        }
    }

    public final ArrayList V() {
        Map<String, String> zza;
        Context context = this.f37204c.f37288t.f36886a;
        List<k0<?>> list = b0.f36778a;
        zzgu zza2 = zzgu.zza(context.getContentResolver(), zzhk.zza("com.google.android.gms.measurement"), new Runnable() { // from class: yb.d0
            @Override // java.lang.Runnable
            public final void run() {
                zzhj.zzc();
            }
        });
        if (zza2 == null) {
            zza = Collections.emptyMap();
        } else {
            zza = zza2.zza();
        }
        if (zza == null || zza.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int intValue = b0.R.a(null).intValue();
        for (Map.Entry<String, String> entry : zza.entrySet()) {
            if (entry.getKey().startsWith("measurement.id.")) {
                try {
                    int parseInt = Integer.parseInt(entry.getValue());
                    if (parseInt != 0) {
                        arrayList.add(Integer.valueOf(parseInt));
                        if (arrayList.size() >= intValue) {
                            zzj().f37407r.b("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e10) {
                    zzj().f37407r.b("Experiment ID NumberFormatException", e10);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // yb.o5
    public final boolean o() {
        return false;
    }

    public final long q(byte[] bArr) {
        com.google.android.gms.common.internal.r.j(bArr);
        h().i();
        MessageDigest y02 = e6.y0();
        if (y02 == null) {
            zzj().f37404i.a("Failed to get MD5");
            return 0L;
        }
        return e6.q(y02.digest(bArr));
    }

    public final <T extends Parcelable> T t(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return creator.createFromParcel(obtain);
        } catch (SafeParcelReader.ParseException unused) {
            zzj().f37404i.a("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }

    public final zzfy.zzf u(w wVar) {
        zzfy.zzf.zza zza = zzfy.zzf.zze().zza(wVar.f37399e);
        y yVar = wVar.f37400f;
        yVar.getClass();
        Bundle bundle = yVar.f37441a;
        for (String str : bundle.keySet()) {
            zzfy.zzh.zza zza2 = zzfy.zzh.zze().zza(str);
            Object obj = bundle.get(str);
            com.google.android.gms.common.internal.r.j(obj);
            H(zza2, obj);
            zza.zza(zza2);
        }
        if (e().v(null, b0.f36798h1)) {
            String str2 = wVar.f37397c;
            if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
                zza.zza((zzfy.zzh) ((zzjt) zzfy.zzh.zze().zza("_o").zzb(str2).zzai()));
            }
        }
        return (zzfy.zzf) ((zzjt) zza.zzai());
    }

    public final String x(zzfy.zzj zzjVar) {
        Long l10;
        Long l11;
        Double d5;
        zzfy.zzc zzv;
        if (zzjVar == null) {
            return "";
        }
        StringBuilder o10 = a0.a.o("\nbatch {\n");
        if (zzpu.zza() && e().v(null, b0.f36830w0) && zzjVar.zza() > 0) {
            h();
            if (e6.m0(zzjVar.zza(0).zzz())) {
                if (zzjVar.zzh()) {
                    L(o10, 0, "upload_subdomain", zzjVar.zze());
                }
                if (zzjVar.zzg()) {
                    L(o10, 0, "sgtm_join_id", zzjVar.zzd());
                }
            }
        }
        for (zzfy.zzk zzkVar : zzjVar.zzf()) {
            if (zzkVar != null) {
                I(o10, 1);
                o10.append("bundle {\n");
                if (zzkVar.zzbp()) {
                    L(o10, 1, "protocol_version", Integer.valueOf(zzkVar.zzf()));
                }
                if (zzpo.zza() && e().v(zzkVar.zzz(), b0.f36828v0) && zzkVar.zzbs()) {
                    L(o10, 1, "session_stitching_token", zzkVar.zzao());
                }
                L(o10, 1, "platform", zzkVar.zzam());
                if (zzkVar.zzbk()) {
                    L(o10, 1, "gmp_version", Long.valueOf(zzkVar.zzn()));
                }
                if (zzkVar.zzbx()) {
                    L(o10, 1, "uploading_gmp_version", Long.valueOf(zzkVar.zzt()));
                }
                if (zzkVar.zzbi()) {
                    L(o10, 1, "dynamite_version", Long.valueOf(zzkVar.zzl()));
                }
                if (zzkVar.zzbb()) {
                    L(o10, 1, "config_version", Long.valueOf(zzkVar.zzj()));
                }
                L(o10, 1, "gmp_app_id", zzkVar.zzaj());
                L(o10, 1, "admob_app_id", zzkVar.zzy());
                L(o10, 1, "app_id", zzkVar.zzz());
                L(o10, 1, "app_version", zzkVar.zzac());
                if (zzkVar.zzay()) {
                    L(o10, 1, "app_version_major", Integer.valueOf(zzkVar.zzb()));
                }
                L(o10, 1, "firebase_instance_id", zzkVar.zzai());
                if (zzkVar.zzbg()) {
                    L(o10, 1, "dev_cert_hash", Long.valueOf(zzkVar.zzk()));
                }
                L(o10, 1, "app_store", zzkVar.zzab());
                if (zzkVar.zzbw()) {
                    L(o10, 1, "upload_timestamp_millis", Long.valueOf(zzkVar.zzs()));
                }
                if (zzkVar.zzbt()) {
                    L(o10, 1, "start_timestamp_millis", Long.valueOf(zzkVar.zzq()));
                }
                if (zzkVar.zzbj()) {
                    L(o10, 1, "end_timestamp_millis", Long.valueOf(zzkVar.zzm()));
                }
                if (zzkVar.zzbo()) {
                    L(o10, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzkVar.zzp()));
                }
                if (zzkVar.zzbn()) {
                    L(o10, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzkVar.zzo()));
                }
                L(o10, 1, "app_instance_id", zzkVar.zzaa());
                L(o10, 1, "resettable_device_id", zzkVar.zzan());
                L(o10, 1, "ds_id", zzkVar.zzah());
                if (zzkVar.zzbm()) {
                    L(o10, 1, "limited_ad_tracking", Boolean.valueOf(zzkVar.zzav()));
                }
                L(o10, 1, "os_version", zzkVar.zzal());
                L(o10, 1, "device_model", zzkVar.zzag());
                L(o10, 1, "user_default_language", zzkVar.zzap());
                if (zzkVar.zzbv()) {
                    L(o10, 1, "time_zone_offset_minutes", Integer.valueOf(zzkVar.zzh()));
                }
                if (zzkVar.zzba()) {
                    L(o10, 1, "bundle_sequential_index", Integer.valueOf(zzkVar.zzc()));
                }
                if (zzpu.zza()) {
                    h();
                    if (e6.m0(zzkVar.zzz()) && e().v(null, b0.f36830w0) && zzkVar.zzbf()) {
                        L(o10, 1, "delivery_index", Integer.valueOf(zzkVar.zzd()));
                    }
                }
                if (zzkVar.zzbr()) {
                    L(o10, 1, "service_upload", Boolean.valueOf(zzkVar.zzaw()));
                }
                L(o10, 1, "health_monitor", zzkVar.zzak());
                if (zzkVar.zzbq()) {
                    L(o10, 1, "retry_counter", Integer.valueOf(zzkVar.zzg()));
                }
                if (zzkVar.zzbd()) {
                    L(o10, 1, "consent_signals", zzkVar.zzae());
                }
                if (zzkVar.zzbl()) {
                    L(o10, 1, "is_dma_region", Boolean.valueOf(zzkVar.zzau()));
                }
                if (zzkVar.zzbe()) {
                    L(o10, 1, "core_platform_services", zzkVar.zzaf());
                }
                if (zzkVar.zzbc()) {
                    L(o10, 1, "consent_diagnostics", zzkVar.zzad());
                }
                if (zzkVar.zzbu()) {
                    L(o10, 1, "target_os_version", Long.valueOf(zzkVar.zzr()));
                }
                if (zzpn.zza() && e().v(zzkVar.zzz(), b0.G0)) {
                    L(o10, 1, "ad_services_version", Integer.valueOf(zzkVar.zza()));
                    if (zzkVar.zzaz() && (zzv = zzkVar.zzv()) != null) {
                        I(o10, 2);
                        o10.append("attribution_eligibility_status {\n");
                        L(o10, 2, "eligible", Boolean.valueOf(zzv.zzf()));
                        L(o10, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(zzv.zzh()));
                        L(o10, 2, "pre_r", Boolean.valueOf(zzv.zzi()));
                        L(o10, 2, "r_extensions_too_old", Boolean.valueOf(zzv.zzj()));
                        L(o10, 2, "adservices_extension_too_old", Boolean.valueOf(zzv.zze()));
                        L(o10, 2, "ad_storage_not_allowed", Boolean.valueOf(zzv.zzd()));
                        L(o10, 2, "measurement_manager_disabled", Boolean.valueOf(zzv.zzg()));
                        I(o10, 2);
                        o10.append("}\n");
                    }
                }
                if (zzov.zza() && e().v(null, b0.T0) && zzkVar.zzax()) {
                    zzfy.zza zzu = zzkVar.zzu();
                    I(o10, 2);
                    o10.append("ad_campaign_info {\n");
                    if (zzu.zzn()) {
                        L(o10, 2, "deep_link_gclid", zzu.zzh());
                    }
                    if (zzu.zzm()) {
                        L(o10, 2, "deep_link_gbraid", zzu.zzg());
                    }
                    if (zzu.zzl()) {
                        L(o10, 2, "deep_link_gad_source", zzu.zzf());
                    }
                    if (zzu.zzo()) {
                        L(o10, 2, "deep_link_session_millis", Long.valueOf(zzu.zza()));
                    }
                    if (zzu.zzs()) {
                        L(o10, 2, "market_referrer_gclid", zzu.zzk());
                    }
                    if (zzu.zzr()) {
                        L(o10, 2, "market_referrer_gbraid", zzu.zzj());
                    }
                    if (zzu.zzq()) {
                        L(o10, 2, "market_referrer_gad_source", zzu.zzi());
                    }
                    if (zzu.zzp()) {
                        L(o10, 2, "market_referrer_click_millis", Long.valueOf(zzu.zzb()));
                    }
                    I(o10, 2);
                    o10.append("}\n");
                }
                List<zzfy.zzo> zzas = zzkVar.zzas();
                if (zzas != null) {
                    for (zzfy.zzo zzoVar : zzas) {
                        if (zzoVar != null) {
                            I(o10, 2);
                            o10.append("user_property {\n");
                            if (zzoVar.zzl()) {
                                l10 = Long.valueOf(zzoVar.zzd());
                            } else {
                                l10 = null;
                            }
                            L(o10, 2, "set_timestamp_millis", l10);
                            L(o10, 2, "name", f().g(zzoVar.zzg()));
                            L(o10, 2, "string_value", zzoVar.zzh());
                            if (zzoVar.zzk()) {
                                l11 = Long.valueOf(zzoVar.zzc());
                            } else {
                                l11 = null;
                            }
                            L(o10, 2, "int_value", l11);
                            if (zzoVar.zzi()) {
                                d5 = Double.valueOf(zzoVar.zza());
                            } else {
                                d5 = null;
                            }
                            L(o10, 2, "double_value", d5);
                            I(o10, 2);
                            o10.append("}\n");
                        }
                    }
                }
                List<zzfy.zzd> zzaq = zzkVar.zzaq();
                zzkVar.zzz();
                if (zzaq != null) {
                    for (zzfy.zzd zzdVar : zzaq) {
                        if (zzdVar != null) {
                            I(o10, 2);
                            o10.append("audience_membership {\n");
                            if (zzdVar.zzg()) {
                                L(o10, 2, "audience_id", Integer.valueOf(zzdVar.zza()));
                            }
                            if (zzdVar.zzh()) {
                                L(o10, 2, "new_audience", Boolean.valueOf(zzdVar.zzf()));
                            }
                            N(o10, "current_data", zzdVar.zzd());
                            if (zzdVar.zzi()) {
                                N(o10, "previous_data", zzdVar.zze());
                            }
                            I(o10, 2);
                            o10.append("}\n");
                        }
                    }
                }
                List<zzfy.zzf> zzar = zzkVar.zzar();
                if (zzar != null) {
                    for (zzfy.zzf zzfVar : zzar) {
                        if (zzfVar != null) {
                            I(o10, 2);
                            o10.append("event {\n");
                            L(o10, 2, "name", f().b(zzfVar.zzg()));
                            if (zzfVar.zzk()) {
                                L(o10, 2, "timestamp_millis", Long.valueOf(zzfVar.zzd()));
                            }
                            if (zzfVar.zzj()) {
                                L(o10, 2, "previous_timestamp_millis", Long.valueOf(zzfVar.zzc()));
                            }
                            if (zzfVar.zzi()) {
                                L(o10, 2, "count", Integer.valueOf(zzfVar.zza()));
                            }
                            if (zzfVar.zzb() != 0) {
                                M(o10, 2, zzfVar.zzh());
                            }
                            I(o10, 2);
                            o10.append("}\n");
                        }
                    }
                }
                I(o10, 1);
                o10.append("}\n");
            }
        }
        o10.append("} // End-of-batch\n");
        return o10.toString();
    }
}
