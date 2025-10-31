package zo;

import com.uniqlo.sg.catalogue.R;
import gk.z;
import ij.kg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListFilterSectionCell.kt */
/* loaded from: classes2.dex */
public final class p extends hp.a<kg> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f39199f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final pm.s f39200d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final z f39201e;

    public p(@NotNull pm.s filterViewModel, @NotNull z item) {
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f39200d = filterViewModel;
        this.f39201e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_list_filter_department_checkbox;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        p pVar;
        z zVar;
        Intrinsics.checkNotNullParameter(other, "other");
        Integer num = null;
        if (other instanceof p) {
            pVar = (p) other;
        } else {
            pVar = null;
        }
        if (pVar != null && (zVar = pVar.f39201e) != null) {
            num = zVar.getLabel();
        }
        return Intrinsics.a(num, this.f39201e.getLabel());
    }

    @Override // hp.a
    public final void w(kg kgVar, int i10) {
        kg viewBinding = kgVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f39201e);
        viewBinding.o0(this.f39200d);
        viewBinding.f15082e.setOnClickListener(new gd.h(3, viewBinding, this));
        viewBinding.H();
    }
}
