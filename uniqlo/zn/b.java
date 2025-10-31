package zn;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.f8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingFashionTasteFragment.kt */
/* loaded from: classes2.dex */
public final class b extends ip.a<f8> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f39121d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final pl.b f39122e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final ol.e f39123f;

    public b(@NotNull String gender, @NotNull pl.b item, @NotNull ol.e viewModel) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f39121d = gender;
        this.f39122e = item;
        this.f39123f = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_new_onboarding_fashion_taste_item;
    }

    @Override // ip.a
    public final void w(f8 f8Var, int i10) {
        f8 viewBinding = f8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f39122e);
        viewBinding.n0(this.f39121d);
        viewBinding.p0(this.f39123f);
    }

    @Override // ip.a
    public final f8 x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = f8.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        f8 f8Var = (f8) v.s(R.layout.cell_new_onboarding_fashion_taste_item, view, null);
        Intrinsics.checkNotNullExpressionValue(f8Var, "bind(...)");
        return f8Var;
    }
}
