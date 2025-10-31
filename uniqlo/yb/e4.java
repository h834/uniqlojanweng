package yb;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzov;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class e4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f36915a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f36916b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f36917c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f36918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f36919e;

    public e4(b4 b4Var, boolean z10, Uri uri, String str, String str2) {
        this.f36915a = z10;
        this.f36916b = uri;
        this.f36917c = str;
        this.f36918d = str2;
        this.f36919e = b4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6 A[Catch: RuntimeException -> 0x0180, TRY_ENTER, TryCatch #0 {RuntimeException -> 0x0180, blocks: (B:3:0x000f, B:5:0x001a, B:8:0x0029, B:11:0x003c, B:14:0x0044, B:16:0x004c, B:18:0x0052, B:20:0x0058, B:22:0x005e, B:24:0x0066, B:26:0x006e, B:28:0x0076, B:30:0x007e, B:31:0x0089, B:33:0x0097, B:36:0x00a6, B:38:0x00b0, B:41:0x00c4, B:43:0x00ca, B:46:0x00d7, B:48:0x00dd, B:49:0x00f4, B:50:0x00fe, B:55:0x0106, B:59:0x0124, B:60:0x0136, B:62:0x012b, B:63:0x013c, B:65:0x0142, B:67:0x0148, B:69:0x014e, B:71:0x0154, B:73:0x015c, B:77:0x0169, B:79:0x0175, B:81:0x017b), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca A[Catch: RuntimeException -> 0x0180, TryCatch #0 {RuntimeException -> 0x0180, blocks: (B:3:0x000f, B:5:0x001a, B:8:0x0029, B:11:0x003c, B:14:0x0044, B:16:0x004c, B:18:0x0052, B:20:0x0058, B:22:0x005e, B:24:0x0066, B:26:0x006e, B:28:0x0076, B:30:0x007e, B:31:0x0089, B:33:0x0097, B:36:0x00a6, B:38:0x00b0, B:41:0x00c4, B:43:0x00ca, B:46:0x00d7, B:48:0x00dd, B:49:0x00f4, B:50:0x00fe, B:55:0x0106, B:59:0x0124, B:60:0x0136, B:62:0x012b, B:63:0x013c, B:65:0x0142, B:67:0x0148, B:69:0x014e, B:71:0x0154, B:73:0x015c, B:77:0x0169, B:79:0x0175, B:81:0x017b), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0106 A[Catch: RuntimeException -> 0x0180, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0180, blocks: (B:3:0x000f, B:5:0x001a, B:8:0x0029, B:11:0x003c, B:14:0x0044, B:16:0x004c, B:18:0x0052, B:20:0x0058, B:22:0x005e, B:24:0x0066, B:26:0x006e, B:28:0x0076, B:30:0x007e, B:31:0x0089, B:33:0x0097, B:36:0x00a6, B:38:0x00b0, B:41:0x00c4, B:43:0x00ca, B:46:0x00d7, B:48:0x00dd, B:49:0x00f4, B:50:0x00fe, B:55:0x0106, B:59:0x0124, B:60:0x0136, B:62:0x012b, B:63:0x013c, B:65:0x0142, B:67:0x0148, B:69:0x014e, B:71:0x0154, B:73:0x015c, B:77:0x0169, B:79:0x0175, B:81:0x017b), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z10;
        Bundle bundle;
        boolean z11;
        String str;
        boolean z12;
        boolean z13;
        boolean z14;
        Bundle u;
        Uri uri = this.f36916b;
        String str2 = this.f36918d;
        i3 i3Var = this.f36919e.f36847a;
        i3Var.i();
        try {
            e6 h = i3Var.h();
            if (zzov.zza() && i3Var.e().v(null, b0.S0)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!TextUtils.isEmpty(str2)) {
                if (!str2.contains("gclid") && ((!z10 || !str2.contains("gbraid")) && !str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_id") && !str2.contains("dclid") && !str2.contains("srsltid") && !str2.contains("sfmc_id"))) {
                    h.zzj().f37410v.a("Activity created with data 'referrer' without required params");
                } else {
                    bundle = h.u(z10, Uri.parse("https://google.com/search?".concat(str2)));
                    if (bundle != null) {
                        bundle.putString("_cis", "referrer");
                    }
                    z11 = this.f36915a;
                    String str3 = this.f36917c;
                    h6 h6Var = i3Var.f37018z;
                    if (z11) {
                        str = "Activity created with data 'referrer' without required params";
                    } else {
                        e6 h10 = i3Var.h();
                        if (zzov.zza()) {
                            str = "Activity created with data 'referrer' without required params";
                            if (i3Var.e().v(null, b0.S0)) {
                                z14 = true;
                                u = h10.u(z14, uri);
                                if (u != null) {
                                    u.putString("_cis", "intent");
                                    if (!u.containsKey("gclid") && bundle != null && bundle.containsKey("gclid")) {
                                        z12 = false;
                                        u.putString("_cer", String.format("gclid=%s", bundle.getString("gclid")));
                                    } else {
                                        z12 = false;
                                    }
                                    i3Var.Q(str3, "_cmp", u);
                                    h6Var.a(str3, u);
                                    if (!TextUtils.isEmpty(str2)) {
                                        i3Var.zzj().f37410v.b("Activity created with referrer", str2);
                                        if (i3Var.e().v(null, b0.f36817p0)) {
                                            if (bundle != null) {
                                                i3Var.Q(str3, "_cmp", bundle);
                                                h6Var.a(str3, bundle);
                                            } else {
                                                i3Var.zzj().f37410v.b("Referrer does not contain valid parameters", str2);
                                            }
                                            i3Var.B("auto", "_ldl", null, true);
                                            return;
                                        }
                                        if (str2.contains("gclid") && (str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium") || str2.contains("utm_term") || str2.contains("utm_content"))) {
                                            z13 = true;
                                        } else {
                                            z13 = z12;
                                        }
                                        if (!z13) {
                                            i3Var.zzj().f37410v.a(str);
                                            return;
                                        } else {
                                            if (!TextUtils.isEmpty(str2)) {
                                                i3Var.B("auto", "_ldl", str2, true);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    return;
                                }
                            }
                        } else {
                            str = "Activity created with data 'referrer' without required params";
                        }
                        z14 = false;
                        u = h10.u(z14, uri);
                        if (u != null) {
                        }
                    }
                    z12 = false;
                    if (!TextUtils.isEmpty(str2)) {
                    }
                }
            }
            bundle = null;
            z11 = this.f36915a;
            String str32 = this.f36917c;
            h6 h6Var2 = i3Var.f37018z;
            if (z11) {
            }
            z12 = false;
            if (!TextUtils.isEmpty(str2)) {
            }
        } catch (RuntimeException e10) {
            i3Var.zzj().f37404i.b("Throwable caught in handleReferrerForOnActivityCreated", e10);
        }
    }
}
