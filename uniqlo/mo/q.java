package mo;

import com.uniqlo.sg.catalogue.R;
import ek.o0;
import ij.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: LinkTextItem.kt */
/* loaded from: classes2.dex */
public final class q extends hp.a<s0> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f23423f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final o0 f23424d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f23425e;

    public q(@NotNull o0 data, @NotNull m1 viewModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f23424d = data;
        this.f23425e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_bottom_link_text;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof q)) {
            if (Intrinsics.a(this.f23424d, ((q) other).f23424d)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(s0 s0Var, int i10) {
        s0 viewBinding = s0Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        o0 o0Var = this.f23424d;
        viewBinding.q0(o0Var.f13162p);
        viewBinding.n0(Float.valueOf(0.0f));
        viewBinding.p0(Boolean.TRUE);
        viewBinding.o0(o0Var.f13165s);
        m1 m1Var = this.f23425e;
        viewBinding.r0(m1Var);
        if (!lj.g.b(m1Var.W0)) {
            viewBinding.C.post(new m2.a(13, viewBinding, this));
        }
    }
}
