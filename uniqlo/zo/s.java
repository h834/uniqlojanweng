package zo;

import com.uniqlo.sg.catalogue.R;
import gk.y;
import ij.qg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListFilterSectionCell.kt */
/* loaded from: classes2.dex */
public final class s extends hp.a<qg> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f39209f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final pm.s f39210d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final y f39211e;

    public s(@NotNull pm.s filterViewModel, @NotNull y item) {
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f39210d = filterViewModel;
        this.f39211e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_list_filter_store_prefecture_radio;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        s sVar;
        y yVar;
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof s) {
            sVar = (s) other;
        } else {
            sVar = null;
        }
        if (sVar != null && (yVar = sVar.f39211e) != null) {
            if (yVar.f14871a == this.f39211e.f14871a) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(qg qgVar, int i10) {
        qg viewBinding = qgVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.p0(this.f39210d);
        y yVar = this.f39211e;
        viewBinding.n0(yVar);
        viewBinding.o0(Intrinsics.a(yVar, y.f14870e));
        viewBinding.f15082e.setOnClickListener(new sn.p(2, viewBinding, this));
        viewBinding.H();
    }
}
