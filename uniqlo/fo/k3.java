package fo;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.nc;
import ij.zh;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class k3 extends hp.a<nc> {
    public static final /* synthetic */ int h = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14145d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final vm.f f14146e;

    /* renamed from: f, reason: collision with root package name */
    public nc f14147f;

    /* renamed from: g, reason: collision with root package name */
    public List<xl.r1> f14148g;

    public k3(@NotNull wl.i1 productViewModel, @NotNull vm.f filterViewModel) {
        Intrinsics.checkNotNullParameter(productViewModel, "productViewModel");
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        this.f14145d = productViewModel;
        this.f14146e = filterViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_style_hint_view;
    }

    @Override // hp.a
    public final void w(nc ncVar, int i10) {
        gp.e eVar;
        nc viewBinding = ncVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f14147f = viewBinding;
        wl.i1 i1Var = this.f14145d;
        viewBinding.o0(i1Var);
        gp.e eVar2 = new gp.e();
        wm.f fVar = wm.f.GENDER;
        vm.f fVar2 = this.f14146e;
        cp.p pVar = new cp.p(wm.f.HEIGHT, i1Var, fVar2);
        boolean z10 = true;
        eVar2.E(zr.p.e(new cp.p(fVar, i1Var, fVar2), pVar));
        viewBinding.F.setAdapter(eVar2);
        List<xl.r1> list = this.f14148g;
        if (list != null) {
            if (list.size() <= 2) {
                z10 = false;
            }
            viewBinding.n0(Boolean.valueOf(z10));
            RecyclerView recyclerView = viewBinding.D;
            recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(0));
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setAdapter(new gp.e());
            List<xl.r1> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            for (xl.r1 r1Var : list2) {
                RecyclerView.f adapter = recyclerView.getAdapter();
                Unit unit = null;
                if (adapter instanceof gp.e) {
                    eVar = (gp.e) adapter;
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    eVar.D(new m3(r1Var, i1Var));
                    unit = Unit.f21786a;
                }
                arrayList.add(unit);
            }
        }
        y();
        viewBinding.C.C.setOnClickListener(new f4.g(this, 14));
    }

    public final void y() {
        zh zhVar;
        ConstraintLayout constraintLayout;
        int i10;
        nc ncVar = this.f14147f;
        if (ncVar != null && (zhVar = ncVar.C) != null && (constraintLayout = zhVar.D) != null) {
            if (lj.h.c(this.f14148g)) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            constraintLayout.setVisibility(i10);
        }
    }
}
