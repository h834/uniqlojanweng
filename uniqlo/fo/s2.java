package fo;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.pc;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class s2 extends hp.a<pc> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14224d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final xl.e1 f14225e;

    /* renamed from: f, reason: collision with root package name */
    public pc f14226f;

    /* renamed from: g, reason: collision with root package name */
    public xl.d1 f14227g;

    public s2(@NotNull wl.i1 viewModel, @NotNull xl.e1 type) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f14224d = viewModel;
        this.f14225e = type;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_styling_view;
    }

    @Override // hp.a
    public final void w(pc pcVar, int i10) {
        gp.e eVar;
        gp.e eVar2;
        pc viewBinding = pcVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        wl.i1 i1Var = this.f14224d;
        viewBinding.p0(i1Var);
        xl.e1 e1Var = this.f14225e;
        viewBinding.o0(e1Var);
        xl.d1 d1Var = this.f14227g;
        if (d1Var != null) {
            viewBinding.n0(d1Var);
            RecyclerView recyclerView = viewBinding.C;
            recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(0));
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setAdapter(new gp.e());
            List<xl.c1> list = d1Var.f35852c;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            for (xl.c1 c1Var : list) {
                Unit unit = null;
                if (c1Var instanceof xl.s1) {
                    RecyclerView.f adapter = recyclerView.getAdapter();
                    if (adapter instanceof gp.e) {
                        eVar2 = (gp.e) adapter;
                    } else {
                        eVar2 = null;
                    }
                    if (eVar2 != null) {
                        eVar2.D(new o3((xl.s1) c1Var, i1Var, e1Var));
                        unit = Unit.f21786a;
                    }
                } else {
                    RecyclerView.f adapter2 = recyclerView.getAdapter();
                    if (adapter2 instanceof gp.e) {
                        eVar = (gp.e) adapter2;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        eVar.D(new i(c1Var, i1Var, e1Var));
                        unit = Unit.f21786a;
                    }
                }
                arrayList.add(unit);
            }
        }
        this.f14226f = viewBinding;
    }
}
