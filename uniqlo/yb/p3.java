package yb;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import java.net.MalformedURLException;
import java.net.URL;
import ra.a;
import yb.z2;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class p3 extends p {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f37198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hb.b f37199f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p3(hb.b bVar, d2 d2Var, int i10) {
        super(d2Var);
        this.f37198e = i10;
        this.f37199f = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b8  */
    @Override // yb.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        boolean z10;
        Pair pair;
        NetworkInfo activeNetworkInfo;
        boolean z11;
        boolean z12;
        boolean z13;
        URL url;
        h V;
        Bundle bundle;
        int i10;
        int i11;
        String str;
        int i12 = this.f37198e;
        hb.b bVar = this.f37199f;
        switch (i12) {
            case 0:
                ((i3) bVar).M();
                return;
            case 1:
                i3 i3Var = (i3) bVar;
                d2 d2Var = (d2) i3Var.f15764b;
                a2 a2Var = d2Var.f36895r;
                d2.d(a2Var);
                a2Var.i();
                f4 f4Var = d2Var.f36902z;
                d2.d(f4Var);
                d2.d(f4Var);
                String s10 = d2Var.j().s();
                Boolean t7 = d2Var.f36892i.t("google_analytics_adid_collection_enabled");
                boolean z14 = false;
                if (t7 != null && !t7.booleanValue()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                w0 w0Var = d2Var.f36894q;
                if (!z10) {
                    d2.d(w0Var);
                    w0Var.f37411w.a("ADID collection is disabled from Manifest. Skipping");
                } else {
                    i1 i1Var = d2Var.f36893p;
                    d2.c(i1Var);
                    i1Var.i();
                    if (!i1Var.w().j(z2.a.AD_STORAGE)) {
                        pair = new Pair("", Boolean.FALSE);
                    } else {
                        ((mp.t) i1Var.zzb()).getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (i1Var.f36994r != null && elapsedRealtime < i1Var.f36996t) {
                            pair = new Pair(i1Var.f36994r, Boolean.valueOf(i1Var.f36995s));
                        } else {
                            e e10 = i1Var.e();
                            e10.getClass();
                            i1Var.f36996t = e10.q(s10, b0.f36781b) + elapsedRealtime;
                            try {
                                a.C0408a a10 = ra.a.a(i1Var.zza());
                                i1Var.f36994r = "";
                                String str2 = a10.f29601a;
                                if (str2 != null) {
                                    i1Var.f36994r = str2;
                                }
                                i1Var.f36995s = a10.f29602b;
                            } catch (Exception e11) {
                                i1Var.zzj().f37410v.b("Unable to get advertising id", e11);
                                i1Var.f36994r = "";
                            }
                            pair = new Pair(i1Var.f36994r, Boolean.valueOf(i1Var.f36995s));
                        }
                    }
                    Pair pair2 = pair;
                    if (!((Boolean) pair2.second).booleanValue() && !TextUtils.isEmpty((CharSequence) pair2.first)) {
                        d2.d(f4Var);
                        f4Var.j();
                        ConnectivityManager connectivityManager = (ConnectivityManager) f4Var.zza().getSystemService("connectivity");
                        if (connectivityManager != null) {
                            try {
                                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            } catch (SecurityException unused) {
                            }
                            if (activeNetworkInfo == null && activeNetworkInfo.isConnected()) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                d2.d(w0Var);
                                w0Var.f37407r.a("Network is not available for Deferred Deep Link request. Skipping");
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                m4 l10 = d2Var.l();
                                l10.i();
                                l10.p();
                                if (!l10.C() || l10.h().n0() >= 234200) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z12) {
                                    i3 i3Var2 = d2Var.f36900x;
                                    d2.b(i3Var2);
                                    i3Var2.i();
                                    m4 n10 = i3Var2.n();
                                    n10.i();
                                    n10.p();
                                    m0 m0Var = n10.f37145e;
                                    if (m0Var == null) {
                                        n10.x();
                                        n10.zzj().f37410v.a("Failed to get consents; not connected to service yet.");
                                    } else {
                                        try {
                                            V = m0Var.V(n10.F(false));
                                            n10.E();
                                        } catch (RemoteException e12) {
                                            n10.zzj().f37404i.b("Failed to get consents; remote exception", e12);
                                        }
                                        if (V == null) {
                                            bundle = V.f36974a;
                                        } else {
                                            bundle = null;
                                        }
                                        if (bundle != null) {
                                            int i13 = d2Var.N;
                                            d2Var.N = i13 + 1;
                                            if (i13 < 10) {
                                                z14 = true;
                                            }
                                            d2.d(w0Var);
                                            if (z14) {
                                                str = "Retrying.";
                                            } else {
                                                str = "Skipping.";
                                            }
                                            w0Var.f37410v.b(a0.f.i("Failed to retrieve DMA consent from the service, ", str, " retryCount"), Integer.valueOf(d2Var.N));
                                        } else {
                                            z2 c10 = z2.c(100, bundle);
                                            sb2.append("&gcs=");
                                            sb2.append(c10.n());
                                            r b9 = r.b(100, bundle);
                                            sb2.append("&dma=");
                                            if (b9.f37235c == Boolean.FALSE) {
                                                i10 = 0;
                                            } else {
                                                i10 = 1;
                                            }
                                            sb2.append(i10);
                                            String str3 = b9.f37236d;
                                            if (!TextUtils.isEmpty(str3)) {
                                                sb2.append("&dma_cps=");
                                                sb2.append(str3);
                                            }
                                            if (r.a(bundle) == Boolean.TRUE) {
                                                i11 = 0;
                                            } else {
                                                i11 = 1;
                                            }
                                            sb2.append("&npa=");
                                            sb2.append(i11);
                                            d2.d(w0Var);
                                            w0Var.f37411w.b("Consent query parameters to Bow", sb2);
                                        }
                                    }
                                    V = null;
                                    if (V == null) {
                                    }
                                    if (bundle != null) {
                                    }
                                }
                                e6 e6Var = d2Var.f36897t;
                                d2.c(e6Var);
                                d2Var.j();
                                String str4 = (String) pair2.first;
                                long a11 = i1Var.E.a() - 1;
                                String sb3 = sb2.toString();
                                try {
                                    com.google.android.gms.common.internal.r.f(str4);
                                    com.google.android.gms.common.internal.r.f(s10);
                                    Object[] objArr = new Object[4];
                                    try {
                                        Object[] objArr2 = new Object[2];
                                        z13 = false;
                                        try {
                                            objArr2[0] = 106000L;
                                            objArr2[1] = Integer.valueOf(e6Var.n0());
                                            objArr[0] = String.format("v%s.%s", objArr2);
                                            objArr[1] = str4;
                                            objArr[2] = s10;
                                            objArr[3] = Long.valueOf(a11);
                                            String format = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", objArr);
                                            if (s10.equals(e6Var.e().a("debug.deferred.deeplink", ""))) {
                                                format = format.concat("&ddl_test=1");
                                            }
                                            if (!sb3.isEmpty()) {
                                                z14 = false;
                                                if (sb3.charAt(0) != '&') {
                                                    format = format.concat("&");
                                                }
                                                format = format.concat(sb3);
                                            } else {
                                                z14 = false;
                                            }
                                            url = new URL(format);
                                        } catch (IllegalArgumentException e13) {
                                            e = e13;
                                            e6Var.zzj().f37404i.b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
                                            url = null;
                                            z14 = z13;
                                            if (url != null) {
                                            }
                                            if (z14) {
                                            }
                                        } catch (MalformedURLException e14) {
                                            e = e14;
                                            e6Var.zzj().f37404i.b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
                                            url = null;
                                            z14 = z13;
                                            if (url != null) {
                                            }
                                            if (z14) {
                                            }
                                        }
                                    } catch (IllegalArgumentException | MalformedURLException e15) {
                                        e = e15;
                                        z13 = false;
                                    }
                                } catch (IllegalArgumentException | MalformedURLException e16) {
                                    e = e16;
                                    z13 = z14;
                                }
                                if (url != null) {
                                    d2.d(f4Var);
                                    n2.p pVar = new n2.p(d2Var);
                                    f4Var.i();
                                    f4Var.j();
                                    f4Var.zzl().o(new h4(f4Var, s10, url, pVar));
                                }
                            }
                        }
                        activeNetworkInfo = null;
                        if (activeNetworkInfo == null) {
                        }
                        z11 = false;
                        if (z11) {
                        }
                    } else {
                        d2.d(w0Var);
                        w0Var.f37411w.a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                    }
                }
                if (z14) {
                    i3Var.B.b(2000L);
                    return;
                }
                return;
            default:
                n5 n5Var = (n5) bVar;
                n5Var.p();
                n5Var.zzj().f37411w.a("Starting upload from DelayedRunnable");
                n5Var.f37204c.Z();
                return;
        }
    }
}
