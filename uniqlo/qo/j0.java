package qo;

import androidx.recyclerview.widget.GridLayoutManager;
import com.uniqlo.sg.catalogue.R;
import ij.cx;
import ij.y2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterFlagSectionCell.kt */
/* loaded from: classes2.dex */
public final class j0 extends c0 {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f28698i;

    /* renamed from: j, reason: collision with root package name */
    public cx f28699j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(@NotNull dm.w viewModel, boolean z10) {
        super(viewModel, R.layout.view_search_filter_flag, em.b.OTHER, z10);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f28698i = new gp.e<>();
    }

    public final void A(@NotNull List<h0> flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        gp.e<gp.h> eVar = this.f28698i;
        eVar.F();
        eVar.E(flags);
        ExpandableLayout expandableLayout = z().D;
        if (expandableLayout.a()) {
            expandableLayout.post(new i0(expandableLayout, 0));
        }
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof j0;
    }

    @Override // qo.c0, hp.a
    /* renamed from: y */
    public final void w(@NotNull y2 viewBinding, int i10) {
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        super.w(viewBinding, i10);
        h1.v vVar = viewBinding.C.f15101b;
        Intrinsics.d(vVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.databinding.ViewSearchFilterFlagBinding");
        cx cxVar = (cx) vVar;
        this.f28699j = cxVar;
        viewBinding.f15082e.getContext();
        cxVar.C.setLayoutManager(new GridLayoutManager(2));
        cx cxVar2 = this.f28699j;
        if (cxVar2 != null) {
            cxVar2.C.setAdapter(this.f28698i);
        } else {
            Intrinsics.k("contentBinding");
            throw null;
        }
    }
}
