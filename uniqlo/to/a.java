package to;

import an.i;
import an.j;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import gm.e;
import gm.l;
import h1.v;
import hm.g;
import hr.a0;
import hr.h0;
import ij.eo;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;

/* compiled from: ReviewFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0 {

    /* renamed from: j0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f31798j0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f31799f0;
    public l g0;

    /* renamed from: h0, reason: collision with root package name */
    @NotNull
    public final i f31800h0 = j.a(this);

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final xq.a f31801i0 = new xq.a();

    /* compiled from: ReviewFragment.kt */
    /* renamed from: to.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0445a extends ms.j implements Function1<List<? extends g>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<g> f31802a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0445a(PagingAdapter<? super g> pagingAdapter) {
            super(1);
            this.f31802a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends g> list) {
            List<? extends g> list2 = list;
            Intrinsics.c(list2);
            this.f31802a.S(list2, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: ReviewFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<d9.h, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<g> f31803a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(PagingAdapter<? super g> pagingAdapter) {
            super(1);
            this.f31803a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            d9.h hVar2 = hVar;
            Intrinsics.c(hVar2);
            this.f31803a.N(hVar2, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: ReviewFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<d9.c, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.c cVar) {
            l lVar = a.this.g0;
            if (lVar != null) {
                lVar.f14928p.p3();
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: ReviewFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<String, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            h<Object>[] hVarArr = a.f31798j0;
            View view = a.this.s0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter("Create Review", "text");
            Snackbar i10 = Snackbar.i(view, "Create Review", -1);
            Intrinsics.checkNotNullExpressionValue(i10, "make(...)");
            Intrinsics.checkNotNullParameter(i10, "<this>");
            ((TextView) i10.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
            i10.l();
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentReviewBinding;");
        z.f23717a.getClass();
        f31798j0 = new h[]{lVar};
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f31799f0;
        if (bVar != null) {
            this.g0 = (l) new r0(this, bVar).a(l.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void L(@NotNull Menu menu, @NotNull MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        inflater.inflate(R.menu.review, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String productId;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = eo.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        eo eoVar = (eo) v.Y(inflater, R.layout.fragment_review, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(eoVar, "inflate(...)");
        this.f31800h0.b(this, f31798j0[0], eoVar);
        eo s02 = s0();
        l lVar = this.g0;
        if (lVar != null) {
            s02.n0(lVar);
            i.c f10 = o.f(this);
            f10.setSupportActionBar(s0().H);
            i.a supportActionBar = f10.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.m(true);
                supportActionBar.n();
            }
            l lVar2 = this.g0;
            if (lVar2 != null) {
                Bundle bundle2 = this.f3302i;
                if (bundle2 != null) {
                    productId = bundle2.getString("productId");
                } else {
                    productId = null;
                }
                if (productId != null) {
                    Intrinsics.checkNotNullParameter(productId, "productId");
                    lVar2.f14931s = productId;
                    e eVar = lVar2.f14928p;
                    eVar.y3(productId);
                    a0 j42 = eVar.j4();
                    wq.o oVar = lVar2.f14929q;
                    h0 r10 = j42.r(oVar);
                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                    k h = or.c.h(r10, null, null, new gm.i(lVar2), 3);
                    xq.a aVar = lVar2.f29715i;
                    or.a.a(h, aVar);
                    h0 r11 = eVar.J4().r(oVar);
                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                    or.a.a(or.c.h(r11, null, null, new gm.j(lVar2), 3), aVar);
                    h0 r12 = eVar.x3().x(lVar2.f14930r).r(oVar);
                    Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                    or.a.a(or.c.h(r12, null, null, new gm.k(lVar2), 3), aVar);
                    l lVar3 = this.g0;
                    if (lVar3 != null) {
                        lVar3.f14928p.p3();
                        l lVar4 = this.g0;
                        if (lVar4 != null) {
                            Resources x10 = x();
                            Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                            PagingAdapter pagingAdapter = new PagingAdapter(new to.b(lVar4, x10), false, 20);
                            RecyclerView reviewList = s0().F;
                            Intrinsics.checkNotNullExpressionValue(reviewList, "reviewList");
                            pagingAdapter.P(reviewList);
                            l lVar5 = this.g0;
                            if (lVar5 != null) {
                                h0 r13 = lVar5.f14933v.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                k h10 = or.c.h(r13, null, null, new C0445a(pagingAdapter), 3);
                                xq.a aVar2 = this.f31801i0;
                                or.a.a(h10, aVar2);
                                l lVar6 = this.g0;
                                if (lVar6 != null) {
                                    h0 r14 = lVar6.f14932t.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                    or.a.a(or.c.h(r14, null, null, new b(pagingAdapter), 3), aVar2);
                                    h0 r15 = pagingAdapter.f8179m.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                    or.a.a(or.c.h(r15, null, null, new c(), 3), aVar2);
                                    l lVar7 = this.g0;
                                    if (lVar7 != null) {
                                        or.a.a(or.c.h(lVar7.u, null, null, new d(), 3), aVar2);
                                        return s0().f15082e;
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
                    Intrinsics.k("viewModel");
                    throw null;
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f31801i0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId != 16908332) {
            if (itemId != R.id.menu_review) {
                return false;
            }
            View view = s0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter("Filter", "text");
            Snackbar i10 = Snackbar.i(view, "Filter", -1);
            i10.k("ok", new View.OnClickListener() { // from class: an.p1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                }
            });
            Intrinsics.checkNotNullExpressionValue(i10, "setAction(...)");
            Intrinsics.checkNotNullParameter(i10, "<this>");
            ((TextView) i10.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
            i10.l();
        } else {
            w().P();
        }
        return true;
    }

    public final eo s0() {
        return (eo) this.f31800h0.a(this, f31798j0[0]);
    }
}
