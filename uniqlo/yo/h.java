package yo;

import an.o1;
import an.r;
import an.s;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import fo.t0;
import ij.rk;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;
import pm.l0;
import wl.i1;

/* compiled from: StoreInventoryPurchaseInformationDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class h extends com.google.android.material.bottomsheet.c implements ie0 {
    public static final /* synthetic */ ts.h<Object>[] C0;
    public l0 A0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f37640v0;

    /* renamed from: w0, reason: collision with root package name */
    public r f37641w0;

    /* renamed from: y0, reason: collision with root package name */
    public pm.n f37643y0;

    /* renamed from: z0, reason: collision with root package name */
    public i1 f37644z0;

    /* renamed from: x0, reason: collision with root package name */
    @NotNull
    public final an.i f37642x0 = an.j.a(this);

    @NotNull
    public final xq.a B0 = new xq.a();

    /* compiled from: StoreInventoryPurchaseInformationDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<o1, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            h hVar = h.this;
            Fragment fragment = hVar.D;
            if (fragment instanceof t0) {
                i1 i1Var = hVar.f37644z0;
                if (i1Var != null) {
                    i1Var.L();
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            } else if (fragment instanceof j) {
                l0 l0Var = hVar.A0;
                if (l0Var != null) {
                    l0Var.x();
                } else {
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
            }
            hVar.s0();
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(h.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogStoreInventoryPurchaseBinding;");
        z.f23717a.getClass();
        C0 = new ts.h[]{lVar};
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f37640v0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f37643y0 = (pm.n) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, pm.n.class);
            r0.b bVar2 = this.f37640v0;
            if (bVar2 != null) {
                v f02 = f0();
                this.f37644z0 = (i1) a2.p.e(f02, "requireActivity(...)", f02, bVar2, i1.class);
                r0.b bVar3 = this.f37640v0;
                if (bVar3 != null) {
                    v f03 = f0();
                    this.A0 = (l0) a2.p.e(f03, "requireActivity(...)", f03, bVar3, l0.class);
                    return;
                } else {
                    Intrinsics.k("viewModelFactory");
                    throw null;
                }
            }
            Intrinsics.k("viewModelFactory");
            throw null;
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
        hr.l a10;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(g0());
        int i11 = rk.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        rk rkVar = (rk) h1.v.Y(from, R.layout.dialog_store_inventory_purchase, null, false, null);
        Intrinsics.checkNotNullExpressionValue(rkVar, "inflate(...)");
        ts.h<?>[] hVarArr = C0;
        ts.h<?> hVar = hVarArr[0];
        an.i iVar = this.f37642x0;
        iVar.b(this, hVar, rkVar);
        rk rkVar2 = (rk) iVar.a(this, hVarArr[0]);
        pm.n nVar = this.f37643y0;
        if (nVar != null) {
            rkVar2.n0(nVar);
            r rVar = this.f37641w0;
            if (rVar != null) {
                cr.k a11 = rVar.a();
                xq.a aVar = this.B0;
                or.a.a(a11, aVar);
                long integer = x().getInteger(R.integer.delay_ripple);
                pm.n nVar2 = this.f37643y0;
                if (nVar2 != null) {
                    r rVar2 = this.f37641w0;
                    if (rVar2 != null) {
                        a10 = an.p.a(nVar2.f27689q, rVar2, s.f1595a);
                        or.a.a(or.c.h(a0.a.g(a10.i(integer, TimeUnit.MILLISECONDS), "observeOn(...)"), null, null, new a(), 3), aVar);
                        dialog.setContentView(((rk) iVar.a(this, hVarArr[0])).f15082e);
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
}
