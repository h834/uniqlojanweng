package yb;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zznm;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzpz;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import yb.z2;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class m4 extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public final x4 f37144d;

    /* renamed from: e, reason: collision with root package name */
    public m0 f37145e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Boolean f37146f;

    /* renamed from: i, reason: collision with root package name */
    public final n4 f37147i;

    /* renamed from: p, reason: collision with root package name */
    public final j5 f37148p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f37149q;

    /* renamed from: r, reason: collision with root package name */
    public final s3 f37150r;

    public m4(d2 d2Var) {
        super(d2Var);
        this.f37149q = new ArrayList();
        this.f37148p = new j5(d2Var.f36898v);
        this.f37144d = new x4(this);
        this.f37147i = new n4(this, d2Var);
        this.f37150r = new s3(this, d2Var, 1);
    }

    public final boolean A() {
        i();
        p();
        if (!C() || h().n0() >= b0.f36823s0.a(null).intValue()) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        i();
        p();
        if (!C() || h().n0() >= 241200) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean C() {
        Boolean valueOf;
        boolean z10;
        i();
        p();
        if (this.f37146f == null) {
            i();
            p();
            i1 g4 = g();
            g4.i();
            boolean z11 = false;
            if (!g4.t().contains("use_service")) {
                valueOf = null;
            } else {
                valueOf = Boolean.valueOf(g4.t().getBoolean("use_service", false));
            }
            boolean z12 = true;
            if (valueOf == null || !valueOf.booleanValue()) {
                q0 j10 = j();
                j10.p();
                if (j10.f37213t != 1) {
                    zzj().f37411w.a("Checking service availability");
                    int c10 = fb.f.f13690b.c(h().zza(), 12451000);
                    if (c10 != 0) {
                        if (c10 != 1) {
                            if (c10 != 2) {
                                if (c10 != 3) {
                                    if (c10 != 9) {
                                        if (c10 != 18) {
                                            zzj().f37407r.b("Unexpected service status", Integer.valueOf(c10));
                                        } else {
                                            zzj().f37407r.a("Service updating");
                                        }
                                    } else {
                                        zzj().f37407r.a("Service invalid");
                                    }
                                } else {
                                    zzj().f37407r.a("Service disabled");
                                }
                                z10 = false;
                                z12 = false;
                            } else {
                                zzj().f37410v.a("Service container out of date");
                                if (h().n0() >= 17443) {
                                    if (valueOf != null) {
                                        z12 = false;
                                    }
                                    z10 = false;
                                }
                            }
                            if (z12 && e().A()) {
                                zzj().f37404i.a("No way to upload. Consider using the full version of Analytics");
                            } else {
                                z11 = z10;
                            }
                            if (z11) {
                                i1 g10 = g();
                                g10.i();
                                SharedPreferences.Editor edit = g10.t().edit();
                                edit.putBoolean("use_service", z12);
                                edit.apply();
                            }
                        } else {
                            zzj().f37411w.a("Service missing");
                        }
                        z10 = true;
                        z12 = false;
                        if (z12) {
                        }
                        z11 = z10;
                        if (z11) {
                        }
                    } else {
                        zzj().f37411w.a("Service available");
                    }
                }
                z10 = true;
                if (z12) {
                }
                z11 = z10;
                if (z11) {
                }
            }
            this.f37146f = Boolean.valueOf(z12);
        }
        return this.f37146f.booleanValue();
    }

    public final void D() {
        i();
        w0 zzj = zzj();
        ArrayList arrayList = this.f37149q;
        zzj.f37411w.b("Processing queued up service tasks", Integer.valueOf(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e10) {
                zzj().f37404i.b("Task exception while flushing queue", e10);
            }
        }
        arrayList.clear();
        this.f37150r.a();
    }

    public final void E() {
        i();
        j5 j5Var = this.f37148p;
        ((mp.t) j5Var.f37058a).getClass();
        j5Var.f37059b = SystemClock.elapsedRealtime();
        this.f37147i.b(b0.L.a(null).longValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0291 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0273  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final u5 F(boolean z10) {
        String str;
        boolean z11;
        long a10;
        Boolean t7;
        boolean z12;
        Boolean valueOf;
        long j10;
        String str2;
        long j11;
        long j12;
        int i10;
        String str3;
        Boolean t10;
        boolean booleanValue;
        e6 h;
        List<String> list;
        int i11;
        int i12;
        long j13;
        ApplicationInfo a11;
        String str4;
        int i13;
        Class<?> loadClass;
        Object invoke;
        long q10;
        q0 j14 = j();
        String str5 = null;
        if (z10) {
            str = zzj().x();
        } else {
            str = null;
        }
        j14.i();
        String s10 = j14.s();
        String t11 = j14.t();
        j14.p();
        String str6 = j14.f37206e;
        j14.p();
        long j15 = j14.f37207f;
        j14.p();
        com.google.android.gms.common.internal.r.j(j14.f37208i);
        String str7 = j14.f37208i;
        j14.p();
        j14.i();
        if (j14.f37209p == 0) {
            e6 e6Var = ((d2) j14.f15764b).f36897t;
            d2.c(e6Var);
            Context zza = j14.zza();
            String packageName = j14.zza().getPackageName();
            e6Var.i();
            com.google.android.gms.common.internal.r.j(zza);
            com.google.android.gms.common.internal.r.f(packageName);
            PackageManager packageManager = zza.getPackageManager();
            MessageDigest y02 = e6.y0();
            if (y02 == null) {
                e6Var.zzj().f37404i.a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                    } catch (PackageManager.NameNotFoundException e10) {
                        e6Var.zzj().f37404i.b("Package name not found", e10);
                    }
                    if (!e6Var.e0(zza, packageName)) {
                        Signature[] signatureArr = ob.c.a(zza).b(64, e6Var.zza().getPackageName()).signatures;
                        if (signatureArr != null && signatureArr.length > 0) {
                            q10 = e6.q(y02.digest(signatureArr[0].toByteArray()));
                            j14.f37209p = q10;
                        } else {
                            e6Var.zzj().f37407r.a("Could not get signatures");
                        }
                    }
                }
                q10 = 0;
                j14.f37209p = q10;
            }
            q10 = -1;
            j14.f37209p = q10;
        }
        long j16 = j14.f37209p;
        boolean e11 = ((d2) j14.f15764b).e();
        boolean z13 = !j14.g().B;
        j14.i();
        if (((d2) j14.f15764b).e()) {
            if (zzpz.zza() && j14.e().v(null, b0.f36819q0)) {
                j14.zzj().f37411w.a("Disabled IID for tests.");
            } else {
                try {
                    loadClass = j14.zza().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                } catch (ClassNotFoundException unused) {
                    z11 = e11;
                }
                if (loadClass != null) {
                    try {
                        Method declaredMethod = loadClass.getDeclaredMethod("getInstance", Context.class);
                        Object[] objArr = new Object[1];
                        z11 = e11;
                        try {
                            objArr[0] = j14.zza();
                            invoke = declaredMethod.invoke(null, objArr);
                        } catch (Exception unused2) {
                            j14.zzj().f37408s.a("Failed to obtain Firebase Analytics instance");
                            str5 = null;
                            d2 d2Var = (d2) j14.f15764b;
                            i1 i1Var = d2Var.f36893p;
                            d2.c(i1Var);
                            a10 = i1Var.f36992p.a();
                            String str8 = str5;
                            long j17 = d2Var.P;
                            if (a10 != 0) {
                            }
                            long j18 = j17;
                            j14.p();
                            int i14 = j14.f37213t;
                            t7 = j14.e().t("google_analytics_adid_collection_enabled");
                            if (t7 == null) {
                            }
                            z12 = true;
                            i1 g4 = j14.g();
                            g4.i();
                            boolean z14 = g4.t().getBoolean("deferred_analytics_collection", false);
                            j14.p();
                            String str9 = j14.f37214v;
                            if (j14.e().t("google_analytics_default_allow_ad_personalization_signals") != null) {
                            }
                            long j19 = j14.f37210q;
                            List<String> list2 = j14.f37211r;
                            String o10 = j14.g().w().o();
                            if (j14.f37212s == null) {
                            }
                            String str10 = j14.f37212s;
                            if (!zznm.zza()) {
                            }
                            j14.i();
                            j12 = 0;
                            if (j14.f37216x == 0) {
                            }
                            if (j14.f37215w == null) {
                            }
                            str3 = j14.f37215w;
                            t10 = j14.e().t("google_analytics_sgtm_upload_enabled");
                            if (t10 == null) {
                            }
                            h = j14.h();
                            String s11 = j14.s();
                            if (h.zza().getPackageManager() == null) {
                            }
                            int i15 = j14.g().w().f37465b;
                            String str11 = j14.g().v().f37234b;
                            if (!zzpn.zza()) {
                            }
                            i13 = 0;
                            if (zzpn.zza()) {
                            }
                            return new u5(s10, t11, str6, j15, str7, 106000L, j10, str, z11, z13, str8, j18, i10, z12, z14, str9, valueOf, j11, list, o10, str2, str3, booleanValue, j13, i15, str4, i13, j12, j14.e().f36906d, String.valueOf(z2.a(j14.e().r("google_analytics_default_allow_ad_personalization_signals", true))));
                        }
                    } catch (Exception unused3) {
                        z11 = e11;
                    }
                    if (invoke != null) {
                        try {
                            str5 = (String) loadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(invoke, new Object[0]);
                        } catch (Exception unused4) {
                            j14.zzj().f37409t.a("Failed to retrieve Firebase Instance Id");
                        }
                        d2 d2Var2 = (d2) j14.f15764b;
                        i1 i1Var2 = d2Var2.f36893p;
                        d2.c(i1Var2);
                        a10 = i1Var2.f36992p.a();
                        String str82 = str5;
                        long j172 = d2Var2.P;
                        if (a10 != 0) {
                            j172 = Math.min(j172, a10);
                        }
                        long j182 = j172;
                        j14.p();
                        int i142 = j14.f37213t;
                        t7 = j14.e().t("google_analytics_adid_collection_enabled");
                        if (t7 == null && !t7.booleanValue()) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        i1 g42 = j14.g();
                        g42.i();
                        boolean z142 = g42.t().getBoolean("deferred_analytics_collection", false);
                        j14.p();
                        String str92 = j14.f37214v;
                        if (j14.e().t("google_analytics_default_allow_ad_personalization_signals") != null) {
                            j10 = j16;
                            valueOf = null;
                        } else {
                            valueOf = Boolean.valueOf(!r3.booleanValue());
                            j10 = j16;
                        }
                        long j192 = j14.f37210q;
                        List<String> list22 = j14.f37211r;
                        String o102 = j14.g().w().o();
                        if (j14.f37212s == null) {
                            j14.f37212s = j14.h().x0();
                        }
                        String str102 = j14.f37212s;
                        if (!zznm.zza()) {
                            str2 = str102;
                            j11 = j192;
                            if (j14.e().v(null, b0.W0) && !j14.g().w().j(z2.a.ANALYTICS_STORAGE)) {
                                i10 = i142;
                                str3 = null;
                                j12 = 0;
                                t10 = j14.e().t("google_analytics_sgtm_upload_enabled");
                                if (t10 == null) {
                                    booleanValue = false;
                                } else {
                                    booleanValue = t10.booleanValue();
                                }
                                h = j14.h();
                                String s112 = j14.s();
                                if (h.zza().getPackageManager() == null) {
                                    list = list22;
                                    j13 = j12;
                                } else {
                                    try {
                                        list = list22;
                                        i11 = 0;
                                        try {
                                            a11 = ob.c.a(h.zza()).a(0, s112);
                                        } catch (PackageManager.NameNotFoundException unused5) {
                                            h.zzj().u.b("PackageManager failed to find running app: app_id", s112);
                                            i12 = i11;
                                            j13 = i12;
                                            int i152 = j14.g().w().f37465b;
                                            String str112 = j14.g().v().f37234b;
                                            if (!zzpn.zza()) {
                                            }
                                            i13 = 0;
                                            if (zzpn.zza()) {
                                            }
                                            return new u5(s10, t11, str6, j15, str7, 106000L, j10, str, z11, z13, str82, j182, i10, z12, z142, str92, valueOf, j11, list, o102, str2, str3, booleanValue, j13, i152, str4, i13, j12, j14.e().f36906d, String.valueOf(z2.a(j14.e().r("google_analytics_default_allow_ad_personalization_signals", true))));
                                        }
                                    } catch (PackageManager.NameNotFoundException unused6) {
                                        list = list22;
                                        i11 = 0;
                                    }
                                    if (a11 != null) {
                                        i12 = a11.targetSdkVersion;
                                        j13 = i12;
                                    }
                                    i12 = i11;
                                    j13 = i12;
                                }
                                int i1522 = j14.g().w().f37465b;
                                String str1122 = j14.g().v().f37234b;
                                if (!zzpn.zza()) {
                                    str4 = str1122;
                                    if (j14.e().v(null, b0.H0)) {
                                        j14.h();
                                        i13 = e6.g0();
                                        if (zzpn.zza() && j14.e().v(null, b0.H0)) {
                                            j12 = j14.h().u0();
                                        }
                                        return new u5(s10, t11, str6, j15, str7, 106000L, j10, str, z11, z13, str82, j182, i10, z12, z142, str92, valueOf, j11, list, o102, str2, str3, booleanValue, j13, i1522, str4, i13, j12, j14.e().f36906d, String.valueOf(z2.a(j14.e().r("google_analytics_default_allow_ad_personalization_signals", true))));
                                    }
                                } else {
                                    str4 = str1122;
                                }
                                i13 = 0;
                                if (zzpn.zza()) {
                                    j12 = j14.h().u0();
                                }
                                return new u5(s10, t11, str6, j15, str7, 106000L, j10, str, z11, z13, str82, j182, i10, z12, z142, str92, valueOf, j11, list, o102, str2, str3, booleanValue, j13, i1522, str4, i13, j12, j14.e().f36906d, String.valueOf(z2.a(j14.e().r("google_analytics_default_allow_ad_personalization_signals", true))));
                            }
                        } else {
                            str2 = str102;
                            j11 = j192;
                        }
                        j14.i();
                        j12 = 0;
                        if (j14.f37216x == 0) {
                            ((mp.t) j14.zzb()).getClass();
                            i10 = i142;
                            long currentTimeMillis = System.currentTimeMillis() - j14.f37216x;
                            if (j14.f37215w != null && currentTimeMillis > 86400000 && j14.f37217y == null) {
                                j14.u();
                            }
                        } else {
                            i10 = i142;
                        }
                        if (j14.f37215w == null) {
                            j14.u();
                        }
                        str3 = j14.f37215w;
                        t10 = j14.e().t("google_analytics_sgtm_upload_enabled");
                        if (t10 == null) {
                        }
                        h = j14.h();
                        String s1122 = j14.s();
                        if (h.zza().getPackageManager() == null) {
                        }
                        int i15222 = j14.g().w().f37465b;
                        String str11222 = j14.g().v().f37234b;
                        if (!zzpn.zza()) {
                        }
                        i13 = 0;
                        if (zzpn.zza()) {
                        }
                        return new u5(s10, t11, str6, j15, str7, 106000L, j10, str, z11, z13, str82, j182, i10, z12, z142, str92, valueOf, j11, list, o102, str2, str3, booleanValue, j13, i15222, str4, i13, j12, j14.e().f36906d, String.valueOf(z2.a(j14.e().r("google_analytics_default_allow_ad_personalization_signals", true))));
                    }
                    str5 = null;
                    d2 d2Var22 = (d2) j14.f15764b;
                    i1 i1Var22 = d2Var22.f36893p;
                    d2.c(i1Var22);
                    a10 = i1Var22.f36992p.a();
                    String str822 = str5;
                    long j1722 = d2Var22.P;
                    if (a10 != 0) {
                    }
                    long j1822 = j1722;
                    j14.p();
                    int i1422 = j14.f37213t;
                    t7 = j14.e().t("google_analytics_adid_collection_enabled");
                    if (t7 == null) {
                    }
                    z12 = true;
                    i1 g422 = j14.g();
                    g422.i();
                    boolean z1422 = g422.t().getBoolean("deferred_analytics_collection", false);
                    j14.p();
                    String str922 = j14.f37214v;
                    if (j14.e().t("google_analytics_default_allow_ad_personalization_signals") != null) {
                    }
                    long j1922 = j14.f37210q;
                    List<String> list222 = j14.f37211r;
                    String o1022 = j14.g().w().o();
                    if (j14.f37212s == null) {
                    }
                    String str1022 = j14.f37212s;
                    if (!zznm.zza()) {
                    }
                    j14.i();
                    j12 = 0;
                    if (j14.f37216x == 0) {
                    }
                    if (j14.f37215w == null) {
                    }
                    str3 = j14.f37215w;
                    t10 = j14.e().t("google_analytics_sgtm_upload_enabled");
                    if (t10 == null) {
                    }
                    h = j14.h();
                    String s11222 = j14.s();
                    if (h.zza().getPackageManager() == null) {
                    }
                    int i152222 = j14.g().w().f37465b;
                    String str112222 = j14.g().v().f37234b;
                    if (!zzpn.zza()) {
                    }
                    i13 = 0;
                    if (zzpn.zza()) {
                    }
                    return new u5(s10, t11, str6, j15, str7, 106000L, j10, str, z11, z13, str822, j1822, i10, z12, z1422, str922, valueOf, j11, list, o1022, str2, str3, booleanValue, j13, i152222, str4, i13, j12, j14.e().f36906d, String.valueOf(z2.a(j14.e().r("google_analytics_default_allow_ad_personalization_signals", true))));
                }
            }
        }
        z11 = e11;
        d2 d2Var222 = (d2) j14.f15764b;
        i1 i1Var222 = d2Var222.f36893p;
        d2.c(i1Var222);
        a10 = i1Var222.f36992p.a();
        String str8222 = str5;
        long j17222 = d2Var222.P;
        if (a10 != 0) {
        }
        long j18222 = j17222;
        j14.p();
        int i14222 = j14.f37213t;
        t7 = j14.e().t("google_analytics_adid_collection_enabled");
        if (t7 == null) {
        }
        z12 = true;
        i1 g4222 = j14.g();
        g4222.i();
        boolean z14222 = g4222.t().getBoolean("deferred_analytics_collection", false);
        j14.p();
        String str9222 = j14.f37214v;
        if (j14.e().t("google_analytics_default_allow_ad_personalization_signals") != null) {
        }
        long j19222 = j14.f37210q;
        List<String> list2222 = j14.f37211r;
        String o10222 = j14.g().w().o();
        if (j14.f37212s == null) {
        }
        String str10222 = j14.f37212s;
        if (!zznm.zza()) {
        }
        j14.i();
        j12 = 0;
        if (j14.f37216x == 0) {
        }
        if (j14.f37215w == null) {
        }
        str3 = j14.f37215w;
        t10 = j14.e().t("google_analytics_sgtm_upload_enabled");
        if (t10 == null) {
        }
        h = j14.h();
        String s112222 = j14.s();
        if (h.zza().getPackageManager() == null) {
        }
        int i1522222 = j14.g().w().f37465b;
        String str1122222 = j14.g().v().f37234b;
        if (!zzpn.zza()) {
        }
        i13 = 0;
        if (zzpn.zza()) {
        }
        return new u5(s10, t11, str6, j15, str7, 106000L, j10, str, z11, z13, str8222, j18222, i10, z12, z14222, str9222, valueOf, j11, list, o10222, str2, str3, booleanValue, j13, i1522222, str4, i13, j12, j14.e().f36906d, String.valueOf(z2.a(j14.e().r("google_analytics_default_allow_ad_personalization_signals", true))));
    }

    @Override // yb.h1
    public final boolean r() {
        return false;
    }

    public final void s(Runnable runnable) {
        i();
        if (z()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f37149q;
        if (arrayList.size() >= 1000) {
            zzj().f37404i.a("Discarding data. Max runnable queue size reached");
            return;
        }
        arrayList.add(runnable);
        this.f37150r.b(60000L);
        x();
    }

    public final void t(AtomicReference<String> atomicReference) {
        i();
        p();
        s(new eb.l(2, this, atomicReference, F(false)));
    }

    public final void u(d dVar) {
        boolean t7;
        i();
        p();
        p0 k10 = k();
        k10.h();
        byte[] X = e6.X(dVar);
        if (X.length > 131072) {
            k10.zzj().f37405p.a("Conditional user property too long for local database. Sending directly to service");
            t7 = false;
        } else {
            t7 = k10.t(X, 2);
        }
        d dVar2 = new d(dVar);
        s(new u4(this, F(true), t7, dVar2, dVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x020e A[Catch: all -> 0x01d0, TRY_ENTER, TryCatch #24 {all -> 0x01d0, blocks: (B:85:0x009e, B:88:0x00a4, B:90:0x00b4, B:98:0x00ca, B:100:0x00cf, B:128:0x020e, B:130:0x0214, B:131:0x0217, B:107:0x0235, B:118:0x024c, B:143:0x00ec, B:144:0x00ef, B:140:0x00e7, B:152:0x00f5, B:155:0x0109, B:157:0x0120, B:164:0x0124, B:165:0x0127, B:162:0x011a, B:167:0x012a, B:170:0x013e, B:172:0x0155, B:179:0x0159, B:180:0x015c, B:177:0x014f, B:183:0x0160, B:185:0x016c, B:194:0x018f, B:197:0x019e, B:201:0x01aa, B:202:0x01b5), top: B:84:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0293  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(m0 m0Var, gb.a aVar, u5 u5Var) {
        int i10;
        int i11;
        ArrayList arrayList;
        int i12;
        int size;
        int i13;
        long j10;
        long j11;
        long j12;
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase2;
        Cursor cursor2;
        String str;
        String[] strArr;
        Parcel obtain;
        d dVar;
        z5 z5Var;
        i();
        p();
        int i14 = 100;
        int i15 = 0;
        int i16 = 100;
        int i17 = 0;
        while (i17 < 1001 && i16 == i14) {
            ArrayList arrayList2 = new ArrayList();
            p0 k10 = k();
            k10.i();
            if (!k10.f37192e) {
                arrayList = new ArrayList();
                if (!k10.zza().getDatabasePath("google_app_measurement_local.db").exists()) {
                    i10 = i15;
                    i11 = i17;
                } else {
                    int i18 = i15;
                    int i19 = 5;
                    for (int i20 = 5; i18 < i20; i20 = 5) {
                        try {
                            sQLiteDatabase2 = k10.w();
                            if (sQLiteDatabase2 == null) {
                                try {
                                    k10.f37192e = true;
                                    if (sQLiteDatabase2 != null) {
                                        sQLiteDatabase2.close();
                                    }
                                } catch (SQLiteDatabaseLockedException unused) {
                                    i10 = i15;
                                    i11 = i17;
                                    cursor = null;
                                    SystemClock.sleep(i19);
                                    i19 += 20;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    i18++;
                                    i15 = i10;
                                    i17 = i11;
                                } catch (SQLiteFullException e10) {
                                    e = e10;
                                    i10 = i15;
                                    i11 = i17;
                                    cursor = null;
                                    k10.zzj().f37404i.b("Error reading entries from local database", e);
                                    k10.f37192e = true;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    i18++;
                                    i15 = i10;
                                    i17 = i11;
                                } catch (SQLiteException e11) {
                                    e = e11;
                                    i10 = i15;
                                    i11 = i17;
                                    cursor = null;
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    k10.zzj().f37404i.b("Error reading entries from local database", e);
                                    k10.f37192e = true;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    i18++;
                                    i15 = i10;
                                    i17 = i11;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    cursor2 = null;
                                    if (cursor2 != null) {
                                    }
                                    if (sQLiteDatabase != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                sQLiteDatabase2.beginTransaction();
                                long s10 = p0.s(sQLiteDatabase2);
                                long j13 = -1;
                                if (s10 != -1) {
                                    String[] strArr2 = new String[1];
                                    strArr2[i15] = String.valueOf(s10);
                                    str = "rowid<?";
                                    strArr = strArr2;
                                } else {
                                    str = null;
                                    strArr = null;
                                }
                                cursor = sQLiteDatabase2.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                                while (cursor.moveToNext()) {
                                    try {
                                        try {
                                            try {
                                                j13 = cursor.getLong(i15);
                                                int i21 = cursor.getInt(1);
                                                byte[] blob = cursor.getBlob(2);
                                                if (i21 == 0) {
                                                    obtain = Parcel.obtain();
                                                    try {
                                                        i11 = i17;
                                                        try {
                                                            try {
                                                                obtain.unmarshall(blob, 0, blob.length);
                                                                obtain.setDataPosition(0);
                                                                z createFromParcel = z.CREATOR.createFromParcel(obtain);
                                                                try {
                                                                    if (createFromParcel != null) {
                                                                        arrayList.add(createFromParcel);
                                                                    }
                                                                } catch (SQLiteDatabaseLockedException unused2) {
                                                                    i10 = 0;
                                                                    SystemClock.sleep(i19);
                                                                    i19 += 20;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                    }
                                                                    if (sQLiteDatabase2 != null) {
                                                                        sQLiteDatabase2.close();
                                                                    }
                                                                    i18++;
                                                                    i15 = i10;
                                                                    i17 = i11;
                                                                } catch (SQLiteFullException e12) {
                                                                    e = e12;
                                                                    i10 = 0;
                                                                    k10.zzj().f37404i.b("Error reading entries from local database", e);
                                                                    k10.f37192e = true;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                    }
                                                                    if (sQLiteDatabase2 != null) {
                                                                        sQLiteDatabase2.close();
                                                                    }
                                                                    i18++;
                                                                    i15 = i10;
                                                                    i17 = i11;
                                                                } catch (SQLiteException e13) {
                                                                    e = e13;
                                                                    i10 = 0;
                                                                    if (sQLiteDatabase2 != null && sQLiteDatabase2.inTransaction()) {
                                                                        sQLiteDatabase2.endTransaction();
                                                                    }
                                                                    k10.zzj().f37404i.b("Error reading entries from local database", e);
                                                                    k10.f37192e = true;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                    }
                                                                    if (sQLiteDatabase2 != null) {
                                                                        sQLiteDatabase2.close();
                                                                    }
                                                                    i18++;
                                                                    i15 = i10;
                                                                    i17 = i11;
                                                                }
                                                            } catch (SafeParcelReader.ParseException unused3) {
                                                                k10.zzj().f37404i.a("Failed to load event from local database");
                                                                obtain.recycle();
                                                                i17 = i11;
                                                                i15 = 0;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            throw th;
                                                        }
                                                    } catch (SafeParcelReader.ParseException unused4) {
                                                        i11 = i17;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                    }
                                                } else {
                                                    i11 = i17;
                                                    if (i21 == 1) {
                                                        obtain = Parcel.obtain();
                                                        try {
                                                            try {
                                                                obtain.unmarshall(blob, 0, blob.length);
                                                                obtain.setDataPosition(0);
                                                                z5Var = z5.CREATOR.createFromParcel(obtain);
                                                            } catch (SafeParcelReader.ParseException unused5) {
                                                                k10.zzj().f37404i.a("Failed to load user property from local database");
                                                                obtain.recycle();
                                                                z5Var = null;
                                                            }
                                                            if (z5Var != null) {
                                                                arrayList.add(z5Var);
                                                            }
                                                        } finally {
                                                        }
                                                    } else if (i21 == 2) {
                                                        obtain = Parcel.obtain();
                                                        try {
                                                            try {
                                                                obtain.unmarshall(blob, 0, blob.length);
                                                                obtain.setDataPosition(0);
                                                                dVar = d.CREATOR.createFromParcel(obtain);
                                                            } catch (SafeParcelReader.ParseException unused6) {
                                                                k10.zzj().f37404i.a("Failed to load conditional user property from local database");
                                                                obtain.recycle();
                                                                dVar = null;
                                                            }
                                                            if (dVar != null) {
                                                                arrayList.add(dVar);
                                                            }
                                                        } finally {
                                                        }
                                                    } else if (i21 == 3) {
                                                        k10.zzj().f37407r.a("Skipping app launch break");
                                                    } else {
                                                        k10.zzj().f37404i.a("Unknown record type in local database");
                                                    }
                                                }
                                                i17 = i11;
                                                i15 = 0;
                                            } catch (SQLiteDatabaseLockedException unused7) {
                                                i11 = i17;
                                            } catch (SQLiteFullException e14) {
                                                e = e14;
                                                i11 = i17;
                                            } catch (SQLiteException e15) {
                                                e = e15;
                                                i11 = i17;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            sQLiteDatabase = sQLiteDatabase2;
                                            cursor2 = cursor;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused8) {
                                        i10 = i15;
                                        i11 = i17;
                                    } catch (SQLiteFullException e16) {
                                        e = e16;
                                        i10 = i15;
                                        i11 = i17;
                                    } catch (SQLiteException e17) {
                                        e = e17;
                                        i10 = i15;
                                        i11 = i17;
                                    }
                                }
                                i11 = i17;
                                String[] strArr3 = new String[1];
                                i10 = 0;
                                try {
                                    strArr3[0] = Long.toString(j13);
                                    if (sQLiteDatabase2.delete("messages", "rowid <= ?", strArr3) < arrayList.size()) {
                                        k10.zzj().f37404i.a("Fewer entries removed from local database than expected");
                                    }
                                    sQLiteDatabase2.setTransactionSuccessful();
                                    sQLiteDatabase2.endTransaction();
                                    cursor.close();
                                    sQLiteDatabase2.close();
                                } catch (SQLiteDatabaseLockedException unused9) {
                                    SystemClock.sleep(i19);
                                    i19 += 20;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    i18++;
                                    i15 = i10;
                                    i17 = i11;
                                } catch (SQLiteFullException e18) {
                                    e = e18;
                                    k10.zzj().f37404i.b("Error reading entries from local database", e);
                                    k10.f37192e = true;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    i18++;
                                    i15 = i10;
                                    i17 = i11;
                                } catch (SQLiteException e19) {
                                    e = e19;
                                    if (sQLiteDatabase2 != null) {
                                        sQLiteDatabase2.endTransaction();
                                    }
                                    k10.zzj().f37404i.b("Error reading entries from local database", e);
                                    k10.f37192e = true;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    i18++;
                                    i15 = i10;
                                    i17 = i11;
                                }
                            }
                        } catch (SQLiteDatabaseLockedException unused10) {
                            i10 = i15;
                            i11 = i17;
                            cursor = null;
                            sQLiteDatabase2 = null;
                        } catch (SQLiteFullException e20) {
                            e = e20;
                            i10 = i15;
                            i11 = i17;
                            cursor = null;
                            sQLiteDatabase2 = null;
                        } catch (SQLiteException e21) {
                            e = e21;
                            i10 = i15;
                            i11 = i17;
                            cursor = null;
                            sQLiteDatabase2 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            sQLiteDatabase = null;
                        }
                    }
                    i10 = i15;
                    i11 = i17;
                    k10.zzj().f37407r.a("Failed to read events from database in reasonable time");
                    arrayList = null;
                }
                if (arrayList == null) {
                    arrayList2.addAll(arrayList);
                    i12 = arrayList.size();
                } else {
                    i12 = i10;
                }
                if (aVar != null && i12 < 100) {
                    arrayList2.add(aVar);
                }
                boolean v4 = e().v(null, b0.D0);
                size = arrayList2.size();
                i13 = i10;
                while (i13 < size) {
                    int i22 = i13 + 1;
                    gb.a aVar2 = (gb.a) arrayList2.get(i13);
                    if (aVar2 instanceof z) {
                        if (v4) {
                            try {
                                ((d2) this.f15764b).f36898v.getClass();
                                j10 = System.currentTimeMillis();
                                try {
                                    ((d2) this.f15764b).f36898v.getClass();
                                    j12 = SystemClock.elapsedRealtime();
                                } catch (RemoteException e22) {
                                    e = e22;
                                    j11 = j10;
                                    j12 = 0;
                                    zzj().f37404i.b("Failed to send event to the service", e);
                                    if (v4 && j11 != 0) {
                                        u0 a10 = u0.a((d2) this.f15764b);
                                        ((d2) this.f15764b).f36898v.getClass();
                                        long currentTimeMillis = System.currentTimeMillis();
                                        ((d2) this.f15764b).f36898v.getClass();
                                        a10.b(13, (int) (SystemClock.elapsedRealtime() - j12), j11, currentTimeMillis);
                                    }
                                    i13 = i22;
                                }
                            } catch (RemoteException e23) {
                                e = e23;
                                j10 = 0;
                            }
                        } else {
                            j10 = 0;
                            j12 = 0;
                        }
                        try {
                            m0Var.R((z) aVar2, u5Var);
                            if (v4) {
                                zzj().f37411w.a("Logging telemetry for logEvent from database");
                                u0 a11 = u0.a((d2) this.f15764b);
                                ((d2) this.f15764b).f36898v.getClass();
                                long currentTimeMillis2 = System.currentTimeMillis();
                                ((d2) this.f15764b).f36898v.getClass();
                                a11.b(0, (int) (SystemClock.elapsedRealtime() - j12), j10, currentTimeMillis2);
                            }
                        } catch (RemoteException e24) {
                            e = e24;
                            j11 = j10;
                            zzj().f37404i.b("Failed to send event to the service", e);
                            if (v4) {
                                u0 a102 = u0.a((d2) this.f15764b);
                                ((d2) this.f15764b).f36898v.getClass();
                                long currentTimeMillis3 = System.currentTimeMillis();
                                ((d2) this.f15764b).f36898v.getClass();
                                a102.b(13, (int) (SystemClock.elapsedRealtime() - j12), j11, currentTimeMillis3);
                            }
                            i13 = i22;
                        }
                    } else if (aVar2 instanceof z5) {
                        try {
                            m0Var.p((z5) aVar2, u5Var);
                        } catch (RemoteException e25) {
                            zzj().f37404i.b("Failed to send user property to the service", e25);
                        }
                    } else if (aVar2 instanceof d) {
                        try {
                            m0Var.o((d) aVar2, u5Var);
                        } catch (RemoteException e26) {
                            zzj().f37404i.b("Failed to send conditional user property to the service", e26);
                        }
                    } else {
                        zzj().f37404i.a("Discarding data. Unrecognized parcel type.");
                    }
                    i13 = i22;
                }
                i17 = i11 + 1;
                i16 = i12;
                i14 = 100;
                i15 = i10;
            }
            i10 = i15;
            i11 = i17;
            arrayList = null;
            if (arrayList == null) {
            }
            if (aVar != null) {
                arrayList2.add(aVar);
            }
            boolean v42 = e().v(null, b0.D0);
            size = arrayList2.size();
            i13 = i10;
            while (i13 < size) {
            }
            i17 = i11 + 1;
            i16 = i12;
            i14 = 100;
            i15 = i10;
        }
    }

    public final void w(boolean z10) {
        i();
        p();
        if ((!zznm.zza() || !e().v(null, b0.W0)) && z10) {
            k().u();
        }
        if (A()) {
            s(new r4(this, F(false), 1));
        }
    }

    public final void x() {
        boolean z10;
        i();
        p();
        if (z()) {
            return;
        }
        if (C()) {
            x4 x4Var = this.f37144d;
            x4Var.f37436c.i();
            Context zza = x4Var.f37436c.zza();
            synchronized (x4Var) {
                if (x4Var.f37434a) {
                    x4Var.f37436c.zzj().f37411w.a("Connection attempt already in progress");
                    return;
                }
                if (x4Var.f37435b != null && (x4Var.f37435b.isConnecting() || x4Var.f37435b.isConnected())) {
                    x4Var.f37436c.zzj().f37411w.a("Already awaiting connection attempt");
                    return;
                }
                x4Var.f37435b = new t0(zza, Looper.getMainLooper(), x4Var, x4Var);
                x4Var.f37436c.zzj().f37411w.a("Connecting to remote service");
                x4Var.f37434a = true;
                com.google.android.gms.common.internal.r.j(x4Var.f37435b);
                x4Var.f37435b.checkAvailabilityAndConnect();
                return;
            }
        }
        if (!e().A()) {
            List<ResolveInfo> queryIntentServices = zza().getPackageManager().queryIntentServices(new Intent().setClassName(zza(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
            if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                Intent intent = new Intent("com.google.android.gms.measurement.START");
                intent.setComponent(new ComponentName(zza(), "com.google.android.gms.measurement.AppMeasurementService"));
                x4 x4Var2 = this.f37144d;
                x4Var2.f37436c.i();
                Context zza2 = x4Var2.f37436c.zza();
                lb.a b9 = lb.a.b();
                synchronized (x4Var2) {
                    if (x4Var2.f37434a) {
                        x4Var2.f37436c.zzj().f37411w.a("Connection attempt already in progress");
                        return;
                    }
                    x4Var2.f37436c.zzj().f37411w.a("Using local app measurement service");
                    x4Var2.f37434a = true;
                    b9.a(zza2, intent, x4Var2.f37436c.f37144d, 129);
                    return;
                }
            }
            zzj().f37404i.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
        }
    }

    public final void y() {
        i();
        p();
        x4 x4Var = this.f37144d;
        if (x4Var.f37435b != null && (x4Var.f37435b.isConnected() || x4Var.f37435b.isConnecting())) {
            x4Var.f37435b.disconnect();
        }
        x4Var.f37435b = null;
        try {
            lb.a.b().c(zza(), this.f37144d);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f37145e = null;
    }

    public final boolean z() {
        i();
        p();
        if (this.f37145e != null) {
            return true;
        }
        return false;
    }
}
