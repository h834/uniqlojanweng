package zn;

import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import ij.h8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingGenderItem.kt */
/* loaded from: classes2.dex */
public final class j extends hp.a<h8> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final pl.c f39153d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final ol.e f39154e;

    public j(@NotNull pl.c item, @NotNull ol.e viewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f39153d = item;
        this.f39154e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_new_onboarding_gender_item;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof j) && Intrinsics.a(((j) other).f39153d, this.f39153d)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(h8 h8Var, int i10) {
        h8 viewBinding = h8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f39154e);
        pl.c cVar = this.f39153d;
        viewBinding.n0(cVar);
        boolean z10 = cVar.f27596b;
        TextView textView = viewBinding.C;
        if (z10) {
            textView.setTypeface(null, 1);
        } else {
            textView.setTypeface(null, 0);
        }
        viewBinding.H();
    }
}
