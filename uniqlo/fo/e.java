package fo;

import android.widget.ImageView;
import com.uniqlo.sg.catalogue.R;
import ij.n9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class e extends hp.a<n9> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14061d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final xl.e0 f14062e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14063f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f14064g;

    public e(@NotNull wl.i1 productViewModel, @NotNull xl.e0 productColorItem, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(productViewModel, "productViewModel");
        Intrinsics.checkNotNullParameter(productColorItem, "productColorItem");
        this.f14061d = productViewModel;
        this.f14062e = productColorItem;
        this.f14063f = z10;
        this.f14064g = z11;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_color;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof e) {
            if (Intrinsics.a(this.f14062e, ((e) other).f14062e)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof e) && Intrinsics.a(((e) other).f14062e.f35858b, this.f14062e.f35858b)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(n9 n9Var, int i10) {
        n9 viewBinding = n9Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        xl.e0 e0Var = this.f14062e;
        viewBinding.p0(e0Var);
        viewBinding.q0(this.f14061d);
        viewBinding.n0(Boolean.valueOf(this.f14063f));
        viewBinding.o0(Boolean.valueOf(this.f14064g));
        String str = e0Var.f35862f;
        lj.m0 m0Var = lj.m0.PRODUCT_DETAIL_CHIP;
        ImageView imageView = viewBinding.C;
        Intrinsics.c(imageView);
        lj.z.d(imageView, str, null, m0Var, null, Integer.valueOf(R.drawable.placeholder_grey_rectangle), false, false, false, null, 3802);
        viewBinding.H();
    }
}
