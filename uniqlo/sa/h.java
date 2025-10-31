package sa;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzav;
import com.google.android.gms.internal.gtm.zzaw;
import com.google.android.gms.internal.gtm.zzax;
import com.google.android.gms.internal.gtm.zzay;
import com.google.android.gms.internal.gtm.zzaz;
import com.google.android.gms.internal.gtm.zzba;
import com.google.android.gms.internal.gtm.zzbb;
import com.google.android.gms.internal.gtm.zzbc;
import com.google.android.gms.internal.gtm.zzbd;
import com.google.android.gms.internal.gtm.zzbe;
import com.google.android.gms.internal.gtm.zzbf;
import com.google.android.gms.internal.gtm.zzbg;
import com.google.android.gms.internal.gtm.zzbh;
import com.google.android.gms.internal.gtm.zzbr;
import com.google.android.gms.internal.gtm.zzbt;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.gtm.zzex;
import com.google.android.gms.internal.gtm.zzfs;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class h extends zzbr implements x {

    /* renamed from: d, reason: collision with root package name */
    public static DecimalFormat f30657d;

    /* renamed from: a, reason: collision with root package name */
    public final zzbv f30658a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30659b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f30660c;

    public h(zzbv zzbvVar, String str) {
        super(zzbvVar);
        com.google.android.gms.common.internal.r.f(str);
        this.f30658a = zzbvVar;
        this.f30659b = str;
        com.google.android.gms.common.internal.r.f(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("google-analytics.com");
        builder.path(str);
        this.f30660c = builder.build();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        if (android.text.TextUtils.isEmpty(r7) != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0020 A[SYNTHETIC] */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HashMap C(n nVar) {
        String str;
        String str2;
        HashMap hashMap = new HashMap();
        zzaz zzazVar = (zzaz) nVar.b(zzaz.class);
        if (zzazVar != null) {
            for (Map.Entry<String, Object> entry : zzazVar.zzd().entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    if (value instanceof String) {
                        str2 = (String) value;
                    } else if (value instanceof Double) {
                        Double d5 = (Double) value;
                        if (d5.doubleValue() != 0.0d) {
                            str2 = h(d5.doubleValue());
                        }
                    } else if (value instanceof Boolean) {
                        if (value != Boolean.FALSE) {
                            str2 = "1";
                        }
                    } else {
                        str2 = String.valueOf(value);
                    }
                    if (str2 == null) {
                        hashMap.put(entry.getKey(), str2);
                    }
                }
                str2 = null;
                if (str2 == null) {
                }
            }
        }
        zzbe zzbeVar = (zzbe) nVar.b(zzbe.class);
        if (zzbeVar != null) {
            M("t", zzbeVar.zzf(), hashMap);
            M("cid", zzbeVar.zze(), hashMap);
            M("uid", zzbeVar.zzg(), hashMap);
            M("sc", null, hashMap);
            if (zzbeVar.zzo()) {
                hashMap.put("ni", "1");
            }
            M("adid", zzbeVar.zzd(), hashMap);
            if (zzbeVar.zzn()) {
                hashMap.put("ate", "1");
            }
        }
        zzbf zzbfVar = (zzbf) nVar.b(zzbf.class);
        if (zzbfVar != null) {
            M("cd", null, hashMap);
            double zzd = zzbfVar.zzd();
            if (zzd != 0.0d) {
                hashMap.put("a", h(zzd));
            }
            M("dr", null, hashMap);
        }
        if (((zzbc) nVar.b(zzbc.class)) != null) {
            M("ec", null, hashMap);
            M("ea", null, hashMap);
            M("el", null, hashMap);
        }
        zzaw zzawVar = (zzaw) nVar.b(zzaw.class);
        if (zzawVar != null) {
            M("cn", zzawVar.zzl(), hashMap);
            M("cs", zzawVar.zzm(), hashMap);
            M("cm", zzawVar.zzk(), hashMap);
            M("ck", zzawVar.zzj(), hashMap);
            M("cc", zzawVar.zzf(), hashMap);
            M("ci", zzawVar.zzi(), hashMap);
            M("anid", zzawVar.zze(), hashMap);
            M("gclid", zzawVar.zzh(), hashMap);
            M("dclid", zzawVar.zzg(), hashMap);
            M("aclid", zzawVar.zzd(), hashMap);
        }
        if (((zzbd) nVar.b(zzbd.class)) != null) {
            M("exd", null, hashMap);
        }
        if (((zzbg) nVar.b(zzbg.class)) != null) {
            M("sn", null, hashMap);
            M("sa", null, hashMap);
            M("st", null, hashMap);
        }
        if (((zzbh) nVar.b(zzbh.class)) != null) {
            M("utv", null, hashMap);
            M("utc", null, hashMap);
            M("utl", null, hashMap);
        }
        zzax zzaxVar = (zzax) nVar.b(zzax.class);
        if (zzaxVar != null) {
            for (Map.Entry<Integer, String> entry2 : zzaxVar.zzd().entrySet()) {
                String a10 = j.a(entry2.getKey().intValue(), "cd");
                if (!TextUtils.isEmpty(a10)) {
                    hashMap.put(a10, entry2.getValue());
                }
            }
        }
        zzay zzayVar = (zzay) nVar.b(zzay.class);
        if (zzayVar != null) {
            for (Map.Entry<Integer, Double> entry3 : zzayVar.zzd().entrySet()) {
                String a11 = j.a(entry3.getKey().intValue(), "cm");
                if (!TextUtils.isEmpty(a11)) {
                    hashMap.put(a11, h(entry3.getValue().doubleValue()));
                }
            }
        }
        zzbb zzbbVar = (zzbb) nVar.b(zzbb.class);
        if (zzbbVar != null) {
            Iterator<ta.c> it = zzbbVar.zze().iterator();
            int i10 = 1;
            while (it.hasNext()) {
                hashMap.putAll(it.next().a(j.a(i10, "promo")));
                i10++;
            }
            Iterator<ta.a> it2 = zzbbVar.zzd().iterator();
            int i11 = 1;
            while (it2.hasNext()) {
                hashMap.putAll(it2.next().a(j.a(i11, "pr")));
                i11++;
            }
            int i12 = 1;
            for (Map.Entry<String, List<ta.a>> entry4 : zzbbVar.zzf().entrySet()) {
                List<ta.a> value2 = entry4.getValue();
                String a12 = j.a(i12, "il");
                int i13 = 1;
                for (ta.a aVar : value2) {
                    String valueOf = String.valueOf(a12);
                    String valueOf2 = String.valueOf(j.a(i13, "pi"));
                    if (valueOf2.length() != 0) {
                        str = valueOf.concat(valueOf2);
                    } else {
                        str = new String(valueOf);
                    }
                    hashMap.putAll(aVar.a(str));
                    i13++;
                }
                if (!TextUtils.isEmpty(entry4.getKey())) {
                    hashMap.put(String.valueOf(a12).concat("nm"), entry4.getKey());
                }
                i12++;
            }
        }
        zzba zzbaVar = (zzba) nVar.b(zzba.class);
        if (zzbaVar != null) {
            M("ul", zzbaVar.zzd(), hashMap);
            int i14 = zzbaVar.zza;
            int i15 = zzbaVar.zzb;
            if (i14 > 0 && i15 > 0) {
                StringBuilder sb2 = new StringBuilder(23);
                sb2.append(i14);
                sb2.append("x");
                sb2.append(i15);
                hashMap.put("sr", sb2.toString());
            }
        }
        zzav zzavVar = (zzav) nVar.b(zzav.class);
        if (zzavVar != null) {
            M("an", zzavVar.zzf(), hashMap);
            M("aid", zzavVar.zzd(), hashMap);
            M("aiid", zzavVar.zze(), hashMap);
            M("av", zzavVar.zzg(), hashMap);
        }
        return hashMap;
    }

    public static void M(String str, String str2, HashMap hashMap) {
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put(str, str2);
        }
    }

    public static String h(double d5) {
        if (f30657d == null) {
            f30657d = new DecimalFormat("0.######");
        }
        return f30657d.format(d5);
    }

    @Override // sa.x
    public final void a(n nVar) {
        com.google.android.gms.common.internal.r.a("Can't deliver not submitted measurement", nVar.f30668c);
        com.google.android.gms.common.internal.r.i("deliver should be called on worker thread");
        n nVar2 = new n(nVar);
        zzbe zzbeVar = (zzbe) nVar2.a(zzbe.class);
        if (TextUtils.isEmpty(zzbeVar.zzf())) {
            zzz().zzc(C(nVar2), "Ignoring measurement without type");
            return;
        }
        if (TextUtils.isEmpty(zzbeVar.zze())) {
            zzz().zzc(C(nVar2), "Ignoring measurement without client id");
            return;
        }
        zzbv zzbvVar = this.f30658a;
        zzbvVar.zzc().getClass();
        if (zzfs.zzj(0.0d, zzbeVar.zze())) {
            zzG("Sampling enabled. Hit sampled out. sampling rate", Double.valueOf(0.0d));
            return;
        }
        HashMap C = C(nVar2);
        C.put("v", "1");
        C.put("_v", zzbt.zzb);
        C.put("tid", this.f30659b);
        if (zzbvVar.zzc().f30642i) {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry : C.entrySet()) {
                if (sb2.length() != 0) {
                    sb2.append(", ");
                }
                sb2.append((String) entry.getKey());
                sb2.append("=");
                sb2.append((String) entry.getValue());
            }
            zzN("Dry run is enabled. GoogleAnalytics would have sent", sb2.toString());
            return;
        }
        HashMap hashMap = new HashMap();
        zzfs.zzg(hashMap, "uid", zzbeVar.zzg());
        zzav zzavVar = (zzav) nVar.b(zzav.class);
        if (zzavVar != null) {
            zzfs.zzg(hashMap, "an", zzavVar.zzf());
            zzfs.zzg(hashMap, "aid", zzavVar.zzd());
            zzfs.zzg(hashMap, "av", zzavVar.zzg());
            zzfs.zzg(hashMap, "aiid", zzavVar.zze());
        }
        C.put("_s", String.valueOf(zzs().zza(new zzbx(0L, zzbeVar.zze(), this.f30659b, !TextUtils.isEmpty(zzbeVar.zzd()), 0L, hashMap))));
        zzs().zzh(new zzex(zzz(), C, nVar.f30669d, true));
    }

    @Override // sa.x
    public final Uri zzb() {
        return this.f30660c;
    }
}
