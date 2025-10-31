package ap;

import ag.x;
import an.i1;
import an.o1;
import an.r;
import an.x0;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ar.a;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import hr.a0;
import hr.f0;
import hr.h0;
import hr.s;
import hr.s0;
import ij.ne;
import ij.yo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import lj.k0;
import lj.o0;
import net.cachapa.expandablelayout.ExpandableLayout;
import org.jetbrains.annotations.NotNull;
import um.t;
import um.u;
import um.w;
import um.y;
import um.z;
import zr.q;

/* compiled from: StoreSelectionFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class g extends Fragment implements ie0, je0 {

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public static final a f6163s0;

    /* renamed from: t0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f6164t0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f6165f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public i1 f6166h0;

    /* renamed from: i0, reason: collision with root package name */
    public r f6167i0;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final an.i f6168j0 = an.j.a(this);

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final xq.a f6169k0 = new xq.a();

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final yr.d f6170l0 = yr.e.a(new c());

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final x0<Unit> f6171m0 = new x0<>(new b());

    /* renamed from: n0, reason: collision with root package name */
    public int f6172n0;

    /* renamed from: o0, reason: collision with root package name */
    public z f6173o0;

    /* renamed from: p0, reason: collision with root package name */
    public pm.b f6174p0;

    /* renamed from: q0, reason: collision with root package name */
    public ap.b f6175q0;

    /* renamed from: r0, reason: collision with root package name */
    public sm.d f6176r0;

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            g gVar = g.this;
            sm.d dVar = gVar.f6176r0;
            if (dVar != null) {
                dVar.f31158p.H2();
                sm.d dVar2 = gVar.f6176r0;
                if (dVar2 != null) {
                    dVar2.x((String) gVar.f6170l0.getValue());
                    return Unit.f21786a;
                }
                Intrinsics.k("storeListProductViewModel");
                throw null;
            }
            Intrinsics.k("storeListProductViewModel");
            throw null;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str;
            Bundle bundle = g.this.f3302i;
            if (bundle != null) {
                str = bundle.getString("product_selected_skuCode");
            } else {
                str = null;
            }
            if (str != null) {
                Intrinsics.checkNotNullExpressionValue(str, "checkNotNull(...)");
                return str;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ gp.l f6180b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ap.j f6181c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(gp.l lVar, ap.j jVar) {
            super(1);
            this.f6180b = lVar;
            this.f6181c = jVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            sl.a aVar;
            g gVar = g.this;
            fn.a aVar2 = gVar.f6165f0;
            if (aVar2 != null) {
                if (gVar.p0("android.permission.ACCESS_COARSE_LOCATION")) {
                    aVar = sl.a.LOCATION_PRODUCT;
                } else {
                    aVar = sl.a.LOCATION_DENIED;
                }
                aVar2.t(aVar, new ap.h(gVar, this.f6180b, this.f6181c));
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<o1, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = g.f6163s0;
            g gVar = g.this;
            fn.a aVar2 = gVar.f6165f0;
            if (aVar2 != null) {
                aVar2.t(sl.a.LOCATION_GPS_OFF, new ap.i(gVar));
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<o1, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            v f02 = g.this.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            lj.a.a(f02);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* renamed from: ap.g$g, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0062g<T> implements yq.e {
        public C0062g() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            gk.n it = (gk.n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            it.getClass();
            a aVar = g.f6163s0;
            g gVar = g.this;
            View view = gVar.s0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            z zVar = gVar.f6173o0;
            if (zVar != null) {
                i1 i1Var = gVar.f6166h0;
                if (i1Var != null) {
                    lj.o.i(gVar, it, view, zVar, i1Var, 0, false, 48);
                    return;
                } else {
                    Intrinsics.k("networkStateObserver");
                    throw null;
                }
            }
            Intrinsics.k("storeSelectionViewModel");
            throw null;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public static final h<T> f6185a = new h<>();

        @Override // yq.e
        public final /* bridge */ /* synthetic */ void accept(Object obj) {
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<d9.c, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.c cVar) {
            z zVar = g.this.f6173o0;
            if (zVar != null) {
                zVar.A(true);
                return Unit.f21786a;
            }
            Intrinsics.k("storeSelectionViewModel");
            throw null;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<d9.h, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<qm.g> f6187a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(PagingAdapter<? super qm.g> pagingAdapter) {
            super(1);
            this.f6187a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            d9.h hVar2 = hVar;
            Intrinsics.c(hVar2);
            this.f6187a.N(hVar2, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<List<? extends qm.g>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<qm.g> f6188a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ g f6189b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(PagingAdapter<? super qm.g> pagingAdapter, g gVar) {
            super(1);
            this.f6188a = pagingAdapter;
            this.f6189b = gVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends qm.g> list) {
            List<? extends qm.g> list2 = list;
            vt.a.f33658a.a(x.f("storeSelectionViewModel.stores : ", list2.size()), new Object[0]);
            this.f6188a.S(list2, true);
            g gVar = this.f6189b;
            if (gVar.f6172n0 != 0) {
                RecyclerView.n layoutManager = gVar.s0().D.getLayoutManager();
                Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                ((GridLayoutManager) layoutManager).p1(gVar.f6172n0, 1);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<o1, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ gp.l f6191b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ap.n f6192c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<qm.g> f6193d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(gp.l lVar, ap.n nVar, PagingAdapter<? super qm.g> pagingAdapter) {
            super(1);
            this.f6191b = lVar;
            this.f6192c = nVar;
            this.f6193d = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            z zVar = g.this.f6173o0;
            if (zVar != null) {
                if (o0.f(zVar.x().f28567a)) {
                    gp.l lVar = this.f6191b;
                    lVar.s();
                    lVar.q(this.f6192c);
                    this.f6193d.p();
                }
                return Unit.f21786a;
            }
            Intrinsics.k("storeSelectionViewModel");
            throw null;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m<T> implements yq.e {
        public m() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            g.this.f0().onBackPressed();
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ gp.l f6196b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ap.p f6197c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<qm.g> f6198d;

        /* JADX WARN: Multi-variable type inference failed */
        public n(gp.l lVar, ap.p pVar, PagingAdapter<? super qm.g> pagingAdapter) {
            this.f6196b = lVar;
            this.f6197c = pVar;
            this.f6198d = pagingAdapter;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            g gVar = g.this;
            z zVar = gVar.f6173o0;
            if (zVar != null) {
                if (zVar.f32762z.f15069b) {
                    gp.l lVar = this.f6196b;
                    lVar.s();
                    lVar.q(this.f6197c);
                    z zVar2 = gVar.f6173o0;
                    if (zVar2 != null) {
                        pm.b viewModel = gVar.f6174p0;
                        if (viewModel != null) {
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            or.a.a(or.c.h(viewModel.f27598d, null, null, new um.l(zVar2), 3), zVar2.f29715i);
                            this.f6198d.p();
                            return;
                        }
                        Intrinsics.k("recommendStoreListViewModel");
                        throw null;
                    }
                    Intrinsics.k("storeSelectionViewModel");
                    throw null;
                }
                return;
            }
            Intrinsics.k("storeSelectionViewModel");
            throw null;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<List<? extends qm.g>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ap.p f6199a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ g f6200b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(ap.p pVar, g gVar) {
            super(1);
            this.f6199a = pVar;
            this.f6200b = gVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends qm.g> list) {
            ne neVar;
            ap.o oVar;
            qm.g gVar;
            List<? extends qm.g> list2 = list;
            Intrinsics.c(list2);
            boolean z10 = !list2.isEmpty();
            ap.p pVar = this.f6199a;
            if (z10) {
                List<? extends qm.g> list3 = list2;
                ArrayList stores = new ArrayList(q.i(list3));
                for (qm.g gVar2 : list3) {
                    z zVar = this.f6200b.f6173o0;
                    if (zVar != null) {
                        stores.add(new ap.o(gVar2, zVar));
                    } else {
                        Intrinsics.k("storeSelectionViewModel");
                        throw null;
                    }
                }
                pVar.getClass();
                Intrinsics.checkNotNullParameter(stores, "stores");
                gp.e<gp.h> eVar = pVar.f6219i;
                IntRange c10 = kotlin.ranges.f.c(0, eVar.f14955d.size());
                ArrayList arrayList = new ArrayList();
                ss.b it = c10.iterator();
                while (it.f31349c) {
                    gp.i I = eVar.I(it.nextInt());
                    if (I instanceof ap.o) {
                        oVar = (ap.o) I;
                    } else {
                        oVar = null;
                    }
                    if (oVar != null) {
                        gVar = oVar.f6216d;
                    } else {
                        gVar = null;
                    }
                    if (gVar != null) {
                        arrayList.add(gVar);
                    }
                }
                ArrayList arrayList2 = new ArrayList(q.i(stores));
                Iterator it2 = stores.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ap.o) it2.next()).f6216d);
                }
                if (!Intrinsics.a(arrayList2, arrayList)) {
                    eVar.F();
                    eVar.E(stores);
                    ne neVar2 = pVar.f37638f;
                    if (neVar2 != null && pVar.f37639g) {
                        ExpandableLayout expandableLayout = neVar2.D;
                        expandableLayout.post(new yo.f(expandableLayout, 1));
                    }
                }
            } else if (pVar.f37639g && (neVar = pVar.f37638f) != null) {
                neVar.D.b(false);
                neVar.n0(Boolean.valueOf(!pVar.f37639g));
                pVar.f37639g = !pVar.f37639g;
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreSelectionFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p extends ms.j implements Function1<Pair<? extends Integer, ? extends qm.g>, Unit> {
        public p() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Integer, ? extends qm.g> pair) {
            Pair<? extends Integer, ? extends qm.g> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
            qm.g gVar = (qm.g) pair2.f21785b;
            fn.a aVar = g.this.f6165f0;
            if (aVar != null) {
                fn.a.J(aVar, gVar.f28576k);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    static {
        ms.l lVar = new ms.l(g.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentStoreSelectionBinding;");
        ms.z.f23717a.getClass();
        f6164t0 = new ts.h[]{lVar};
        f6163s0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        String str;
        String str2;
        String str3;
        List<String> list;
        String[] stringArray;
        String productId;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            v f02 = f0();
            this.f6173o0 = (z) a2.p.e(f02, "requireActivity(...)", f02, bVar, z.class);
            r0.b bVar2 = this.g0;
            if (bVar2 != null) {
                v f03 = f0();
                this.f6174p0 = (pm.b) a2.p.e(f03, "requireActivity(...)", f03, bVar2, pm.b.class);
                r0.b bVar3 = this.g0;
                if (bVar3 != null) {
                    v f04 = f0();
                    this.f6176r0 = (sm.d) a2.p.e(f04, "requireActivity(...)", f04, bVar3, sm.d.class);
                    r0.b bVar4 = this.g0;
                    if (bVar4 != null) {
                        v f05 = f0();
                        this.f6175q0 = (ap.b) a2.p.e(f05, "requireActivity(...)", f05, bVar4, ap.b.class);
                        Bundle bundle = this.f3302i;
                        if (bundle != null) {
                            str = bundle.getString("product_id");
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            z zVar = this.f6173o0;
                            if (zVar != null) {
                                zVar.K = true;
                                sm.d dVar = this.f6176r0;
                                if (dVar != null) {
                                    Bundle bundle2 = this.f3302i;
                                    if (bundle2 != null) {
                                        productId = bundle2.getString("product_id");
                                    } else {
                                        productId = null;
                                    }
                                    if (productId != null) {
                                        Intrinsics.checkNotNullExpressionValue(productId, "checkNotNull(...)");
                                        Bundle bundle3 = this.f3302i;
                                        if (bundle3 != null) {
                                            str4 = bundle3.getString("priceGroupSequence");
                                        } else {
                                            str4 = null;
                                        }
                                        Bundle bundle4 = this.f3302i;
                                        if (bundle4 != null) {
                                            str5 = bundle4.getString("product_name");
                                        } else {
                                            str5 = null;
                                        }
                                        Intrinsics.checkNotNullParameter(productId, "productId");
                                        if (str5 != null) {
                                            dVar.f31166y.s(str5);
                                        }
                                        dVar.f31158p.l(productId, str4);
                                        h1.o<tm.b> oVar = dVar.C;
                                        oVar.h(new sm.e(oVar, dVar));
                                    } else {
                                        throw new IllegalStateException("Required value was null.".toString());
                                    }
                                } else {
                                    Intrinsics.k("storeListProductViewModel");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("storeSelectionViewModel");
                                throw null;
                            }
                        } else {
                            z zVar2 = this.f6173o0;
                            if (zVar2 != null) {
                                zVar2.K = false;
                            } else {
                                Intrinsics.k("storeSelectionViewModel");
                                throw null;
                            }
                        }
                        z zVar3 = this.f6173o0;
                        if (zVar3 != null) {
                            Bundle bundle5 = this.f3302i;
                            if (bundle5 != null) {
                                str2 = bundle5.getString("l2id");
                            } else {
                                str2 = null;
                            }
                            Bundle bundle6 = this.f3302i;
                            if (bundle6 != null) {
                                bundle6.getString("product_selected_skuCode");
                            }
                            Bundle bundle7 = this.f3302i;
                            if (bundle7 != null) {
                                str3 = bundle7.getString("product_id");
                            } else {
                                str3 = null;
                            }
                            Bundle bundle8 = this.f3302i;
                            if (bundle8 != null) {
                                bundle8.getString("priceGroupSequence");
                            }
                            Bundle bundle9 = this.f3302i;
                            if (bundle9 != null && (stringArray = bundle9.getStringArray("sku_filters")) != null) {
                                list = zr.m.m(stringArray);
                            } else {
                                list = null;
                            }
                            zVar3.O = str2;
                            zVar3.P = list;
                            vt.a.f33658a.a(a0.a.k("StoreSelectionViewModel : setup : ", str2), new Object[0]);
                            boolean z10 = zVar3.H.f15069b;
                            com.uniqlo.ja.catalogue.screen.storelist.a aVar = zVar3.f32754q;
                            aVar.U2(z10);
                            um.a aVar2 = zVar3.f32753p;
                            aVar2.A2(true);
                            s g52 = aVar.g5();
                            wq.o oVar2 = zVar3.f32757t;
                            s0 x10 = g52.r(oVar2).x(zVar3.u);
                            Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
                            cr.k h10 = or.c.h(x10, um.p.f32743a, null, new um.r(zVar3), 2);
                            xq.a aVar3 = zVar3.f29715i;
                            or.a.a(h10, aVar3);
                            or.a.a(or.c.h(aVar2.C2(), um.s.f32746a, null, new t(zVar3), 2), aVar3);
                            or.a.a(or.c.h(aVar2.d1(), u.f32748a, null, new um.v(zVar3), 2), aVar3);
                            or.a.a(or.c.h(aVar2.V0(), w.f32750a, null, new um.x(zVar3), 2), aVar3);
                            String str6 = aVar2.P().f36720a;
                            if (str6 == null) {
                                str6 = "";
                            }
                            or.a.a(or.c.h(aVar2.G4(str2, str6, str3), y.f32752a, null, new um.m(zVar3), 2), aVar3);
                            h0 r10 = aVar2.j4().r(oVar2);
                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                            or.a.a(or.c.h(r10, null, null, new um.n(zVar3), 3), aVar3);
                            h0 r11 = zVar3.s().r(oVar2);
                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                            or.a.a(or.c.h(r11, null, null, new um.o(zVar3), 3), aVar3);
                            return;
                        }
                        Intrinsics.k("storeSelectionViewModel");
                        throw null;
                    }
                    Intrinsics.k("viewModelFactory");
                    throw null;
                }
                Intrinsics.k("viewModelFactory");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = yo.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        yo yoVar = (yo) h1.v.Y(inflater, R.layout.fragment_store_selection, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(yoVar, "inflate(...)");
        this.f6168j0.b(this, f6164t0[0], yoVar);
        yo s02 = s0();
        z zVar = this.f6173o0;
        if (zVar != null) {
            s02.n0(zVar);
            View view = s0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            return view;
        }
        Intrinsics.k("storeSelectionViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f6169k0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        RecyclerView.n layoutManager = s0().D.getLayoutManager();
        Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        this.f6172n0 = ((GridLayoutManager) layoutManager).W0();
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        z zVar = this.f6173o0;
        if (zVar != null) {
            zVar.f32754q.U2(zVar.H.f15069b);
            z zVar2 = this.f6173o0;
            if (zVar2 != null) {
                zVar2.A(false);
                boolean d5 = lj.o.d(this);
                z zVar3 = this.f6173o0;
                if (zVar3 != null) {
                    zVar3.I.s(d5);
                    boolean e10 = lj.o.e(this);
                    z zVar4 = this.f6173o0;
                    if (zVar4 != null) {
                        if (e10 != lj.g.b(zVar4.H)) {
                            z zVar5 = this.f6173o0;
                            if (zVar5 != null) {
                                zVar5.H.s(e10);
                                return;
                            } else {
                                Intrinsics.k("storeSelectionViewModel");
                                throw null;
                            }
                        }
                        return;
                    }
                    Intrinsics.k("storeSelectionViewModel");
                    throw null;
                }
                Intrinsics.k("storeSelectionViewModel");
                throw null;
            }
            Intrinsics.k("storeSelectionViewModel");
            throw null;
        }
        Intrinsics.k("storeSelectionViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        hr.l a12;
        Intrinsics.checkNotNullParameter(view, "view");
        vt.a.f33658a.a("StoreSelectionFragment : onViewCreated : ", new Object[0]);
        lj.o.f(this).setSupportActionBar(s0().F);
        s0().F.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        if (bundle == null) {
            z zVar = this.f6173o0;
            if (zVar != null) {
                zVar.H.s(lj.o.e(this));
            } else {
                Intrinsics.k("storeSelectionViewModel");
                throw null;
            }
        }
        z zVar2 = this.f6173o0;
        if (zVar2 != null) {
            Resources x10 = x();
            Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
            PagingAdapter pagingAdapter = new PagingAdapter(new ap.k(zVar2, x10), false, 20);
            RecyclerView recyclerView = s0().D;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
            pagingAdapter.P(recyclerView);
            ap.e eVar = new ap.e();
            z zVar3 = this.f6173o0;
            if (zVar3 != null) {
                ap.n nVar = new ap.n(zVar3);
                pm.b bVar = this.f6174p0;
                if (bVar != null) {
                    ap.p pVar = new ap.p(bVar);
                    z zVar4 = this.f6173o0;
                    if (zVar4 != null) {
                        ap.m mVar = new ap.m(zVar4);
                        z zVar5 = this.f6173o0;
                        if (zVar5 != null) {
                            ap.j jVar = new ap.j(zVar5);
                            gp.l lVar = new gp.l();
                            gp.l lVar2 = new gp.l();
                            gp.l lVar3 = new gp.l();
                            pagingAdapter.C(0, lVar);
                            pagingAdapter.C(1, lVar2);
                            pagingAdapter.C(2, lVar3);
                            lVar.q(eVar);
                            lVar3.q(mVar);
                            z zVar6 = this.f6173o0;
                            if (zVar6 != null) {
                                if (zVar6.K) {
                                    sm.d dVar = this.f6176r0;
                                    if (dVar != null) {
                                        lVar.q(new ap.d(dVar));
                                        z zVar7 = this.f6173o0;
                                        if (zVar7 != null) {
                                            if (o0.f(zVar7.x().f28567a)) {
                                                lVar.q(nVar);
                                            }
                                            if (!lj.o.e(this) || !lj.o.d(this)) {
                                                lVar3.q(jVar);
                                            }
                                            z zVar8 = this.f6173o0;
                                            if (zVar8 != null) {
                                                lVar3.q(new ap.f(zVar8));
                                            } else {
                                                Intrinsics.k("storeSelectionViewModel");
                                                throw null;
                                            }
                                        } else {
                                            Intrinsics.k("storeSelectionViewModel");
                                            throw null;
                                        }
                                    } else {
                                        Intrinsics.k("storeListProductViewModel");
                                        throw null;
                                    }
                                } else {
                                    if (o0.f(zVar6.x().f28567a)) {
                                        lVar.q(nVar);
                                    }
                                    if (!lj.o.e(this) || !lj.o.d(this)) {
                                        lVar3.q(jVar);
                                    }
                                }
                                h0 r10 = pagingAdapter.f8179m.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                cr.k h10 = or.c.h(r10, null, null, new i(), 3);
                                xq.a aVar = this.f6169k0;
                                or.a.a(h10, aVar);
                                r rVar = this.f6167i0;
                                if (rVar != null) {
                                    or.a.a(rVar.a(), aVar);
                                    z zVar9 = this.f6173o0;
                                    if (zVar9 != null) {
                                        h0 r11 = zVar9.A.r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                        or.a.a(or.c.h(r11, null, null, new j(pagingAdapter), 3), aVar);
                                        z zVar10 = this.f6173o0;
                                        if (zVar10 != null) {
                                            h0 r12 = zVar10.B.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                            or.a.a(or.c.h(r12, null, null, new k(pagingAdapter, this), 3), aVar);
                                            z zVar11 = this.f6173o0;
                                            if (zVar11 != null) {
                                                h0 r13 = zVar11.D.r(vq.b.a());
                                                Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                or.a.a(or.c.h(r13, null, null, new l(lVar, nVar, pagingAdapter), 3), aVar);
                                                z zVar12 = this.f6173o0;
                                                if (zVar12 != null) {
                                                    h0 r14 = zVar12.E.r(vq.b.a());
                                                    m mVar2 = new m();
                                                    a.m mVar3 = ar.a.f6230e;
                                                    a.h hVar = ar.a.f6228c;
                                                    xq.b v4 = r14.v(mVar2, mVar3, hVar);
                                                    Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                                    or.a.a(v4, aVar);
                                                    z zVar13 = this.f6173o0;
                                                    if (zVar13 != null) {
                                                        xq.b v10 = zVar13.C.r(vq.b.a()).v(new n(lVar2, pVar, pagingAdapter), mVar3, hVar);
                                                        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                                        or.a.a(v10, aVar);
                                                        z zVar14 = this.f6173o0;
                                                        if (zVar14 != null) {
                                                            tr.a<List<qm.g>> source1 = zVar14.C;
                                                            Intrinsics.checkNotNullParameter(source1, "source1");
                                                            tr.b<o1> source2 = zVar14.f32761y;
                                                            Intrinsics.checkNotNullParameter(source2, "source2");
                                                            wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
                                                            Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
                                                            nd.d dVar2 = nd.d.f24369b;
                                                            f10.getClass();
                                                            f0 f0Var = new f0(f10, dVar2);
                                                            Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
                                                            or.a.a(or.c.h(a0.a.h(f0Var, "observeOn(...)"), null, null, new o(pVar, this), 3), aVar);
                                                            z zVar15 = this.f6173o0;
                                                            if (zVar15 != null) {
                                                                tr.b<Pair<Integer, qm.g>> bVar2 = zVar15.L;
                                                                a0 b9 = androidx.activity.b.b(bVar2, bVar2, "hide(...)");
                                                                r rVar2 = this.f6167i0;
                                                                if (rVar2 != null) {
                                                                    a10 = an.p.a(b9, rVar2, an.s.f1595a);
                                                                    or.a.a(or.c.h(x.e(a10, "observeOn(...)"), null, null, new p(), 3), aVar);
                                                                    z zVar16 = this.f6173o0;
                                                                    if (zVar16 != null) {
                                                                        r rVar3 = this.f6167i0;
                                                                        if (rVar3 != null) {
                                                                            a11 = an.p.a(zVar16.f32759w, rVar3, an.s.f1595a);
                                                                            Resources x11 = x();
                                                                            Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                                                                            or.a.a(or.c.h(k0.b(a11, x11), null, null, new d(lVar3, jVar), 3), aVar);
                                                                            z zVar17 = this.f6173o0;
                                                                            if (zVar17 != null) {
                                                                                h0 r15 = zVar17.f32760x.r(vq.b.a());
                                                                                Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                                                r rVar4 = this.f6167i0;
                                                                                if (rVar4 != null) {
                                                                                    a12 = an.p.a(r15, rVar4, an.s.f1595a);
                                                                                    Resources x12 = x();
                                                                                    Intrinsics.checkNotNullExpressionValue(x12, "getResources(...)");
                                                                                    or.a.a(or.c.h(k0.b(a12, x12), null, null, new e(), 3), aVar);
                                                                                    z zVar18 = this.f6173o0;
                                                                                    if (zVar18 != null) {
                                                                                        h0 r16 = zVar18.f32758v.r(vq.b.a());
                                                                                        Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                                        or.a.a(or.c.h(r16, null, null, new f(), 3), aVar);
                                                                                        z zVar19 = this.f6173o0;
                                                                                        if (zVar19 != null) {
                                                                                            xq.b v11 = zVar19.s().r(vq.b.a()).v(new C0062g(), mVar3, hVar);
                                                                                            Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                                                                                            or.a.a(v11, aVar);
                                                                                            ap.b bVar3 = this.f6175q0;
                                                                                            if (bVar3 != null) {
                                                                                                xq.b v12 = bVar3.f6158d.r(vq.b.a()).v(h.f6185a, mVar3, hVar);
                                                                                                Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
                                                                                                or.a.a(v12, aVar);
                                                                                                z zVar20 = this.f6173o0;
                                                                                                if (zVar20 != null) {
                                                                                                    if (zVar20.K) {
                                                                                                        this.f6171m0.f1812b.getValue();
                                                                                                        return;
                                                                                                    }
                                                                                                    return;
                                                                                                }
                                                                                                Intrinsics.k("storeSelectionViewModel");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("offlineErrorBottomSheetDialogViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("storeSelectionViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("storeSelectionViewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("doubleClickPreventer");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("storeSelectionViewModel");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("doubleClickPreventer");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("storeSelectionViewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("doubleClickPreventer");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("storeSelectionViewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("storeSelectionViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("storeSelectionViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("storeSelectionViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("storeSelectionViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("storeSelectionViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("storeSelectionViewModel");
                                    throw null;
                                }
                                Intrinsics.k("doubleClickPreventer");
                                throw null;
                            }
                            Intrinsics.k("storeSelectionViewModel");
                            throw null;
                        }
                        Intrinsics.k("storeSelectionViewModel");
                        throw null;
                    }
                    Intrinsics.k("storeSelectionViewModel");
                    throw null;
                }
                Intrinsics.k("recommendStoreListViewModel");
                throw null;
            }
            Intrinsics.k("storeSelectionViewModel");
            throw null;
        }
        Intrinsics.k("storeSelectionViewModel");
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

    public final yo s0() {
        return (yo) this.f6168j0.a(this, f6164t0[0]);
    }
}
