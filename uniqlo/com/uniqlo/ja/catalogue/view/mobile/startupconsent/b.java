package com.uniqlo.ja.catalogue.view.mobile.startupconsent;

import an.i;
import an.p;
import an.r;
import an.s;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import ar.a;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import h1.g;
import h1.v;
import hj.j;
import hr.h0;
import ij.mp;
import jj.ie0;
import km.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.w;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;
import yq.e;

/* compiled from: TellUsAboutYouFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends Fragment implements ie0 {

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public static final a f11081m0;

    /* renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f11082n0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f11083f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public r f11084h0;

    /* renamed from: i0, reason: collision with root package name */
    public j f11085i0;

    /* renamed from: j0, reason: collision with root package name */
    public d f11086j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final i f11087k0 = an.j.a(this);

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f11088l0 = new xq.a();

    /* compiled from: TellUsAboutYouFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: TellUsAboutYouFragment.kt */
    /* renamed from: com.uniqlo.ja.catalogue.view.mobile.startupconsent.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0146b<T> implements e {
        public C0146b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            b bVar = b.this;
            j jVar = bVar.f11085i0;
            if (jVar != null) {
                j.t(jVar, "on_boarding", "click_on_boarding_continue", "tell_us", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                fn.a aVar = bVar.f11083f0;
                if (aVar != null) {
                    aVar.o(false);
                    return;
                } else {
                    Intrinsics.k("navigator");
                    throw null;
                }
            }
            Intrinsics.k("firebaseAnalyticsManager");
            throw null;
        }
    }

    /* compiled from: TellUsAboutYouFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            fn.a aVar = b.this.f11083f0;
            if (aVar != null) {
                aVar.o(true);
            } else {
                Intrinsics.k("navigator");
                throw null;
            }
        }
    }

    static {
        l lVar = new l(b.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentTellUsAboutYouBinding;");
        z.f23717a.getClass();
        f11082n0 = new h[]{lVar};
        f11081m0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            this.f11086j0 = (d) new r0(this, bVar).a(d.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = mp.G;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        mp mpVar = (mp) v.Y(inflater, R.layout.fragment_tell_us_about_you, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(mpVar, "inflate(...)");
        h<?>[] hVarArr = f11082n0;
        h<?> hVar = hVarArr[0];
        i iVar = this.f11087k0;
        iVar.b(this, hVar, mpVar);
        mp mpVar2 = (mp) iVar.a(this, hVarArr[0]);
        d dVar = this.f11086j0;
        if (dVar != null) {
            mpVar2.n0(dVar);
            androidx.fragment.app.v f02 = f0();
            ((lj.v) ((w) com.bumptech.glide.c.c(f02).f(f02)).l(y6.c.class).b(com.bumptech.glide.j.u)).R(Integer.valueOf(R.drawable.onboarding_tell_me)).J(((mp) iVar.a(this, hVarArr[0])).E);
            r rVar = this.f11084h0;
            if (rVar != null) {
                k a12 = rVar.a();
                xq.a aVar = this.f11088l0;
                or.a.a(a12, aVar);
                j jVar = this.f11085i0;
                if (jVar != null) {
                    j.t(jVar, "on_boarding", "display_on_boarding", "tell_us", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    d dVar2 = this.f11086j0;
                    if (dVar2 != null) {
                        h0 r10 = dVar2.f21468d.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                        r rVar2 = this.f11084h0;
                        if (rVar2 != null) {
                            a10 = p.a(r10, rVar2, s.f1595a);
                            C0146b c0146b = new C0146b();
                            a.m mVar = ar.a.f6230e;
                            a.h hVar2 = ar.a.f6228c;
                            xq.b v4 = a10.v(c0146b, mVar, hVar2);
                            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                            or.a.a(v4, aVar);
                            d dVar3 = this.f11086j0;
                            if (dVar3 != null) {
                                h0 r11 = dVar3.f21469e.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                r rVar3 = this.f11084h0;
                                if (rVar3 != null) {
                                    a11 = p.a(r11, rVar3, s.f1595a);
                                    xq.b v10 = a11.v(new c(), mVar, hVar2);
                                    Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                    or.a.a(v10, aVar);
                                    View view = ((mp) iVar.a(this, hVarArr[0])).f15082e;
                                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                    return view;
                                }
                                Intrinsics.k("doubleClickPrevent");
                                throw null;
                            }
                            Intrinsics.k("tellUsAboutYouViewModel");
                            throw null;
                        }
                        Intrinsics.k("doubleClickPrevent");
                        throw null;
                    }
                    Intrinsics.k("tellUsAboutYouViewModel");
                    throw null;
                }
                Intrinsics.k("firebaseAnalyticsManager");
                throw null;
            }
            Intrinsics.k("doubleClickPrevent");
            throw null;
        }
        Intrinsics.k("tellUsAboutYouViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f11088l0.d();
        this.M = true;
    }
}
