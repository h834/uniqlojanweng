package u9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BankSelectionCell.kt */
/* loaded from: classes.dex */
public final class k0 extends hp.a<i9.s> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final n9.d f32420d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final x0 f32421e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f32422f;

    public k0(@NotNull n9.d bank, @NotNull x0 viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f32420d = bank;
        this.f32421e = viewModel;
        this.f32422f = z10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.lib_payment_cell_bank_selection;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof k0) {
            k0 k0Var = (k0) other;
            if (Intrinsics.a(k0Var.f32420d, this.f32420d) && k0Var.f32422f == this.f32422f) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(i9.s sVar, int i10) {
        i9.s viewBinding = sVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f32420d);
        viewBinding.p0(this.f32421e);
        viewBinding.o0(Boolean.valueOf(this.f32422f));
    }
}
