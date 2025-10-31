package zo;

import com.uniqlo.sg.catalogue.R;
import gk.b0;
import ij.sg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListFilterSectionCell.kt */
/* loaded from: classes2.dex */
public final class v extends hp.a<sg> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f39217f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final pm.s f39218d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final b0 f39219e;

    public v(@NotNull pm.s filterViewModel, @NotNull b0 item) {
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f39218d = filterViewModel;
        this.f39219e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_list_filter_store_type_radio;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        v vVar;
        b0 b0Var;
        Intrinsics.checkNotNullParameter(other, "other");
        Integer num = null;
        if (other instanceof v) {
            vVar = (v) other;
        } else {
            vVar = null;
        }
        if (vVar != null && (b0Var = vVar.f39219e) != null) {
            num = b0Var.getLabel();
        }
        return Intrinsics.a(num, this.f39219e.getLabel());
    }

    @Override // hp.a
    public final void w(sg sgVar, int i10) {
        sg viewBinding = sgVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f39218d);
        viewBinding.n0(this.f39219e);
        viewBinding.f15082e.setOnClickListener(new aj.e(6, viewBinding, this));
        viewBinding.H();
    }
}
