package mo;

import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import ij.l6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ListVerticalProductItem.kt */
/* loaded from: classes2.dex */
public final class r extends hp.a<l6> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final xl.b0 f23426d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f23427e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f23428f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f23429g;

    public r(@NotNull xl.b0 model, @NotNull Context context, @NotNull m1 viewModel, @NotNull String imageRatio, boolean z10) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f23426d = model;
        this.f23427e = viewModel;
        this.f23428f = imageRatio;
        this.f23429g = z10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_list_prodcut_item_bottom_sheet;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof h;
    }

    @Override // hp.a
    public final void w(l6 l6Var, int i10) {
        boolean z10;
        l6 viewBinding = l6Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        xl.b0 b0Var = this.f23426d;
        viewBinding.p0(b0Var);
        viewBinding.r0(this.f23427e);
        viewBinding.o0(this.f23428f);
        viewBinding.q0(Boolean.valueOf(this.f23429g));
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
