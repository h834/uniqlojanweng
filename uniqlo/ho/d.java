package ho;

import a2.p;
import an.i;
import an.j;
import an.o1;
import an.r;
import an.s;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import ij.bj;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import wl.i1;
import wl.m;

/* compiled from: CartAddedCompleteBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class d extends com.google.android.material.bottomsheet.c implements ie0 {

    @NotNull
    public static final a C0;
    public static final /* synthetic */ ts.h<Object>[] D0;
    public i1 A0;

    /* renamed from: v0, reason: collision with root package name */
    public fn.a f16100v0;

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f16101w0;

    /* renamed from: x0, reason: collision with root package name */
    public r f16102x0;

    /* renamed from: z0, reason: collision with root package name */
    public m f16104z0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final i f16103y0 = j.a(this);

    @NotNull
    public final xq.a B0 = new xq.a();

    /* compiled from: CartAddedCompleteBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: CartAddedCompleteBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            d dVar = d.this;
            fn.a aVar = dVar.f16100v0;
            if (aVar != null) {
                aVar.d(null);
                dVar.s0();
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: CartAddedCompleteBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            d.this.s0();
            return Unit.f21786a;
        }
    }

    static {
        l lVar = new l(d.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogCartAddedCompleteBottomSheetBinding;");
        z.f23717a.getClass();
        D0 = new ts.h[]{lVar};
        C0 = new a();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f16101w0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f16104z0 = (m) p.d(h02, "requireParentFragment(...)", h02, bVar, m.class);
            r0.b bVar2 = this.f16101w0;
            if (bVar2 != null) {
                v f02 = f0();
                this.A0 = (i1) p.e(f02, "requireActivity(...)", f02, bVar2, i1.class);
                return;
            } else {
                Intrinsics.k("viewModelFactory");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        this.B0.d();
        super.O();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        com.google.android.material.bottomsheet.b bVar;
        FrameLayout frameLayout;
        super.X();
        Dialog dialog = this.f3505q0;
        if (dialog instanceof com.google.android.material.bottomsheet.b) {
            bVar = (com.google.android.material.bottomsheet.b) dialog;
        } else {
            bVar = null;
        }
        if (bVar != null && (frameLayout = (FrameLayout) bVar.findViewById(R.id.design_bottom_sheet)) != null) {
            BottomSheetBehavior D = BottomSheetBehavior.D(frameLayout);
            Intrinsics.checkNotNullExpressionValue(D, "from(...)");
            D.K(3);
        }
    }

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        String str;
        Integer num;
        float f10;
        hr.l a10;
        hr.l a11;
        String string;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = bj.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        bj bjVar = (bj) h1.v.Y(from, R.layout.dialog_cart_added_complete_bottom_sheet, null, false, null);
        Intrinsics.checkNotNullExpressionValue(bjVar, "inflate(...)");
        ts.h<?>[] hVarArr = D0;
        ts.h<?> hVar = hVarArr[0];
        i iVar = this.f16103y0;
        iVar.b(this, hVar, bjVar);
        bj bjVar2 = (bj) iVar.a(this, hVarArr[0]);
        m mVar = this.f16104z0;
        if (mVar != null) {
            bjVar2.o0(mVar);
            bj bjVar3 = (bj) iVar.a(this, hVarArr[0]);
            i1 i1Var = this.A0;
            if (i1Var != null) {
                bjVar3.n0(i1Var);
                long integer = x().getInteger(R.integer.delay_ripple);
                m mVar2 = this.f16104z0;
                if (mVar2 != null) {
                    Bundle bundle = this.f3302i;
                    String currency = "";
                    if (bundle == null || (str = bundle.getString("storeName")) == null) {
                        str = "";
                    }
                    Bundle bundle2 = this.f3302i;
                    if (bundle2 != null) {
                        num = Integer.valueOf(bundle2.getInt("productCount"));
                    } else {
                        num = null;
                    }
                    String productCount = String.valueOf(num);
                    Bundle bundle3 = this.f3302i;
                    if (bundle3 != null) {
                        f10 = bundle3.getFloat("subtotal");
                    } else {
                        f10 = 0.0f;
                    }
                    Bundle bundle4 = this.f3302i;
                    if (bundle4 != null && (string = bundle4.getString("currency")) != null) {
                        currency = string;
                    }
                    Intrinsics.checkNotNullParameter(productCount, "productCount");
                    Intrinsics.checkNotNullParameter(currency, "currency");
                    mVar2.f34743f.s(str);
                    mVar2.f34744i.s(productCount);
                    mVar2.f34745p.s(Float.valueOf(f10));
                    mVar2.f34746q.s(currency);
                    m mVar3 = this.f16104z0;
                    if (mVar3 != null) {
                        r rVar = this.f16102x0;
                        if (rVar != null) {
                            a10 = an.p.a(mVar3.f34741d, rVar, s.f1595a);
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            k h = or.c.h(a0.a.g(a10.i(integer, timeUnit), "observeOn(...)"), null, null, new b(), 3);
                            xq.a aVar = this.B0;
                            or.a.a(h, aVar);
                            m mVar4 = this.f16104z0;
                            if (mVar4 != null) {
                                r rVar2 = this.f16102x0;
                                if (rVar2 != null) {
                                    a11 = an.p.a(mVar4.f34742e, rVar2, s.f1595a);
                                    or.a.a(or.c.h(a0.a.g(a11.i(integer, timeUnit), "observeOn(...)"), null, null, new c(), 3), aVar);
                                    dialog.setContentView(((bj) iVar.a(this, hVarArr[0])).f15082e);
                                    return;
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
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
