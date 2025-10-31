package com.uniqlo.ja.catalogue.view.mobile.cart;

import an.i;
import an.j;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import hr.h0;
import ij.ml;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import kn.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;
import yj.k;
import yj.l;
import zr.q;

/* compiled from: CartFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0 {

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public static final C0139a f10853j0;

    /* renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f10854k0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f10855f0;
    public k g0;

    /* renamed from: h0, reason: collision with root package name */
    @NotNull
    public final i f10856h0 = j.a(this);

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final xq.a f10857i0 = new xq.a();

    /* compiled from: CartFragment.kt */
    /* renamed from: com.uniqlo.ja.catalogue.view.mobile.cart.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0139a {
    }

    /* compiled from: CartFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends RecyclerView.s {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void b(@NotNull RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            C0139a c0139a = a.f10853j0;
            a aVar = a.this;
            if (!aVar.s0().D.canScrollVertically(1)) {
                aVar.s0().H.setVisibility(8);
                aVar.s0().E.setVisibility(8);
                aVar.s0().F.setVisibility(0);
            } else {
                aVar.s0().H.setVisibility(0);
                aVar.s0().E.setVisibility(0);
                aVar.s0().F.setVisibility(8);
            }
        }
    }

    /* compiled from: CartFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<List<? extends l>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<l> f10859a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(PagingAdapter<? super l> pagingAdapter) {
            super(1);
            this.f10859a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends l> list) {
            List<? extends l> list2 = list;
            Intrinsics.c(list2);
            this.f10859a.S(list2, true);
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentCartBinding;");
        z.f23717a.getClass();
        f10854k0 = new h[]{lVar};
        f10853j0 = new C0139a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f10855f0;
        if (bVar != null) {
            this.g0 = (k) new r0(this, bVar).a(k.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(u());
        int i10 = ml.K;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        ml mlVar = (ml) v.Y(from, R.layout.fragment_cart, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(mlVar, "inflate(...)");
        this.f10856h0.b(this, f10854k0[0], mlVar);
        ml s02 = s0();
        k kVar = this.g0;
        if (kVar != null) {
            s02.n0(kVar);
            s0().D.h(new n(u()));
            s0().D.setHasFixedSize(true);
            i.c f10 = o.f(this);
            f10.setSupportActionBar(s0().I);
            s0().I.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
            f10.setTitle(R.string.cart_title);
            return s0().f15082e;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        k kVar = this.g0;
        if (kVar != null) {
            Resources x10 = x();
            Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
            PagingAdapter pagingAdapter = new PagingAdapter(new d(kVar, x10), false, 20);
            RecyclerView cartList = s0().D;
            Intrinsics.checkNotNullExpressionValue(cartList, "cartList");
            pagingAdapter.P(cartList);
            k kVar2 = this.g0;
            if (kVar2 != null) {
                pagingAdapter.D(new gp.l(new kn.c(kVar2)));
                pagingAdapter.N(new d9.j(), true);
                ml s02 = s0();
                s02.D.i(new b());
                k kVar3 = this.g0;
                if (kVar3 != null) {
                    h0 r10 = kVar3.f37586q.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                    or.a.a(or.c.h(r10, null, null, new c(pagingAdapter), 3), this.f10857i0);
                    k kVar4 = this.g0;
                    if (kVar4 != null) {
                        List<zj.a> list = k.f37584s;
                        ArrayList arrayList = new ArrayList(q.i(list));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new l((zj.a) it.next()));
                        }
                        kVar4.f37586q.c(arrayList);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    public final ml s0() {
        return (ml) this.f10856h0.a(this, f10854k0[0]);
    }
}
