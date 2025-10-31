package fo;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.lc;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class g extends hp.a<lc> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14075d;

    /* renamed from: e, reason: collision with root package name */
    public lc f14076e;

    /* renamed from: f, reason: collision with root package name */
    public List<xl.k> f14077f;

    public g(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14075d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_style_book_view;
    }

    @Override // hp.a
    public final void w(lc lcVar, int i10) {
        boolean z10;
        gp.e eVar;
        lc viewBinding = lcVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        wl.i1 i1Var = this.f14075d;
        viewBinding.o0(i1Var);
        List<xl.k> list = this.f14077f;
        if (list != null) {
            if (list.size() > 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            viewBinding.n0(Boolean.valueOf(z10));
            RecyclerView recyclerView = viewBinding.C;
            recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(0));
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setAdapter(new gp.e());
            List<xl.k> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            for (xl.k kVar : list2) {
                RecyclerView.f adapter = recyclerView.getAdapter();
                Unit unit = null;
                if (adapter instanceof gp.e) {
                    eVar = (gp.e) adapter;
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    eVar.D(new h(kVar, i1Var));
                    unit = Unit.f21786a;
                }
                arrayList.add(unit);
            }
        }
        this.f14076e = viewBinding;
    }
}
