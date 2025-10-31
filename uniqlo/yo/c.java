package yo;

import com.uniqlo.sg.catalogue.R;
import ij.pe;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendStoreListSectionCell.kt */
/* loaded from: classes2.dex */
public final class c extends hp.a<pe> {

    /* renamed from: d, reason: collision with root package name */
    public final int f37628d;

    public c() {
        this(0);
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_recommend_store_item_margin;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof c) && ((c) other).f37628d == this.f37628d) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(pe peVar, int i10) {
        pe viewBinding = peVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.C.getLayoutParams().height = viewBinding.f15082e.getResources().getDimensionPixelOffset(this.f37628d);
    }

    public c(int i10) {
        this.f37628d = R.dimen.m_spacing;
    }
}
