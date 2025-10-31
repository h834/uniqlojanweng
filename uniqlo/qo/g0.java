package qo;

import androidx.recyclerview.widget.GridLayoutManager;
import com.uniqlo.sg.catalogue.R;
import ij.ax;
import ij.y2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterColorSectionCell.kt */
/* loaded from: classes2.dex */
public final class g0 extends c0 {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f28662i;

    /* renamed from: j, reason: collision with root package name */
    public ax f28663j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(@NotNull dm.w viewModel, boolean z10) {
        super(viewModel, R.layout.view_search_filter_color, em.b.COLOR, z10);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f28662i = new gp.e<>();
    }

    public final void A(@NotNull List<e0> contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        gp.e<gp.h> eVar = this.f28662i;
        eVar.F();
        eVar.E(contents);
        ExpandableLayout expandableLayout = z().D;
        if (expandableLayout.a()) {
            expandableLayout.post(new f0(expandableLayout, 0));
        }
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof g0;
    }

    @Override // qo.c0, hp.a
    /* renamed from: y */
    public final void w(@NotNull y2 viewBinding, int i10) {
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        super.w(viewBinding, i10);
        h1.v vVar = z().C.f15101b;
        Intrinsics.d(vVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.databinding.ViewSearchFilterColorBinding");
        ax axVar = (ax) vVar;
        this.f28663j = axVar;
        viewBinding.f15082e.getContext();
        axVar.C.setLayoutManager(new GridLayoutManager(2));
        ax axVar2 = this.f28663j;
        if (axVar2 != null) {
            axVar2.C.setAdapter(this.f28662i);
        } else {
            Intrinsics.k("contentBinding");
            throw null;
        }
    }
}
