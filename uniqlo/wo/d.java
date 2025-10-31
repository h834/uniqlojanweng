package wo;

import com.uniqlo.sg.catalogue.R;
import ij.pf;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pm.l;
import xl.w0;

/* compiled from: ChangeSizeCell.kt */
/* loaded from: classes2.dex */
public final class d extends hp.a<pf> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f34850f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w0 f34851d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final l f34852e;

    public d(@NotNull w0 item, @NotNull l changeSkuViewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(changeSkuViewModel, "changeSkuViewModel");
        this.f34851d = item;
        this.f34852e = changeSkuViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_change_sku_size;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof d) {
            if (Intrinsics.a(this.f34851d, ((d) other).f34851d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof d) && Intrinsics.a(this.f34851d.f36160a, ((d) other).f34851d.f36160a)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(pf pfVar, int i10) {
        pf viewBinding = pfVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f34851d);
        viewBinding.o0(this.f34852e);
        viewBinding.f15082e.setOnClickListener(new f4.d(this, 15));
        viewBinding.H();
    }
}
