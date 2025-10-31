package go;

import a2.p;
import an.o1;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import hr.h0;
import ij.vi;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackInStockCompletedDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends gn.a<vi> implements ie0 {

    /* renamed from: y0, reason: collision with root package name */
    public r0.b f14940y0;

    /* renamed from: z0, reason: collision with root package name */
    public wl.c f14941z0;

    /* compiled from: BackInStockCompletedDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function1<o1, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            b.this.s0();
            return Unit.f21786a;
        }
    }

    @Override // gn.a
    public final vi B0(LayoutInflater inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = vi.E;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        vi viVar = (vi) v.Y(from, R.layout.dialog_back_in_stock_register_completed, null, false, null);
        Intrinsics.checkNotNullExpressionValue(viVar, "inflate(...)");
        return viVar;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f14940y0;
        if (bVar != null) {
            androidx.fragment.app.v f02 = f0();
            this.f14941z0 = (wl.c) p.e(f02, "requireActivity(...)", f02, bVar, wl.c.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // gn.a, i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.y0(dialog, i10);
        vi A0 = A0();
        wl.c cVar = this.f14941z0;
        if (cVar != null) {
            A0.n0(cVar);
            wl.c cVar2 = this.f14941z0;
            if (cVar2 != null) {
                h0 r10 = cVar2.f34387d.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, null, null, new a(), 3), this.f14937w0);
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
