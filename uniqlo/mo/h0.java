package mo;

import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import ij.df;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: SetupProductItem.kt */
/* loaded from: classes2.dex */
public final class h0 extends hp.a<df> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final xl.b0 f23387d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f23388e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f23389f;

    public h0(@NotNull xl.b0 model, @NotNull Context context, @NotNull m1 viewModel, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f23387d = model;
        this.f23388e = viewModel;
        this.f23389f = imageRatio;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_setup_production_item_bottom_sheet;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof h;
    }

    @Override // hp.a
    public final void w(df dfVar, int i10) {
        boolean z10;
        df viewBinding = dfVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        xl.b0 b0Var = this.f23387d;
        viewBinding.p0(b0Var);
        viewBinding.q0(this.f23388e);
        viewBinding.o0(this.f23389f);
        String str = b0Var.f35828q;
        boolean z11 = false;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        String str2 = b0Var.f35831t;
        if (!z10) {
            if (str2 == null || str2.length() == 0) {
                z11 = true;
            }
            String str3 = b0Var.f35828q;
            if (z11) {
                str2 = str3;
            } else {
                str2 = ag.x.h(str3, ", ", str2);
            }
        }
        viewBinding.n0(str2);
    }
}
