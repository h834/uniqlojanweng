package mo;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import ij.kq;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ButtonWithModalGroupView.kt */
/* loaded from: classes2.dex */
public final class f extends ip.a<kq> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.f f23370d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f23371e;

    public f(@NotNull ek.f data, @NotNull m1 viewModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f23370d = data;
        this.f23371e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.layout_button_with_modal;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof f)) {
            if (Intrinsics.a(this.f23370d, ((f) other).f23370d)) {
                return true;
            }
        }
        return false;
    }

    @Override // ip.a
    public final void w(kq kqVar, int i10) {
        kq viewBinding = kqVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f23371e);
        viewBinding.n0(this.f23370d);
    }

    @Override // ip.a
    public final kq x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = kq.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        kq kqVar = (kq) h1.v.s(R.layout.layout_button_with_modal, view, null);
        Intrinsics.checkNotNullExpressionValue(kqVar, "bind(...)");
        return kqVar;
    }
}
