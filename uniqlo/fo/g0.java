package fo;

import com.uniqlo.sg.catalogue.R;
import ij.na;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class g0 extends hp.a<na> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final hm.g f14078d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14079e;

    public g0(@NotNull wl.i1 viewModel, @NotNull hm.g item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14078d = item;
        this.f14079e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_comment;
    }

    @Override // gp.i
    public final Object o(@NotNull gp.i<?> newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        g0 g0Var = (g0) newItem;
        return zr.p.e(Boolean.valueOf(g0Var.f14078d.A), Boolean.valueOf(g0Var.f14078d.B));
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof g0) && Intrinsics.a(((g0) other).f14078d, this.f14078d)) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof g0) && Intrinsics.a(this.f14078d.f16012r, ((g0) other).f14078d.f16012r)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(na naVar, int i10) {
        String str;
        na viewBinding = naVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        hm.g gVar = this.f14078d;
        viewBinding.n0(gVar);
        if (Intrinsics.a(gVar.f16010p, "text_review_no_title_placeholder")) {
            str = viewBinding.f15082e.getContext().getString(R.string.text_review_no_title_placeholder);
        } else {
            str = gVar.f16010p;
        }
        viewBinding.o0(str);
        viewBinding.p0(this.f14079e);
        viewBinding.K.requestLayout();
    }
}
