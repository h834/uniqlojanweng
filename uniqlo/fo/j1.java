package fo;

import android.content.Context;
import android.view.View;
import com.uniqlo.sg.catalogue.R;
import ij.bb;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v0.e0;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class j1 extends hp.a<bb> {

    /* renamed from: d, reason: collision with root package name */
    public final int f14107d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14108e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14109f;

    public j1() {
        this(0, 7);
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_margin;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof j1) && ((j1) other).f14107d == this.f14107d) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(bb bbVar, int i10) {
        bb viewBinding = bbVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Context context = viewBinding.f15082e.getContext();
        View view = viewBinding.C;
        view.getLayoutParams().height = viewBinding.f15082e.getResources().getDimensionPixelOffset(this.f14107d);
        view.setBackground(j0.a.getDrawable(context, this.f14108e));
        float b9 = lj.k.b(Integer.valueOf(this.f14109f));
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        e0.i.s(view, b9);
    }

    public j1(int i10, int i11) {
        i10 = (i11 & 1) != 0 ? R.dimen.m_spacing : i10;
        int i12 = (i11 & 2) != 0 ? android.R.color.transparent : 0;
        this.f14107d = i10;
        this.f14108e = i12;
        this.f14109f = 0;
    }
}
