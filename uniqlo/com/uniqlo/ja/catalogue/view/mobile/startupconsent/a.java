package com.uniqlo.ja.catalogue.view.mobile.startupconsent;

import an.i;
import an.o1;
import an.p;
import an.r;
import an.s;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.ja.catalogue.App;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import h1.g;
import h1.v;
import hj.j;
import hr.h0;
import ij.qo;
import java.util.Stack;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.w;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;
import wi.a;

/* compiled from: StartupConsentFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0, je0 {

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public static final C0145a f11070m0;

    /* renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f11071n0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f11072f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public r f11073h0;

    /* renamed from: i0, reason: collision with root package name */
    public j f11074i0;

    /* renamed from: j0, reason: collision with root package name */
    public km.c f11075j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final i f11076k0 = an.j.a(this);

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f11077l0 = new xq.a();

    /* compiled from: StartupConsentFragment.kt */
    /* renamed from: com.uniqlo.ja.catalogue.view.mobile.startupconsent.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0145a {
    }

    /* compiled from: StartupConsentFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            fn.a aVar = a.this.f11072f0;
            if (aVar != null) {
                fn.a.S(aVar, aVar.f14020e.t(), aVar.f14016a.getString(R.string.text_app_terms_of_use), null, null, null, 124);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StartupConsentFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            fn.a aVar = a.this.f11072f0;
            if (aVar != null) {
                aVar.y();
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StartupConsentFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            Application application = aVar.f0().getApplication();
            Intrinsics.d(application, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.App");
            ((App) application).f().p1(false);
            j jVar = aVar.f11074i0;
            if (jVar != null) {
                j.t(jVar, "on_boarding", "click_on_boarding_continue", "welcome", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                fn.a aVar2 = aVar.f11072f0;
                if (aVar2 != null) {
                    com.uniqlo.ja.catalogue.view.mobile.startupconsent.b.f11081m0.getClass();
                    com.uniqlo.ja.catalogue.view.mobile.startupconsent.b fragment = new com.uniqlo.ja.catalogue.view.mobile.startupconsent.b();
                    wi.a a10 = aVar2.a();
                    if (a10 != null) {
                        wi.d dVar = a10.f34271d;
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        if (a10.f() != null) {
                            androidx.fragment.app.a d5 = a10.d(dVar, false, true);
                            String e10 = a10.e(fragment);
                            d5.e(a10.f34269b, fragment, e10);
                            wi.a.c(d5, dVar);
                            Stack stack = (Stack) a10.f34277k.get(a10.f34276j);
                            if (!stack.isEmpty()) {
                                stack.pop();
                            }
                            stack.push(e10);
                            a10.f34279m = fragment;
                            a.c cVar = a10.f34274g;
                            if (cVar != null) {
                                a10.f();
                                cVar.i(a.d.REPLACE);
                            }
                        }
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("navigator");
                throw null;
            }
            Intrinsics.k("firebaseAnalyticsManager");
            throw null;
        }
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentStartupConsentBinding;");
        z.f23717a.getClass();
        f11071n0 = new h[]{lVar};
        f11070m0 = new C0145a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            this.f11075j0 = (km.c) new r0(this, bVar).a(km.c.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        hr.l a12;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = qo.J;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        qo qoVar = (qo) v.Y(inflater, R.layout.fragment_startup_consent, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(qoVar, "inflate(...)");
        h<?>[] hVarArr = f11071n0;
        h<?> hVar = hVarArr[0];
        i iVar = this.f11076k0;
        iVar.b(this, hVar, qoVar);
        androidx.fragment.app.v f02 = f0();
        ((lj.v) ((w) com.bumptech.glide.c.c(f02).f(f02)).l(y6.c.class).b(com.bumptech.glide.j.u)).R(Integer.valueOf(R.drawable.onboarding_welcome)).J(((qo) iVar.a(this, hVarArr[0])).H);
        qo qoVar2 = (qo) iVar.a(this, hVarArr[0]);
        km.c cVar = this.f11075j0;
        if (cVar != null) {
            qoVar2.n0(cVar);
            r rVar = this.f11073h0;
            if (rVar != null) {
                k a13 = rVar.a();
                xq.a aVar = this.f11077l0;
                or.a.a(a13, aVar);
                j jVar = this.f11074i0;
                if (jVar != null) {
                    j.t(jVar, "on_boarding", "display_on_boarding", "welcome", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    j jVar2 = this.f11074i0;
                    if (jVar2 != null) {
                        jVar2.r("uniqlo_app");
                        km.c cVar2 = this.f11075j0;
                        if (cVar2 != null) {
                            h0 r10 = cVar2.f21465r.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                            r rVar2 = this.f11073h0;
                            if (rVar2 != null) {
                                a10 = p.a(r10, rVar2, s.f1595a);
                                or.a.a(or.c.h(a10, null, null, new b(), 3), aVar);
                                km.c cVar3 = this.f11075j0;
                                if (cVar3 != null) {
                                    h0 r11 = cVar3.f21466s.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                    r rVar3 = this.f11073h0;
                                    if (rVar3 != null) {
                                        a11 = p.a(r11, rVar3, s.f1595a);
                                        or.a.a(or.c.h(a11, null, null, new c(), 3), aVar);
                                        km.c cVar4 = this.f11075j0;
                                        if (cVar4 != null) {
                                            h0 r12 = cVar4.f21464q.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                            r rVar4 = this.f11073h0;
                                            if (rVar4 != null) {
                                                a12 = p.a(r12, rVar4, s.f1595a);
                                                or.a.a(or.c.h(a12, null, null, new d(), 3), aVar);
                                                return ((qo) iVar.a(this, hVarArr[0])).f15082e;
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
                            Intrinsics.k("doubleClickPreventer");
                            throw null;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("firebaseAnalyticsManager");
                    throw null;
                }
                Intrinsics.k("firebaseAnalyticsManager");
                throw null;
            }
            Intrinsics.k("doubleClickPreventer");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f11077l0.d();
        this.M = true;
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
    }

    @Override // jj.je0
    public final boolean e() {
        return false;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }
}
