package zn;

import android.graphics.Typeface;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.b8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingCategoryFragment.kt */
/* loaded from: classes2.dex */
public final class s extends ip.a<b8> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ol.e f39169d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final pl.a f39170e;

    public s(@NotNull ol.e viewModel, @NotNull pl.a item) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f39169d = viewModel;
        this.f39170e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_new_onboarding_category_item;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof s;
    }

    @Override // ip.a
    public final void w(b8 b8Var, int i10) {
        Typeface typeface;
        b8 viewBinding = b8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        pl.a aVar = this.f39170e;
        viewBinding.n0(aVar);
        if (aVar.f27589b) {
            typeface = Typeface.DEFAULT_BOLD;
        } else {
            typeface = Typeface.DEFAULT;
        }
        viewBinding.C.setTypeface(typeface);
        viewBinding.o0(this.f39169d);
    }

    @Override // ip.a
    public final b8 x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = b8.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        b8 b8Var = (b8) v.s(R.layout.cell_new_onboarding_category_item, view, null);
        Intrinsics.checkNotNullExpressionValue(b8Var, "bind(...)");
        return b8Var;
    }
}
