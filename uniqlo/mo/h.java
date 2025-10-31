package mo;

import com.uniqlo.sg.catalogue.R;
import ij.r5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageItem.kt */
/* loaded from: classes2.dex */
public final class h extends hp.a<r5> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.o f23386d;

    public h(@NotNull ek.o model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.f23386d = model;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_image_item;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof h;
    }

    @Override // hp.a
    public final void w(r5 r5Var, int i10) {
        r5 viewBinding = r5Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ek.o oVar = this.f23386d;
        if (oVar instanceof ek.b0) {
            viewBinding.n0((ek.b0) oVar);
        }
    }
}
