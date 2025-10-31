package jn;

import a2.p;
import an.i;
import an.i1;
import an.j;
import an.o1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import gk.n;
import gk.o;
import hr.f0;
import ij.gl;
import java.util.List;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import org.jetbrains.annotations.NotNull;
import xl.d0;
import xl.s0;
import xl.w0;
import zr.z;

/* compiled from: BarcodeInputFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0, je0 {

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public static final C0260a f20449n0;

    /* renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f20450o0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f20451f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public hj.a f20452h0;

    /* renamed from: i0, reason: collision with root package name */
    public i1 f20453i0;

    /* renamed from: j0, reason: collision with root package name */
    public wj.e f20454j0;

    /* renamed from: k0, reason: collision with root package name */
    public rk.d f20455k0;

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final i f20456l0 = j.a(this);

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final xq.a f20457m0 = new xq.a();

    /* compiled from: BarcodeInputFragment.kt */
    /* renamed from: jn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0260a {
    }

    /* compiled from: BarcodeInputFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<wj.a, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(wj.a aVar) {
            String str;
            String str2;
            String str3;
            wj.a aVar2 = aVar;
            a aVar3 = a.this;
            hj.a aVar4 = aVar3.f20452h0;
            if (aVar4 != null) {
                String str4 = aVar2.f34290b;
                String str5 = aVar2.f34291c;
                if (str5 == null) {
                    str5 = "";
                }
                hj.a.b(aVar4, "ProductScan", "click_product", str4, 0L, str5, null, null, null, null, null, null, null, null, null, 131000);
                List<d0> list = aVar2.f34296i;
                if (list.size() == 1) {
                    str = ((d0) z.t(list)).f35845b;
                } else {
                    str = aVar2.f34294f;
                }
                String str6 = str;
                fn.a aVar5 = aVar3.f20451f0;
                if (aVar5 != null) {
                    String str7 = aVar2.f34289a;
                    w0 w0Var = (w0) z.v(aVar2.f34297j);
                    if (w0Var != null) {
                        str2 = w0Var.f36161b;
                    } else {
                        str2 = null;
                    }
                    s0 s0Var = (s0) z.v(aVar2.f34298k);
                    if (s0Var != null) {
                        str3 = s0Var.f36072b;
                    } else {
                        str3 = null;
                    }
                    fn.a.z(aVar5, str7, str6, str2, str3, null, null, null, aVar2.f34299l, null, null, true, null, 12016);
                    return Unit.f21786a;
                }
                Intrinsics.k("navigator");
                throw null;
            }
            Intrinsics.k("analyticsManager");
            throw null;
        }
    }

    /* compiled from: BarcodeInputFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            v f02 = a.this.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            lj.a.a(f02);
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeInputFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d<T> implements yq.e {

        /* compiled from: BarcodeInputFragment.kt */
        /* renamed from: jn.a$d$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public /* synthetic */ class C0261a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f20461a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f20461a = iArr;
            }
        }

        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10;
            h0 h0Var;
            a1 a1Var;
            n it = (n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = C0261a.f20461a[aVar.ordinal()];
            }
            Object obj2 = null;
            boolean z10 = true;
            a fragment = a.this;
            if (i10 == 1) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Bundle bundle = new Bundle();
                if (fragment == null || (h0Var = fragment.t()) == null) {
                    h0Var = null;
                }
                if (h0Var != null) {
                    if (fragment != null) {
                        a1Var = fragment.A();
                    } else {
                        a1Var = null;
                    }
                    if (a1Var != null) {
                        bundle.putInt("title", R.string.text_app_error_excessive_access_dialog_title);
                        wj.e eVar = fragment.f20454j0;
                        if (eVar != null) {
                            String message = eVar.f34305p.a();
                            if (message.length() != 0) {
                                z10 = false;
                            }
                            if (z10) {
                                message = fragment.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                            }
                            Intrinsics.checkNotNullParameter(message, "message");
                            bundle.putString("message_string", message);
                            h0Var.c0("positive_listener", a1Var, new a1.d(obj2, 7));
                            bundle.putInt("positive_label", R.string.text_ok);
                            e9.a aVar2 = new e9.a();
                            aVar2.k0(bundle);
                            aVar2.z0(fragment.t(), "");
                            return;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                throw new IllegalStateException("Required value was null.");
            }
            C0260a c0260a = a.f20449n0;
            CoordinatorLayout snackbarContainer = fragment.s0().H;
            Intrinsics.checkNotNullExpressionValue(snackbarContainer, "snackbarContainer");
            wj.e eVar2 = fragment.f20454j0;
            if (eVar2 != null) {
                i1 i1Var = fragment.f20453i0;
                if (i1Var != null) {
                    lj.o.i(fragment, it, snackbarContainer, eVar2, i1Var, 0, false, 48);
                    return;
                } else {
                    Intrinsics.k("networkStateObserver");
                    throw null;
                }
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentBarcodeInputBinding;");
        ms.z.f23717a.getClass();
        f20450o0 = new ts.h[]{lVar};
        f20449n0 = new C0260a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.g0;
        if (bVar != null) {
            this.f20454j0 = (wj.e) new r0(this, bVar).a(wj.e.class);
            r0.b bVar2 = this.g0;
            if (bVar2 != null) {
                v f02 = f0();
                this.f20455k0 = (rk.d) p.e(f02, "requireActivity(...)", f02, bVar2, rk.d.class);
                return;
            } else {
                Intrinsics.k("viewModelFactory");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = gl.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        gl glVar = (gl) h1.v.Y(inflater, R.layout.fragment_barcode_input, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(glVar, "inflate(...)");
        this.f20456l0.b(this, f20450o0[0], glVar);
        lj.o.f(this).setSupportActionBar(s0().D);
        s0().D.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        gl s02 = s0();
        wj.e eVar = this.f20454j0;
        if (eVar != null) {
            s02.n0(eVar);
            return s0().f15082e;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        rk.d dVar = this.f20455k0;
        if (dVar != null) {
            dVar.t(-1);
            this.f20457m0.d();
            this.M = true;
            return;
        }
        Intrinsics.k("bottomNavigationViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            lj.o.f(this).onBackPressed();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        v f02 = f0();
        Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
        lj.a.a(f02);
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        wj.e eVar = this.f20454j0;
        if (eVar != null) {
            wq.j<xj.a> m32 = eVar.f34305p.m3();
            wj.c cVar = new wj.c(eVar);
            m32.getClass();
            hr.h0 r10 = new f0(m32, cVar).x(eVar.f34307r).r(eVar.f34308s);
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new wj.d(eVar), 3), eVar.f29715i);
            gl s02 = s0();
            s02.E.addOnLayoutChangeListener(new f4.n(this, 2));
            wj.e eVar2 = this.f20454j0;
            if (eVar2 != null) {
                hr.h0 r11 = eVar2.u.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                k h = or.c.h(r11, null, null, new b(), 3);
                xq.a aVar = this.f20457m0;
                or.a.a(h, aVar);
                wj.e eVar3 = this.f20454j0;
                if (eVar3 != null) {
                    hr.h0 r12 = eVar3.f34309t.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                    or.a.a(or.c.h(r12, null, null, new c(), 3), aVar);
                    wj.e eVar4 = this.f20454j0;
                    if (eVar4 != null) {
                        xq.b v4 = eVar4.s().v(new d(), ar.a.f6230e, ar.a.f6228c);
                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                        or.a.a(v4, aVar);
                        rk.d dVar = this.f20455k0;
                        if (dVar != null) {
                            dVar.t(1);
                            s0().F.requestFocus();
                            v f02 = f0();
                            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                            EditText inputEditText = s0().F;
                            Intrinsics.checkNotNullExpressionValue(inputEditText, "inputEditText");
                            lj.a.c(f02, inputEditText);
                            return;
                        }
                        Intrinsics.k("bottomNavigationViewModel");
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

    public final gl s0() {
        return (gl) this.f20456l0.a(this, f20450o0[0]);
    }
}
