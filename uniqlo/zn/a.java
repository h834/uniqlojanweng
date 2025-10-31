package zn;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.d8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingFashionTasteFragment.kt */
/* loaded from: classes2.dex */
public final class a extends ip.a<d8> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Pair<String, List<pl.b>> f39119d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final ol.e f39120e;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull Pair<String, ? extends List<pl.b>> item, @NotNull ol.e viewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f39119d = item;
        this.f39120e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_new_onboarding_fashion_taste_header_item;
    }

    @Override // ip.a
    public final void w(d8 d8Var, int i10) {
        d8 viewBinding = d8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ol.e eVar = this.f39120e;
        viewBinding.n0(eVar);
        Pair<String, List<pl.b>> pair = this.f39119d;
        viewBinding.D.setText(pair.f21784a);
        gp.e eVar2 = new gp.e();
        RecyclerView recyclerView = viewBinding.C;
        recyclerView.getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(3);
        gridLayoutManager.S = eVar2.f14959i;
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(eVar2);
        List<pl.b> list = pair.f21785b;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new b(pair.f21784a, (pl.b) it.next(), eVar));
        }
        eVar2.E(arrayList);
    }

    @Override // ip.a
    public final d8 x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = d8.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        d8 d8Var = (d8) v.s(R.layout.cell_new_onboarding_fashion_taste_header_item, view, null);
        Intrinsics.checkNotNullExpressionValue(d8Var, "bind(...)");
        return d8Var;
    }
}
