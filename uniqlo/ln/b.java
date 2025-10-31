package ln;

import a2.p;
import an.i1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ek.e1;
import ek.t;
import h1.v;
import hr.h0;
import ij.sl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChildCategoryContentFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends Fragment implements ie0 {

    /* renamed from: f0, reason: collision with root package name */
    public i1 f22583f0;
    public OkHttpClient g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f22584h0;

    /* renamed from: i0, reason: collision with root package name */
    public sl f22585i0;

    /* renamed from: j0, reason: collision with root package name */
    public ak.d f22586j0;

    /* renamed from: l0, reason: collision with root package name */
    public PagingAdapter<? super ek.n> f22588l0;

    /* renamed from: m0, reason: collision with root package name */
    public List<ek.n> f22589m0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final xq.a f22587k0 = new xq.a();

    /* renamed from: n0, reason: collision with root package name */
    public t f22590n0 = new e1();

    /* compiled from: ChildCategoryContentFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            b bVar = b.this;
            sl slVar = bVar.f22585i0;
            if (slVar != null) {
                slVar.D.post(new n1.g(bVar, 25));
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: ChildCategoryContentFragment.kt */
    /* renamed from: ln.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0298b extends ms.j implements Function1<dn.f, Unit> {
        public C0298b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(dn.f fVar) {
            dn.f status = fVar;
            Intrinsics.checkNotNullParameter(status, "status");
            dn.g gVar = dn.g.f12149c;
            boolean b9 = g.a.b(status);
            PagingAdapter<? super ek.n> pagingAdapter = b.this.f22588l0;
            if (pagingAdapter != null) {
                int m4 = pagingAdapter.m();
                ArrayList arrayList = new ArrayList(m4);
                for (int i10 = 0; i10 < m4; i10++) {
                    arrayList.add(pagingAdapter.I(i10));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof sn.o) {
                        arrayList2.add(next);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((sn.o) it2.next()).c(b9);
                }
                return Unit.f21786a;
            }
            Intrinsics.k("adapter");
            throw null;
        }
    }

    /* compiled from: ChildCategoryContentFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<t, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(t tVar) {
            b bVar = b.this;
            bVar.f22590n0 = tVar;
            PagingAdapter<? super ek.n> pagingAdapter = bVar.f22588l0;
            if (pagingAdapter != null) {
                pagingAdapter.p();
                return Unit.f21786a;
            }
            Intrinsics.k("adapter");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f22584h0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f22586j0 = (ak.d) p.d(h02, "requireParentFragment(...)", h02, bVar, ak.d.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = sl.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        sl slVar = (sl) v.Y(inflater, R.layout.fragment_child_category_content, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(slVar, "inflate(...)");
        this.f22585i0 = slVar;
        int integer = x().getInteger(R.integer.product_search_category_list_column_num);
        ak.d dVar = this.f22586j0;
        if (dVar != null) {
            Context g0 = g0();
            Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
            OkHttpClient okHttpClient = this.g0;
            if (okHttpClient != null) {
                this.f22588l0 = new PagingAdapter<>(new f(integer, dVar, g0, okHttpClient, new a()), false, 20);
                sl slVar2 = this.f22585i0;
                if (slVar2 != null) {
                    slVar2.D.setHasFixedSize(false);
                    sl slVar3 = this.f22585i0;
                    if (slVar3 != null) {
                        slVar3.D.setNestedScrollingEnabled(false);
                        PagingAdapter<? super ek.n> pagingAdapter = this.f22588l0;
                        if (pagingAdapter != null) {
                            sl slVar4 = this.f22585i0;
                            if (slVar4 != null) {
                                RecyclerView list = slVar4.D;
                                Intrinsics.checkNotNullExpressionValue(list, "list");
                                pagingAdapter.P(list);
                                List<ek.n> list2 = this.f22589m0;
                                if (list2 != null) {
                                    s0(list2);
                                }
                                i1 i1Var = this.f22583f0;
                                if (i1Var != null) {
                                    h0 r10 = i1Var.f1518e.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                    or.a.a(or.c.h(r10, null, null, new C0298b(), 3), this.f22587k0);
                                    sl slVar5 = this.f22585i0;
                                    if (slVar5 != null) {
                                        return slVar5.f15082e;
                                    }
                                    Intrinsics.k("binding");
                                    throw null;
                                }
                                Intrinsics.k("networkStateObserver");
                                throw null;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                        Intrinsics.k("adapter");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("videoOkHttpClient");
            throw null;
        }
        Intrinsics.k("categoryViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        PagingAdapter<? super ek.n> pagingAdapter = this.f22588l0;
        if (pagingAdapter != null) {
            int m4 = pagingAdapter.m();
            ArrayList arrayList = new ArrayList(m4);
            for (int i10 = 0; i10 < m4; i10++) {
                arrayList.add(pagingAdapter.I(i10));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof sn.o) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((sn.o) it.next()).a();
            }
            this.f22587k0.d();
            this.M = true;
            return;
        }
        Intrinsics.k("adapter");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void P() {
        this.M = true;
        t tVar = this.f22590n0;
        if (tVar != null && (tVar instanceof ek.h)) {
            ek.h hVar = (ek.h) tVar;
            hVar.f13074c = false;
            hVar.f13076e = false;
            hVar.f13077f = false;
            ak.d dVar = this.f22586j0;
            if (dVar != null) {
                dVar.x(tVar);
            } else {
                Intrinsics.k("categoryViewModel");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        PagingAdapter<? super ek.n> pagingAdapter = this.f22588l0;
        if (pagingAdapter != null) {
            int m4 = pagingAdapter.m();
            ArrayList arrayList = new ArrayList(m4);
            for (int i10 = 0; i10 < m4; i10++) {
                arrayList.add(pagingAdapter.I(i10));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof sn.o) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((sn.o) it.next()).b();
            }
            return;
        }
        Intrinsics.k("adapter");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        PagingAdapter<? super ek.n> pagingAdapter = this.f22588l0;
        if (pagingAdapter != null) {
            int m4 = pagingAdapter.m();
            ArrayList arrayList = new ArrayList(m4);
            for (int i10 = 0; i10 < m4; i10++) {
                arrayList.add(pagingAdapter.I(i10));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof sn.o) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((sn.o) it2.next()).f();
            }
            long integer = x().getInteger(R.integer.delay_ripple);
            ak.d dVar = this.f22586j0;
            if (dVar != null) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                or.a.a(or.c.h(a0.a.g(dVar.D.y(400L, timeUnit).i(integer, timeUnit), "observeOn(...)"), null, null, new c(), 3), this.f22587k0);
                return;
            } else {
                Intrinsics.k("categoryViewModel");
                throw null;
            }
        }
        Intrinsics.k("adapter");
        throw null;
    }

    public final void s0(List<ek.n> list) {
        if (list.isEmpty()) {
            sl slVar = this.f22585i0;
            if (slVar != null) {
                RecyclerView list2 = slVar.D;
                Intrinsics.checkNotNullExpressionValue(list2, "list");
                s0.g(list2);
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
        sl slVar2 = this.f22585i0;
        if (slVar2 != null) {
            RecyclerView list3 = slVar2.D;
            Intrinsics.checkNotNullExpressionValue(list3, "list");
            s0.i(list3);
            PagingAdapter<? super ek.n> pagingAdapter = this.f22588l0;
            if (pagingAdapter != null) {
                pagingAdapter.S(list, true);
                return;
            } else {
                Intrinsics.k("adapter");
                throw null;
            }
        }
        Intrinsics.k("binding");
        throw null;
    }
}
