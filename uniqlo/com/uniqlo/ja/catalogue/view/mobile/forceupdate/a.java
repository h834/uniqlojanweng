package com.uniqlo.ja.catalogue.view.mobile.forceupdate;

import an.i;
import an.j;
import an.o1;
import an.p;
import an.r;
import an.s;
import android.animation.ObjectAnimator;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import h1.v;
import hr.a0;
import hr.h0;
import ij.am;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import qk.e;
import qk.f;
import qk.g;
import ts.h;
import wq.o;

/* compiled from: ForceUpdateFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0, je0 {

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public static final C0140a f10889n0;

    /* renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f10890o0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f10891f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public r f10892h0;

    /* renamed from: i0, reason: collision with root package name */
    public qk.h f10893i0;

    /* renamed from: k0, reason: collision with root package name */
    public float f10895k0;

    /* renamed from: l0, reason: collision with root package name */
    public ObjectAnimator f10896l0;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final i f10894j0 = j.a(this);

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final xq.a f10897m0 = new xq.a();

    /* compiled from: ForceUpdateFragment.kt */
    /* renamed from: com.uniqlo.ja.catalogue.view.mobile.forceupdate.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0140a {
    }

    /* compiled from: ForceUpdateFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Boolean, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            Intrinsics.c(bool2);
            boolean booleanValue = bool2.booleanValue();
            a aVar = a.this;
            if (booleanValue) {
                C0140a c0140a = a.f10889n0;
                aVar.t0(aVar.f10895k0);
                ObjectAnimator objectAnimator = aVar.f10896l0;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
            } else {
                C0140a c0140a2 = a.f10889n0;
                aVar.f10895k0 = aVar.f0().getWindow().getAttributes().screenBrightness;
                aVar.s0().G.setProgress(0);
                aVar.t0(1.0f);
                ObjectAnimator ofInt = ObjectAnimator.ofInt(aVar.s0().G, "progress", aVar.s0().G.getMax(), 0);
                ofInt.setDuration(10000L);
                ofInt.addListener(new rn.a(aVar));
                ofInt.start();
                aVar.f10896l0 = ofInt;
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ForceUpdateFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            fn.a aVar2 = aVar.f10891f0;
            if (aVar2 != null) {
                fn.a.j(aVar2, null, false, null, 7);
                aVar.f0().finish();
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: ForceUpdateFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<String, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            Intrinsics.c(str2);
            C0140a c0140a = a.f10889n0;
            a aVar = a.this;
            aVar.getClass();
            try {
                aVar.q0(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
            } catch (ActivityNotFoundException unused) {
                Snackbar.h(aVar.s0().f15082e, R.string.text_error, 0).l();
            }
            return Unit.f21786a;
        }
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentForceUpdateBinding;");
        z.f23717a.getClass();
        f10890o0 = new h[]{lVar};
        f10889n0 = new C0140a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            qk.h hVar = (qk.h) new r0(this, bVar).a(qk.h.class);
            this.f10893i0 = hVar;
            if (hVar != null) {
                qk.a aVar = hVar.f28517p;
                a0 p10 = aVar.p();
                o oVar = hVar.f28519r;
                h0 r10 = p10.x(oVar).r(hVar.f28518q);
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                k h = or.c.h(r10, null, null, new qk.d(hVar), 3);
                xq.a aVar2 = hVar.f29715i;
                or.a.a(h, aVar2);
                or.a.a(or.c.h(aVar.A5(), null, null, new e(hVar), 3), aVar2);
                or.a.a(or.c.h(aVar.z4(), null, null, new f(hVar), 3), aVar2);
                xq.b v4 = hVar.s().x(oVar).v(new g(hVar), ar.a.f6230e, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                or.a.a(v4, aVar2);
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        hr.l a10;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = am.O;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        am amVar = (am) v.Y(inflater, R.layout.fragment_force_update, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(amVar, "inflate(...)");
        this.f10894j0.b(this, f10890o0[0], amVar);
        am s02 = s0();
        qk.h hVar = this.f10893i0;
        if (hVar != null) {
            s02.p0(hVar);
            r rVar = this.f10892h0;
            if (rVar != null) {
                k a11 = rVar.a();
                xq.a aVar = this.f10897m0;
                or.a.a(a11, aVar);
                s0().I.setMovementMethod(LinkMovementMethod.getInstance());
                qk.h hVar2 = this.f10893i0;
                if (hVar2 != null) {
                    kr.f fVar = sr.a.f31337c;
                    h0 r10 = hVar2.f28520s.x(fVar).r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                    or.a.a(or.c.h(r10, null, null, new b(), 3), aVar);
                    qk.h hVar3 = this.f10893i0;
                    if (hVar3 != null) {
                        h0 r11 = hVar3.u.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                        or.a.a(or.c.h(r11, null, null, new c(), 3), aVar);
                        qk.h hVar4 = this.f10893i0;
                        if (hVar4 != null) {
                            r rVar2 = this.f10892h0;
                            if (rVar2 != null) {
                                a10 = p.a(hVar4.f28521t, rVar2, s.f1595a);
                                h0 r12 = a10.x(fVar).r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                or.a.a(or.c.h(r12, null, null, new d(), 3), aVar);
                                qk.h hVar5 = this.f10893i0;
                                if (hVar5 != null) {
                                    hVar5.f28517p.J();
                                    return s0().f15082e;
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

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f10897m0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        t0(this.f10895k0);
        ObjectAnimator objectAnimator = this.f10896l0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.f10895k0 = f0().getWindow().getAttributes().screenBrightness;
        qk.h hVar = this.f10893i0;
        if (hVar != null) {
            hVar.f28517p.b1();
            this.M = true;
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullExpressionValue(g0(), "requireContext(...)");
        int d5 = (int) (lj.i.d(r5) * 0.8d);
        s0().o0(Integer.valueOf(d5));
        s0().n0(Integer.valueOf((int) (d5 * 0.2d)));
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

    public final am s0() {
        return (am) this.f10894j0.a(this, f10890o0[0]);
    }

    public final void t0(float f10) {
        androidx.fragment.app.v s10 = s();
        if (s10 != null) {
            WindowManager.LayoutParams attributes = s10.getWindow().getAttributes();
            attributes.screenBrightness = f10;
            s10.getWindow().setAttributes(attributes);
        }
    }
}
