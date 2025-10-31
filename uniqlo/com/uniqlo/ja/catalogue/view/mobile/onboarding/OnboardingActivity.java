package com.uniqlo.ja.catalogue.view.mobile.onboarding;

import an.o1;
import an.p;
import an.r;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.r0;
import ar.a;
import b8.d;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import h1.v;
import hj.j;
import hr.h0;
import hr.l;
import hr.w0;
import ij.k;
import ir.f;
import java.util.concurrent.TimeUnit;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.n;
import lj.s0;
import ms.y;
import ol.s;
import org.jetbrains.annotations.NotNull;
import zn.m;
import zn.o;
import zn.q;
import zn.u;

/* compiled from: OnboardingActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class OnboardingActivity extends i.c implements kp.a, je0 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f11002t = 0;

    /* renamed from: a, reason: collision with root package name */
    public fn.a f11003a;

    /* renamed from: b, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f11004b;

    /* renamed from: c, reason: collision with root package name */
    public r0.b f11005c;

    /* renamed from: d, reason: collision with root package name */
    public hj.b f11006d;

    /* renamed from: e, reason: collision with root package name */
    public r f11007e;

    /* renamed from: f, reason: collision with root package name */
    public j f11008f;

    /* renamed from: i, reason: collision with root package name */
    public s f11009i;

    /* renamed from: p, reason: collision with root package name */
    public k f11010p;

    /* renamed from: q, reason: collision with root package name */
    public u f11011q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final xq.a f11012r = new xq.a();

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final f.c<String[]> f11013s;

    /* compiled from: OnboardingActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            s sVar = OnboardingActivity.this.f11009i;
            if (sVar != null) {
                sVar.f26677s.c(o1.f1589a);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: OnboardingActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            s sVar = OnboardingActivity.this.f11009i;
            if (sVar != null) {
                sVar.f26677s.c(o1.f1589a);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: OnboardingActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            s sVar = OnboardingActivity.this.f11009i;
            if (sVar != null) {
                sVar.f26677s.c(o1.f1589a);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    public OnboardingActivity() {
        a aVar = new a();
        b bVar = new b();
        c cVar = new c();
        Intrinsics.checkNotNullParameter(this, "<this>");
        f.c<String[]> registerForActivityResult = registerForActivityResult(new g.c(), new n(aVar, this, bVar, cVar));
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.f11013s = registerForActivityResult;
    }

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f11004b;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.je0
    public final boolean b() {
        return false;
    }

    @Override // jj.je0
    public final boolean e() {
        return true;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 11 && i11 == -1) {
            k kVar = this.f11010p;
            if (kVar != null) {
                View view = kVar.f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                String text = getString(R.string.text_login_complete);
                Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(text, "text");
                Snackbar i12 = Snackbar.i(view, text, -1);
                Intrinsics.checkNotNullExpressionValue(i12, "make(...)");
                Intrinsics.checkNotNullParameter(i12, "<this>");
                ((TextView) i12.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
                i12.l();
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        l a10;
        l a11;
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.activity_onboarding);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        this.f11010p = (k) c10;
        r0.b bVar = this.f11005c;
        if (bVar != null) {
            s sVar = (s) new r0(this, bVar).a(s.class);
            this.f11009i = sVar;
            k kVar = this.f11010p;
            if (kVar != null) {
                if (sVar != null) {
                    kVar.n0(sVar);
                    if (Build.VERSION.SDK_INT >= 33) {
                        k kVar2 = this.f11010p;
                        if (kVar2 != null) {
                            View view = kVar2.D.f15082e;
                            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                            s0.h(view);
                        } else {
                            Intrinsics.k("binding");
                            throw null;
                        }
                    } else {
                        k kVar3 = this.f11010p;
                        if (kVar3 != null) {
                            View view2 = kVar3.C.f15082e;
                            Intrinsics.checkNotNullExpressionValue(view2, "getRoot(...)");
                            s0.h(view2);
                        } else {
                            Intrinsics.k("binding");
                            throw null;
                        }
                    }
                    r rVar = this.f11007e;
                    if (rVar != null) {
                        cr.k a12 = rVar.a();
                        xq.a aVar = this.f11012r;
                        or.a.a(a12, aVar);
                        y yVar = new y();
                        k kVar4 = this.f11010p;
                        if (kVar4 != null) {
                            kVar4.E.b(new zn.r(yVar, this));
                            s sVar2 = this.f11009i;
                            if (sVar2 != null) {
                                h0 r10 = sVar2.f26677s.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                r rVar2 = this.f11007e;
                                if (rVar2 != null) {
                                    a10 = p.a(r10, rVar2, an.s.f1595a);
                                    w0 y10 = a10.y(getResources().getInteger(R.integer.click_duration), TimeUnit.MILLISECONDS);
                                    zn.n nVar = new zn.n(this);
                                    a.m mVar = ar.a.f6230e;
                                    a.h hVar = ar.a.f6228c;
                                    xq.b v4 = y10.v(nVar, mVar, hVar);
                                    Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                    or.a.a(v4, aVar);
                                    s sVar3 = this.f11009i;
                                    if (sVar3 != null) {
                                        h0 r11 = sVar3.f26676r.r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                        r rVar3 = this.f11007e;
                                        if (rVar3 != null) {
                                            a11 = p.a(r11, rVar3, an.s.f1595a);
                                            xq.b v10 = a11.v(new o(this), mVar, hVar);
                                            Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                            or.a.a(v10, aVar);
                                            s sVar4 = this.f11009i;
                                            if (sVar4 != null) {
                                                xq.b v11 = sVar4.f26678t.r(vq.b.a()).v(new zn.p(this), mVar, hVar);
                                                Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                                                or.a.a(v11, aVar);
                                                s sVar5 = this.f11009i;
                                                if (sVar5 != null) {
                                                    h1.n nVar2 = sVar5.f26679v;
                                                    nVar2.h(new m(nVar2, this));
                                                    s sVar6 = this.f11009i;
                                                    if (sVar6 != null) {
                                                        h0 r12 = sVar6.u.r(vq.b.a());
                                                        Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                        Intrinsics.checkNotNullExpressionValue("OnboardingActivity", "getSimpleName(...)");
                                                        or.a.a(d.a(r12, "OnboardingActivity", new q(this)), aVar);
                                                        s sVar7 = this.f11009i;
                                                        if (sVar7 != null) {
                                                            boolean booleanExtra = getIntent().getBooleanExtra("is_onboarding_completed", true);
                                                            ol.o oVar = sVar7.f26674p;
                                                            xq.b v12 = oVar.c().v(new ol.q(sVar7, booleanExtra), mVar, hVar);
                                                            Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
                                                            xq.a aVar2 = sVar7.f29715i;
                                                            or.a.a(v12, aVar2);
                                                            ir.m n12 = oVar.n1();
                                                            ol.r rVar4 = new ol.r(sVar7);
                                                            n12.getClass();
                                                            xq.b i10 = new f(n12, rVar4).i();
                                                            Intrinsics.checkNotNullExpressionValue(i10, "subscribe(...)");
                                                            or.a.a(i10, aVar2);
                                                            if (!getIntent().getBooleanExtra("is_onboarding_completed", true)) {
                                                                qf.o.a().b(Boolean.TRUE);
                                                            }
                                                            j jVar = this.f11008f;
                                                            if (jVar != null) {
                                                                jVar.r("uniqlo_app");
                                                                return;
                                                            } else {
                                                                Intrinsics.k("firebaseAnalyticsManager");
                                                                throw null;
                                                            }
                                                        }
                                                        Intrinsics.k("viewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("viewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("viewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("doubleClickPreventer");
                                        throw null;
                                    }
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                                Intrinsics.k("doubleClickPreventer");
                                throw null;
                            }
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("doubleClickPreventer");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // i.c, androidx.fragment.app.v, android.app.Activity
    public final void onDestroy() {
        this.f11012r.d();
        qf.o.a().b(Boolean.FALSE);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.v, android.app.Activity
    public final void onResume() {
        super.onResume();
        j jVar = this.f11008f;
        if (jVar != null) {
            j.h(jVar, this);
        } else {
            Intrinsics.k("firebaseAnalyticsManager");
            throw null;
        }
    }
}
