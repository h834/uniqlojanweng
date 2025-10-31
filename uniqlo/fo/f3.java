package fo;

import android.view.ViewGroup;
import com.uniqlo.sg.catalogue.R;
import ij.jd;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class f3 extends hp.a<jd> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final xl.x0 f14072d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14073e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14074f;

    public f3(@NotNull xl.x0 item, boolean z10, @NotNull wl.i1 viewModel, Boolean bool) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14072d = item;
        this.f14073e = z10;
        this.f14074f = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_size;
    }

    @Override // gp.i
    public final int q(int i10) {
        int i11;
        if (this.f14073e) {
            i11 = 3;
        } else {
            i11 = 1;
        }
        return i10 / i11;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof f3) {
            if (Intrinsics.a(this.f14072d, ((f3) other).f14072d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof f3) && Intrinsics.a(((f3) other).f14072d.f36168c, this.f14072d.f36168c)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(jd jdVar, int i10) {
        int i11;
        jd viewBinding = jdVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14072d);
        viewBinding.p0(this.f14074f);
        ViewGroup.LayoutParams layoutParams = viewBinding.f15082e.getLayoutParams();
        if (this.f14073e) {
            i11 = -1;
        } else {
            i11 = -2;
        }
        layoutParams.width = i11;
        viewBinding.o0();
    }
}
