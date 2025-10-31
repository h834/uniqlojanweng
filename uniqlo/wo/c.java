package wo;

import com.uniqlo.sg.catalogue.R;
import ij.nf;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pm.l;
import xl.s0;

/* compiled from: ChangeLengthCell.kt */
/* loaded from: classes2.dex */
public final class c extends hp.a<nf> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f34847f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final s0 f34848d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final l f34849e;

    public c(@NotNull s0 item, @NotNull l changeSkuViewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(changeSkuViewModel, "changeSkuViewModel");
        this.f34848d = item;
        this.f34849e = changeSkuViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_change_sku_length;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof c) {
            if (Intrinsics.a(this.f34848d, ((c) other).f34848d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof c) && Intrinsics.a(this.f34848d.f36071a, ((c) other).f34848d.f36071a)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(nf nfVar, int i10) {
        nf viewBinding = nfVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f34848d);
        viewBinding.o0(this.f34849e);
        viewBinding.f15082e.setOnClickListener(new s9.b(this, 7));
        viewBinding.H();
    }
}
