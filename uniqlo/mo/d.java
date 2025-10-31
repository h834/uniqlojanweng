package mo;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import ij.iq;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ButtonERView.kt */
/* loaded from: classes2.dex */
public final class d extends ip.a<iq> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.d f23361d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f23362e;

    public d(@NotNull ek.d data, @NotNull zl.c productListViewModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        this.f23361d = data;
        this.f23362e = productListViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.layout_button_er_view;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof d)) {
            if (Intrinsics.a(this.f23361d, ((d) other).f23361d)) {
                return true;
            }
        }
        return false;
    }

    @Override // ip.a
    public final void w(iq iqVar, int i10) {
        int i11;
        iq viewBinding = iqVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ek.d dVar = this.f23361d;
        if (Intrinsics.a(dVar.f13040p, Boolean.FALSE)) {
            i11 = -1;
        } else {
            i11 = -2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i11, -2);
        viewBinding.C.setLayoutParams(layoutParams);
        viewBinding.D.setLayoutParams(layoutParams);
        viewBinding.n0(dVar);
        viewBinding.q0(this.f23362e);
        viewBinding.o0(dVar.u);
        viewBinding.p0(false);
    }

    @Override // ip.a
    public final iq x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = iq.I;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        iq iqVar = (iq) h1.v.s(R.layout.layout_button_er_view, view, null);
        Intrinsics.checkNotNullExpressionValue(iqVar, "bind(...)");
        return iqVar;
    }
}
