package no;

import an.s1;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.gw;
import java.util.ArrayList;
import ko.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qo.k0;
import zl.h0;
import zl.m1;

/* compiled from: ProductListAdapter.kt */
/* loaded from: classes2.dex */
public final class h extends PagingAdapter<h0> {
    public boolean A;

    @NotNull
    public final gp.e<gp.h> B;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final t f24612w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final m1 f24613x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final xq.a f24614y;

    /* renamed from: z, reason: collision with root package name */
    public int f24615z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull t factory, @NotNull m1 viewModel, @NotNull xq.a disposable) {
        super(factory, false, 20);
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.f24612w = factory;
        this.f24613x = viewModel;
        this.f24614y = disposable;
        this.A = true;
        this.B = new gp.e<>();
    }

    @Override // com.fastretailing.design.paging.PagingAdapter
    public final boolean M() {
        if (!this.f24613x.K0.f15069b && this.A) {
            return true;
        }
        return false;
    }

    @Override // com.fastretailing.design.paging.PagingAdapter, d9.q
    @NotNull
    public final View h(@NotNull RecyclerView parent) {
        RecyclerView.n layoutManager;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        int i10 = gw.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        gw gwVar = (gw) v.Y(from, R.layout.view_product_list_filter, parent, false, null);
        Intrinsics.checkNotNullExpressionValue(gwVar, "inflate(...)");
        m1 m1Var = this.f24613x;
        gwVar.n0(m1Var);
        ArrayList arrayList = new ArrayList();
        boolean a12 = m1Var.f38787w.a1();
        xq.a aVar = this.f24614y;
        t tVar = this.f24612w;
        if (a12 && !tVar.f21723g) {
            arrayList.add(new k0(em.b.STORE, m1Var, tVar.h, aVar));
        }
        boolean z10 = tVar.f21723g;
        s1 s1Var = tVar.h;
        if (!z10) {
            arrayList.add(new k0(em.b.OTHER, m1Var, s1Var, aVar));
        }
        arrayList.add(new k0(em.b.SIZE, m1Var, s1Var, aVar));
        arrayList.add(new k0(em.b.COLOR, m1Var, s1Var, aVar));
        if (m1Var.f38787w.W()) {
            arrayList.add(new k0(em.b.PRICE, m1Var, s1Var, aVar));
        }
        gp.e<gp.h> eVar = this.B;
        eVar.F();
        eVar.E(arrayList);
        RecyclerView recyclerView = gwVar.F;
        recyclerView.setAdapter(eVar);
        recyclerView.i(new g(this, gwVar));
        Parcelable parcelable = m1Var.F0;
        if (parcelable != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.p0(parcelable);
        }
        gwVar.H();
        View view = gwVar.f15082e;
        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
        return view;
    }
}
