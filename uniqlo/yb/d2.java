package yb;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.zzdw;
import com.google.android.gms.internal.measurement.zzhj;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class d2 implements x2 {
    public static volatile d2 Q;
    public final String A;
    public p0 B;
    public m4 C;
    public s D;
    public q0 E;
    public Boolean G;
    public long H;
    public volatile Boolean I;
    public final Boolean J;
    public final Boolean K;
    public volatile boolean L;
    public int M;
    public int N;
    public final long P;

    /* renamed from: a, reason: collision with root package name */
    public final Context f36886a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36887b;

    /* renamed from: c, reason: collision with root package name */
    public final String f36888c;

    /* renamed from: d, reason: collision with root package name */
    public final String f36889d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f36890e;

    /* renamed from: f, reason: collision with root package name */
    public final o1.d f36891f;

    /* renamed from: i, reason: collision with root package name */
    public final e f36892i;

    /* renamed from: p, reason: collision with root package name */
    public final i1 f36893p;

    /* renamed from: q, reason: collision with root package name */
    public final w0 f36894q;

    /* renamed from: r, reason: collision with root package name */
    public final a2 f36895r;

    /* renamed from: s, reason: collision with root package name */
    public final c5 f36896s;

    /* renamed from: t, reason: collision with root package name */
    public final e6 f36897t;
    public final r0 u;

    /* renamed from: v, reason: collision with root package name */
    public final mp.t f36898v;

    /* renamed from: w, reason: collision with root package name */
    public final j4 f36899w;

    /* renamed from: x, reason: collision with root package name */
    public final i3 f36900x;

    /* renamed from: y, reason: collision with root package name */
    public final t f36901y;

    /* renamed from: z, reason: collision with root package name */
    public final f4 f36902z;
    public boolean F = false;
    public final AtomicInteger O = new AtomicInteger(0);

    public d2(g3 g3Var) {
        long currentTimeMillis;
        boolean z10;
        Bundle bundle;
        int i10 = 0;
        Context context = g3Var.f36951a;
        o1.d dVar = new o1.d(1, i10);
        this.f36891f = dVar;
        a3.f36766a = dVar;
        this.f36886a = context;
        this.f36887b = g3Var.f36952b;
        this.f36888c = g3Var.f36953c;
        this.f36889d = g3Var.f36954d;
        this.f36890e = g3Var.h;
        this.I = g3Var.f36955e;
        this.A = g3Var.f36959j;
        this.L = true;
        zzdw zzdwVar = g3Var.f36957g;
        if (zzdwVar != null && (bundle = zzdwVar.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.J = (Boolean) obj;
            }
            Object obj2 = zzdwVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.K = (Boolean) obj2;
            }
        }
        zzhj.zzb(context);
        this.f36898v = mp.t.f23564i0;
        Long l10 = g3Var.f36958i;
        if (l10 != null) {
            currentTimeMillis = l10.longValue();
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        this.P = currentTimeMillis;
        this.f36892i = new e(this);
        i1 i1Var = new i1(this);
        i1Var.k();
        this.f36893p = i1Var;
        w0 w0Var = new w0(this);
        w0Var.k();
        this.f36894q = w0Var;
        e6 e6Var = new e6(this);
        e6Var.k();
        this.f36897t = e6Var;
        this.u = new r0(new l2.m(this));
        this.f36901y = new t(this);
        j4 j4Var = new j4(this);
        j4Var.q();
        this.f36899w = j4Var;
        i3 i3Var = new i3(this);
        i3Var.q();
        this.f36900x = i3Var;
        c5 c5Var = new c5(this);
        c5Var.q();
        this.f36896s = c5Var;
        f4 f4Var = new f4(this);
        f4Var.k();
        this.f36902z = f4Var;
        a2 a2Var = new a2(this);
        a2Var.k();
        this.f36895r = a2Var;
        zzdw zzdwVar2 = g3Var.f36957g;
        if (zzdwVar2 != null && zzdwVar2.zzb != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = true ^ z10;
        if (context.getApplicationContext() instanceof Application) {
            b(i3Var);
            if (i3Var.zza().getApplicationContext() instanceof Application) {
                Application application = (Application) i3Var.zza().getApplicationContext();
                if (i3Var.f37005d == null) {
                    i3Var.f37005d = new b4(i3Var);
                }
                if (z11) {
                    application.unregisterActivityLifecycleCallbacks(i3Var.f37005d);
                    application.registerActivityLifecycleCallbacks(i3Var.f37005d);
                    i3Var.zzj().f37411w.a("Registered activity lifecycle callback");
                }
            }
        } else {
            d(w0Var);
            w0Var.f37407r.a("Application context is not an Application");
        }
        a2Var.r(new i2(i10, this, g3Var));
    }

    public static d2 a(Context context, zzdw zzdwVar, Long l10) {
        Bundle bundle;
        if (zzdwVar != null && (zzdwVar.zze == null || zzdwVar.zzf == null)) {
            zzdwVar = new zzdw(zzdwVar.zza, zzdwVar.zzb, zzdwVar.zzc, zzdwVar.zzd, null, null, zzdwVar.zzg, null);
        }
        com.google.android.gms.common.internal.r.j(context);
        com.google.android.gms.common.internal.r.j(context.getApplicationContext());
        if (Q == null) {
            synchronized (d2.class) {
                if (Q == null) {
                    Q = new d2(new g3(context, zzdwVar, l10));
                }
            }
        } else if (zzdwVar != null && (bundle = zzdwVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            com.google.android.gms.common.internal.r.j(Q);
            Q.I = Boolean.valueOf(zzdwVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        com.google.android.gms.common.internal.r.j(Q);
        return Q;
    }

    public static void b(h1 h1Var) {
        if (h1Var != null) {
            if (h1Var.f36979c) {
                return;
            } else {
                throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(h1Var.getClass())));
            }
        }
        throw new IllegalStateException("Component not created");
    }

    public static void c(y2 y2Var) {
        if (y2Var != null) {
        } else {
            throw new IllegalStateException("Component not created");
        }
    }

    public static void d(y2 y2Var) {
        if (y2Var != null) {
            if (y2Var.f37446c) {
                return;
            } else {
                throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(y2Var.getClass())));
            }
        }
        throw new IllegalStateException("Component not created");
    }

    public final boolean e() {
        if (g() == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r7.H) > 1000) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (r1 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00be, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.f37214v) == false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f() {
        boolean z10;
        Boolean valueOf;
        boolean z11;
        ServiceInfo serviceInfo;
        if (this.F) {
            a2 a2Var = this.f36895r;
            d(a2Var);
            a2Var.i();
            Boolean bool = this.G;
            mp.t tVar = this.f36898v;
            if (bool != null && this.H != 0) {
                if (!bool.booleanValue()) {
                    tVar.getClass();
                }
                return this.G.booleanValue();
            }
            tVar.getClass();
            this.H = SystemClock.elapsedRealtime();
            e6 e6Var = this.f36897t;
            c(e6Var);
            boolean z12 = false;
            if (e6Var.k0("android.permission.INTERNET") && e6Var.k0("android.permission.ACCESS_NETWORK_STATE")) {
                Context context = this.f36886a;
                if (!ob.c.a(context).c() && !this.f36892i.A()) {
                    if (e6.P(context)) {
                        try {
                            PackageManager packageManager = context.getPackageManager();
                            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) != null) {
                                if (serviceInfo.enabled) {
                                    z11 = true;
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        z11 = false;
                    }
                }
                z10 = true;
                valueOf = Boolean.valueOf(z10);
                this.G = valueOf;
                if (valueOf.booleanValue()) {
                    String t7 = j().t();
                    q0 j10 = j();
                    j10.p();
                    if (!e6Var.S(t7, j10.f37214v)) {
                        q0 j11 = j();
                        j11.p();
                    }
                    z12 = true;
                    this.G = Boolean.valueOf(z12);
                }
                return this.G.booleanValue();
            }
            z10 = false;
            valueOf = Boolean.valueOf(z10);
            this.G = valueOf;
            if (valueOf.booleanValue()) {
            }
            return this.G.booleanValue();
        }
        throw new IllegalStateException("AppMeasurement is not initialized");
    }

    public final int g() {
        a2 a2Var = this.f36895r;
        d(a2Var);
        a2Var.i();
        if (this.f36892i.z()) {
            return 1;
        }
        Boolean bool = this.K;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        a2 a2Var2 = this.f36895r;
        d(a2Var2);
        a2Var2.i();
        if (!this.L) {
            return 8;
        }
        i1 i1Var = this.f36893p;
        c(i1Var);
        Boolean x10 = i1Var.x();
        if (x10 != null) {
            if (x10.booleanValue()) {
                return 0;
            }
            return 3;
        }
        Boolean t7 = this.f36892i.t("firebase_analytics_collection_enabled");
        if (t7 != null) {
            if (t7.booleanValue()) {
                return 0;
            }
            return 4;
        }
        Boolean bool2 = this.J;
        if (bool2 != null) {
            if (bool2.booleanValue()) {
                return 0;
            }
            return 5;
        }
        if (this.I == null || this.I.booleanValue()) {
            return 0;
        }
        return 7;
    }

    public final t h() {
        t tVar = this.f36901y;
        if (tVar != null) {
            return tVar;
        }
        throw new IllegalStateException("Component not created");
    }

    public final s i() {
        d(this.D);
        return this.D;
    }

    public final q0 j() {
        b(this.E);
        return this.E;
    }

    public final r0 k() {
        return this.u;
    }

    public final m4 l() {
        b(this.C);
        return this.C;
    }

    public final void m() {
        c(this.f36897t);
    }

    @Override // yb.x2, od.c
    public final Context zza() {
        return this.f36886a;
    }

    @Override // yb.x2
    public final mb.c zzb() {
        return this.f36898v;
    }

    @Override // yb.x2
    public final o1.d zzd() {
        return this.f36891f;
    }

    @Override // yb.x2
    public final w0 zzj() {
        w0 w0Var = this.f36894q;
        d(w0Var);
        return w0Var;
    }

    @Override // yb.x2
    public final a2 zzl() {
        a2 a2Var = this.f36895r;
        d(a2Var);
        return a2Var;
    }
}
