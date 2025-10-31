package qo;

import am.e;
import com.uniqlo.sg.catalogue.R;
import ij.a3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterFlagCell.kt */
/* loaded from: classes2.dex */
public final class h0 extends hp.a<a3> {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f28680g = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final dm.y f28681d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final e.b f28682e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final h1.n f28683f;

    public h0(@NotNull dm.y filterViewModel, @NotNull e.b item, @NotNull h1.n isChecked) {
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(isChecked, "isChecked");
        this.f28681d = filterViewModel;
        this.f28682e = item;
        this.f28683f = isChecked;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_filter_flag_checkbox;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof h0) {
            if (Intrinsics.a(this.f28682e, ((h0) other).f28682e)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof h0) && Intrinsics.a(this.f28682e.f1246a, ((h0) other).f28682e.f1246a)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(a3 a3Var, int i10) {
        a3 viewBinding = a3Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f28682e);
        viewBinding.n0(this.f28683f);
        viewBinding.f15082e.setOnClickListener(new ao.f(1, viewBinding, this));
        viewBinding.H();
    }
}
