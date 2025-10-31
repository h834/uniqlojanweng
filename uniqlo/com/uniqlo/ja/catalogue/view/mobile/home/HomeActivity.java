package com.uniqlo.ja.catalogue.view.mobile.home;

import an.a0;
import an.b1;
import an.c1;
import an.d1;
import an.e1;
import an.m1;
import an.o1;
import an.s0;
import an.z0;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.lifecycle.k;
import androidx.lifecycle.r0;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.uniqlo.ja.catalogue.App;
import com.uniqlo.ja.catalogue.util.alarmManager.AlarmBroadcastReceiver;
import com.uniqlo.ja.catalogue.view.mobile.home.c;
import com.uniqlo.ja.catalogue.view.mobile.startup.StartupActivity;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import fo.g2;
import fo.t0;
import ij.cq;
import java.util.List;
import java.util.Stack;
import jj.he0;
import ko.f0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lj.d0;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import p9.j0;
import vt.a;
import wi.a;
import ws.g0;
import ws.w0;
import ws.z1;
import yr.h;
import zr.z;

/* compiled from: HomeActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HomeActivity extends i.c implements kp.a, he0, a.b, z0 {
    public static final /* synthetic */ int O = 0;
    public cq A;
    public sn.g B;
    public zk.d C;
    public boolean D;
    public boolean E;
    public int F;
    public aj.h G;
    public aj.h H;
    public aj.h I;
    public aj.h J;
    public AlarmBroadcastReceiver L;
    public AlarmBroadcastReceiver M;

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f10901a;

    /* renamed from: b, reason: collision with root package name */
    public r0.b f10902b;

    /* renamed from: c, reason: collision with root package name */
    public fn.a f10903c;

    /* renamed from: d, reason: collision with root package name */
    public hj.a f10904d;

    /* renamed from: e, reason: collision with root package name */
    public q8.b f10905e;

    /* renamed from: f, reason: collision with root package name */
    public k7.b f10906f;

    /* renamed from: i, reason: collision with root package name */
    public a0 f10907i;

    /* renamed from: p, reason: collision with root package name */
    public hj.j f10908p;

    /* renamed from: q, reason: collision with root package name */
    public q8.w f10909q;

    /* renamed from: r, reason: collision with root package name */
    public List<c1> f10910r;

    /* renamed from: s, reason: collision with root package name */
    public q8.a f10911s;

    /* renamed from: t, reason: collision with root package name */
    public q8.v f10912t;
    public zm.d u;

    /* renamed from: v, reason: collision with root package name */
    public h9.q f10913v;

    /* renamed from: w, reason: collision with root package name */
    public wi.a f10914w;

    /* renamed from: x, reason: collision with root package name */
    public ij.g f10915x;

    /* renamed from: y, reason: collision with root package name */
    public rk.d f10916y;

    /* renamed from: z, reason: collision with root package name */
    public rk.i f10917z;

    @NotNull
    public final xq.a K = new xq.a();

    @NotNull
    public final List<String> N = zr.p.e(ko.w.class.getSimpleName(), f0.class.getSimpleName());

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10918a;

        static {
            int[] iArr = new int[e1.values().length];
            try {
                iArr[e1.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e1.WISHLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e1.NOTIFICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e1.MEMBERSHIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e1.NAVIGATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f10918a = iArr;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b implements wi.c {
        public b() {
        }

        @Override // wi.c
        public final void a(int i10) {
            e1.Companion.getClass();
            e1 a10 = e1.a.a(i10);
            HomeActivity homeActivity = HomeActivity.this;
            ij.g gVar = homeActivity.f10915x;
            if (gVar != null) {
                homeActivity.y().u(a10, gVar.f15082e.findViewWithTag(a10.getTag()));
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            int i10 = HomeActivity.O;
            HomeActivity.this.t();
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            HomeActivity.this.x().H(false, null, null, null);
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<o1, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            int i10 = HomeActivity.O;
            HomeActivity homeActivity = HomeActivity.this;
            homeActivity.getClass();
            if (lj.i.f(homeActivity)) {
                homeActivity.x().G();
            } else {
                homeActivity.x().u(sl.a.CAMERA_BARCODE_READER);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<e1, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(e1 e1Var) {
            sn.u uVar;
            e1 e1Var2 = e1Var;
            HomeActivity homeActivity = HomeActivity.this;
            androidx.lifecycle.h f10 = homeActivity.f().f();
            if (f10 instanceof sn.u) {
                uVar = (sn.u) f10;
            } else {
                uVar = null;
            }
            if (uVar != null) {
                uVar.g(new com.uniqlo.ja.catalogue.view.mobile.home.a(homeActivity, e1Var2));
            } else {
                Intrinsics.c(e1Var2);
                homeActivity.G(e1Var2);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<Integer, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            Integer num2 = num;
            sn.g gVar = HomeActivity.this.B;
            if (gVar != null) {
                Intrinsics.c(num2);
                int intValue = num2.intValue();
                if (intValue > 0) {
                    gVar.a();
                } else if (intValue < 0) {
                    gVar.b();
                }
                return Unit.f21786a;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<Boolean, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            HomeActivity homeActivity = HomeActivity.this;
            sn.g gVar = homeActivity.B;
            if (gVar != null) {
                Intrinsics.c(bool2);
                gVar.f31184b = bool2.booleanValue();
                homeActivity.y().f29745q.c(Boolean.valueOf(bool2.booleanValue()));
                if (bool2.booleanValue()) {
                    sn.g gVar2 = homeActivity.B;
                    if (gVar2 != null) {
                        gVar2.a();
                    } else {
                        Intrinsics.k("helper");
                        throw null;
                    }
                } else {
                    wi.a aVar = homeActivity.f10914w;
                    if (aVar != null) {
                        Fragment f10 = aVar.f();
                        if (f10 != null && !(f10 instanceof dp.m)) {
                            sn.g gVar3 = homeActivity.B;
                            if (gVar3 != null) {
                                gVar3.b();
                            } else {
                                Intrinsics.k("helper");
                                throw null;
                            }
                        }
                    } else {
                        Intrinsics.k("homeFragNavController");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function2<h0, Fragment, Unit> {
        public i() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(h0 h0Var, Fragment fragment) {
            Fragment f10 = fragment;
            Intrinsics.checkNotNullParameter(h0Var, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(f10, "f");
            HomeActivity homeActivity = HomeActivity.this;
            if (!homeActivity.B() && !(f10 instanceof vo.a)) {
                homeActivity.y().f29749v.c(o1.f1589a);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function2<h0, Fragment, Unit> {
        public j() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(h0 h0Var, Fragment fragment) {
            Intrinsics.checkNotNullParameter(h0Var, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(fragment, "<anonymous parameter 1>");
            HomeActivity homeActivity = HomeActivity.this;
            if (homeActivity.E) {
                qf.o.a().b(Boolean.FALSE);
                homeActivity.E = false;
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final k f10928a = new k();

        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<al.b, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(al.b bVar) {
            al.b bVar2 = bVar;
            Long l10 = bVar2.f1191a;
            HomeActivity homeActivity = HomeActivity.this;
            if (l10 != null) {
                bn.b.a(homeActivity, an.o.e(an.o.g(l10.longValue())), an.o.f(an.o.g(bVar2.f1191a.longValue())), "start_live_station_alarm");
            }
            Long l11 = bVar2.f1192b;
            if (l11 != null) {
                bn.b.a(homeActivity, an.o.e(an.o.g(l11.longValue())), an.o.f(an.o.g(l11.longValue())), "end_live_station_alarm");
            }
            zk.d dVar = homeActivity.C;
            if (dVar != null) {
                dVar.f38514s.s(dVar.f38515t);
                homeActivity.K();
                return Unit.f21786a;
            }
            Intrinsics.k("liveStationBannerViewModel");
            throw null;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function1<al.a, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(al.a aVar) {
            al.a aVar2 = aVar;
            HomeActivity homeActivity = HomeActivity.this;
            homeActivity.y().s();
            String str = aVar2.f1189b;
            if (str != null) {
                hj.a.b(homeActivity.u(), str, "click_banner", aVar2.f1190c, 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                hj.j.t(homeActivity.w(), str, "click_banner", aVar2.f1190c, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            }
            fn.a.S(homeActivity.x(), String.valueOf(aVar2.f1188a), null, null, null, null, 126);
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function1<o1, Unit> {
        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            HomeActivity homeActivity = HomeActivity.this;
            aj.h hVar = homeActivity.H;
            if (hVar != null) {
                if (hVar.f1036f) {
                    hVar.j();
                }
                aj.h hVar2 = homeActivity.I;
                if (hVar2 != null) {
                    if (hVar2.f1036f) {
                        hVar2.j();
                    }
                    aj.h hVar3 = homeActivity.G;
                    if (hVar3 != null) {
                        if (hVar3.f1036f) {
                            hVar3.j();
                        }
                        aj.h hVar4 = homeActivity.J;
                        if (hVar4 != null) {
                            if (hVar4.f1036f) {
                                hVar4.j();
                            }
                            return Unit.f21786a;
                        }
                        Intrinsics.k("memberShipToolTip");
                        throw null;
                    }
                    Intrinsics.k("wishListToolTip");
                    throw null;
                }
                Intrinsics.k("navigationToolTip");
                throw null;
            }
            Intrinsics.k("homeToolTip");
            throw null;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final o f10932a = new o();

        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.c(it);
            te.c.a().c(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class p extends ms.j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final p f10933a = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class q extends ms.j implements Function1<sk.r, Unit> {
        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(sk.r rVar) {
            sk.r rVar2 = rVar;
            HomeActivity homeActivity = HomeActivity.this;
            homeActivity.E = true;
            qf.o.a().b(Boolean.TRUE);
            nd.b bVar = rVar2.f31049a;
            if (homeActivity.getLifecycle().b().isAtLeast(k.b.RESUMED)) {
                hj.a.b(homeActivity.u(), "Update", "Display", "UpdateDialog", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                hj.j.t(homeActivity.w(), "update_dialog", "display_dialog", "apk_download_complete_snackbar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                bVar.a(rVar2.f31050b, homeActivity);
                rk.i iVar = homeActivity.f10917z;
                if (iVar != null) {
                    iVar.f29765e.c4();
                } else {
                    Intrinsics.k("flexibleUpdateViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class r extends ms.j implements Function1<Boolean, Unit> {
        public r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            if (Intrinsics.a(bool, Boolean.TRUE)) {
                HomeActivity homeActivity = HomeActivity.this;
                hj.a.b(homeActivity.u(), "Update", "Display", "APKDownloadCompleteSnackbar", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                ij.g gVar = homeActivity.f10915x;
                if (gVar != null) {
                    Snackbar h = Snackbar.h(gVar.G, R.string.text_app_update_snackbar_title, -2);
                    ((SnackbarContentLayout) h.f9442i.getChildAt(0)).getActionView().setTextColor(j0.a.getColor(homeActivity, R.color.secondary_teal));
                    h.j(R.string.text_app_update_snackbar_button, new f4.g(homeActivity, 11));
                    h.l();
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class s extends ms.j implements Function1<Boolean, Unit> {
        public s() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            if (Intrinsics.a(bool, Boolean.TRUE)) {
                ij.g gVar = HomeActivity.this.f10915x;
                if (gVar != null) {
                    Snackbar.h(gVar.G, R.string.text_app_apk_downloading_snackbar_title, -2).l();
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class t extends ms.j implements Function1<e1, Unit> {
        public t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(e1 e1Var) {
            sn.u uVar;
            HomeActivity homeActivity = HomeActivity.this;
            androidx.lifecycle.h f10 = homeActivity.f().f();
            if (f10 instanceof sn.u) {
                uVar = (sn.u) f10;
            } else {
                uVar = null;
            }
            if (uVar != null) {
                uVar.g(new com.uniqlo.ja.catalogue.view.mobile.home.b(homeActivity));
            } else if (homeActivity.f().f() != null) {
                if (homeActivity.isTaskRoot()) {
                    homeActivity.t();
                } else {
                    Intent intent = new Intent(homeActivity, (Class<?>) HomeActivity.class);
                    intent.addFlags(268468224);
                    homeActivity.startActivity(intent);
                }
            }
            homeActivity.y().f29749v.c(o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    /* loaded from: classes2.dex */
    public static final class u extends ms.j implements Function1<o1, Unit> {
        public u() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            HomeActivity homeActivity = HomeActivity.this;
            homeActivity.x().n(homeActivity.y().D);
            if (homeActivity.D) {
                homeActivity.D = false;
            } else {
                hj.a.b(homeActivity.u(), "GlobalNav", "Click", "Search", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                homeActivity.J("search");
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    @es.e(c = "com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity$updateFragmentStatusBarColor$1$2", f = "HomeActivity.kt", l = {950}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class v extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f10939a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f10940b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Fragment f10941c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ HomeActivity f10942d;

        /* compiled from: HomeActivity.kt */
        @es.e(c = "com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity$updateFragmentStatusBarColor$1$2$1", f = "HomeActivity.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class a extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ HomeActivity f10943a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeActivity homeActivity, cs.a<? super a> aVar) {
                super(2, aVar);
                this.f10943a = homeActivity;
            }

            @Override // es.a
            @NotNull
            public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
                return new a(this.f10943a, aVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
                return ((a) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                boolean z10;
                ds.a aVar = ds.a.COROUTINE_SUSPENDED;
                yr.i.b(obj);
                HomeActivity homeActivity = this.f10943a;
                zk.d dVar = homeActivity.C;
                if (dVar != null) {
                    if (dVar.y(zk.e.L4)) {
                        zk.d dVar2 = homeActivity.C;
                        if (dVar2 != null) {
                            if (dVar2.f38514s.f15069b) {
                                z10 = true;
                                homeActivity.L(z10);
                                return Unit.f21786a;
                            }
                        } else {
                            Intrinsics.k("liveStationBannerViewModel");
                            throw null;
                        }
                    }
                    z10 = false;
                    homeActivity.L(z10);
                    return Unit.f21786a;
                }
                Intrinsics.k("liveStationBannerViewModel");
                throw null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(Fragment fragment, HomeActivity homeActivity, cs.a<? super v> aVar) {
            super(2, aVar);
            this.f10941c = fragment;
            this.f10942d = homeActivity;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            v vVar = new v(this.f10941c, this.f10942d, aVar);
            vVar.f10940b = obj;
            return vVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
            return ((v) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x002b, code lost:
        
            r1 = null;
         */
        @Override // es.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Fragment fragment;
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f10939a;
            if (i10 != 0) {
                if (i10 == 1) {
                    yr.i.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                yr.i.b(obj);
                g0 g0Var = (g0) this.f10940b;
                wi.a aVar2 = ((g2) this.f10941c).f14081f0;
                if (aVar2 != null) {
                    fragment = aVar2.f();
                    while (ws.h0.c(g0Var) && (fragment instanceof g2)) {
                        wi.a aVar3 = ((g2) fragment).f14081f0;
                        if (aVar3 != null) {
                            fragment = aVar3.f();
                        }
                    }
                    if (fragment instanceof t0) {
                        dt.c cVar = w0.f35006a;
                        z1 z1Var = bt.q.f7001a;
                        a aVar4 = new a(this.f10942d, null);
                        this.f10939a = 1;
                        if (ws.h.d(this, z1Var, aVar4) == aVar) {
                            return aVar;
                        }
                    }
                }
                fragment = null;
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeActivity.kt */
    @es.e(c = "com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity$updateStatusBarColor$1$1", f = "HomeActivity.kt", l = {983}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class w extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f10944a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f10945b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Fragment f10946c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ HomeActivity f10947d;

        /* compiled from: HomeActivity.kt */
        @es.e(c = "com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity$updateStatusBarColor$1$1$1", f = "HomeActivity.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class a extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ HomeActivity f10948a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeActivity homeActivity, cs.a<? super a> aVar) {
                super(2, aVar);
                this.f10948a = homeActivity;
            }

            @Override // es.a
            @NotNull
            public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
                return new a(this.f10948a, aVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
                return ((a) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                ds.a aVar = ds.a.COROUTINE_SUSPENDED;
                yr.i.b(obj);
                lj.a.b(this.f10948a, true);
                return Unit.f21786a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(Fragment fragment, HomeActivity homeActivity, cs.a<? super w> aVar) {
            super(2, aVar);
            this.f10946c = fragment;
            this.f10947d = homeActivity;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            w wVar = new w(this.f10946c, this.f10947d, aVar);
            wVar.f10945b = obj;
            return wVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
            return ((w) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x002b, code lost:
        
            r1 = null;
         */
        @Override // es.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Fragment fragment;
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f10944a;
            if (i10 != 0) {
                if (i10 == 1) {
                    yr.i.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                yr.i.b(obj);
                g0 g0Var = (g0) this.f10945b;
                wi.a aVar2 = ((g2) this.f10946c).f14081f0;
                if (aVar2 != null) {
                    fragment = aVar2.f();
                    while (ws.h0.c(g0Var) && (fragment instanceof g2)) {
                        wi.a aVar3 = ((g2) fragment).f14081f0;
                        if (aVar3 != null) {
                            fragment = aVar3.f();
                        }
                    }
                    if (fragment instanceof t0) {
                        dt.c cVar = w0.f35006a;
                        z1 z1Var = bt.q.f7001a;
                        a aVar4 = new a(this.f10947d, null);
                        this.f10944a = 1;
                        if (ws.h.d(this, z1Var, aVar4) == aVar) {
                            return aVar;
                        }
                    }
                }
                fragment = null;
            }
            return Unit.f21786a;
        }
    }

    public final void A(Bundle bundle) {
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ij.g gVar = this.f10915x;
        if (gVar != null) {
            wi.a aVar = new wi.a(supportFragmentManager, gVar.C.getId());
            aVar.f34272e = this;
            aVar.f34275i = 0;
            aVar.f34273f = this.N;
            xi.g value = new xi.g(new b());
            Intrinsics.checkNotNullParameter(value, "value");
            aVar.h = value;
            aVar.f34280n = new xi.f(new a.C0500a(), value.f35748b);
            wi.a.k(aVar, bundle);
            this.f10914w = aVar;
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    public final boolean B() {
        vo.a aVar;
        if (getSupportFragmentManager().E().isEmpty()) {
            return false;
        }
        List<Fragment> E = getSupportFragmentManager().E();
        Intrinsics.checkNotNullExpressionValue(E, "getFragments(...)");
        Object A = z.A(E);
        if (A instanceof vo.a) {
            aVar = (vo.a) A;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return false;
        }
        return aVar.D();
    }

    public final void C(@NotNull c1 menuIndex) {
        e1 e1Var;
        Intrinsics.checkNotNullParameter(menuIndex, "menuIndex");
        b1 b1Var = b1.f1312c;
        if (Intrinsics.a(menuIndex, b1Var)) {
            e1Var = e1.MEMBERSHIP;
        } else {
            e1Var = e1.HOME;
        }
        if (y().f29747s.f15070b != e1Var) {
            if (Intrinsics.a(menuIndex, b1Var)) {
                D(e1.MEMBERSHIP);
            } else {
                D(e1.HOME);
            }
        }
    }

    public final void D(@NotNull e1 navigationTab) {
        Intrinsics.checkNotNullParameter(navigationTab, "navigationTab");
        ij.g gVar = this.f10915x;
        if (gVar != null) {
            y().u(navigationTab, gVar.f15082e.findViewWithTag(navigationTab.getTag()));
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    public final void E() {
        wi.a aVar = this.f10914w;
        if (aVar != null) {
            if (aVar.f() instanceof g2) {
                wi.a aVar2 = this.f10914w;
                if (aVar2 != null) {
                    Fragment f10 = aVar2.f();
                    Intrinsics.d(f10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.product.ProductParentFragment");
                    wi.a aVar3 = ((g2) f10).f14081f0;
                    if (aVar3 != null) {
                        try {
                            aVar3.f34280n.d(aVar3.f34271d);
                            return;
                        } catch (Exception unused) {
                            wi.a aVar4 = this.f10914w;
                            if (aVar4 != null) {
                                if (!aVar4.l()) {
                                    wi.a aVar5 = this.f10914w;
                                    if (aVar5 != null) {
                                        aVar5.f34280n.d(aVar5.f34271d);
                                        return;
                                    } else {
                                        Intrinsics.k("homeFragNavController");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            Intrinsics.k("homeFragNavController");
                            throw null;
                        }
                    }
                    return;
                }
                Intrinsics.k("homeFragNavController");
                throw null;
            }
            return;
        }
        Intrinsics.k("homeFragNavController");
        throw null;
    }

    public final void F() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("start_live_station_alarm");
        AlarmBroadcastReceiver alarmBroadcastReceiver = new AlarmBroadcastReceiver(this);
        this.L = alarmBroadcastReceiver;
        registerReceiver(alarmBroadcastReceiver, intentFilter, 4);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("end_live_station_alarm");
        AlarmBroadcastReceiver alarmBroadcastReceiver2 = new AlarmBroadcastReceiver(this);
        this.M = alarmBroadcastReceiver2;
        registerReceiver(alarmBroadcastReceiver2, intentFilter2, 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d A[Catch: Exception -> 0x00aa, TryCatch #0 {Exception -> 0x00aa, blocks: (B:3:0x0003, B:7:0x000c, B:9:0x001c, B:20:0x003d, B:22:0x006d, B:24:0x0079, B:25:0x0098, B:27:0x009c, B:29:0x009f, B:32:0x0045, B:33:0x004d, B:35:0x0057, B:36:0x0061, B:37:0x00a4, B:38:0x00a9), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G(e1 e1Var) {
        Pair pair;
        try {
            if (f().f34272e == null) {
                return false;
            }
            v().x0(e1Var.getIndex());
            wi.a aVar = this.f10914w;
            Pair pair2 = null;
            if (aVar != null) {
                wi.a.r(aVar, e1Var.getIndex());
                int i10 = a.f10918a[e1Var.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            b1 b1Var = b1.f1312c;
                            if (i10 != 4) {
                                if (i10 == 5) {
                                    pair2 = new Pair(b1Var, "navigation");
                                }
                            } else {
                                pair2 = new Pair(b1Var, "membership");
                            }
                            if (pair2 != null) {
                                c1 c1Var = (c1) pair2.f21784a;
                                String str = (String) pair2.f21785b;
                                String str2 = c1Var.f1371b;
                                if (str2 != null) {
                                    hj.a.b(u(), "GlobalNav", "Click", str2, 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                                }
                                if (this.D) {
                                    this.D = false;
                                    return true;
                                }
                                J(str);
                            }
                            return true;
                        }
                        pair = new Pair(d1.f1423c, "message_box");
                    } else {
                        pair = new Pair(an.z.f1904c, "wishlist");
                    }
                } else {
                    pair = new Pair(an.t0.f1613c, "home");
                }
                pair2 = pair;
                if (pair2 != null) {
                }
                return true;
            }
            Intrinsics.k("homeFragNavController");
            throw null;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void H(String str) {
        hj.a.b(u(), "contextual_menu", "click_contextual_menu", str, 0L, null, null, null, null, null, null, null, null, null, null, 131064);
        hj.j.t(w(), "contextual_menu", "click_contextual_menu", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    public final void I(String str, String str2) {
        hj.a.b(u(), "balloontip", "display_balloontip", str, 0L, null, null, null, null, null, str2, null, null, null, null, 129016);
        hj.j.t(w(), "balloontip", "display_balloontip", str, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048552);
    }

    public final void J(String str) {
        hj.j.t(w(), "global_menu", "click_menu", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        if (r2.f38514s.f15069b != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
    
        if (r0.f38514s.f15069b != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0095, code lost:
    
        if (r0.f38514s.f15069b != false) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K() {
        wi.a aVar = this.f10914w;
        if (aVar != null) {
            Fragment f10 = aVar.f();
            if (f10 != null) {
                boolean z10 = true;
                if (f10 instanceof sn.j) {
                    zk.d dVar = this.C;
                    if (dVar != null) {
                        if (dVar.y(zk.e.L1)) {
                            zk.d dVar2 = this.C;
                            if (dVar2 == null) {
                                Intrinsics.k("liveStationBannerViewModel");
                                throw null;
                            }
                        }
                        z10 = false;
                        sn.j jVar = (sn.j) f10;
                        if (jVar.D()) {
                            jVar.E0(z10);
                        }
                        L(z10);
                        return;
                    }
                    Intrinsics.k("liveStationBannerViewModel");
                    throw null;
                }
                if (f10 instanceof ko.w) {
                    if (Intrinsics.a((Boolean) ((ko.w) f10).G0.getValue(), Boolean.TRUE)) {
                        zk.d dVar3 = this.C;
                        if (dVar3 != null) {
                            if (dVar3.y(zk.e.L3)) {
                                zk.d dVar4 = this.C;
                                if (dVar4 == null) {
                                    Intrinsics.k("liveStationBannerViewModel");
                                    throw null;
                                }
                            }
                        } else {
                            Intrinsics.k("liveStationBannerViewModel");
                            throw null;
                        }
                    }
                    z10 = false;
                    L(z10);
                    return;
                }
                if (f10 instanceof t0) {
                    zk.d dVar5 = this.C;
                    if (dVar5 != null) {
                        if (dVar5.y(zk.e.L4)) {
                            zk.d dVar6 = this.C;
                            if (dVar6 == null) {
                                Intrinsics.k("liveStationBannerViewModel");
                                throw null;
                            }
                        }
                        z10 = false;
                        L(z10);
                        return;
                    }
                    Intrinsics.k("liveStationBannerViewModel");
                    throw null;
                }
                if (f10 instanceof g2) {
                    ws.h.c(androidx.lifecycle.s.a(this), w0.f35006a, new v(f10, this, null), 2);
                    return;
                }
                return;
            }
            return;
        }
        Intrinsics.k("homeFragNavController");
        throw null;
    }

    public final void L(boolean z10) {
        Object obj;
        boolean z11;
        wi.a aVar = this.f10914w;
        if (aVar != null) {
            Fragment f10 = aVar.f();
            if (f10 != null) {
                if (z10) {
                    if (f10 instanceof sn.j) {
                        z11 = true;
                    } else {
                        z11 = f10 instanceof t0;
                    }
                    if (z11) {
                        lj.a.b(this, true);
                        obj = Unit.f21786a;
                    } else if (f10 instanceof g2) {
                        obj = ws.h.c(androidx.lifecycle.s.a(this), w0.f35006a, new w(f10, this, null), 2);
                    } else if (f10 instanceof ko.w) {
                        if (Intrinsics.a((Boolean) ((ko.w) f10).G0.getValue(), Boolean.TRUE)) {
                            lj.a.b(this, true);
                        } else {
                            lj.a.b(this, false);
                        }
                        obj = Unit.f21786a;
                    } else {
                        lj.a.b(this, false);
                        obj = Unit.f21786a;
                    }
                } else {
                    if (f10 instanceof sn.j) {
                        lj.a.b(this, true);
                    } else {
                        lj.a.b(this, false);
                    }
                    obj = Unit.f21786a;
                }
                if (obj != null) {
                    return;
                }
            }
            lj.a.b(this, false);
            Unit unit = Unit.f21786a;
            return;
        }
        Intrinsics.k("homeFragNavController");
        throw null;
    }

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f10901a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // an.z0
    public final void d(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.a(action, "start_live_station_alarm")) {
            zk.d dVar = this.C;
            if (dVar != null) {
                dVar.f38515t = true;
                dVar.f38514s.s(true);
                K();
                return;
            }
            Intrinsics.k("liveStationBannerViewModel");
            throw null;
        }
        if (Intrinsics.a(action, "end_live_station_alarm")) {
            zk.d dVar2 = this.C;
            if (dVar2 != null) {
                dVar2.f38515t = false;
                dVar2.f38514s.s(false);
                K();
                Intrinsics.checkNotNullParameter(this, "context");
                Intrinsics.checkNotNullParameter("end_live_station_alarm", "filter");
                Intent intent = new Intent();
                intent.setAction("end_live_station_alarm");
                Object systemService = getSystemService("alarm");
                Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, intent, 1140850688);
                ((AlarmManager) systemService).cancel(broadcast);
                broadcast.cancel();
                return;
            }
            Intrinsics.k("liveStationBannerViewModel");
            throw null;
        }
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f10914w;
        if (aVar != null) {
            if (aVar == null) {
                Intrinsics.k("homeFragNavController");
                throw null;
            }
        } else {
            A(null);
            Unit unit = Unit.f21786a;
            aVar = this.f10914w;
            if (aVar == null) {
                Intrinsics.k("homeFragNavController");
                throw null;
            }
        }
        return aVar;
    }

    @Override // wi.a.b
    public final int g() {
        List<c1> list = this.f10910r;
        if (list != null) {
            return list.size();
        }
        Intrinsics.k("menuIndexes");
        throw null;
    }

    @Override // wi.a.b
    @NotNull
    public final wn.a h(int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            int i11 = sn.j.J0;
                            Intent intent = getIntent();
                            if (intent != null) {
                                z10 = intent.getBooleanExtra("fromOnboarding", false);
                            }
                            sn.j jVar = new sn.j();
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("fromOnboarding", z10);
                            jVar.k0(bundle);
                            return jVar;
                        }
                        return new vo.a();
                    }
                    return new xn.c();
                }
                return new on.a();
            }
            return new vn.b();
        }
        int i12 = sn.j.J0;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            z10 = intent2.getBooleanExtra("fromOnboarding", false);
        }
        sn.j jVar2 = new sn.j();
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("fromOnboarding", z10);
        jVar2.k0(bundle2);
        return jVar2;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 == 1910) {
                int i12 = 0;
                if (intent == null || !intent.getBooleanExtra("exitFromApp", false)) {
                    z10 = false;
                }
                if (z10) {
                    finish();
                    return;
                }
                if (y().f29747s.f15070b == e1.PDP_NAVIGATION) {
                    i12 = e1.NAVIGATION.getIndex();
                } else {
                    e1 e1Var = y().f29747s.f15070b;
                    if (e1Var != null) {
                        i12 = e1Var.getIndex();
                    }
                }
                v().x0(i12);
                return;
            }
            return;
        }
        if (i11 != -1) {
            if (i11 == 0) {
                hj.a.b(u(), "Update", "Click", "CancelButton", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                return;
            }
            return;
        }
        hj.a.b(u(), "Update", "Click", "UpdateButton", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r0.f34280n.d(r0.f34271d) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    @Override // androidx.activity.k, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBackPressed() {
        wi.a aVar;
        sn.u uVar = null;
        if (getOnBackPressedDispatcher().h) {
            androidx.lifecycle.h f10 = f().f();
            if (f10 instanceof sn.u) {
                uVar = (sn.u) f10;
            }
            if (uVar != null) {
                uVar.g(new c());
                return;
            } else {
                super.onBackPressed();
                return;
            }
        }
        wi.a aVar2 = this.f10914w;
        if (aVar2 != null) {
            if (!aVar2.l()) {
                if (f().f34277k.size() != 0) {
                    wi.a f11 = f();
                }
                aVar = this.f10914w;
                if (aVar == null) {
                    if (aVar.l()) {
                        sn.g gVar = this.B;
                        if (gVar != null) {
                            gVar.b();
                            return;
                        } else {
                            Intrinsics.k("helper");
                            throw null;
                        }
                    }
                    return;
                }
                Intrinsics.k("homeFragNavController");
                throw null;
            }
            super.onBackPressed();
            aVar = this.f10914w;
            if (aVar == null) {
            }
        } else {
            Intrinsics.k("homeFragNavController");
            throw null;
        }
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String str2;
        super.onCreate(bundle);
        q8.a aVar = this.f10911s;
        if (aVar != null) {
            int i10 = 3;
            boolean z10 = false;
            if (a8.c.a(aVar)) {
                Application application = getApplication();
                Intrinsics.d(application, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.App");
                ((App) application).f().x();
                b.a aVar2 = new b.a(this, R.style.CustomDialog);
                AlertController.b bVar = aVar2.f2134a;
                bVar.f2115f = "The app cannot be used due to errors with internal data. Please delete the UNIQLO app and install it again. We apologize for any inconvenience this may cause, and thank you for your understanding.";
                bVar.f2121m = false;
                aVar2.setPositiveButton(R.string.text_ok, new j0(this, i10)).create().show();
                return;
            }
            q8.a aVar3 = this.f10911s;
            if (aVar3 != null) {
                if (aVar3.P()) {
                    zm.d dVar = this.u;
                    if (dVar != null) {
                        dVar.K1();
                        finish();
                    } else {
                        Intrinsics.k("startUseCase");
                        throw null;
                    }
                }
                h1.v c10 = h1.g.c(this, R.layout.activity_home);
                Intrinsics.c(c10);
                ij.g gVar = (ij.g) c10;
                this.f10915x = gVar;
                cq layoutBottomNavigation = gVar.F;
                Intrinsics.checkNotNullExpressionValue(layoutBottomNavigation, "layoutBottomNavigation");
                this.A = layoutBottomNavigation;
                r0.b bVar2 = this.f10902b;
                if (bVar2 != null) {
                    rk.d dVar2 = (rk.d) new r0(this, bVar2).a(rk.d.class);
                    Intrinsics.checkNotNullParameter(dVar2, "<set-?>");
                    this.f10916y = dVar2;
                    r0.b bVar3 = this.f10902b;
                    if (bVar3 != null) {
                        this.f10917z = (rk.i) new r0(this, bVar3).a(rk.i.class);
                        r0.b bVar4 = this.f10902b;
                        if (bVar4 != null) {
                            this.C = (zk.d) new r0(this, bVar4).a(zk.d.class);
                            androidx.lifecycle.k lifecycle = getLifecycle();
                            rk.i iVar = this.f10917z;
                            if (iVar != null) {
                                lifecycle.a(iVar);
                                ij.g gVar2 = this.f10915x;
                                if (gVar2 != null) {
                                    gVar2.n0(y());
                                    this.G = new com.uniqlo.ja.catalogue.view.mobile.home.c(c.a.WISHLIST).a(this, this);
                                    this.H = new com.uniqlo.ja.catalogue.view.mobile.home.c(c.a.HOME).a(this, this);
                                    this.I = new com.uniqlo.ja.catalogue.view.mobile.home.c(c.a.NAVIGATION).a(this, this);
                                    this.J = new com.uniqlo.ja.catalogue.view.mobile.home.c(c.a.MEMBERSHIP).a(this, this);
                                    e1.a aVar4 = e1.Companion;
                                    int t02 = v().t0();
                                    aVar4.getClass();
                                    e1 a10 = e1.a.a(t02);
                                    if (a10 == e1.Default) {
                                        a10 = e1.HOME;
                                        v().x0(a10.getIndex());
                                    }
                                    lj.g.d(y().f29747s, a10);
                                    hj.j w10 = w();
                                    String str3 = Build.VERSION.RELEASE;
                                    if (str3 == null || kotlin.text.n.k(str3)) {
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        w10.w("os_version", str3);
                                    }
                                    h9.q qVar = this.f10913v;
                                    if (qVar != null) {
                                        w10.w("uniqlo_pay_status", qVar.l());
                                        String str4 = "enabled";
                                        if (new h0.r(getApplicationContext()).a()) {
                                            str = "enabled";
                                        } else {
                                            str = "disabled";
                                        }
                                        w10.w("notification_status", str);
                                        if (!lj.i.g(this)) {
                                            str4 = "disabled";
                                        }
                                        w10.w("location_usage_status", str4);
                                        q8.a aVar5 = this.f10911s;
                                        if (aVar5 != null) {
                                            if (aVar5.j()) {
                                                str2 = "linkaged";
                                            } else {
                                                str2 = "unlinkaged";
                                            }
                                            w10.w("linkage_status", str2);
                                            q8.a aVar6 = this.f10911s;
                                            if (aVar6 != null) {
                                                w10.w("app_member_id", aVar6.E());
                                                w10.u(v().y());
                                                w10.x(v().i());
                                                rk.i iVar2 = this.f10917z;
                                                if (iVar2 != null) {
                                                    hr.h0 r10 = iVar2.f29767i.r(vq.b.a());
                                                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                    cr.k e10 = or.c.e(r10, o.f10932a, p.f10933a, new q());
                                                    xq.a aVar7 = this.K;
                                                    or.a.a(e10, aVar7);
                                                    rk.i iVar3 = this.f10917z;
                                                    if (iVar3 != null) {
                                                        hr.h0 r11 = iVar3.f29768p.r(vq.b.a());
                                                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                        or.a.a(or.c.h(r11, null, null, new r(), 3), aVar7);
                                                        rk.i iVar4 = this.f10917z;
                                                        if (iVar4 != null) {
                                                            hr.h0 r12 = iVar4.f29769q.j().r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                            or.a.a(or.c.h(r12, null, null, new s(), 3), aVar7);
                                                            rk.d y10 = y();
                                                            or.a.a(or.c.h(a0.a.h(y10.f29740d.S0(), "observeOn(...)"), null, null, new rk.c(y10), 3), y10.G);
                                                            hr.h0 r13 = y().f29748t.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                            or.a.a(or.c.h(r13, null, null, new t(), 3), aVar7);
                                                            hr.h0 r14 = y().f29750w.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                            or.a.a(or.c.h(r14, null, null, new u(), 3), aVar7);
                                                            hr.h0 r15 = y().f29751x.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                            or.a.a(or.c.h(r15, null, null, new d(), 3), aVar7);
                                                            hr.h0 r16 = y().f29752y.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                            or.a.a(or.c.h(r16, null, null, new e(), 3), aVar7);
                                                            hr.h0 r17 = y().u.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                                            or.a.a(or.c.h(r17, null, null, new f(), 3), aVar7);
                                                            ij.g gVar3 = this.f10915x;
                                                            if (gVar3 != null) {
                                                                LinearLayout layoutBottom = gVar3.E;
                                                                Intrinsics.checkNotNullExpressionValue(layoutBottom, "layoutBottom");
                                                                this.B = new sn.g(layoutBottom);
                                                                hr.h0 r18 = y().f29744p.r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                                                or.a.a(or.c.h(r18, null, null, new g(), 3), aVar7);
                                                                ij.g gVar4 = this.f10915x;
                                                                if (gVar4 != null) {
                                                                    or.a.a(or.c.h(gVar4.D.getShownKeyboard(), null, null, new h(), 3), aVar7);
                                                                    getSupportFragmentManager().U(new s0(null, null, new i(), new j(), 31487), true);
                                                                    zk.d dVar3 = this.C;
                                                                    if (dVar3 != null) {
                                                                        hr.h0 r19 = dVar3.f38512q.r(vq.b.a());
                                                                        Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
                                                                        or.a.a(or.c.h(r19, k.f10928a, null, new l(), 2), aVar7);
                                                                        zk.d dVar4 = this.C;
                                                                        if (dVar4 != null) {
                                                                            hr.h0 r20 = dVar4.f38513r.r(vq.b.a());
                                                                            Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
                                                                            or.a.a(or.c.h(r20, null, null, new m(), 3), aVar7);
                                                                            A(bundle);
                                                                            Intent intent = getIntent();
                                                                            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                                                                            z(intent);
                                                                            y().f29740d.c5();
                                                                            zk.d dVar5 = this.C;
                                                                            if (dVar5 != null) {
                                                                                dVar5.f38511p.f0();
                                                                                hr.h0 r21 = y().F.r(vq.b.a());
                                                                                Intrinsics.checkNotNullExpressionValue(r21, "observeOn(...)");
                                                                                or.a.a(or.c.h(r21, null, null, new n(), 3), aVar7);
                                                                                return;
                                                                            }
                                                                            Intrinsics.k("liveStationBannerViewModel");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("liveStationBannerViewModel");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("liveStationBannerViewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("binding");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("binding");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("flexibleUpdateViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("flexibleUpdateViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("flexibleUpdateViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("accountPreferences");
                                            throw null;
                                        }
                                        Intrinsics.k("accountPreferences");
                                        throw null;
                                    }
                                    Intrinsics.k("paymentDataManager");
                                    throw null;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                            Intrinsics.k("flexibleUpdateViewModel");
                            throw null;
                        }
                        Intrinsics.k("viewModelFactory");
                        throw null;
                    }
                    Intrinsics.k("viewModelFactory");
                    throw null;
                }
                Intrinsics.k("viewModelFactory");
                throw null;
            }
            Intrinsics.k("accountPreferences");
            throw null;
        }
        Intrinsics.k("accountPreferences");
        throw null;
    }

    @Override // i.c, androidx.fragment.app.v, android.app.Activity
    public final void onDestroy() {
        this.K.d();
        y().s();
        super.onDestroy();
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        vt.a.f33658a.a("onNewIntent", new Object[0]);
        z(intent);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Integer num;
        Intrinsics.checkNotNullParameter(item, "item");
        a.C0488a c0488a = vt.a.f33658a;
        Stack<Fragment> g4 = f().g();
        if (g4 != null) {
            num = Integer.valueOf(g4.size());
        } else {
            num = null;
        }
        int i10 = 0;
        c0488a.a("onOptionsItemSelected : " + num, new Object[0]);
        if (item.getItemId() == 16908332) {
            Stack<Fragment> g10 = f().g();
            if (g10 != null) {
                i10 = g10.size();
            }
            boolean z10 = f().f() instanceof com.uniqlo.ja.catalogue.view.mobile.web.a;
            if (i10 > 0 && !z10) {
                wi.a f10 = f();
                f10.f34280n.d(f10.f34271d);
                return true;
            }
            super.onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.v, android.app.Activity
    public final void onPause() {
        y().s();
        super.onPause();
        unregisterReceiver(this.L);
        unregisterReceiver(this.M);
    }

    @Override // androidx.fragment.app.v, android.app.Activity
    public final void onResume() {
        super.onResume();
        F();
    }

    @Override // androidx.activity.k, h0.e, android.app.Activity
    public final void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        wi.a aVar = this.f10914w;
        if (aVar != null) {
            aVar.m(outState);
        } else {
            Intrinsics.k("homeFragNavController");
            throw null;
        }
    }

    @Override // i.c, androidx.fragment.app.v, android.app.Activity
    public final void onStart() {
        super.onStart();
        String action = getIntent().getAction();
        String packageName = getPackageName();
        List<String> list = StartupActivity.f11061f;
        if (Intrinsics.a(action, packageName + "." + ((Object) list.get(0)))) {
            rk.d y10 = y();
            e1 e1Var = e1.MEMBERSHIP;
            lj.g.d(y10.f29747s, e1Var);
            G(e1Var);
            H("membership");
        } else {
            if (Intrinsics.a(action, getPackageName() + "." + ((Object) list.get(1)))) {
                lj.g.d(y().f29747s, e1.HOME);
                wi.a aVar = this.f10914w;
                if (aVar != null) {
                    if (!(aVar.f() instanceof com.uniqlo.ja.catalogue.view.mobile.productsearch.a)) {
                        D(e1.NAVIGATION);
                        ws.h.c(androidx.lifecycle.s.a(this), null, new sn.f(this, null), 3);
                    }
                    H("item_search");
                } else {
                    Intrinsics.k("homeFragNavController");
                    throw null;
                }
            } else {
                if (Intrinsics.a(action, getPackageName() + "." + ((Object) list.get(2)))) {
                    lj.g.d(y().f29747s, e1.HOME);
                    wi.a aVar2 = this.f10914w;
                    if (aVar2 != null) {
                        if (!(aVar2.f() instanceof dp.m)) {
                            x().r();
                        }
                        H("order_history");
                    } else {
                        Intrinsics.k("homeFragNavController");
                        throw null;
                    }
                } else {
                    if (Intrinsics.a(action, getPackageName() + "." + ((Object) list.get(3)))) {
                        lj.g.d(y().f29747s, e1.HOME);
                        wi.a aVar3 = this.f10914w;
                        if (aVar3 != null) {
                            if (!(aVar3.f() instanceof com.uniqlo.ja.catalogue.view.mobile.web.a)) {
                                x().M();
                            }
                            H("store_locator");
                        } else {
                            Intrinsics.k("homeFragNavController");
                            throw null;
                        }
                    }
                }
            }
        }
        if (!Intrinsics.a(an.t0.f1613c, m1.f1585c)) {
            rk.d y11 = y();
            xq.b m4 = y11.f29740d.t2().k(vq.b.a()).l().m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, y11.G);
        }
        F();
    }

    public final void t() {
        try {
            h.a aVar = yr.h.f37737b;
            wi.a f10 = f();
            f10.b(f10.f34271d);
            Unit unit = Unit.f21786a;
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            yr.i.a(th2);
        }
    }

    @NotNull
    public final hj.a u() {
        hj.a aVar = this.f10904d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("analyticsManager");
        throw null;
    }

    @NotNull
    public final q8.v v() {
        q8.v vVar = this.f10912t;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.k("commonPreferences");
        throw null;
    }

    @NotNull
    public final hj.j w() {
        hj.j jVar = this.f10908p;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.k("firebaseAnalyticsManager");
        throw null;
    }

    @NotNull
    public final fn.a x() {
        fn.a aVar = this.f10903c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("navigator");
        throw null;
    }

    @NotNull
    public final rk.d y() {
        rk.d dVar = this.f10916y;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    public final void z(Intent intent) {
        Uri uri;
        a.C0488a c0488a = vt.a.f33658a;
        c0488a.f(a0.a.k("handleIntent: ", d0.a(intent)), new Object[0]);
        if (intent.getBooleanExtra("isDeeplink", d0.b(intent))) {
            String stringExtra = intent.getStringExtra("DeeplinkMessageId");
            String stringExtra2 = intent.getStringExtra("DeeplinkMessageDeliveryId");
            this.E = true;
            qf.o.a().b(Boolean.TRUE);
            hj.a.b(u(), "PushNotification", "Click", null, 0L, null, stringExtra, null, null, null, null, null, null, stringExtra2, null, 98172);
            hj.j.t(w(), "push_notification", "click_message", stringExtra2, null, null, null, null, null, null, null, null, null, null, null, null, null, intent.getStringExtra("DeeplinkDeliveryIdType"), null, null, 917496);
            String stringExtra3 = intent.getStringExtra("DeeplinkData");
            c0488a.a("handleDeeplink", new Object[0]);
            fn.a x10 = x();
            a0 a0Var = this.f10907i;
            if (a0Var != null) {
                k7.b bVar = this.f10906f;
                if (bVar != null) {
                    an.m mVar = new an.m(new sn.n(x10, this, a0Var, bVar, null));
                    if (stringExtra3 == null || (uri = Uri.parse(stringExtra3)) == null) {
                        uri = Uri.EMPTY;
                    }
                    Intrinsics.c(uri);
                    mVar.a(uri);
                    r0.b bVar2 = this.f10902b;
                    if (bVar2 != null) {
                        ((lk.c) new r0(this, bVar2).a(lk.c.class)).f22557p.v3(stringExtra);
                        return;
                    } else {
                        Intrinsics.k("viewModelFactory");
                        throw null;
                    }
                }
                Intrinsics.k("endpoint");
                throw null;
            }
            Intrinsics.k("featureFlagsConfiguration");
            throw null;
        }
        int intExtra = intent.getIntExtra("bottomNavigationPosition", -1);
        if (intExtra != -1) {
            List<c1> list = this.f10910r;
            if (list != null) {
                if (intExtra < list.size()) {
                    this.D = true;
                    e1.Companion.getClass();
                    D(e1.a.a(intExtra));
                }
            } else {
                Intrinsics.k("menuIndexes");
                throw null;
            }
        }
        String stringExtra4 = intent.getStringExtra("fromToolbarReselectionClick");
        if (o0.f(stringExtra4)) {
            t();
            e1 e1Var = e1.WISHLIST;
            if (Intrinsics.a(stringExtra4, e1Var.getTag())) {
                D(e1Var);
            } else {
                e1 e1Var2 = e1.NOTIFICATION;
                if (Intrinsics.a(stringExtra4, e1Var2.getTag())) {
                    D(e1Var2);
                } else {
                    e1 e1Var3 = e1.MEMBERSHIP;
                    if (Intrinsics.a(stringExtra4, e1Var3.getTag())) {
                        D(e1Var3);
                    } else if (Intrinsics.a(stringExtra4, e1.PDP_NAVIGATION.getTag())) {
                        D(e1.NAVIGATION);
                    }
                }
            }
        }
        y();
        intent.getBooleanExtra("isBalloonToolTipShown", false);
    }
}
