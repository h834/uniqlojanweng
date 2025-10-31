package mo;

import an.s1;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import ek.i1;
import ij.gw;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlpAdapter.kt */
/* loaded from: classes2.dex */
public final class e0 extends PagingAdapter<ek.n> {

    @NotNull
    public final gp.e<gp.h> A;

    @NotNull
    public final gp.l B;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final ko.b f23366w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final zl.c f23367x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final xq.a f23368y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f23369z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(@NotNull ko.b factory, @NotNull zl.c viewModel, @NotNull xq.a disposable) {
        super(factory, false, 20);
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.f23366w = factory;
        this.f23367x = viewModel;
        this.f23368y = disposable;
        this.f23369z = true;
        this.A = new gp.e<>();
        this.B = new gp.l();
    }

    @Override // com.fastretailing.design.paging.PagingAdapter
    public final boolean M() {
        if (!this.f23367x.K0.f15069b && this.f23369z) {
            return true;
        }
        return false;
    }

    public final void T(@NotNull ek.o layoutData) {
        gp.i<?> h;
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        boolean z10 = layoutData instanceof i1;
        ko.b bVar = this.f23366w;
        if (z10) {
            h = bVar.h(layoutData, ((i1) layoutData).f13099b);
        } else {
            h = bVar.h(layoutData, "");
        }
        this.B.q(h);
    }

    @Override // com.fastretailing.design.paging.PagingAdapter, d9.q
    @NotNull
    public final View h(@NotNull RecyclerView parent) {
        RecyclerView.n layoutManager;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        int i10 = gw.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        gw gwVar = (gw) h1.v.Y(from, R.layout.view_product_list_filter, parent, false, null);
        Intrinsics.checkNotNullExpressionValue(gwVar, "inflate(...)");
        zl.c cVar = this.f23367x;
        gwVar.n0(cVar);
        ArrayList arrayList = new ArrayList();
        boolean a12 = cVar.f38787w.a1();
        xq.a aVar = this.f23368y;
        ko.b bVar = this.f23366w;
        if (a12 && !bVar.f21503d) {
            arrayList.add(new qo.k0(em.b.STORE, cVar, bVar.f21504e, aVar));
        }
        boolean z10 = bVar.f21503d;
        s1 s1Var = bVar.f21504e;
        if (!z10) {
            arrayList.add(new qo.k0(em.b.OTHER, cVar, s1Var, aVar));
        }
        arrayList.add(new qo.k0(em.b.SIZE, cVar, s1Var, aVar));
        arrayList.add(new qo.k0(em.b.COLOR, cVar, s1Var, aVar));
        if (cVar.f38787w.W()) {
            arrayList.add(new qo.k0(em.b.PRICE, cVar, s1Var, aVar));
        }
        gp.e<gp.h> eVar = this.A;
        eVar.F();
        eVar.E(arrayList);
        RecyclerView recyclerView = gwVar.F;
        recyclerView.setAdapter(eVar);
        recyclerView.i(new c0(this, gwVar));
        Parcelable parcelable = cVar.F0;
        if (parcelable != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.p0(parcelable);
        }
        gwVar.H();
        View view = gwVar.f15082e;
        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
        return view;
    }
}
