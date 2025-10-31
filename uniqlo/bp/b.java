package bp;

import a2.p;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import ij.cp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wl.i1;
import zr.q;

/* compiled from: StyleBookListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends Fragment implements ie0, je0 {

    /* renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f6869m0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f6870f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public hj.a f6871h0;

    /* renamed from: i0, reason: collision with root package name */
    public hj.j f6872i0;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final yr.d f6873j0 = yr.e.a(new e());

    /* renamed from: k0, reason: collision with root package name */
    public cp f6874k0;

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f6875l0;

    /* compiled from: StyleBookListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<List<? extends xl.k>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<xl.k> f6876a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(PagingAdapter<? super xl.k> pagingAdapter) {
            super(1);
            this.f6876a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends xl.k> list) {
            List<? extends xl.k> list2 = list;
            Intrinsics.c(list2);
            this.f6876a.S(list2, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleBookListFragment.kt */
    /* renamed from: bp.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0078b extends ms.j implements Function1<d9.c, Unit> {
        public C0078b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.c cVar) {
            int i10 = b.f6869m0;
            b bVar = b.this;
            vm.c t02 = bVar.t0();
            String productId = bVar.s0();
            t02.getClass();
            Intrinsics.checkNotNullParameter(productId, "productId");
            t02.f33505p.n2(productId, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleBookListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T1, T2, R> implements yq.b {
        public c() {
        }

        @Override // yq.b
        public final Object apply(Object obj, Object obj2) {
            List list = (List) obj;
            xl.k kVar = (xl.k) obj2;
            Intrinsics.c(list);
            List list2 = list;
            ArrayList arrayList = new ArrayList(q.i(list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((xl.k) it.next()).f35958a);
            }
            int indexOf = list.indexOf(kVar);
            int i10 = b.f6869m0;
            b bVar = b.this;
            cr.k h = or.c.h(a0.f.e(bVar.t0().f33507r, "observeOn(...)"), null, null, new bp.c(bVar, arrayList, indexOf), 3);
            or.a.a(h, bVar.f6875l0);
            return h;
        }
    }

    /* compiled from: StyleBookListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<i1> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final i1 invoke() {
            b bVar = b.this;
            r0.b bVar2 = bVar.g0;
            if (bVar2 != null) {
                v f02 = bVar.f0();
                return (i1) p.e(f02, "requireActivity(...)", f02, bVar2, i1.class);
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    /* compiled from: StyleBookListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function0<vm.c> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final vm.c invoke() {
            b bVar = b.this;
            r0.b bVar2 = bVar.g0;
            if (bVar2 != null) {
                return (vm.c) new r0(bVar, bVar2).a(vm.c.class);
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    public b() {
        yr.e.a(new d());
        this.f6875l0 = new xq.a();
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = cp.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        cp cpVar = (cp) h1.v.Y(inflater, R.layout.fragment_style_book_list, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(cpVar, "inflate(...)");
        this.f6874k0 = cpVar;
        if (cpVar != null) {
            cpVar.n0(t0());
            i.c f10 = lj.o.f(this);
            cp cpVar2 = this.f6874k0;
            if (cpVar2 != null) {
                f10.setSupportActionBar(cpVar2.E);
                cp cpVar3 = this.f6874k0;
                if (cpVar3 != null) {
                    cpVar3.E.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                    vm.c t02 = t0();
                    Resources x10 = x();
                    Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                    PagingAdapter pagingAdapter = new PagingAdapter(new bp.d(t02, x10), true, 10);
                    List<xl.k> F = t0().f33506q.F();
                    if (F != null) {
                        pagingAdapter.S(F, true);
                    }
                    cp cpVar4 = this.f6874k0;
                    if (cpVar4 != null) {
                        RecyclerView list = cpVar4.D;
                        Intrinsics.checkNotNullExpressionValue(list, "list");
                        pagingAdapter.P(list);
                        cp cpVar5 = this.f6874k0;
                        if (cpVar5 != null) {
                            DisplayMetrics displayMetrics = x().getDisplayMetrics();
                            Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
                            cpVar5.D.h(new bp.a((int) lj.k.a(1, displayMetrics)));
                            vm.c t03 = t0();
                            String productId = s0();
                            t03.getClass();
                            Intrinsics.checkNotNullParameter(productId, "productId");
                            or.a.a(or.c.h(t03.f33505p.F1(productId), null, null, new vm.b(t03), 3), t03.f29715i);
                            h0 r10 = t0().f33506q.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                            cr.k h = or.c.h(r10, null, null, new a(pagingAdapter), 3);
                            xq.a aVar = this.f6875l0;
                            or.a.a(h, aVar);
                            h0 r11 = pagingAdapter.f8179m.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                            or.a.a(or.c.h(r11, null, null, new C0078b(), 3), aVar);
                            xq.b v4 = wq.j.f(t0().f33506q, t0().f33507r, new c()).v(ar.a.f6229d, ar.a.f6230e, ar.a.f6228c);
                            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                            or.a.a(v4, aVar);
                            cp cpVar6 = this.f6874k0;
                            if (cpVar6 != null) {
                                return cpVar6.f15082e;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.M = true;
        this.f6875l0.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        vm.c t02 = t0();
        String productId = s0();
        t02.getClass();
        Intrinsics.checkNotNullParameter(productId, "productId");
        t02.f33505p.n2(productId, false);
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

    public final String s0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("productId");
        } else {
            str = null;
        }
        if (str != null) {
            Intrinsics.checkNotNullExpressionValue(str, "requireNotNull(...)");
            return str;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final vm.c t0() {
        return (vm.c) this.f6873j0.getValue();
    }
}
