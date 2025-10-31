package fo;

import android.view.View;
import com.uniqlo.sg.catalogue.R;
import ij.fb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class c2 extends hp.a<fb> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final xl.m0 f14040d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14041e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14042f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f14043g;

    public c2(@NotNull xl.m0 productItem, @NotNull wl.i1 viewModel, boolean z10, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(productItem, "productItem");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f14040d = productItem;
        this.f14041e = viewModel;
        this.f14042f = z10;
        this.f14043g = imageRatio;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_next_model_item;
    }

    @Override // gp.i
    @NotNull
    public final Object o(@NotNull gp.i<?> newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Boolean.valueOf(((c2) newItem).f14040d.f35997r);
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof c2) {
            if (Intrinsics.a(this.f14040d, ((c2) other).f14040d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof c2;
    }

    @Override // hp.a
    public final void w(fb fbVar, int i10) {
        fb viewBinding = fbVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.p0(this.f14040d);
        viewBinding.q0(this.f14041e);
        viewBinding.n0(this.f14043g);
        viewBinding.o0(Boolean.valueOf(this.f14042f));
        Intrinsics.checkNotNullParameter(viewBinding, "<set-?>");
        viewBinding.H();
    }

    @Override // hp.a, gp.i
    @NotNull
    /* renamed from: x */
    public final hp.b<fb> n(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        hp.b<fb> n10 = super.n(itemView);
        n10.o(false);
        Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
        return n10;
    }
}
