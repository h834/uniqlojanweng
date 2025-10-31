package zo;

import com.uniqlo.sg.catalogue.R;
import gk.a0;
import ij.og;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListFilterSectionCell.kt */
/* loaded from: classes2.dex */
public final class r extends hp.a<og> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f39206f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final pm.s f39207d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final a0 f39208e;

    public r(@NotNull pm.s filterViewModel, @NotNull a0 item) {
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f39207d = filterViewModel;
        this.f39208e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_list_filter_parking_checkbox;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        r rVar;
        a0 a0Var;
        Intrinsics.checkNotNullParameter(other, "other");
        Integer num = null;
        if (other instanceof r) {
            rVar = (r) other;
        } else {
            rVar = null;
        }
        if (rVar != null && (a0Var = rVar.f39208e) != null) {
            num = a0Var.getLabel();
        }
        return Intrinsics.a(num, this.f39208e.getLabel());
    }

    @Override // hp.a
    public final void w(og ogVar, int i10) {
        og viewBinding = ogVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f39208e);
        viewBinding.o0(this.f39207d);
        viewBinding.f15082e.setOnClickListener(new aj.e(5, viewBinding, this));
        viewBinding.H();
    }
}
