package zo;

import an.o1;
import android.view.ViewStub;
import androidx.recyclerview.widget.LinearLayoutManager;
import h1.x;
import ij.iy;
import ij.mg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;
import org.jetbrains.annotations.NotNull;
import qo.i0;

/* compiled from: StoreListFilterSectionCell.kt */
/* loaded from: classes2.dex */
public final class q extends u {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f39202l = 0;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final pm.r f39203i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f39204j;

    /* renamed from: k, reason: collision with root package name */
    public iy f39205k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull pm.o viewModel, @NotNull pm.s filterViewModel) {
        super(viewModel, filterViewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        pm.r rVar = viewModel.u;
        if (rVar != null) {
            this.f39203i = rVar;
            this.f39204j = new gp.e<>();
        } else {
            Intrinsics.k("filterType");
            throw null;
        }
    }

    public final void A(@NotNull List<? extends gp.i<?>> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        gp.e<gp.h> eVar = this.f39204j;
        eVar.F();
        eVar.E(types);
        ExpandableLayout expandableLayout = z().H;
        if (expandableLayout.a()) {
            expandableLayout.post(new yo.e(expandableLayout, 1));
        }
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof q;
    }

    @Override // hp.a
    public final void w(mg mgVar, int i10) {
        mg viewBinding = mgVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f39216g = viewBinding;
        mg z10 = z();
        pm.o oVar = this.f39213d;
        z10.n0(oVar);
        x content = z().D;
        Intrinsics.checkNotNullExpressionValue(content, "content");
        Intrinsics.checkNotNullParameter(content, "<this>");
        ViewStub viewStub = content.f15100a;
        if (viewStub != null) {
            viewStub.setLayoutResource(this.f39215f);
            viewStub.inflate();
        }
        mg z11 = z();
        z11.G.setOnClickListener(new s9.b(this, 8));
        ExpandableLayout expandableLayout = z().H;
        expandableLayout.post(new i0(expandableLayout, 2));
        oVar.f27692d.c(o1.f1589a);
        h1.v vVar = viewBinding.D.f15101b;
        Intrinsics.d(vVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.databinding.ViewStoreListFilterGroupBinding");
        iy iyVar = (iy) vVar;
        this.f39205k = iyVar;
        viewBinding.f15082e.getContext();
        iyVar.C.setLayoutManager(new LinearLayoutManager(1));
        iy iyVar2 = this.f39205k;
        if (iyVar2 != null) {
            iyVar2.C.setAdapter(this.f39204j);
        } else {
            Intrinsics.k("contentBinding");
            throw null;
        }
    }
}
