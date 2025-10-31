package cp;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.wy;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintFilterModelHeightList.kt */
/* loaded from: classes2.dex */
public final class n extends hp.a<wy> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final vm.f f11218d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f11219e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final xq.a f11220f;

    public n(@NotNull vm.f filterViewModel) {
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        this.f11218d = filterViewModel;
        this.f11219e = new gp.e<>();
        this.f11220f = new xq.a();
    }

    @Override // gp.i
    public final int e() {
        return R.layout.view_style_hint_filter_model_height_list;
    }

    @Override // gp.i
    public final void v(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.v(viewHolder);
        this.f11220f.d();
    }

    @Override // hp.a
    public final void w(wy wyVar, int i10) {
        wy viewBinding = wyVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        RecyclerView recyclerView = viewBinding.C;
        viewBinding.f15082e.getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(2));
        gp.e<gp.h> eVar = this.f11219e;
        viewBinding.C.setAdapter(eVar);
        vm.f fVar = this.f11218d;
        or.a.a(or.c.h(fVar.f33516w, null, null, new m(this), 3), this.f11220f);
        wm.e F = fVar.f33516w.F();
        if (F != null) {
            eVar.F();
            List<wm.h> list = F.f34813a.f34805b;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            for (wm.h hVar : list) {
                arrayList.add(new l(hVar, fVar, Intrinsics.a(F.f34814b.f34822b, hVar)));
            }
            eVar.E(arrayList);
        }
    }
}
