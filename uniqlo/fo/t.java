package fo;

import com.uniqlo.sg.catalogue.R;
import ij.z9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class t extends hp.a<z9> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f14228d;

    /* renamed from: e, reason: collision with root package name */
    public final wl.i1 f14229e;

    public t(wl.i1 i1Var, @NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.f14228d = content;
        this.f14229e = i1Var;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_about_content;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof t) && Intrinsics.a(((t) other).f14228d, this.f14228d)) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof t;
    }

    @Override // hp.a
    public final void w(z9 z9Var, int i10) {
        int i11;
        z9 viewBinding = z9Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14228d);
        wl.i1 i1Var = this.f14229e;
        if (i1Var == null) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        viewBinding.o0(Integer.valueOf(i11));
        viewBinding.p0(i1Var);
    }
}
