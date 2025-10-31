package p9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardItems.kt */
/* loaded from: classes.dex */
public final class n0 extends hp.a<i9.o0> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final t f27301d;

    public n0(@NotNull t viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f27301d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.lib_payment_cell_new_card;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other.getClass() == n0.class) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(i9.o0 o0Var, int i10) {
        i9.o0 binding = o0Var;
        Intrinsics.checkNotNullParameter(binding, "binding");
        binding.n0(this.f27301d);
    }
}
