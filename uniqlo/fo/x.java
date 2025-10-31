package fo;

import com.uniqlo.sg.catalogue.R;
import ij.x8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class x extends hp.a<x8> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f14383d;

    public x() {
        Intrinsics.checkNotNullParameter("Ask a question in Chat", "content");
        this.f14383d = "Ask a question in Chat";
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_ask_question_content;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof x) && Intrinsics.a(((x) other).f14383d, this.f14383d)) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof x;
    }

    @Override // hp.a
    public final void w(x8 x8Var, int i10) {
        x8 viewBinding = x8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14383d);
    }
}
