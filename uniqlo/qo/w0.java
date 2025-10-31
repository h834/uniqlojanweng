package qo;

import androidx.recyclerview.widget.GridLayoutManager;
import com.uniqlo.sg.catalogue.R;
import ij.gx;
import ij.y2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSizeSectionCell.kt */
/* loaded from: classes2.dex */
public final class w0 extends c0 {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f28774k = 0;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f28775i;

    /* renamed from: j, reason: collision with root package name */
    public gx f28776j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(@NotNull dm.w viewModel, boolean z10) {
        super(viewModel, R.layout.view_search_filter_size, em.b.SIZE, z10);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f28775i = new gp.e<>();
    }

    public final void A(@NotNull List<v0> contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        gp.e<gp.h> eVar = this.f28775i;
        eVar.F();
        eVar.E(contents);
        ExpandableLayout expandableLayout = z().D;
        if (expandableLayout.a()) {
            expandableLayout.post(new f0(expandableLayout, 1));
        }
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof w0;
    }

    @Override // qo.c0, hp.a
    /* renamed from: y */
    public final void w(@NotNull y2 viewBinding, int i10) {
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        super.w(viewBinding, i10);
        h1.v vVar = z().C.f15101b;
        Intrinsics.d(vVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.databinding.ViewSearchFilterSizeBinding");
        gx gxVar = (gx) vVar;
        this.f28776j = gxVar;
        viewBinding.f15082e.getContext();
        gxVar.C.setLayoutManager(new GridLayoutManager(2));
        gx gxVar2 = this.f28776j;
        if (gxVar2 != null) {
            gxVar2.C.setAdapter(this.f28775i);
        } else {
            Intrinsics.k("contentBinding");
            throw null;
        }
    }
}
