package fo;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import ij.d6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class d extends hp.a<d6> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f14045d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f14046e;

    /* renamed from: f, reason: collision with root package name */
    public final Boolean f14047f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f14048g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14049i;

    public d(String content, Boolean bool, Boolean bool2, boolean z10, wl.i1 viewModel, int i10) {
        boolean z11;
        bool = (i10 & 2) != 0 ? Boolean.FALSE : bool;
        bool2 = (i10 & 4) != 0 ? Boolean.FALSE : bool2;
        if ((i10 & 8) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        z10 = (i10 & 16) != 0 ? false : z10;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14045d = content;
        this.f14046e = bool;
        this.f14047f = bool2;
        this.f14048g = z11;
        this.h = z10;
        this.f14049i = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_item_bullet_text;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof d) && Intrinsics.a(((d) other).f14045d, this.f14045d)) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof d;
    }

    @Override // hp.a
    public final void w(d6 d6Var, int i10) {
        int i11;
        d6 viewBinding = d6Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14045d);
        Boolean bool = this.f14046e;
        Intrinsics.c(bool);
        int i12 = 0;
        if (bool.booleanValue()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        viewBinding.C.setVisibility(i11);
        Boolean bool2 = this.f14047f;
        Intrinsics.c(bool2);
        if (!bool2.booleanValue()) {
            i12 = 8;
        }
        viewBinding.F.setVisibility(i12);
        viewBinding.o0(Boolean.valueOf(this.h));
        viewBinding.p0(this.f14049i);
        if (this.f14048g) {
            ConstraintLayout constraintLayout = viewBinding.D;
            int dimension = (int) constraintLayout.getContext().getResources().getDimension(R.dimen.m_spacer);
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(dimension, marginLayoutParams.topMargin, dimension, marginLayoutParams.bottomMargin);
            constraintLayout.setLayoutParams(marginLayoutParams);
        }
    }
}
