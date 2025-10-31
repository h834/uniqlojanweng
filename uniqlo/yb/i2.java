package yb;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzdw;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.util.EnumMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import yb.z2;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class i2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37002a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f37003b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37004c;

    public /* synthetic */ i2(int i10, Object obj, Object obj2) {
        this.f37002a = i10;
        this.f37003b = obj2;
        this.f37004c = obj;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:130|(2:132|(15:134|135|(1:137)|138|139|140|141|(2:143|(1:145))|146|(1:148)|150|(1:152)(1:160)|(1:156)|(1:158)|159))|163|(3:165|(1:167)|168)|169|135|(0)|138|139|140|141|(0)|146|(0)|150|(0)(0)|(2:154|156)|(0)|159) */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0557, code lost:
    
        if (android.text.TextUtils.isEmpty(r1.f37214v) == false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x051f, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0563  */
    /* JADX WARN: Type inference failed for: r3v68, types: [yb.m3] */
    /* JADX WARN: Type inference failed for: r5v46, types: [qe.n0, pe.t0] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        z2 z2Var;
        boolean z10;
        Boolean a10;
        boolean booleanValue;
        e eVar;
        boolean z11;
        boolean e10;
        SharedPreferences sharedPreferences;
        boolean contains;
        boolean z12;
        PackageManager packageManager;
        ServiceInfo serviceInfo;
        int i10;
        int i11 = 2;
        switch (this.f37002a) {
            case 0:
                d2 d2Var = (d2) this.f37004c;
                g3 g3Var = (g3) this.f37003b;
                a2 a2Var = d2Var.f36895r;
                d2.d(a2Var);
                a2Var.i();
                s sVar = new s(d2Var);
                sVar.k();
                d2Var.D = sVar;
                q0 q0Var = new q0(d2Var, g3Var.f36956f);
                q0Var.q();
                d2Var.E = q0Var;
                p0 p0Var = new p0(d2Var);
                p0Var.q();
                d2Var.B = p0Var;
                m4 m4Var = new m4(d2Var);
                m4Var.q();
                d2Var.C = m4Var;
                e6 e6Var = d2Var.f36897t;
                if (!e6Var.f37446c) {
                    e6Var.Z();
                    ((d2) e6Var.f15764b).O.incrementAndGet();
                    e6Var.f37446c = true;
                    i1 i1Var = d2Var.f36893p;
                    if (!i1Var.f37446c) {
                        i1Var.q();
                        ((d2) i1Var.f15764b).O.incrementAndGet();
                        i1Var.f37446c = true;
                        q0 q0Var2 = d2Var.E;
                        if (!q0Var2.f36979c) {
                            q0Var2.v();
                            ((d2) q0Var2.f15764b).O.incrementAndGet();
                            q0Var2.f36979c = true;
                            w0 w0Var = d2Var.f36894q;
                            d2.d(w0Var);
                            y0 y0Var = w0Var.u;
                            y0Var.b("App measurement initialized, version", 106000L);
                            d2.d(w0Var);
                            y0Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                            String s10 = q0Var.s();
                            if (TextUtils.isEmpty(d2Var.f36887b)) {
                                if (e6Var.j0(s10, d2Var.f36892i.f36906d)) {
                                    d2.d(w0Var);
                                    y0Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                } else {
                                    d2.d(w0Var);
                                    y0Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + s10);
                                }
                            }
                            d2.d(w0Var);
                            w0Var.f37410v.a("Debug-level message logging enabled");
                            int i12 = d2Var.M;
                            AtomicInteger atomicInteger = d2Var.O;
                            if (i12 != atomicInteger.get()) {
                                d2.d(w0Var);
                                w0Var.f37404i.c("Not all components initialized", Integer.valueOf(d2Var.M), Integer.valueOf(atomicInteger.get()));
                            }
                            d2Var.F = true;
                            zzdw zzdwVar = g3Var.f36957g;
                            a2 a2Var2 = d2Var.f36895r;
                            d2.d(a2Var2);
                            a2Var2.i();
                            boolean zza = zzpn.zza();
                            e6 e6Var2 = d2Var.f36897t;
                            e eVar2 = d2Var.f36892i;
                            if (zza && eVar2.v(null, b0.H0)) {
                                d2.c(e6Var2);
                                if (e6Var2.A0()) {
                                    e6Var2.i();
                                    IntentFilter intentFilter = new IntentFilter();
                                    intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                    j0.a.registerReceiver(e6Var2.zza(), new zzp((d2) e6Var2.f15764b), intentFilter, 2);
                                    e6Var2.zzj().f37410v.a("Registered app receiver");
                                }
                            }
                            i1 i1Var2 = d2Var.f36893p;
                            d2.c(i1Var2);
                            z2 w10 = i1Var2.w();
                            c3 r10 = eVar2.r("google_analytics_default_allow_ad_storage", false);
                            c3 r11 = eVar2.r("google_analytics_default_allow_analytics_storage", false);
                            c3 c3Var = c3.UNINITIALIZED;
                            long j10 = d2Var.P;
                            final i3 i3Var = d2Var.f36900x;
                            if ((r10 != c3Var || r11 != c3Var) && i1Var2.o(-10)) {
                                EnumMap enumMap = new EnumMap(z2.a.class);
                                enumMap.put((EnumMap) z2.a.AD_STORAGE, (z2.a) r10);
                                enumMap.put((EnumMap) z2.a.ANALYTICS_STORAGE, (z2.a) r11);
                                z2Var = new z2(enumMap, -10);
                            } else {
                                if (!TextUtils.isEmpty(d2Var.j().t()) && ((i10 = w10.f37465b) == 0 || i10 == 30 || i10 == 10 || i10 == 30 || i10 == 30 || i10 == 40)) {
                                    d2.b(i3Var);
                                    i3Var.E(new z2(-10), j10, false);
                                } else if (TextUtils.isEmpty(d2Var.j().t()) && zzdwVar != null && zzdwVar.zzg != null && i1Var2.o(30)) {
                                    z2 c10 = z2.c(30, zzdwVar.zzg);
                                    if (c10.r()) {
                                        z2Var = c10;
                                    }
                                }
                                z2Var = null;
                            }
                            if (z2Var != null) {
                                d2.b(i3Var);
                                z10 = true;
                                i3Var.E(z2Var, j10, true);
                                w10 = z2Var;
                            } else {
                                z10 = true;
                            }
                            d2.b(i3Var);
                            i3Var.D(w10);
                            int i13 = i1Var2.v().f37233a;
                            c3 r12 = eVar2.r("google_analytics_default_allow_ad_personalization_signals", z10);
                            w0 w0Var2 = d2Var.f36894q;
                            if (r12 != c3Var) {
                                d2.d(w0Var2);
                                w0Var2.f37411w.b("Default ad personalization consent from Manifest", r12);
                            }
                            c3 r13 = eVar2.r("google_analytics_default_allow_ad_user_data", true);
                            if (r13 != c3Var && z2.i(-10, i13)) {
                                d2.b(i3Var);
                                EnumMap enumMap2 = new EnumMap(z2.a.class);
                                enumMap2.put((EnumMap) z2.a.AD_USER_DATA, (z2.a) r13);
                                i3Var.C(new r((EnumMap<z2.a, c3>) enumMap2, -10, (Boolean) null, (String) null), true);
                            } else if (!TextUtils.isEmpty(d2Var.j().t()) && (i13 == 0 || i13 == 30)) {
                                d2.b(i3Var);
                                i3Var.C(new r((Boolean) null, -10, (Boolean) null, (String) null), true);
                            } else {
                                if (TextUtils.isEmpty(d2Var.j().t()) && zzdwVar != null && zzdwVar.zzg != null && z2.i(30, i13)) {
                                    r b9 = r.b(30, zzdwVar.zzg);
                                    if (b9.e()) {
                                        d2.b(i3Var);
                                        i3Var.C(b9, true);
                                    }
                                }
                                if (TextUtils.isEmpty(d2Var.j().t()) && zzdwVar != null && zzdwVar.zzg != null && i1Var2.f36998w.a() == null && (a10 = r.a(zzdwVar.zzg)) != null) {
                                    d2.b(i3Var);
                                    i3Var.B(zzdwVar.zze, "allow_personalized_ads", a10.toString(), false);
                                }
                            }
                            Boolean t7 = eVar2.t("google_analytics_tcf_data_enabled");
                            if (t7 == null) {
                                booleanValue = true;
                            } else {
                                booleanValue = t7.booleanValue();
                            }
                            if (booleanValue) {
                                d2.d(w0Var2);
                                w0Var2.f37410v.a("TCF client enabled.");
                                d2.b(i3Var);
                                i3Var.i();
                                i3Var.zzj().f37410v.a("Register tcfPrefChangeListener.");
                                if (i3Var.C == null) {
                                    i3Var.D = new s3(i3Var, (d2) i3Var.f15764b, 0);
                                    i3Var.C = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: yb.m3
                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str) {
                                            i3 i3Var2 = i3.this;
                                            i3Var2.getClass();
                                            if ("IABTCF_TCString".equals(str)) {
                                                i3Var2.zzj().f37411w.a("IABTCF_TCString change picked up in listener.");
                                                s3 s3Var = i3Var2.D;
                                                com.google.android.gms.common.internal.r.j(s3Var);
                                                s3Var.b(500L);
                                            }
                                        }
                                    };
                                }
                                i3Var.g().s().registerOnSharedPreferenceChangeListener(i3Var.C);
                                d2.b(i3Var);
                                i3Var.L();
                            }
                            j1 j1Var = i1Var2.f36992p;
                            if (j1Var.a() == 0) {
                                d2.d(w0Var2);
                                w0Var2.f37411w.b("Persisting first open", Long.valueOf(j10));
                                j1Var.b(j10);
                            }
                            d2.b(i3Var);
                            h6 h6Var = i3Var.f37018z;
                            if (h6Var.b() && h6Var.c()) {
                                i1 i1Var3 = h6Var.f36987a.f36893p;
                                d2.c(i1Var3);
                                i1Var3.G.b(null);
                            }
                            if (!d2Var.f()) {
                                if (d2Var.e()) {
                                    d2.c(e6Var2);
                                    if (!e6Var2.k0("android.permission.INTERNET")) {
                                        d2.d(w0Var2);
                                        w0Var2.f37404i.a("App is missing INTERNET permission");
                                    }
                                    if (!e6Var2.k0("android.permission.ACCESS_NETWORK_STATE")) {
                                        d2.d(w0Var2);
                                        w0Var2.f37404i.a("App is missing ACCESS_NETWORK_STATE permission");
                                    }
                                    Context context = d2Var.f36886a;
                                    if (!ob.c.a(context).c() && !eVar2.A()) {
                                        if (!e6.P(context)) {
                                            d2.d(w0Var2);
                                            w0Var2.f37404i.a("AppMeasurementReceiver not registered/enabled");
                                        }
                                        try {
                                            packageManager = context.getPackageManager();
                                        } catch (PackageManager.NameNotFoundException unused) {
                                        }
                                        if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) != null) {
                                            if (serviceInfo.enabled) {
                                                z12 = true;
                                                if (!z12) {
                                                    d2.d(w0Var2);
                                                    w0Var2.f37404i.a("AppMeasurementService not registered/enabled");
                                                }
                                            }
                                        }
                                        z12 = false;
                                        if (!z12) {
                                        }
                                    }
                                    d2.d(w0Var2);
                                    w0Var2.f37404i.a("Uploading is not possible. App measurement disabled");
                                }
                                eVar = eVar2;
                            } else {
                                boolean isEmpty = TextUtils.isEmpty(d2Var.j().t());
                                l1 l1Var = i1Var2.f36993q;
                                if (isEmpty) {
                                    q0 j11 = d2Var.j();
                                    j11.p();
                                    if (TextUtils.isEmpty(j11.f37214v)) {
                                        eVar = eVar2;
                                        if (!i1Var2.w().j(z2.a.ANALYTICS_STORAGE)) {
                                            l1Var.b(null);
                                        }
                                        d2.b(i3Var);
                                        i3Var.P(l1Var.a());
                                        d2.c(e6Var2);
                                        e6Var2.zza().getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                        z11 = true;
                                        if (!z11) {
                                            l1 l1Var2 = i1Var2.F;
                                            if (!TextUtils.isEmpty(l1Var2.a())) {
                                                d2.d(w0Var2);
                                                w0Var2.f37407r.a("Remote config removed with active feature rollouts");
                                                l1Var2.b(null);
                                            }
                                        }
                                        if (TextUtils.isEmpty(d2Var.j().t())) {
                                            q0 j12 = d2Var.j();
                                            j12.p();
                                            break;
                                        }
                                        e10 = d2Var.e();
                                        sharedPreferences = i1Var2.f36988d;
                                        if (sharedPreferences != null) {
                                            contains = false;
                                        } else {
                                            contains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (!contains && !eVar.z()) {
                                            i1Var2.r(!e10);
                                        }
                                        if (e10) {
                                            d2.b(i3Var);
                                            i3Var.I();
                                        }
                                        c5 c5Var = d2Var.f36896s;
                                        d2.b(c5Var);
                                        c5Var.f36866f.a();
                                        d2Var.l().t(new AtomicReference<>());
                                        m4 l10 = d2Var.l();
                                        Bundle a11 = i1Var2.I.a();
                                        l10.i();
                                        l10.p();
                                        l10.s(new com.google.android.gms.common.api.internal.s1(3, l10, l10.F(false), a11));
                                    }
                                }
                                d2Var.m();
                                String t10 = d2Var.j().t();
                                i1Var2.i();
                                String string = i1Var2.t().getString("gmp_app_id", null);
                                q0 j13 = d2Var.j();
                                j13.p();
                                String str = j13.f37214v;
                                i1Var2.i();
                                eVar = eVar2;
                                if (e6.U(t10, string, str, i1Var2.t().getString("admob_app_id", null))) {
                                    d2.d(w0Var2);
                                    w0Var2.u.a("Rechecking which service to use due to a GMP App Id change");
                                    i1Var2.i();
                                    Boolean x10 = i1Var2.x();
                                    SharedPreferences.Editor edit = i1Var2.t().edit();
                                    edit.clear();
                                    edit.apply();
                                    if (x10 != null) {
                                        i1Var2.n(x10);
                                    }
                                    d2.b(d2Var.B);
                                    d2Var.B.u();
                                    d2Var.C.y();
                                    d2Var.C.x();
                                    j1Var.b(j10);
                                    l1Var.b(null);
                                }
                                String t11 = d2Var.j().t();
                                i1Var2.i();
                                SharedPreferences.Editor edit2 = i1Var2.t().edit();
                                edit2.putString("gmp_app_id", t11);
                                edit2.apply();
                                q0 j14 = d2Var.j();
                                j14.p();
                                String str2 = j14.f37214v;
                                i1Var2.i();
                                SharedPreferences.Editor edit3 = i1Var2.t().edit();
                                edit3.putString("admob_app_id", str2);
                                edit3.apply();
                                if (!i1Var2.w().j(z2.a.ANALYTICS_STORAGE)) {
                                }
                                d2.b(i3Var);
                                i3Var.P(l1Var.a());
                                d2.c(e6Var2);
                                e6Var2.zza().getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                z11 = true;
                                if (!z11) {
                                }
                                if (TextUtils.isEmpty(d2Var.j().t())) {
                                }
                                e10 = d2Var.e();
                                sharedPreferences = i1Var2.f36988d;
                                if (sharedPreferences != null) {
                                }
                                if (!contains) {
                                    i1Var2.r(!e10);
                                }
                                if (e10) {
                                }
                                c5 c5Var2 = d2Var.f36896s;
                                d2.b(c5Var2);
                                c5Var2.f36866f.a();
                                d2Var.l().t(new AtomicReference<>());
                                m4 l102 = d2Var.l();
                                Bundle a112 = i1Var2.I.a();
                                l102.i();
                                l102.p();
                                l102.s(new com.google.android.gms.common.api.internal.s1(3, l102, l102.F(false), a112));
                            }
                            if (zzpn.zza()) {
                                if (eVar.v(null, b0.H0)) {
                                    d2.c(e6Var2);
                                    if (e6Var2.A0()) {
                                        d2.b(i3Var);
                                        new Thread(new g2(i3Var, 0)).start();
                                    }
                                }
                            }
                            i1Var2.f37000y.a(true);
                            return;
                        }
                        throw new IllegalStateException("Can't initialize twice");
                    }
                    throw new IllegalStateException("Can't initialize twice");
                }
                throw new IllegalStateException("Can't initialize twice");
            case 1:
                synchronized (((x4) this.f37004c)) {
                    ((x4) this.f37004c).f37434a = false;
                    if (!((x4) this.f37004c).f37436c.z()) {
                        ((x4) this.f37004c).f37436c.zzj().f37411w.a("Connected to service");
                        m4 m4Var2 = ((x4) this.f37004c).f37436c;
                        m0 m0Var = (m0) this.f37003b;
                        m4Var2.i();
                        com.google.android.gms.common.internal.r.j(m0Var);
                        m4Var2.f37145e = m0Var;
                        m4Var2.E();
                        m4Var2.D();
                    }
                }
                return;
            default:
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(fe.f.e((String) this.f37003b));
                pe.f fVar = firebaseAuth.f9835f;
                if (fVar != null) {
                    zzagl h02 = fVar.h0();
                    h02.zzg();
                    Task<pe.g> zza2 = firebaseAuth.f9834e.zza(firebaseAuth.f9830a, fVar, h02.zzd(), (qe.n0) new pe.t0(firebaseAuth));
                    qe.q.f28418e.e("Token refreshing started", new Object[0]);
                    zza2.addOnFailureListener(new x1(this, i11));
                    return;
                }
                return;
        }
    }

    public i2(qe.q qVar, String str) {
        this.f37002a = 2;
        this.f37004c = qVar;
        com.google.android.gms.common.internal.r.f(str);
        this.f37003b = str;
    }
}
