package com.uniqlo.ja.catalogue;

import a8.f0;
import ag.x;
import an.a0;
import an.c2;
import an.r1;
import android.app.ActivityManager;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Process;
import androidx.work.a;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.jakewharton.processphoenix.ProcessPhoenix;
import com.uniqlo.ja.catalogue.notification.FcmWorker;
import dagger.android.DispatchingAndroidInjector;
import fe.f;
import g9.h;
import hj.j;
import hr.i0;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jj.t9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import nj.g;
import nj.h;
import org.jetbrains.annotations.NotNull;
import q8.a1;
import q8.v;
import xd.c0;
import xe.w;

/* compiled from: App.kt */
@Metadata
/* loaded from: classes2.dex */
public final class App extends Application implements kp.a, a.b {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f10618y = 0;

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f10619a;

    /* renamed from: b, reason: collision with root package name */
    public hj.a f10620b;

    /* renamed from: c, reason: collision with root package name */
    public j f10621c;

    /* renamed from: d, reason: collision with root package name */
    public zm.d f10622d;

    /* renamed from: e, reason: collision with root package name */
    public h f10623e;

    /* renamed from: f, reason: collision with root package name */
    public f0 f10624f;

    /* renamed from: i, reason: collision with root package name */
    public a1 f10625i;

    /* renamed from: p, reason: collision with root package name */
    public hj.d f10626p;

    /* renamed from: q, reason: collision with root package name */
    public hj.b f10627q;

    /* renamed from: r, reason: collision with root package name */
    public k7.a f10628r;

    /* renamed from: s, reason: collision with root package name */
    public g f10629s;

    /* renamed from: t, reason: collision with root package name */
    public a0 f10630t;
    public q8.a u;

    /* renamed from: v, reason: collision with root package name */
    public v f10631v;

    /* renamed from: w, reason: collision with root package name */
    public g9.h f10632w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final xq.a f10633x = new xq.a();

    /* compiled from: App.kt */
    /* loaded from: classes2.dex */
    public static final class a implements h.a {
        public a() {
        }

        @Override // g9.h.a
        public final void a(@NotNull String category, @NotNull String action, String str) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(action, "action");
            j.t(App.this.e(), category, action, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }

        @Override // g9.h.a
        public final void b() {
            Intrinsics.checkNotNullParameter("on_boarding", "contentType");
            Intrinsics.checkNotNullParameter("uniqlo_pay", "itemId");
            App.this.e().r("uniqlo_pay");
        }

        @Override // g9.h.a
        public final void c(boolean z10, boolean z11) {
            String str;
            j e10 = App.this.e();
            if (z10) {
                str = "/app/uqpay/sms_auth/input/phone_number";
            } else if (z11) {
                str = "/app/uqpay/sms_auth/input/sms_code";
            } else {
                str = null;
            }
            String str2 = str;
            if (str2 != null) {
                j.j(e10, str2, null, null, null, null, null, "uniqlo_pay", null, 190);
            }
        }

        @Override // g9.h.a
        public final void d(@NotNull String screen) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            App app = App.this;
            hj.a d5 = app.d();
            HashMap<String, Integer> hashMap = hj.a.f15899e;
            d5.d(screen, null);
            j e10 = app.e();
            Intrinsics.checkNotNullParameter(screen, "screen");
            j.j(e10, "/app/".concat(screen), null, null, null, null, null, "uniqlo_pay", null, 190);
        }

        @Override // g9.h.a
        public final void e() {
            Intrinsics.checkNotNullParameter("on_boarding", "contentType");
            Intrinsics.checkNotNullParameter("uniqlo_pay", "itemId");
            App.this.e().s("uniqlo_pay");
        }

        @Override // g9.h.a
        public final void f(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            x.l(str, "category", str2, "action", str3, "label");
            hj.a.b(App.this.d(), str, str2, str3, 0L, null, null, null, null, null, null, null, null, null, null, 131064);
        }

        @Override // g9.h.a
        public final void g(@NotNull String analyticsPayStatus) {
            Intrinsics.checkNotNullParameter(analyticsPayStatus, "analyticsPayStatus");
            App.this.e().w("uniqlo_pay_status", analyticsPayStatus);
        }
    }

    /* compiled from: App.kt */
    /* loaded from: classes2.dex */
    public static final class b implements h.b {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ te.c f10636b;

        public b(te.c cVar) {
            this.f10636b = cVar;
        }

        @Override // g9.h.b
        public final void a(String str, String str2, String str3, @NotNull Exception exception) {
            boolean z10;
            Intrinsics.checkNotNullParameter(exception, "exception");
            String e10 = App.this.c().e();
            boolean g4 = o0.g(e10);
            te.c cVar = this.f10636b;
            if (!g4) {
                if (e10.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    w wVar = cVar.f31687a;
                    wVar.f35652o.f37513a.a(new s1.b(e10, 7, wVar));
                    cVar.d("UserId", e10);
                }
            }
            cVar.d("Title", "title");
            if (str != null) {
                cVar.d("Message", str);
            }
            if (str2 != null) {
                cVar.d("LocalizedDescription", str2);
            }
            if (str3 != null) {
                cVar.d("AdditionalInfo", str3);
            }
            cVar.c(exception);
        }
    }

    /* compiled from: App.kt */
    /* loaded from: classes2.dex */
    public static final class c<T, R> implements yq.j {
        public c() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            String token = (String) obj;
            Intrinsics.checkNotNullParameter(token, "token");
            nj.h hVar = App.this.f10623e;
            if (hVar != null) {
                return hVar.M2(token, true);
            }
            Intrinsics.k("notificationUseCase");
            throw null;
        }
    }

    /* compiled from: App.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<Exception, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f10638a = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Exception exc) {
            Exception it = exc;
            Intrinsics.checkNotNullParameter(it, "it");
            te.c.a().c(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: App.kt */
    /* loaded from: classes2.dex */
    public static final class e implements hj.g {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ te.c f10640b;

        public e(te.c cVar) {
            this.f10640b = cVar;
        }

        @Override // hj.g
        public final void a(String str, @NotNull Exception exception) {
            boolean z10;
            Intrinsics.checkNotNullParameter(exception, "exception");
            String e10 = App.this.c().e();
            boolean g4 = o0.g(e10);
            te.c cVar = this.f10640b;
            if (!g4) {
                if (e10.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    w wVar = cVar.f31687a;
                    wVar.f35652o.f37513a.a(new s1.b(e10, 7, wVar));
                    cVar.d("UserId", e10);
                }
            }
            cVar.d("Title", "Failed encrypting user ID");
            if (str != null) {
                cVar.d("Message", str);
            }
            cVar.c(exception);
        }
    }

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f10619a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("dispatchingAndroidInjector");
        throw null;
    }

    @Override // androidx.work.a.b
    @NotNull
    public final androidx.work.a b() {
        a.C0057a c0057a = new a.C0057a();
        g workerFactory = this.f10629s;
        if (workerFactory != null) {
            Intrinsics.checkNotNullParameter(workerFactory, "workerFactory");
            c0057a.f5986a = workerFactory;
            return new androidx.work.a(c0057a);
        }
        Intrinsics.k("fcmWorkerFactory");
        throw null;
    }

    @NotNull
    public final q8.a c() {
        q8.a aVar = this.u;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("accountPreferences");
        throw null;
    }

    @NotNull
    public final hj.a d() {
        hj.a aVar = this.f10620b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("analyticsManager");
        throw null;
    }

    @NotNull
    public final j e() {
        j jVar = this.f10621c;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.k("firebaseAnalyticsManager");
        throw null;
    }

    @NotNull
    public final zm.d f() {
        zm.d dVar = this.f10622d;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.k("startUseCase");
        throw null;
    }

    @Override // android.app.Application
    public final void onCreate() {
        boolean z10;
        Boolean a10;
        super.onCreate();
        rr.a.f30055a = gj.a.f14799a;
        Intrinsics.checkNotNullParameter(this, "context");
        int i10 = ProcessPhoenix.f10505a;
        int myPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) getSystemService("activity")).getRunningAppProcesses();
        boolean z11 = false;
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid && runningAppProcessInfo.processName.endsWith(":phoenix")) {
                    z10 = true;
                    break;
                }
            }
        }
        z10 = false;
        if (z10) {
            vt.a.f33658a.e(new Object[0]);
            return;
        }
        Intrinsics.checkNotNullParameter(this, "app");
        t9 t9Var = new t9(this);
        this.f10619a = t9Var.e();
        this.f10620b = t9Var.I.get();
        this.f10621c = t9Var.J.get();
        this.f10622d = t9Var.q();
        this.f10623e = t9Var.p();
        this.f10624f = t9Var.f19731h0.get();
        this.f10625i = t9Var.F.get();
        this.f10626p = t9Var.V0.get();
        this.f10627q = t9Var.W0.get();
        this.f10628r = t9Var.X0.get();
        com.uniqlo.ja.catalogue.notification.a aVar = t9Var.Z0;
        c0.a(FcmWorker.class, aVar);
        this.f10629s = new g(xd.o0.l(1, new Object[]{FcmWorker.class, aVar}, null));
        this.f10630t = t9Var.H.get();
        this.u = t9Var.D.get();
        this.f10631v = t9Var.N0.get();
        this.f10632w = t9Var.Q0.get();
        registerActivityLifecycleCallbacks(new an.g(new jj.d(this)));
        te.c a11 = te.c.a();
        w wVar = a11.f31687a;
        Boolean bool = Boolean.TRUE;
        xe.a0 a0Var = wVar.f35640b;
        synchronized (a0Var) {
            if (bool != null) {
                try {
                    a0Var.f35546f = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (bool != null) {
                a10 = bool;
            } else {
                f fVar = a0Var.f35542b;
                fVar.a();
                a10 = a0Var.a(fVar.f13782a);
            }
            a0Var.f35547g = a10;
            SharedPreferences.Editor edit = a0Var.f35541a.edit();
            if (bool != null) {
                edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            } else {
                edit.remove("firebase_crashlytics_collection_enabled");
            }
            edit.apply();
            synchronized (a0Var.f35543c) {
                if (a0Var.b()) {
                    if (!a0Var.f35545e) {
                        a0Var.f35544d.trySetResult(null);
                        a0Var.f35545e = true;
                    }
                } else if (a0Var.f35545e) {
                    a0Var.f35544d = new TaskCompletionSource<>();
                    a0Var.f35545e = false;
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(a11, "also(...)");
        e listener = new e(a11);
        a1 regionPreferences = this.f10625i;
        if (regionPreferences != null) {
            Intrinsics.checkNotNullParameter(regionPreferences, "regionPreferences");
            ac.g.f451b = regionPreferences;
            hj.a d5 = d();
            Intrinsics.checkNotNullParameter(listener, "listener");
            d5.f15903d = listener;
            j e10 = e();
            Intrinsics.checkNotNullParameter(listener, "listener");
            e10.f15952d = listener;
            hj.b bVar = this.f10627q;
            if (bVar != null) {
                bVar.c(this);
                a0 a0Var2 = this.f10630t;
                if (a0Var2 != null) {
                    if (a0Var2.e1()) {
                        g9.h hVar = this.f10632w;
                        if (hVar != null) {
                            hVar.f14694b = new a();
                            if (hVar != null) {
                                b crashlyticsListener = new b(a11);
                                Intrinsics.checkNotNullParameter(crashlyticsListener, "crashlyticsListener");
                                hVar.f14695c = crashlyticsListener;
                            } else {
                                Intrinsics.k("paymentHelper");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("paymentHelper");
                            throw null;
                        }
                    }
                    j e11 = e();
                    q8.a aVar2 = e11.f15950b;
                    String e12 = aVar2.e();
                    String E = aVar2.E();
                    StringBuilder sb2 = new StringBuilder();
                    if (o0.g(e12)) {
                        sb2.append(e12.length() + "-digit member ID detected from sub \n");
                    }
                    if (o0.g(E)) {
                        sb2.append(E.length() + "-digit member ID detected from guestSub");
                    }
                    String sb3 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
                    if (sb3.length() > 0) {
                        z11 = true;
                    }
                    if (z11) {
                        hj.g gVar = e11.f15952d;
                        if (gVar != null) {
                            gVar.a(sb3, new Exception());
                        } else {
                            Intrinsics.k("crashlyticsListener");
                            throw null;
                        }
                    } else {
                        String i11 = o0.i(e12);
                        if (i11 != null) {
                            E = i11;
                        }
                        String i12 = o0.i(E);
                        if (i12 != null) {
                            e11.f15949a.f9829a.zzd(i12);
                        }
                    }
                    if (!a8.c.a(c())) {
                        a0 a0Var3 = this.f10630t;
                        if (a0Var3 != null) {
                            if ((a0Var3 instanceof c2) && !c().Z()) {
                                c().y(true);
                            } else {
                                f().p1(Intrinsics.a("uq", r1.PL.getCode()));
                            }
                            xq.b m4 = new hr.v(f().n5().i(5000L, TimeUnit.MILLISECONDS), new c()).f(new l7.b(this, 8)).l().m();
                            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                            or.a.a(m4, this.f10633x);
                        } else {
                            Intrinsics.k("featureFlagsConfiguration");
                            throw null;
                        }
                    }
                    k7.a aVar3 = this.f10628r;
                    if (aVar3 != null) {
                        tr.b bVar2 = aVar3.f20609b;
                        bVar2.getClass();
                        i0 i0Var = new i0(bVar2);
                        Intrinsics.checkNotNullExpressionValue(i0Var, "onErrorComplete(...)");
                        or.a.a(or.c.h(i0Var, null, null, d.f10638a, 3), this.f10633x);
                        return;
                    }
                    Intrinsics.k("dataErrorObserver");
                    throw null;
                }
                Intrinsics.k("featureFlagsConfiguration");
                throw null;
            }
            Intrinsics.k("appsFlyerManager");
            throw null;
        }
        Intrinsics.k("regionPreferences");
        throw null;
    }
}
