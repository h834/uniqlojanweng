package cp;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.uy;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintFilterGenderList.kt */
/* loaded from: classes2.dex */
public final class k extends hp.a<uy> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final vm.f f11211d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f11212e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final xq.a f11213f;

    public k(@NotNull vm.f filterViewModel) {
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        this.f11211d = filterViewModel;
        this.f11212e = new gp.e<>();
        this.f11213f = new xq.a();
    }

    @Override // gp.i
    public final int e() {
        return R.layout.view_style_hint_filter_gender_list;
    }

    @Override // gp.i
    public final void v(gp.h hVar) {
        hp.b viewHolder = (hp.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.v(viewHolder);
        this.f11213f.d();
    }

    @Override // hp.a
    public final void w(uy uyVar, int i10) {
        boolean z10;
        uy viewBinding = uyVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        RecyclerView recyclerView = viewBinding.C;
        viewBinding.f15082e.getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(2));
        gp.e<gp.h> eVar = this.f11212e;
        viewBinding.C.setAdapter(eVar);
        vm.f fVar = this.f11211d;
        or.a.a(or.c.h(fVar.f33516w, null, null, new j(this), 3), this.f11213f);
        wm.e F = fVar.f33516w.F();
        if (F != null) {
            eVar.F();
            List<wm.g> list = F.f34813a.f34804a;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            for (wm.g gVar : list) {
                if (F.f34814b.f34821a == gVar) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                arrayList.add(new i(gVar, fVar, z10));
            }
            eVar.E(arrayList);
        }
    }
}
