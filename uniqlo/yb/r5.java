package yb;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzpu;
import java.util.HashMap;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class r5 extends p5 {
    public r5(s5 s5Var) {
        super(s5Var);
    }

    public static String m(l0 l0Var) {
        Uri.Builder builder = new Uri.Builder();
        String j10 = l0Var.j();
        if (TextUtils.isEmpty(j10)) {
            j10 = l0Var.d();
        }
        builder.scheme(b0.f36792f.a(null)).encodedAuthority(b0.f36795g.a(null)).path("config/app/" + j10).appendQueryParameter("platform", "android").appendQueryParameter("gmp_version", "106000").appendQueryParameter("runtime_version", "0");
        return builder.build().toString();
    }

    public final t5 n(String str) {
        boolean z10;
        String str2;
        l0 j02;
        if (zzpu.zza()) {
            t5 t5Var = null;
            if (e().v(null, b0.f36830w0)) {
                h();
                if (e6.m0(str)) {
                    zzj().f37411w.a("sgtm feature flag enabled.");
                    l0 j03 = k().j0(str);
                    if (j03 == null) {
                        return new t5(o(str), q5.GOOGLE_ANALYTICS);
                    }
                    String g4 = j03.g();
                    zzfr.zzd z11 = l().z(str);
                    if (z11 != null && (j02 = k().j0(str)) != null && ((z11.zzq() && z11.zzh().zza() == 100) || h().j0(str, j02.l()) || (!e().v(null, b0.f36834y0) ? !(TextUtils.isEmpty(g4) || g4.hashCode() % 100 >= z11.zzh().zza()) : !(TextUtils.isEmpty(g4) || Math.abs(g4.hashCode() % 100) >= z11.zzh().zza())))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        return new t5(o(str), q5.GOOGLE_ANALYTICS);
                    }
                    if (j03.o()) {
                        zzj().f37411w.a("sgtm upload enabled in manifest.");
                        zzfr.zzd z12 = l().z(j03.f());
                        if (z12 != null && z12.zzq()) {
                            String zze = z12.zzh().zze();
                            if (!TextUtils.isEmpty(zze)) {
                                String zzd = z12.zzh().zzd();
                                w0 zzj = zzj();
                                if (TextUtils.isEmpty(zzd)) {
                                    str2 = "Y";
                                } else {
                                    str2 = "N";
                                }
                                zzj.f37411w.c("sgtm configured with upload_url, server_info", zze, str2);
                                if (TextUtils.isEmpty(zzd)) {
                                    t5Var = new t5(zze, q5.SGTM);
                                } else {
                                    HashMap hashMap = new HashMap();
                                    hashMap.put("x-sgtm-server-info", zzd);
                                    if (!TextUtils.isEmpty(j03.l())) {
                                        hashMap.put("x-gtm-server-preview", j03.l());
                                    }
                                    t5Var = new t5(zze, hashMap, q5.SGTM);
                                }
                            }
                        }
                    }
                    if (t5Var != null) {
                        return t5Var;
                    }
                }
            }
        }
        return new t5(o(str), q5.GOOGLE_ANALYTICS);
    }

    public final String o(String str) {
        String D = l().D(str);
        if (!TextUtils.isEmpty(D)) {
            Uri parse = Uri.parse(b0.f36820r.a(null));
            Uri.Builder buildUpon = parse.buildUpon();
            buildUpon.authority(D + "." + parse.getAuthority());
            return buildUpon.build().toString();
        }
        return b0.f36820r.a(null);
    }
}
