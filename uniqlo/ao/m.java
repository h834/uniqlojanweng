package ao;

import an.a0;
import an.r;
import an.s;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import hr.h0;
import ij.gn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v0.e0;
import v0.p0;
import zr.b0;

/* compiled from: OrderStatusListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class m extends Fragment implements ie0, je0 {

    /* renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f6132n0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public gn f6133f0;

    @NotNull
    public final xq.a g0 = new xq.a();

    /* renamed from: h0, reason: collision with root package name */
    public ql.i f6134h0;

    /* renamed from: i0, reason: collision with root package name */
    public PagingAdapter<? super i> f6135i0;

    /* renamed from: j0, reason: collision with root package name */
    public r f6136j0;

    /* renamed from: k0, reason: collision with root package name */
    public fn.a f6137k0;

    /* renamed from: l0, reason: collision with root package name */
    public r0.b f6138l0;

    /* renamed from: m0, reason: collision with root package name */
    public a0 f6139m0;

    /* compiled from: OrderStatusListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<String, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            fn.a aVar = m.this.f6137k0;
            if (aVar != null) {
                fn.a.T(aVar, it, null, false, null, null, 494);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: OrderStatusListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<String, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            fn.a aVar = m.this.f6137k0;
            if (aVar != null) {
                fn.a.T(aVar, it, null, false, null, null, 494);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: OrderStatusListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            m mVar = m.this;
            fn.a aVar = mVar.f6137k0;
            if (aVar != null) {
                aVar.m(mVar, 11);
            } else {
                Intrinsics.k("navigator");
                throw null;
            }
        }
    }

    /* compiled from: OrderStatusListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<String, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String uriString = str;
            Intrinsics.checkNotNullParameter(uriString, "it");
            fn.a aVar = m.this.f6137k0;
            if (aVar != null) {
                Intrinsics.checkNotNullParameter(uriString, "uriString");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(uriString));
                aVar.f14016a.startActivity(intent);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: OrderStatusListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<List<? extends rl.l>, Unit> {
        public e() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends rl.l> list) {
            List<? extends rl.l> items = list;
            Intrinsics.checkNotNullParameter(items, "items");
            m mVar = m.this;
            PagingAdapter<? super i> pagingAdapter = mVar.f6135i0;
            if (pagingAdapter != null) {
                mVar.t0(items);
                gn gnVar = mVar.f6133f0;
                if (gnVar != null) {
                    RecyclerView orderStatusList = gnVar.C;
                    Intrinsics.checkNotNullExpressionValue(orderStatusList, "orderStatusList");
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    if (e0.g.c(orderStatusList) && !orderStatusList.isLayoutRequested()) {
                        int m4 = pagingAdapter.m();
                        ArrayList arrayList = new ArrayList(m4);
                        int i10 = 0;
                        for (int i11 = 0; i11 < m4; i11++) {
                            arrayList.add(pagingAdapter.I(i11));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (next instanceof ao.g) {
                                arrayList2.add(next);
                            }
                        }
                        if ((!items.isEmpty()) && (!arrayList2.isEmpty())) {
                            gn gnVar2 = mVar.f6133f0;
                            if (gnVar2 != null) {
                                RecyclerView.n layoutManager = gnVar2.C.getLayoutManager();
                                Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                                int Z0 = linearLayoutManager.Z0();
                                if (Z0 != -1) {
                                    i10 = Z0;
                                }
                                m.s0(mVar, arrayList2.subList(i10, linearLayoutManager.a1() + 1));
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        }
                    } else {
                        orderStatusList.addOnLayoutChangeListener(new n(pagingAdapter, items, mVar));
                    }
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: OrderStatusListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<d9.c, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.c cVar) {
            ql.i iVar = m.this.f6134h0;
            if (iVar != null) {
                iVar.f28543p.e1();
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: OrderStatusListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends RecyclerView.s {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<i> f6146a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ m f6147b;

        /* JADX WARN: Multi-variable type inference failed */
        public g(PagingAdapter<? super i> pagingAdapter, m mVar) {
            this.f6146a = pagingAdapter;
            this.f6147b = mVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(int i10, @NotNull RecyclerView recyclerView) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (i10 == 0) {
                PagingAdapter<i> pagingAdapter = this.f6146a;
                int m4 = pagingAdapter.m();
                ArrayList arrayList = new ArrayList(m4);
                for (int i11 = 0; i11 < m4; i11++) {
                    arrayList.add(pagingAdapter.I(i11));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (obj instanceof ao.g) {
                        arrayList2.add(obj);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    RecyclerView.n layoutManager = recyclerView.getLayoutManager();
                    Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    m.s0(this.f6147b, arrayList2.subList(linearLayoutManager.Z0(), linearLayoutManager.a1() + 1));
                }
            }
        }
    }

    public static final void s0(m mVar, List list) {
        Object obj;
        Object obj2;
        mVar.getClass();
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((ao.g) obj).f6111e.f6123l) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        ao.g gVar = (ao.g) obj;
        if (gVar != null) {
            int indexOf = list.indexOf(gVar);
            ql.i iVar = mVar.f6134h0;
            if (iVar != null) {
                iVar.B.c(Integer.valueOf(indexOf));
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj2 = it2.next();
                if (((ao.g) obj2).f6111e.f6125n) {
                    break;
                }
            } else {
                obj2 = null;
                break;
            }
        }
        ao.g gVar2 = (ao.g) obj2;
        if (gVar2 != null) {
            int indexOf2 = list.indexOf(gVar2);
            ql.i iVar2 = mVar.f6134h0;
            if (iVar2 != null) {
                iVar2.C.c(Integer.valueOf(indexOf2));
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        if (i11 == -1 && i10 == 11) {
            ql.i iVar = this.f6134h0;
            if (iVar != null) {
                iVar.f28543p.X4();
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f6138l0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f6134h0 = (ql.i) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, ql.i.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        hr.l a10;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = gn.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        gn gnVar = (gn) v.Y(inflater, R.layout.fragment_order_status_list, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(gnVar, "inflate(...)");
        this.f6133f0 = gnVar;
        if (gnVar != null) {
            ql.i iVar = this.f6134h0;
            if (iVar != null) {
                gnVar.n0(iVar);
                r rVar = this.f6136j0;
                if (rVar != null) {
                    cr.k a11 = rVar.a();
                    xq.a aVar = this.g0;
                    or.a.a(a11, aVar);
                    gn gnVar2 = this.f6133f0;
                    if (gnVar2 != null) {
                        RecyclerView orderStatusList = gnVar2.C;
                        Intrinsics.checkNotNullExpressionValue(orderStatusList, "orderStatusList");
                        orderStatusList.h(new ep.a(orderStatusList));
                        ql.i iVar2 = this.f6134h0;
                        if (iVar2 != null) {
                            h0 r10 = iVar2.f28549w.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                            or.a.a(or.c.h(r10, null, null, new a(), 3), aVar);
                            ql.i iVar3 = this.f6134h0;
                            if (iVar3 != null) {
                                h0 r11 = iVar3.f28551y.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                or.a.a(or.c.h(r11, null, null, new b(), 3), aVar);
                                ql.i iVar4 = this.f6134h0;
                                if (iVar4 != null) {
                                    r rVar2 = this.f6136j0;
                                    if (rVar2 != null) {
                                        a10 = an.p.a(iVar4.F, rVar2, s.f1595a);
                                        xq.b v4 = a10.r(vq.b.a()).v(new c(), ar.a.f6230e, ar.a.f6228c);
                                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                        or.a.a(v4, aVar);
                                        ql.i iVar5 = this.f6134h0;
                                        if (iVar5 != null) {
                                            h0 r12 = iVar5.A.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                            or.a.a(or.c.h(r12, null, null, new d(), 3), aVar);
                                            ql.i iVar6 = this.f6134h0;
                                            if (iVar6 != null) {
                                                tr.a<List<rl.l>> aVar2 = iVar6.u;
                                                or.a.a(or.c.h(a2.p.h(a2.p.g(aVar2, aVar2, "hide(...)"), "observeOn(...)"), null, null, new e(), 3), aVar);
                                                gn gnVar3 = this.f6133f0;
                                                if (gnVar3 != null) {
                                                    return gnVar3.f15082e;
                                                }
                                                Intrinsics.k("binding");
                                                throw null;
                                            }
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("doubleClickPreventer");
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
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("doubleClickPreventer");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.g0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        this.f6135i0 = null;
        gn gnVar = this.f6133f0;
        if (gnVar != null) {
            ArrayList arrayList = gnVar.C.f5491r0;
            if (arrayList != null) {
                arrayList.clear();
                return;
            }
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        ql.i iVar = this.f6134h0;
        if (iVar != null) {
            iVar.D.c(Boolean.FALSE);
            ql.i iVar2 = this.f6134h0;
            if (iVar2 != null) {
                Resources x10 = x();
                Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                PagingAdapter<? super i> pagingAdapter = new PagingAdapter<>(new k(iVar2, x10), false, 20);
                gn gnVar = this.f6133f0;
                if (gnVar != null) {
                    RecyclerView orderStatusList = gnVar.C;
                    Intrinsics.checkNotNullExpressionValue(orderStatusList, "orderStatusList");
                    pagingAdapter.P(orderStatusList);
                    h0 r10 = pagingAdapter.f8179m.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                    or.a.a(or.c.h(r10, null, null, new f(), 3), this.g0);
                    this.f6135i0 = pagingAdapter;
                    gn gnVar2 = this.f6133f0;
                    if (gnVar2 != null) {
                        gnVar2.C.i(new g(pagingAdapter, this));
                        ql.i iVar3 = this.f6134h0;
                        if (iVar3 != null) {
                            List<rl.l> F = iVar3.u.F();
                            if (F == null) {
                                F = b0.f39229a;
                            }
                            t0(F);
                            return;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
    }

    @Override // jj.je0
    public final boolean e() {
        return true;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public final void t0(List<rl.l> list) {
        ?? r22;
        i a10;
        PagingAdapter pagingAdapter = this.f6135i0;
        if (pagingAdapter != null) {
            if (list != null) {
                r22 = new ArrayList();
                for (rl.l model : list) {
                    Context context = g0();
                    Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
                    a0 featureFlagsConfiguration = this.f6139m0;
                    if (featureFlagsConfiguration != null) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                        Iterator it = zr.p.e(new ao.a(0), new ao.b(0), new ao.c(0), new ao.d(0), new ao.e(0), new ao.a(1), new ao.b(1), new ao.c(1), new ao.d(1), new ao.e(1), new ao.a(2), new ao.b(2), new ao.c(2), new ao.d(2), new ao.e(2), new ao.a(3), new ao.b(3), new ao.c(3), new ao.d(3), new ao.e(3), new ao.a(4)).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                j jVar = (j) it.next();
                                if (jVar.q(model)) {
                                    a10 = jVar.a(model, context, featureFlagsConfiguration);
                                    break;
                                }
                            } else {
                                a10 = new ao.b(4).a(model, context, featureFlagsConfiguration);
                                break;
                            }
                        }
                        if (a10 != null) {
                            r22.add(a10);
                        }
                    } else {
                        Intrinsics.k("featureFlagsConfiguration");
                        throw null;
                    }
                }
            } else {
                r22 = b0.f39229a;
            }
            pagingAdapter.S(r22, true);
            pagingAdapter.p();
        }
    }
}
