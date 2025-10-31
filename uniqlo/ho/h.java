package ho;

import an.i;
import an.j;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import fo.t0;
import h1.v;
import ij.es;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import wl.i1;

/* compiled from: SizeSolutionsBottomSheet.kt */
@Metadata
/* loaded from: classes2.dex */
public final class h extends com.google.android.material.bottomsheet.c implements ie0 {
    public static h A0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public static final a f16129y0;

    /* renamed from: z0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f16130z0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f16131v0;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final i f16132w0 = j.a(this);

    /* renamed from: x0, reason: collision with root package name */
    public i1 f16133x0;

    /* compiled from: SizeSolutionsBottomSheet.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    static {
        l lVar = new l(h.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/LayoutSizeSolutionBinding;");
        z.f23717a.getClass();
        f16130z0 = new ts.h[]{lVar};
        f16129y0 = new a();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f16131v0;
        t0 t0Var = null;
        if (bVar != null) {
            Fragment h02 = h0();
            if (h02 instanceof t0) {
                t0Var = (t0) h02;
            }
            if (t0Var != null) {
                fragment = t0Var.h0();
            } else {
                fragment = this;
            }
            this.f16133x0 = (i1) new r0(fragment, bVar).a(i1.class);
            return;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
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
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.y0(dialog, i10);
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = es.L;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        es esVar = (es) v.Y(from, R.layout.layout_size_solution, null, false, null);
        Intrinsics.checkNotNullExpressionValue(esVar, "inflate(...)");
        ts.h<?>[] hVarArr = f16130z0;
        ts.h<?> hVar = hVarArr[0];
        i iVar = this.f16132w0;
        iVar.b(this, hVar, esVar);
        es esVar2 = (es) iVar.a(this, hVarArr[0]);
        i1 i1Var = this.f16133x0;
        if (i1Var != null) {
            esVar2.n0(i1Var);
            dialog.setContentView(((es) iVar.a(this, hVarArr[0])).f15082e);
        } else {
            Intrinsics.k("productViewModel");
            throw null;
        }
    }
}
