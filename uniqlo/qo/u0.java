package qo;

import android.view.View;
import com.uniqlo.sg.catalogue.R;
import ij.c3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSectionCell.kt */
/* loaded from: classes2.dex */
public final class u0 extends hp.a<c3> {
    public static final /* synthetic */ int h = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final dm.w f28761d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final c0 f28762e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final em.b f28763f;

    /* renamed from: g, reason: collision with root package name */
    public c3 f28764g;

    public u0(@NotNull dm.w viewModel, @NotNull c0 expandableFilterItem, @NotNull em.b type) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(expandableFilterItem, "expandableFilterItem");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f28761d = viewModel;
        this.f28762e = expandableFilterItem;
        this.f28763f = type;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_filter_group;
    }

    @Override // hp.a
    public final void w(c3 c3Var, int i10) {
        c3 viewBinding = c3Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f28764g = viewBinding;
        y().o0(this.f28761d);
        y().n0(this.f28763f);
        c3 y10 = y();
        y10.D.setOnClickListener(new f4.e(this, 11));
    }

    @Override // hp.a, gp.i
    @NotNull
    /* renamed from: x */
    public final hp.b<c3> n(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        hp.b<c3> n10 = super.n(itemView);
        n10.o(false);
        Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
        return n10;
    }

    @NotNull
    public final c3 y() {
        c3 c3Var = this.f28764g;
        if (c3Var != null) {
            return c3Var;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
