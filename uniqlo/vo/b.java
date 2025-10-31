package vo;

import a2.p;
import ak.d;
import an.e1;
import an.i;
import an.j;
import an.o1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.n;
import androidx.lifecycle.r0;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import ij.eq;
import ij.ko;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.g;
import ms.l;
import ms.z;
import or.c;
import org.jetbrains.annotations.NotNull;
import q8.v;
import ts.h;
import yr.e;

/* compiled from: SearchNavigationDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends n implements ie0 {
    public static final /* synthetic */ h<Object>[] D0;
    public d B0;

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f33617w0;

    /* renamed from: x0, reason: collision with root package name */
    public v f33618x0;

    /* renamed from: y0, reason: collision with root package name */
    public rk.d f33619y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f33620z0;

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final i f33616v0 = j.a(this);

    @NotNull
    public final xq.a A0 = new xq.a();

    @NotNull
    public final yr.d C0 = e.a(new a());

    /* compiled from: SearchNavigationDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<Integer> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Bundle bundle = b.this.f3302i;
            if (bundle != null) {
                return Integer.valueOf(bundle.getInt("arg_gender_position"));
            }
            return null;
        }
    }

    /* compiled from: SearchNavigationDialogFragment.kt */
    /* renamed from: vo.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0486b extends ms.j implements Function1<o1, Unit> {
        public C0486b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            b bVar = b.this;
            bVar.u0(false, false);
            d dVar = bVar.B0;
            if (dVar != null) {
                dVar.y(d.G);
                rk.d dVar2 = bVar.f33619y0;
                if (dVar2 != null) {
                    dVar2.B.c(Integer.valueOf(d.G));
                    return Unit.f21786a;
                }
                Intrinsics.k("globalNavigationViewModel");
                throw null;
            }
            Intrinsics.k("categoryViewModel");
            throw null;
        }
    }

    static {
        l lVar = new l(b.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentSearchNavigationDialogBinding;");
        z.f23717a.getClass();
        D0 = new h[]{lVar};
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        r0.b bVar = this.f33617w0;
        if (bVar != null) {
            androidx.fragment.app.v f02 = f0();
            this.f33619y0 = (rk.d) p.e(f02, "requireActivity(...)", f02, bVar, rk.d.class);
            r0.b bVar2 = this.f33617w0;
            if (bVar2 != null) {
                this.B0 = (d) new r0(this, bVar2).a(d.class);
                e1.a aVar = e1.Companion;
                v vVar = this.f33618x0;
                if (vVar != null) {
                    int t02 = vVar.t0();
                    aVar.getClass();
                    e1 a10 = e1.a.a(t02);
                    rk.d dVar = this.f33619y0;
                    if (dVar != null) {
                        g.d(dVar.f29747s, a10);
                        if (bundle != null) {
                            this.f33620z0 = bundle.getInt("bottomNavigationHeight");
                        }
                        x0(2, R.style.FullScreenDialog);
                        return;
                    }
                    Intrinsics.k("globalNavigationViewModel");
                    throw null;
                }
                Intrinsics.k("commonPreferences");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = ko.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ko koVar = (ko) h1.v.Y(inflater, R.layout.fragment_search_navigation_dialog, null, false, null);
        Intrinsics.checkNotNullExpressionValue(koVar, "inflate(...)");
        h<?>[] hVarArr = D0;
        h<?> hVar = hVarArr[0];
        i iVar = this.f33616v0;
        iVar.b(this, hVar, koVar);
        ko koVar2 = (ko) iVar.a(this, hVarArr[0]);
        rk.d dVar = this.f33619y0;
        if (dVar != null) {
            koVar2.n0(dVar);
            eq layoutBottomNavigation = ((ko) iVar.a(this, hVarArr[0])).C;
            Intrinsics.checkNotNullExpressionValue(layoutBottomNavigation, "layoutBottomNavigation");
            rk.d dVar2 = this.f33619y0;
            if (dVar2 != null) {
                h0 r10 = dVar2.f29749v.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(c.h(r10, null, null, new C0486b(), 3), this.A0);
                View view = ((ko) iVar.a(this, hVarArr[0])).f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                return view;
            }
            Intrinsics.k("globalNavigationViewModel");
            throw null;
        }
        Intrinsics.k("globalNavigationViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.M = true;
        this.A0.d();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        if (s() instanceof HomeActivity) {
            androidx.fragment.app.v s10 = s();
            Intrinsics.d(s10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
            ((HomeActivity) s10).K();
        }
        d dVar = this.B0;
        if (dVar != null) {
            dVar.y(d.G);
            rk.d dVar2 = this.f33619y0;
            if (dVar2 != null) {
                dVar2.B.c(Integer.valueOf(d.G));
                super.O();
                return;
            }
            Intrinsics.k("globalNavigationViewModel");
            throw null;
        }
        Intrinsics.k("categoryViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void W(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.W(outState);
        outState.putInt("bottomNavigationHeight", this.f33620z0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        androidx.fragment.app.h0 t7 = t();
        t7.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(t7);
        int i10 = vo.a.A0;
        Integer num = (Integer) this.C0.getValue();
        vo.a aVar2 = new vo.a();
        Bundle bundle2 = new Bundle();
        if (num != null) {
            bundle2.putInt("arg_gender_position", num.intValue());
        }
        aVar2.k0(bundle2);
        aVar.e(R.id.flutter_view_container, aVar2, null);
        aVar.g();
    }
}
