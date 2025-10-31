package cp;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.qy;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintFilterClothesSizeList.kt */
/* loaded from: classes2.dex */
public final class e extends hp.a<qy> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final vm.f f11196d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f11197e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final xq.a f11198f;

    public e(@NotNull vm.f filterViewModel) {
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        this.f11196d = filterViewModel;
        this.f11197e = new gp.e<>();
        this.f11198f = new xq.a();
    }

    @Override // gp.i
    public final int e() {
        return R.layout.view_style_hint_filter_clothes_size_list;
    }

    @Override // gp.i
    public final void v(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.v(viewHolder);
        this.f11198f.d();
    }

    @Override // hp.a
    public final void w(qy qyVar, int i10) {
        qy viewBinding = qyVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        RecyclerView recyclerView = viewBinding.C;
        viewBinding.f15082e.getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(2));
        gp.e<gp.h> eVar = this.f11197e;
        viewBinding.C.setAdapter(eVar);
        vm.f fVar = this.f11196d;
        or.a.a(or.c.h(fVar.f33516w, null, null, new d(this), 3), this.f11198f);
        wm.e F = fVar.f33516w.F();
        if (F != null) {
            eVar.F();
            List<wm.b> list = F.f34813a.f34807d;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            for (wm.b bVar : list) {
                arrayList.add(new c(bVar, fVar, F.f34814b.f34824d.contains(bVar)));
            }
            eVar.E(arrayList);
        }
    }
}
