package cp;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.sy;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintFilterColorList.kt */
/* loaded from: classes2.dex */
public final class h extends hp.a<sy> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final vm.f f11204d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f11205e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final xq.a f11206f;

    public h(@NotNull vm.f filterViewModel) {
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        this.f11204d = filterViewModel;
        this.f11205e = new gp.e<>();
        this.f11206f = new xq.a();
    }

    @Override // gp.i
    public final int e() {
        return R.layout.view_style_hint_filter_color_list;
    }

    @Override // gp.i
    public final void v(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.v(viewHolder);
        this.f11206f.d();
    }

    @Override // hp.a
    public final void w(sy syVar, int i10) {
        sy viewBinding = syVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        RecyclerView recyclerView = viewBinding.C;
        viewBinding.f15082e.getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(2));
        gp.e<gp.h> eVar = this.f11205e;
        viewBinding.C.setAdapter(eVar);
        vm.f fVar = this.f11204d;
        or.a.a(or.c.h(fVar.f33516w, null, null, new g(this), 3), this.f11206f);
        wm.e F = fVar.f33516w.F();
        if (F != null) {
            eVar.F();
            List<wm.d> list = F.f34813a.f34806c;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            for (wm.d dVar : list) {
                arrayList.add(new f(dVar, fVar, F.f34814b.f34823c.contains(dVar)));
            }
            eVar.E(arrayList);
        }
    }
}
