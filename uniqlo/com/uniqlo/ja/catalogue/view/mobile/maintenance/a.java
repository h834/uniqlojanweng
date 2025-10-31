package com.uniqlo.ja.catalogue.view.mobile.maintenance;

import an.i;
import an.j;
import an.o1;
import android.animation.ObjectAnimator;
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
import com.uniqlo.sg.catalogue.R;
import cr.k;
import dl.e;
import dl.f;
import dl.g;
import h1.v;
import hr.a0;
import hr.h0;
import ij.km;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;
import wq.o;

/* compiled from: MaintenanceModeFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0, je0 {

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public static final C0141a f10963m0;

    /* renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f10964n0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f10965f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public dl.h f10966h0;

    /* renamed from: j0, reason: collision with root package name */
    public float f10968j0;

    /* renamed from: k0, reason: collision with root package name */
    public ObjectAnimator f10969k0;

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final i f10967i0 = j.a(this);

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f10970l0 = new xq.a();

    /* compiled from: MaintenanceModeFragment.kt */
    /* renamed from: com.uniqlo.ja.catalogue.view.mobile.maintenance.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0141a {
    }

    /* compiled from: MaintenanceModeFragment.kt */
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
                C0141a c0141a = a.f10963m0;
                aVar.t0(aVar.f10968j0);
                ObjectAnimator objectAnimator = aVar.f10969k0;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
            } else {
                C0141a c0141a2 = a.f10963m0;
                aVar.f10968j0 = aVar.f0().getWindow().getAttributes().screenBrightness;
                aVar.s0().I.setProgress(0);
                aVar.t0(1.0f);
                ObjectAnimator ofInt = ObjectAnimator.ofInt(aVar.s0().I, "progress", aVar.s0().I.getMax(), 0);
                ofInt.setDuration(10000L);
                ofInt.addListener(new un.a(aVar));
                ofInt.start();
                aVar.f10969k0 = ofInt;
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: MaintenanceModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            fn.a aVar2 = aVar.f10965f0;
            if (aVar2 != null) {
                fn.a.j(aVar2, null, false, null, 7);
                aVar.f0().finish();
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: MaintenanceModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            fn.a aVar2 = aVar.f10965f0;
            Uri uri = null;
            if (aVar2 != null) {
                dl.h hVar = aVar.f10966h0;
                if (hVar != null) {
                    String str = hVar.f12012w.f15070b;
                    if (o0.f(str)) {
                        if (str != null) {
                            uri = Uri.parse(str);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                        }
                        aVar2.f14016a.startActivity(new Intent("android.intent.action.VIEW", uri));
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentMaintenanceModeBinding;");
        z.f23717a.getClass();
        f10964n0 = new h[]{lVar};
        f10963m0 = new C0141a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            dl.h hVar = (dl.h) new r0(this, bVar).a(dl.h.class);
            this.f10966h0 = hVar;
            if (hVar != null) {
                dl.a aVar = hVar.f12006p;
                a0 p10 = aVar.p();
                o oVar = hVar.f12008r;
                h0 r10 = p10.x(oVar).r(hVar.f12007q);
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                k h = or.c.h(r10, null, null, new dl.d(hVar), 3);
                xq.a aVar2 = hVar.f29715i;
                or.a.a(h, aVar2);
                or.a.a(or.c.h(aVar.l3(), null, null, new e(hVar), 3), aVar2);
                or.a.a(or.c.h(aVar.Z1(), null, null, new f(hVar), 3), aVar2);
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
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = km.O;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        km kmVar = (km) v.Y(inflater, R.layout.fragment_maintenance_mode, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(kmVar, "inflate(...)");
        this.f10967i0.b(this, f10964n0[0], kmVar);
        km s02 = s0();
        dl.h hVar = this.f10966h0;
        if (hVar != null) {
            s02.p0(hVar);
            s0().G.setMovementMethod(LinkMovementMethod.getInstance());
            dl.h hVar2 = this.f10966h0;
            if (hVar2 != null) {
                kr.f fVar = sr.a.f31337c;
                h0 r10 = hVar2.f12009s.x(fVar).r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                k h = or.c.h(r10, null, null, new b(), 3);
                xq.a aVar = this.f10970l0;
                or.a.a(h, aVar);
                dl.h hVar3 = this.f10966h0;
                if (hVar3 != null) {
                    h0 r11 = hVar3.f12010t.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                    or.a.a(or.c.h(r11, null, null, new c(), 3), aVar);
                    dl.h hVar4 = this.f10966h0;
                    if (hVar4 != null) {
                        hVar4.f12006p.J();
                        dl.h hVar5 = this.f10966h0;
                        if (hVar5 != null) {
                            h0 r12 = hVar5.A.x(fVar).r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                            or.a.a(or.c.h(r12, null, null, new d(), 3), aVar);
                            return s0().f15082e;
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
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f10970l0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        t0(this.f10968j0);
        ObjectAnimator objectAnimator = this.f10969k0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        dl.h hVar = this.f10966h0;
        if (hVar != null) {
            hVar.f12006p.J0();
            this.f10968j0 = f0().getWindow().getAttributes().screenBrightness;
            this.M = true;
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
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

    public final km s0() {
        return (km) this.f10967i0.a(this, f10964n0[0]);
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
