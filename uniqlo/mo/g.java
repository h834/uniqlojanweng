package mo;

import com.uniqlo.sg.catalogue.R;
import ij.ys;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: Heading.kt */
/* loaded from: classes2.dex */
public final class g extends hp.a<ys> {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f23377g = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.x f23378d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f23379e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f23380f;

    public g(@NotNull ek.x headingData, @NotNull m1 productListViewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(headingData, "headingData");
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        this.f23378d = headingData;
        this.f23379e = productListViewModel;
        this.f23380f = z10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.plp_header;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof g)) {
            if (Intrinsics.a(this.f23378d, ((g) other).f23378d)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(ys ysVar, int i10) {
        boolean z10;
        boolean z11;
        ys viewBinding = ysVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ek.x xVar = this.f23378d;
        viewBinding.p0(xVar);
        m1 m1Var = this.f23379e;
        viewBinding.q0(m1Var);
        String str = xVar.f13265b;
        boolean z12 = false;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            String str2 = xVar.f13266c;
            if (str2 != null && str2.length() != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z11) {
                z12 = true;
            }
        }
        viewBinding.o0(Boolean.valueOf(z12));
        viewBinding.n0(Boolean.valueOf(this.f23380f));
        if (!lj.g.b(m1Var.W0)) {
            viewBinding.D.post(new s1.b(15, viewBinding, this));
        }
    }
}
