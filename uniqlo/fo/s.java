package fo;

import android.view.ViewGroup;
import com.uniqlo.sg.catalogue.R;
import ij.xc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class s extends hp.a<xc> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final xl.t0 f14217d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14218e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14219f;

    /* renamed from: g, reason: collision with root package name */
    public final Boolean f14220g;

    public s(@NotNull xl.t0 item, boolean z10, @NotNull wl.i1 viewModel, Boolean bool) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14217d = item;
        this.f14218e = z10;
        this.f14219f = viewModel;
        this.f14220g = bool;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_pld;
    }

    @Override // gp.i
    public final long p() {
        return this.f14217d.f36118c.hashCode();
    }

    @Override // gp.i
    public final int q(int i10) {
        int i11;
        if (this.f14218e) {
            i11 = 3;
        } else {
            i11 = 1;
        }
        return i10 / i11;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof s) {
            if (Intrinsics.a(this.f14217d, ((s) other).f14217d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof s) && Intrinsics.a(((s) other).f14217d.f36117b, this.f14217d.f36117b)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(xc xcVar, int i10) {
        int i11;
        xc viewBinding = xcVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14217d);
        viewBinding.p0(this.f14219f);
        ViewGroup.LayoutParams layoutParams = viewBinding.f15082e.getLayoutParams();
        if (this.f14218e) {
            i11 = -1;
        } else {
            i11 = -2;
        }
        layoutParams.width = i11;
        viewBinding.o0(this.f14220g);
        viewBinding.H();
    }
}
