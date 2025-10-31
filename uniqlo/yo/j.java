package yo;

import an.i1;
import an.o1;
import an.x0;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.b;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ar.a;
import com.fastretailing.data.product.entity.LimitedPurchase;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import h1.k;
import hr.i0;
import hr.s0;
import ij.ne;
import ij.wo;
import il.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import lj.o0;
import net.cachapa.expandablelayout.ExpandableLayout;
import org.jetbrains.annotations.NotNull;
import pm.a1;
import pm.c1;
import pm.d1;
import pm.e1;
import pm.f1;
import pm.g1;
import pm.k0;
import pm.l0;
import pm.m0;
import pm.p0;
import pm.q0;
import pm.t0;
import pm.u0;
import pm.v0;
import pm.w0;
import pm.y0;
import pm.z0;
import tn.a;
import u9.b1;
import vt.a;
import w7.v;
import wl.i1;
import yo.j;
import yo.o;
import yr.h;
import zo.a;

/* compiled from: StoreListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class j extends Fragment implements ie0, je0, tn.b {

    @NotNull
    public static final a A0;
    public static final /* synthetic */ ts.h<Object>[] B0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f37647f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public hj.a f37648h0;

    /* renamed from: i0, reason: collision with root package name */
    public hj.j f37649i0;

    /* renamed from: j0, reason: collision with root package name */
    public an.a0 f37650j0;

    /* renamed from: k0, reason: collision with root package name */
    public i1 f37651k0;

    /* renamed from: l0, reason: collision with root package name */
    public an.r f37652l0;

    /* renamed from: m0, reason: collision with root package name */
    public l0 f37653m0;

    /* renamed from: n0, reason: collision with root package name */
    public sm.d f37654n0;

    /* renamed from: o0, reason: collision with root package name */
    public wl.i1 f37655o0;

    /* renamed from: p0, reason: collision with root package name */
    public wl.s f37656p0;

    /* renamed from: q0, reason: collision with root package name */
    public pm.b f37657q0;

    /* renamed from: r0, reason: collision with root package name */
    public wl.k f37658r0;

    /* renamed from: s0, reason: collision with root package name */
    public jl.h f37659s0;

    /* renamed from: v0, reason: collision with root package name */
    public ArrayList<qm.g> f37662v0;

    /* renamed from: y0, reason: collision with root package name */
    public int f37665y0;

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public final an.i f37660t0 = an.j.a(this);

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final xq.a f37661u0 = new xq.a();

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final yr.d f37663w0 = yr.e.a(new c());

    /* renamed from: x0, reason: collision with root package name */
    @NotNull
    public final x0<Unit> f37664x0 = new x0<>(new b());

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f37666z0 = androidx.activity.b.l("create(...)");

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a0 extends ms.j implements Function1<qm.g, Unit> {
        public a0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(qm.g gVar) {
            Long l10;
            String str;
            String str2;
            qm.g gVar2 = gVar;
            j jVar = j.this;
            fn.a v02 = jVar.v0();
            String str3 = gVar2.f28576k;
            if (str3 != null) {
                l10 = Long.valueOf(Long.parseLong(str3));
            } else {
                l10 = null;
            }
            Bundle bundle = jVar.f3302i;
            if (bundle != null) {
                str = bundle.getString("l1id");
            } else {
                str = null;
            }
            Bundle bundle2 = jVar.f3302i;
            if (bundle2 != null) {
                str2 = bundle2.getString("color_display_code");
            } else {
                str2 = null;
            }
            v02.K(l10, str, str2);
            hj.j jVar2 = jVar.f37649i0;
            if (jVar2 != null) {
                hj.j.t(jVar2, "floor_map", "click_floor_map", "search_in_other_stores", null, null, null, o0.l(gVar2.f28576k), null, null, null, null, null, null, null, null, null, null, null, null, 1048504);
                return Unit.f21786a;
            }
            Intrinsics.k("firebaseAnalyticsManager");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            String str;
            gk.y yVar;
            String str2;
            gk.b0 b0Var;
            gk.b0 b0Var2;
            String str3;
            List<gk.a0> list;
            boolean z10;
            Integer valueOf;
            List<gk.z> list2;
            pm.q qVar;
            gk.y yVar2;
            String str4;
            j jVar = j.this;
            sm.d dVar = jVar.f37654n0;
            String str5 = null;
            if (dVar != null) {
                dVar.f31158p.H2();
                sm.d dVar2 = jVar.f37654n0;
                if (dVar2 != null) {
                    dVar2.x((String) jVar.f37663w0.getValue());
                    l0 l0Var = jVar.f37653m0;
                    if (l0Var != null) {
                        com.uniqlo.ja.catalogue.screen.storelist.a aVar = l0Var.f27664p;
                        hr.f0 Y2 = aVar.Y2();
                        wq.o oVar = l0Var.f27679x;
                        hr.h0 r10 = Y2.r(oVar);
                        wq.o oVar2 = l0Var.f27681y;
                        s0 x10 = r10.x(oVar2);
                        Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
                        cr.k h = or.c.h(x10, w0.f27734a, null, new pm.x0(l0Var), 2);
                        xq.a aVar2 = l0Var.f29715i;
                        or.a.a(h, aVar2);
                        String str6 = l0Var.S;
                        if (str6 != null) {
                            String str7 = l0Var.Z;
                            List<String> list3 = l0Var.X;
                            if (list3 != null) {
                                s0 x11 = aVar.P1(list3, str6, str7).r(oVar).x(oVar2);
                                Intrinsics.checkNotNullExpressionValue(x11, "subscribeOn(...)");
                                or.a.a(or.c.h(x11, y0.f27738a, null, new z0(l0Var), 2), aVar2);
                                s0 x12 = aVar.g5().r(oVar).x(oVar2);
                                Intrinsics.checkNotNullExpressionValue(x12, "subscribeOn(...)");
                                or.a.a(or.c.h(x12, a1.f27597a, null, new c1(l0Var), 2), aVar2);
                                or.a.a(or.c.h(aVar.d0(), null, null, new d1(l0Var), 3), aVar2);
                                hr.a0 source1 = aVar.d0();
                                wq.j<mm.e> source2 = aVar.a0();
                                Intrinsics.checkNotNullParameter(source1, "source1");
                                Intrinsics.checkNotNullParameter(source2, "source2");
                                wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
                                Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
                                or.a.a(or.c.h(f10, null, null, new e1(l0Var), 3), aVar2);
                                hr.h0 r11 = aVar.U().r(oVar);
                                f1 f1Var = new f1(l0Var);
                                a.m mVar = ar.a.f6230e;
                                a.h hVar = ar.a.f6228c;
                                xq.b v4 = r11.v(f1Var, mVar, hVar);
                                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                or.a.a(v4, aVar2);
                                hr.h0 r12 = aVar.j4().r(oVar);
                                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                or.a.a(or.c.h(r12, null, null, new pm.o0(l0Var), 3), aVar2);
                                hr.h0 r13 = aVar.U4().r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                or.a.a(or.c.h(r13, null, null, new p0(l0Var), 3), aVar2);
                                hr.h0 r14 = aVar.e4().r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                or.a.a(or.c.h(r14, null, null, new q0(l0Var), 3), aVar2);
                                xq.b v10 = aVar.v4().r(oVar).v(new pm.r0(l0Var), mVar, hVar);
                                Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                or.a.a(v10, aVar2);
                                or.a.a(or.c.h(a2.p.h(aVar.k2(), "observeOn(...)"), null, null, new pm.s0(l0Var), 3), aVar2);
                                xq.b v11 = l0Var.f27666q.j().v(new t0(l0Var), mVar, hVar);
                                Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                                or.a.a(v11, aVar2);
                                hr.h0 r15 = l0Var.f27668r.Z0().r(oVar);
                                Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                or.a.a(or.c.h(r15, null, null, new u0(l0Var), 3), aVar2);
                                hr.h0 r16 = l0Var.s().r(oVar);
                                Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                or.a.a(or.c.h(r16, null, null, new v0(l0Var), 3), aVar2);
                                l0 l0Var2 = jVar.f37653m0;
                                if (l0Var2 != null) {
                                    String skuCode = jVar.x0();
                                    Intrinsics.checkNotNullParameter(skuCode, "skuCode");
                                    pm.q qVar2 = l0Var2.f27660l0;
                                    if (qVar2 != null && (str4 = qVar2.f27707b) != null) {
                                        str = kotlin.text.r.S(str4).toString();
                                    } else {
                                        str = null;
                                    }
                                    pm.q qVar3 = l0Var2.f27660l0;
                                    if (qVar3 != null) {
                                        yVar = qVar3.f27708c;
                                    } else {
                                        yVar = null;
                                    }
                                    if (!Intrinsics.a(yVar, gk.y.f14869d) && (qVar = l0Var2.f27660l0) != null && (yVar2 = qVar.f27708c) != null) {
                                        str2 = Integer.valueOf(yVar2.f14871a).toString();
                                    } else {
                                        str2 = null;
                                    }
                                    pm.q qVar4 = l0Var2.f27660l0;
                                    if (qVar4 != null) {
                                        b0Var = qVar4.f27709d;
                                    } else {
                                        b0Var = null;
                                    }
                                    if (b0Var != gk.b0.NORMAL && qVar4 != null) {
                                        b0Var2 = qVar4.f27709d;
                                    } else {
                                        b0Var2 = null;
                                    }
                                    if (qVar4 != null && (list2 = qVar4.f27710e) != null) {
                                        str3 = zr.z.z(list2, ",", null, null, m0.f27687a, 30);
                                    } else {
                                        str3 = null;
                                    }
                                    pm.q qVar5 = l0Var2.f27660l0;
                                    if (qVar5 != null) {
                                        list = qVar5.f27711f;
                                    } else {
                                        list = null;
                                    }
                                    List<gk.a0> list4 = list;
                                    if (list4 != null && !list4.isEmpty()) {
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                    if (z10) {
                                        valueOf = null;
                                    } else {
                                        valueOf = Integer.valueOf(gk.a0.TRUE.getRawValue());
                                    }
                                    pm.q qVar6 = l0Var2.f27660l0;
                                    if (qVar6 != null) {
                                        l0Var2.O.s(qVar6.a());
                                    }
                                    l0Var2.f27656h0 = o0.f(str);
                                    com.uniqlo.ja.catalogue.screen.storelist.a aVar3 = l0Var2.f27664p;
                                    if (l0Var2.f27677w.a0()) {
                                        str5 = l0Var2.z();
                                    }
                                    aVar3.x5("key_search_recommended_stores", 5, skuCode, "key_search_stores", str5, str, str2, b0Var2, str3, valueOf);
                                    return Unit.f21786a;
                                }
                                Intrinsics.k("storeListViewModel");
                                throw null;
                            }
                            Intrinsics.k("skuFilters");
                            throw null;
                        }
                        Intrinsics.k("productId");
                        throw null;
                    }
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
                Intrinsics.k("storeListProductViewModel");
                throw null;
            }
            Intrinsics.k("storeListProductViewModel");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b0 extends ms.j implements Function1<List<? extends qm.g>, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ yo.d f37670b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(yo.d dVar) {
            super(1);
            this.f37670b = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends qm.g> list) {
            ArrayList stores;
            yo.a aVar;
            qm.g gVar;
            List<? extends qm.g> list2 = list;
            Intrinsics.c(list2);
            if (!list2.isEmpty()) {
                ArrayList<qm.g> arrayList = new ArrayList<>();
                j jVar = j.this;
                jVar.f37662v0 = arrayList;
                List<? extends qm.g> list3 = list2;
                ArrayList arrayList2 = new ArrayList(zr.q.i(list3));
                Iterator<T> it = list3.iterator();
                while (true) {
                    Boolean bool = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    qm.g gVar2 = (qm.g) it.next();
                    ArrayList<qm.g> arrayList3 = jVar.f37662v0;
                    if (arrayList3 != null) {
                        bool = Boolean.valueOf(arrayList3.add(gVar2));
                    }
                    arrayList2.add(bool);
                }
                ArrayList<qm.g> arrayList4 = jVar.f37662v0;
                if (arrayList4 != null) {
                    stores = new ArrayList(zr.q.i(arrayList4));
                    for (qm.g gVar3 : arrayList4) {
                        l0 l0Var = jVar.f37653m0;
                        if (l0Var != null) {
                            stores.add(new yo.a(gVar3, l0Var));
                        } else {
                            Intrinsics.k("storeListViewModel");
                            throw null;
                        }
                    }
                } else {
                    stores = null;
                }
                if (stores != null) {
                    yo.d dVar = this.f37670b;
                    dVar.getClass();
                    Intrinsics.checkNotNullParameter(stores, "stores");
                    gp.e<gp.h> eVar = dVar.f37630i;
                    IntRange c10 = kotlin.ranges.f.c(0, eVar.f14955d.size());
                    ArrayList arrayList5 = new ArrayList();
                    ss.b it2 = c10.iterator();
                    while (it2.f31349c) {
                        gp.i I = eVar.I(it2.nextInt());
                        if (I instanceof yo.a) {
                            aVar = (yo.a) I;
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            gVar = aVar.f37625d;
                        } else {
                            gVar = null;
                        }
                        if (gVar != null) {
                            arrayList5.add(gVar);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(zr.q.i(stores));
                    Iterator it3 = stores.iterator();
                    while (it3.hasNext()) {
                        arrayList6.add(((yo.a) it3.next()).f37625d);
                    }
                    if (!Intrinsics.a(arrayList6, arrayList5)) {
                        eVar.F();
                        eVar.E(stores);
                        ne neVar = dVar.f37638f;
                        if (neVar != null && dVar.f37639g) {
                            ExpandableLayout expandableLayout = neVar.D;
                            expandableLayout.post(new qo.f0(expandableLayout, 2));
                        }
                    }
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str;
            Bundle bundle = j.this.f3302i;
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

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c0<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<qm.g> f37672a;

        /* JADX WARN: Multi-variable type inference failed */
        public c0(PagingAdapter<? super qm.g> pagingAdapter) {
            this.f37672a = pagingAdapter;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            if (Intrinsics.a((Boolean) obj, Boolean.TRUE)) {
                this.f37672a.p();
            }
        }
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class d extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f37673a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ j f37674b;

        public d(h1.o oVar, j jVar) {
            this.f37673a = oVar;
            this.f37674b = jVar;
        }

        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof h1.o) {
                h1.o oVar = (h1.o) sender;
                try {
                    h.a aVar = yr.h.f37737b;
                    j jVar = this.f37674b;
                    a aVar2 = j.A0;
                    View findViewById = ((ConstraintLayout) jVar.t0().C.findViewById(R.id.productInfo)).findViewById(R.id.product_image);
                    ImageView imageView = (ImageView) findViewById;
                    Intrinsics.c(imageView);
                    lj.z.d(imageView, (String) lj.g.a(oVar), null, lj.m0.THUMBNAIL_SMALL, null, null, false, false, false, null, 4090);
                    return;
                } catch (Throwable th2) {
                    h.a aVar3 = yr.h.f37737b;
                    yr.i.a(th2);
                    return;
                }
            }
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f37673a);
            throw new IllegalStateException(o10.toString());
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d0<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ gp.l f37675a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ yo.o f37676b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ j f37677c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<qm.g> f37678d;

        /* JADX WARN: Multi-variable type inference failed */
        public d0(gp.l lVar, yo.o oVar, j jVar, PagingAdapter<? super qm.g> pagingAdapter) {
            this.f37675a = lVar;
            this.f37676b = oVar;
            this.f37677c = jVar;
            this.f37678d = pagingAdapter;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            List<? extends qm.g> list = (List) obj;
            gp.l lVar = this.f37675a;
            int i10 = lVar.i();
            j jVar = this.f37677c;
            if (i10 < 1) {
                l0 listViewModel = jVar.f37653m0;
                if (listViewModel != null) {
                    this.f37676b.getClass();
                    Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
                    lVar.q(new o.c(listViewModel));
                } else {
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
            }
            Intrinsics.c(list);
            this.f37678d.S(list, true);
            if (jVar.f37665y0 != 0) {
                RecyclerView.n layoutManager = jVar.t0().F.getLayoutManager();
                Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                ((GridLayoutManager) layoutManager).p1(jVar.f37665y0, 1);
            }
        }
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class e extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f37679a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ j f37680b;

        public e(h1.o oVar, j jVar) {
            this.f37679a = oVar;
            this.f37680b = jVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof h1.o) {
                tm.b bVar = (tm.b) ((h1.o) sender).f15070b;
                if (bVar != null) {
                    j jVar = this.f37680b;
                    l0 l0Var = jVar.f37653m0;
                    if (l0Var != null) {
                        String str7 = "";
                        String str8 = bVar.f31781c;
                        if (str8 == null) {
                            str8 = "";
                        }
                        Intrinsics.checkNotNullParameter(str8, "<set-?>");
                        l0Var.U = str8;
                        l0 l0Var2 = jVar.f37653m0;
                        if (l0Var2 != null) {
                            xl.d0 d0Var = bVar.f31780b;
                            if (d0Var == null || (str = d0Var.f35847d) == null) {
                                str = "";
                            }
                            l0Var2.B = str;
                            xl.w0 w0Var = bVar.f31785g;
                            if (w0Var == null || (str2 = w0Var.f36162c) == null) {
                                str2 = "";
                            }
                            l0Var2.C = str2;
                            xl.s0 s0Var = bVar.f31788k;
                            if (s0Var == null || (str3 = s0Var.f36073c) == null) {
                                str3 = "";
                            }
                            l0Var2.D = str3;
                            if (d0Var == null || (str4 = d0Var.f35844a) == null) {
                                str4 = "";
                            }
                            l0Var2.E = str4;
                            if (w0Var == null || (str5 = w0Var.f36160a) == null) {
                                str5 = "";
                            }
                            l0Var2.F = str5;
                            if (s0Var != null && (str6 = s0Var.f36071a) != null) {
                                str7 = str6;
                            }
                            l0Var2.G = str7;
                            return;
                        }
                        Intrinsics.k("storeListViewModel");
                        throw null;
                    }
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
                return;
            }
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f37679a);
            throw new IllegalStateException(o10.toString());
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e0 extends ms.j implements Function1<d9.h, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<qm.g> f37681a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e0(PagingAdapter<? super qm.g> pagingAdapter) {
            super(1);
            this.f37681a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            d9.h hVar2 = hVar;
            Intrinsics.c(hVar2);
            this.f37681a.N(hVar2, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<o1, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            String str;
            String str2;
            j jVar = j.this;
            hj.a aVar = jVar.f37648h0;
            if (aVar != null) {
                Bundle bundle = jVar.f3302i;
                if (bundle != null) {
                    str = bundle.getString("l1id");
                } else {
                    str = null;
                }
                Bundle bundle2 = jVar.f3302i;
                if (bundle2 != null) {
                    str2 = bundle2.getString("l2id");
                } else {
                    str2 = null;
                }
                hj.a.b(aVar, "FindInStore", "Click_ChangeColorSize", str, 0L, str2, null, null, null, null, null, null, null, null, null, 131000);
                int i10 = wo.i.D0;
                an.a0 a0Var = jVar.f37650j0;
                if (a0Var != null) {
                    boolean a02 = a0Var.a0();
                    wo.i iVar = new wo.i();
                    Bundle bundle3 = new Bundle();
                    bundle3.putBoolean("hasStoreInventoryPurchase", a02);
                    iVar.k0(bundle3);
                    iVar.z0(jVar.t(), "");
                    return Unit.f21786a;
                }
                Intrinsics.k("featureFlagsConfiguration");
                throw null;
            }
            Intrinsics.k("analyticsManager");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f0 extends ms.j implements Function1<Pair<? extends Integer, ? extends qm.g>, Unit> {
        public f0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Integer, ? extends qm.g> pair) {
            Pair<? extends Integer, ? extends qm.g> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
            qm.g gVar = (qm.g) pair2.f21785b;
            j jVar = j.this;
            l0 l0Var = jVar.f37653m0;
            if (l0Var != null) {
                l0Var.f27683z = -1;
                hj.a aVar = jVar.f37648h0;
                if (aVar != null) {
                    hj.a.b(aVar, "FindInStore", "Click_StoreList", null, 0L, null, null, null, gVar.f28576k, null, null, null, null, null, null, 130556);
                    fn.a.J(jVar.v0(), gVar.f28576k);
                    return Unit.f21786a;
                }
                Intrinsics.k("analyticsManager");
                throw null;
            }
            Intrinsics.k("storeListViewModel");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g<T> implements yq.e {
        public g() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            j.this.f0().invalidateOptionsMenu();
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g0 extends ms.j implements Function1<o1, Unit> {
        public g0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = j.A0;
            j jVar = j.this;
            jVar.v0().t(sl.a.LOCATION_GPS_OFF, new yo.l(jVar));
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<o1, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j.this.v0().L();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h0 extends ms.j implements Function1<o1, Unit> {
        public h0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            String str;
            String str2;
            sl.a aVar;
            j jVar = j.this;
            hj.a aVar2 = jVar.f37648h0;
            if (aVar2 != null) {
                Bundle bundle = jVar.f3302i;
                if (bundle != null) {
                    str = bundle.getString("l1id");
                } else {
                    str = null;
                }
                Bundle bundle2 = jVar.f3302i;
                if (bundle2 != null) {
                    str2 = bundle2.getString("l2id");
                } else {
                    str2 = null;
                }
                hj.a.b(aVar2, "FindInStore", "Click_LocationService", str, 0L, str2, null, null, null, null, null, null, null, null, null, 131000);
                fn.a v02 = jVar.v0();
                if (jVar.p0("android.permission.ACCESS_COARSE_LOCATION")) {
                    aVar = sl.a.LOCATION_STORE_LIST;
                } else {
                    aVar = sl.a.LOCATION_DENIED;
                }
                v02.t(aVar, null);
                return Unit.f21786a;
            }
            Intrinsics.k("analyticsManager");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public i() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            j jVar = j.this;
            hj.j jVar2 = jVar.f37649i0;
            if (jVar2 != null) {
                hj.j.t(jVar2, "store_inventory", "display_pickup_store_confirmation", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048572);
                jVar.v0().x((String) pair2.f21784a, (String) pair2.f21785b);
                return Unit.f21786a;
            }
            Intrinsics.k("firebaseAnalyticsManager");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* renamed from: yo.j$j, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0538j extends ms.j implements Function1<mm.e, Unit> {
        public C0538j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(mm.e eVar) {
            String str;
            mm.e eVar2 = eVar;
            j jVar = j.this;
            fn.a v02 = jVar.v0();
            Intrinsics.c(eVar2);
            l0 l0Var = jVar.f37653m0;
            if (l0Var != null) {
                qm.g gVar = l0Var.N;
                if (gVar != null) {
                    str = gVar.f28567a;
                } else {
                    str = null;
                }
                v02.f(eVar2, str);
                jl.h hVar = jVar.f37659s0;
                if (hVar != null) {
                    hVar.s(true);
                    return Unit.f21786a;
                }
                Intrinsics.k("cartBadgeViewModel");
                throw null;
            }
            Intrinsics.k("storeListViewModel");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<o1, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            wl.k kVar = j.this.f37658r0;
            if (kVar != null) {
                kVar.u.c(o1.f1589a);
                return Unit.f21786a;
            }
            Intrinsics.k("cartAddedBottomSheetDialogViewModel");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<mm.f, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(mm.f fVar) {
            String str;
            Object obj;
            String str2;
            String str3;
            boolean z10;
            String str4;
            mm.h hVar;
            mm.f storeBaskets = fVar;
            j jVar = j.this;
            if (jVar.G()) {
                l0 l0Var = jVar.f37653m0;
                String str5 = null;
                if (l0Var != null) {
                    Intrinsics.c(storeBaskets);
                    Intrinsics.checkNotNullParameter(storeBaskets, "storeBaskets");
                    qm.g gVar = l0Var.N;
                    if (gVar != null) {
                        str = gVar.f28576k;
                    } else {
                        str = null;
                    }
                    Iterator<T> it = storeBaskets.f23341a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (Intrinsics.a(((mm.e) obj).f23339e, "STORE")) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    mm.e eVar = (mm.e) obj;
                    if (eVar != null && (hVar = eVar.f23340f) != null) {
                        str2 = hVar.f23346c;
                    } else {
                        str2 = null;
                    }
                    a.C0488a c0488a = vt.a.f33658a;
                    c0488a.a(a0.a.k("selected store id : ", str), new Object[0]);
                    c0488a.a("previous store id : " + str2, new Object[0]);
                    if (eVar != null) {
                        str3 = eVar.f23335a;
                    } else {
                        str3 = null;
                    }
                    l0Var.H = str3;
                    if (eVar != null) {
                        str5 = eVar.f23336b;
                    }
                    l0Var.I = str5;
                    boolean z11 = true;
                    if (str != null && !kotlin.text.n.k(str)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z10) {
                        if (str2 != null && !kotlin.text.n.k(str2)) {
                            z11 = false;
                        }
                        if (!z11 && !Intrinsics.a(str, str2)) {
                            qm.g gVar2 = l0Var.N;
                            if (gVar2 == null || (str4 = gVar2.f28567a) == null) {
                                str4 = "";
                            }
                            l0Var.f27652b0 = str4;
                            l0Var.f27653c0 = eVar.f23340f.f23345b;
                            l0Var.f27664p.y0();
                        } else {
                            l0Var.f27651a0 = false;
                            l0Var.f27667q0.c(o1.f1589a);
                        }
                    }
                } else {
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function1<mm.a, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(mm.a aVar) {
            mm.a count = aVar;
            j jVar = j.this;
            if (jVar.G()) {
                l0 l0Var = jVar.f37653m0;
                if (l0Var != null) {
                    Intrinsics.c(count);
                    Intrinsics.checkNotNullParameter(count, "count");
                    int i10 = count.f23323b;
                    if (i10 == 0) {
                        l0Var.f27651a0 = true;
                        l0Var.f27667q0.c(o1.f1589a);
                    } else if (i10 > 0) {
                        l0Var.f27651a0 = true;
                        l0Var.f27671s0.c(new Pair<>(l0Var.f27653c0, l0Var.f27652b0));
                    }
                } else {
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function1<i1.a, Unit> {
        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(i1.a aVar) {
            int i10 = tn.a.B0;
            j jVar = j.this;
            a.C0444a.a(2012, jVar).z0(jVar.w(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<o1, Unit> {
        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j jVar = j.this;
            jVar.v0().m(jVar, 2012);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p extends ms.j implements Function1<o1, Unit> {
        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j jVar = j.this;
            l0 l0Var = jVar.f37653m0;
            if (l0Var != null) {
                l0Var.y(jVar.x0());
                return Unit.f21786a;
            }
            Intrinsics.k("storeListViewModel");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q extends ms.j implements Function1<o1, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<qm.g> f37696a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(PagingAdapter<? super qm.g> pagingAdapter) {
            super(1);
            this.f37696a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            this.f37696a.p();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r extends ms.j implements Function1<o1, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ yo.d f37698b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(yo.d dVar) {
            super(1);
            this.f37698b = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j jVar = j.this;
            l0 l0Var = jVar.f37653m0;
            if (l0Var != null) {
                if (l0Var.f27664p.U3()) {
                    l0 l0Var2 = jVar.f37653m0;
                    if (l0Var2 != null) {
                        if (!l0Var2.A) {
                            l0Var2.f27683z = -1;
                        }
                    } else {
                        Intrinsics.k("storeListViewModel");
                        throw null;
                    }
                }
                l0 l0Var3 = jVar.f37653m0;
                if (l0Var3 != null) {
                    boolean z10 = !l0Var3.P.f15069b;
                    yo.d dVar = this.f37698b;
                    ne neVar = dVar.f37638f;
                    if (neVar != null) {
                        neVar.D.b(false);
                        neVar.n0(Boolean.valueOf(z10));
                        dVar.f37639g = z10;
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("storeListViewModel");
                throw null;
            }
            Intrinsics.k("storeListViewModel");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s<T> implements yq.e {

        /* compiled from: StoreListFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f37700a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o.a.EC_TOKEN_EXPIRED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f37700a = iArr;
            }
        }

        public s() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10;
            gk.n it = (gk.n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f37700a[aVar.ordinal()];
            }
            boolean z10 = true;
            j fragment = j.this;
            if (i10 != 1) {
                if (i10 != 2) {
                    a aVar2 = j.A0;
                    View view = fragment.t0().f15082e;
                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                    l0 l0Var = fragment.f37653m0;
                    if (l0Var != null) {
                        an.i1 i1Var = fragment.f37651k0;
                        if (i1Var != null) {
                            lj.o.i(fragment, it, view, l0Var, i1Var, 0, false, 48);
                            return;
                        } else {
                            Intrinsics.k("networkStateObserver");
                            throw null;
                        }
                    }
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
                int i11 = tn.a.B0;
                a.C0444a.a(2012, fragment).z0(fragment.w(), "");
                return;
            }
            l0 l0Var2 = fragment.f37653m0;
            if (l0Var2 != null) {
                if (!l0Var2.K0) {
                    l0Var2.K0 = true;
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Bundle bundle = new Bundle();
                    androidx.fragment.app.h0 t7 = fragment.t();
                    if (t7 == null) {
                        t7 = null;
                    }
                    if (t7 != null) {
                        androidx.fragment.app.a1 A = fragment.A();
                        bundle.putInt("title", R.string.text_app_error_excessive_access_dialog_title);
                        l0 l0Var3 = fragment.f37653m0;
                        if (l0Var3 != null) {
                            String message = l0Var3.f27664p.a();
                            if (message.length() != 0) {
                                z10 = false;
                            }
                            if (z10) {
                                message = fragment.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                            }
                            Intrinsics.checkNotNullParameter(message, "message");
                            bundle.putString("message_string", message);
                            bundle.putBoolean("should_dismiss_on_touched_outside", false);
                            t7.c0("positive_listener", A, new a1.d(new yo.k(fragment), 7));
                            bundle.putInt("positive_label", R.string.text_ok);
                            e9.a aVar3 = new e9.a();
                            aVar3.k0(bundle);
                            aVar3.z0(fragment.t(), "");
                            return;
                        }
                        Intrinsics.k("storeListViewModel");
                        throw null;
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                return;
            }
            Intrinsics.k("storeListViewModel");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t extends ms.j implements Function1<o1, Unit> {
        public t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j jVar = j.this;
            l0 l0Var = jVar.f37653m0;
            if (l0Var != null) {
                qm.g gVar = l0Var.N;
                if (gVar != null) {
                    l0Var.f27670s.s3(gVar);
                }
                l0 l0Var2 = jVar.f37653m0;
                if (l0Var2 != null) {
                    wl.i1 i1Var = jVar.f37655o0;
                    if (i1Var != null) {
                        Integer num = i1Var.f34553g3.f15070b;
                        boolean z10 = true;
                        if (num == null) {
                            num = 1;
                        }
                        int intValue = num.intValue();
                        String str = l0Var2.Z;
                        if (str != null) {
                            k0 k0Var = new k0(l0Var2, intValue, 0, str);
                            tj.a aVar = l0Var2.e0;
                            if (aVar == null || aVar.f31711c) {
                                z10 = false;
                            }
                            if (z10) {
                                l0Var2.f27655f0 = k0Var;
                                vt.a.f33658a.a("storeInventoryPurchaseButton is pressed without linkage", new Object[0]);
                                l0Var2.f27680x0.c(i1.a.STORE_INVENTORY_PURCHASE);
                            } else {
                                k0Var.run();
                            }
                        }
                        return Unit.f21786a;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                }
                Intrinsics.k("storeListViewModel");
                throw null;
            }
            Intrinsics.k("storeListViewModel");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u extends ms.j implements Function1<o1, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ yo.d f37703b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(yo.d dVar) {
            super(1);
            this.f37703b = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            ne neVar;
            a.C0552a c0552a = zo.a.E0;
            a aVar = j.A0;
            j jVar = j.this;
            String skuCode = jVar.x0();
            l0 l0Var = jVar.f37653m0;
            if (l0Var != null) {
                boolean z10 = l0Var.P.f15069b;
                c0552a.getClass();
                Intrinsics.checkNotNullParameter(skuCode, "skuCode");
                zo.a aVar2 = new zo.a();
                Bundle bundle = new Bundle();
                bundle.putString("skuCode", skuCode);
                bundle.putBoolean("storeWithNoSkuCode", z10);
                aVar2.k0(bundle);
                aVar2.z0(jVar.t(), "");
                an.a0 a0Var = jVar.f37650j0;
                if (a0Var != null) {
                    if (a0Var.a0()) {
                        l0 l0Var2 = jVar.f37653m0;
                        if (l0Var2 != null) {
                            if (l0Var2.f27663o0.f15069b) {
                                yo.d dVar = this.f37703b;
                                if (dVar.f37639g && (neVar = dVar.f37638f) != null) {
                                    neVar.D.b(false);
                                    neVar.n0(Boolean.FALSE);
                                    dVar.f37639g = false;
                                }
                            }
                        } else {
                            Intrinsics.k("storeListViewModel");
                            throw null;
                        }
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("featureFlagsConfiguration");
                throw null;
            }
            Intrinsics.k("storeListViewModel");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v extends ms.j implements Function1<o1, Unit> {
        public v() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            String str;
            String str2;
            String str3;
            String str4;
            boolean z10;
            xl.s0 s0Var;
            Boolean bool;
            xl.s0 s0Var2;
            String str5;
            xl.w0 w0Var;
            String str6;
            xl.d0 d0Var;
            String str7;
            j jVar = j.this;
            if (jVar.G()) {
                fn.a v02 = jVar.v0();
                String s02 = j.s0(jVar);
                l0 l0Var = jVar.f37653m0;
                if (l0Var != null) {
                    qm.g gVar = l0Var.N;
                    if (gVar == null || (str = gVar.f28567a) == null) {
                        str = "";
                    }
                    sm.d dVar = jVar.f37654n0;
                    if (dVar != null) {
                        tm.b bVar = dVar.C.f15070b;
                        if (bVar == null || (d0Var = bVar.f31780b) == null || (str7 = d0Var.f35847d) == null) {
                            str2 = "";
                        } else {
                            str2 = str7;
                        }
                        if (bVar == null || (w0Var = bVar.f31785g) == null || (str6 = w0Var.f36162c) == null) {
                            str3 = "";
                        } else {
                            str3 = str6;
                        }
                        if (bVar == null || (s0Var2 = bVar.f31788k) == null || (str5 = s0Var2.f36073c) == null) {
                            str4 = "";
                        } else {
                            str4 = str5;
                        }
                        if (bVar != null && (s0Var = bVar.f31788k) != null && (bool = s0Var.f36074d) != null) {
                            z10 = bool.booleanValue();
                        } else {
                            z10 = false;
                        }
                        v02.e(s02, str, str2, str3, str4, z10);
                    } else {
                        Intrinsics.k("storeListProductViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class w extends ms.j implements Function1<o1, Unit> {
        public w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            new ho.f().z0(j.this.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class x<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<qm.g> f37707b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ gp.l f37708c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ gp.l f37709d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ gp.l f37710e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ yo.d f37711f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ yo.c f37712i;

        /* JADX WARN: Multi-variable type inference failed */
        public x(PagingAdapter<? super qm.g> pagingAdapter, gp.l lVar, gp.l lVar2, gp.l lVar3, yo.d dVar, yo.c cVar) {
            this.f37707b = pagingAdapter;
            this.f37708c = lVar;
            this.f37709d = lVar2;
            this.f37710e = lVar3;
            this.f37711f = dVar;
            this.f37712i = cVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            j jVar = j.this;
            l0 l0Var = jVar.f37653m0;
            if (l0Var != null) {
                if (l0Var.f27663o0.f15069b) {
                    gp.l lVar = this.f37708c;
                    PagingAdapter<qm.g> pagingAdapter = this.f37707b;
                    if (lVar != null) {
                        ArrayList arrayList = pagingAdapter.f14955d;
                        int indexOf = arrayList.indexOf(lVar);
                        int J = pagingAdapter.J(indexOf);
                        lVar.h(pagingAdapter);
                        arrayList.remove(indexOf);
                        pagingAdapter.f5550a.f(J, lVar.i());
                        gp.l lVar2 = this.f37709d;
                        pagingAdapter.C(1, lVar2);
                        gp.l lVar3 = this.f37710e;
                        pagingAdapter.C(2, lVar3);
                        pagingAdapter.C(3, lVar);
                        l0 l0Var2 = jVar.f37653m0;
                        if (l0Var2 != null) {
                            pm.b viewModel = jVar.f37657q0;
                            if (viewModel != null) {
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                or.a.a(or.c.h(viewModel.f27598d, null, null, new g1(l0Var2), 3), l0Var2.f29715i);
                                lVar2.q(this.f37711f);
                                lVar3.q(this.f37712i);
                                pagingAdapter.p();
                                return;
                            }
                            Intrinsics.k("recommendStoreListViewModel");
                            throw null;
                        }
                        Intrinsics.k("storeListViewModel");
                        throw null;
                    }
                    pagingAdapter.getClass();
                    throw new RuntimeException("Group cannot be null");
                }
                return;
            }
            Intrinsics.k("storeListViewModel");
            throw null;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class y extends ms.j implements Function1<o1, Unit> {
        public y() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            String str;
            String str2;
            String str3;
            String str4;
            boolean z10;
            xl.s0 s0Var;
            Boolean bool;
            xl.s0 s0Var2;
            String str5;
            xl.w0 w0Var;
            String str6;
            xl.d0 d0Var;
            String str7;
            j jVar = j.this;
            if (jVar.G()) {
                fn.a v02 = jVar.v0();
                String s02 = j.s0(jVar);
                l0 l0Var = jVar.f37653m0;
                if (l0Var != null) {
                    qm.g gVar = l0Var.N;
                    if (gVar == null || (str = gVar.f28567a) == null) {
                        str = "";
                    }
                    sm.d dVar = jVar.f37654n0;
                    if (dVar != null) {
                        tm.b bVar = dVar.C.f15070b;
                        if (bVar == null || (d0Var = bVar.f31780b) == null || (str7 = d0Var.f35847d) == null) {
                            str2 = "";
                        } else {
                            str2 = str7;
                        }
                        if (bVar == null || (w0Var = bVar.f31785g) == null || (str6 = w0Var.f36162c) == null) {
                            str3 = "";
                        } else {
                            str3 = str6;
                        }
                        if (bVar == null || (s0Var2 = bVar.f31788k) == null || (str5 = s0Var2.f36073c) == null) {
                            str4 = "";
                        } else {
                            str4 = str5;
                        }
                        if (bVar != null && (s0Var = bVar.f31788k) != null && (bool = s0Var.f36074d) != null) {
                            z10 = bool.booleanValue();
                        } else {
                            z10 = false;
                        }
                        v02.e(s02, str, str2, str3, str4, z10);
                    } else {
                        Intrinsics.k("storeListProductViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class z extends ms.j implements Function1<gk.n, Unit> {

        /* compiled from: StoreListFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f37715a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.EC_TOKEN_EXPIRED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o.a.BASKET_EXCEED_LIMIT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f37715a = iArr;
            }
        }

        public z() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            int i10;
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            boolean z10 = it.f14840f instanceof o.b.d;
            j jVar = j.this;
            if (z10) {
                o.a aVar = it.h;
                if (aVar == null) {
                    i10 = -1;
                } else {
                    i10 = a.f37715a[aVar.ordinal()];
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        b.a aVar2 = new b.a(jVar.g0(), R.style.CustomDialog);
                        aVar2.a(R.string.text_alert_description);
                        aVar2.setPositiveButton(R.string.text_try_again, new b1(it, 3)).create().show();
                    } else {
                        l0 l0Var = jVar.f37653m0;
                        if (l0Var != null) {
                            l0Var.B0.s(true);
                        } else {
                            Intrinsics.k("storeListViewModel");
                            throw null;
                        }
                    }
                } else {
                    jVar.v0().m(jVar, 2013);
                }
            } else {
                a aVar3 = j.A0;
                View view = jVar.t0().f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                l0 l0Var2 = jVar.f37653m0;
                if (l0Var2 != null) {
                    an.i1 i1Var = jVar.f37651k0;
                    if (i1Var != null) {
                        lj.o.i(jVar, it, view, l0Var2, i1Var, 0, false, 48);
                    } else {
                        Intrinsics.k("networkStateObserver");
                        throw null;
                    }
                } else {
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(j.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentStoreListBinding;");
        ms.z.f23717a.getClass();
        B0 = new ts.h[]{lVar};
        A0 = new a();
    }

    public static final String s0(j jVar) {
        LimitedPurchase limitedPurchase;
        String description;
        sm.d dVar = jVar.f37654n0;
        if (dVar != null) {
            tm.b bVar = dVar.C.f15070b;
            if (bVar == null || (limitedPurchase = bVar.f31789l) == null || (description = limitedPurchase.getDescription()) == null) {
                return "";
            }
            return description;
        }
        Intrinsics.k("storeListProductViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        if (i11 == -1) {
            if (i10 != 2012) {
                if (i10 == 2013) {
                    l0 l0Var = this.f37653m0;
                    if (l0Var != null) {
                        qm.g gVar = l0Var.N;
                        if (gVar != null) {
                            l0Var.A(gVar);
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
                return;
            }
            l0 l0Var2 = this.f37653m0;
            if (l0Var2 != null) {
                a.C0237a.a(l0Var2.f27666q, false, false, false, 7);
            } else {
                Intrinsics.k("storeListViewModel");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        String skuL2Id;
        String l1id;
        String productName;
        String colorName;
        String sizeName;
        String pldName;
        String str;
        Object obj;
        String sizeCode;
        String str2;
        String pldCode;
        List<String> list;
        List<String> list2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String[] stringArray;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b y02 = y0();
        androidx.fragment.app.v f02 = f0();
        l0 l0Var = (l0) a2.p.e(f02, "requireActivity(...)", f02, y02, l0.class);
        this.f37653m0 = l0Var;
        if (l0Var != null) {
            String productId = w0();
            String skuCode = (String) this.f37663w0.getValue();
            Bundle bundle = this.f3302i;
            if (bundle != null) {
                skuL2Id = bundle.getString("l2id");
            } else {
                skuL2Id = null;
            }
            if (skuL2Id != null) {
                Intrinsics.checkNotNullExpressionValue(skuL2Id, "checkNotNull(...)");
                Bundle bundle2 = this.f3302i;
                if (bundle2 != null) {
                    l1id = bundle2.getString("l1id");
                } else {
                    l1id = null;
                }
                if (l1id != null) {
                    Intrinsics.checkNotNullExpressionValue(l1id, "checkNotNull(...)");
                    Bundle bundle3 = this.f3302i;
                    if (bundle3 != null) {
                        productName = bundle3.getString("product_name");
                    } else {
                        productName = null;
                    }
                    if (productName != null) {
                        Intrinsics.checkNotNullExpressionValue(productName, "checkNotNull(...)");
                        Bundle bundle4 = this.f3302i;
                        if (bundle4 != null) {
                            colorName = bundle4.getString("color_name");
                        } else {
                            colorName = null;
                        }
                        if (colorName != null) {
                            Intrinsics.checkNotNullExpressionValue(colorName, "checkNotNull(...)");
                            Bundle bundle5 = this.f3302i;
                            if (bundle5 != null) {
                                sizeName = bundle5.getString("size_name");
                            } else {
                                sizeName = null;
                            }
                            if (sizeName != null) {
                                Intrinsics.checkNotNullExpressionValue(sizeName, "checkNotNull(...)");
                                Bundle bundle6 = this.f3302i;
                                if (bundle6 != null) {
                                    pldName = bundle6.getString("pld_name");
                                } else {
                                    pldName = null;
                                }
                                if (pldName != null) {
                                    Intrinsics.checkNotNullExpressionValue(pldName, "checkNotNull(...)");
                                    Bundle bundle7 = this.f3302i;
                                    if (bundle7 != null) {
                                        str = bundle7.getString("color_code");
                                    } else {
                                        str = null;
                                    }
                                    if (str != null) {
                                        Intrinsics.checkNotNullExpressionValue(str, "checkNotNull(...)");
                                        Bundle bundle8 = this.f3302i;
                                        if (bundle8 != null) {
                                            obj = "Required value was null.";
                                            sizeCode = bundle8.getString("size_code");
                                        } else {
                                            obj = "Required value was null.";
                                            sizeCode = null;
                                        }
                                        if (sizeCode != null) {
                                            Intrinsics.checkNotNullExpressionValue(sizeCode, "checkNotNull(...)");
                                            Bundle bundle9 = this.f3302i;
                                            if (bundle9 != null) {
                                                str2 = "requireActivity(...)";
                                                pldCode = bundle9.getString("pld_code");
                                            } else {
                                                str2 = "requireActivity(...)";
                                                pldCode = null;
                                            }
                                            if (pldCode != null) {
                                                Intrinsics.checkNotNullExpressionValue(pldCode, "checkNotNull(...)");
                                                Bundle bundle10 = this.f3302i;
                                                if (bundle10 != null && (stringArray = bundle10.getStringArray("sku_filters")) != null) {
                                                    list = zr.m.m(stringArray);
                                                } else {
                                                    list = null;
                                                }
                                                if (list != null) {
                                                    Bundle bundle11 = this.f3302i;
                                                    if (bundle11 != null) {
                                                        list2 = list;
                                                        str3 = bundle11.getString("item_name");
                                                    } else {
                                                        list2 = list;
                                                        str3 = null;
                                                    }
                                                    if (str3 != null) {
                                                        Intrinsics.checkNotNullExpressionValue(str3, "checkNotNull(...)");
                                                        Bundle bundle12 = this.f3302i;
                                                        String colorCode = str;
                                                        double d5 = 0.0d;
                                                        String itemName = str3;
                                                        if (bundle12 != null) {
                                                            d5 = bundle12.getDouble("product_price", 0.0d);
                                                        }
                                                        Bundle bundle13 = this.f3302i;
                                                        if (bundle13 != null) {
                                                            str4 = bundle13.getString("priceGroupSequence");
                                                        } else {
                                                            str4 = null;
                                                        }
                                                        Intrinsics.checkNotNullParameter(productId, "productId");
                                                        Intrinsics.checkNotNullParameter(skuCode, "skuCode");
                                                        Intrinsics.checkNotNullParameter(skuL2Id, "skuL2Id");
                                                        Intrinsics.checkNotNullParameter(l1id, "l1id");
                                                        Intrinsics.checkNotNullParameter(productName, "productName");
                                                        Intrinsics.checkNotNullParameter(colorName, "colorName");
                                                        Intrinsics.checkNotNullParameter(sizeName, "sizeName");
                                                        Intrinsics.checkNotNullParameter(pldName, "pldName");
                                                        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
                                                        Intrinsics.checkNotNullParameter(sizeCode, "sizeCode");
                                                        Intrinsics.checkNotNullParameter(pldCode, "pldCode");
                                                        List<String> skuFilters = list2;
                                                        Intrinsics.checkNotNullParameter(skuFilters, "skuFilters");
                                                        Intrinsics.checkNotNullParameter(itemName, "itemName");
                                                        Intrinsics.checkNotNullParameter(productId, "<set-?>");
                                                        l0Var.S = productId;
                                                        Intrinsics.checkNotNullParameter(skuCode, "<set-?>");
                                                        l0Var.V = skuCode;
                                                        Intrinsics.checkNotNullParameter(skuL2Id, "<set-?>");
                                                        l0Var.U = skuL2Id;
                                                        Intrinsics.checkNotNullParameter(l1id, "<set-?>");
                                                        l0Var.T = l1id;
                                                        l0Var.W = productName;
                                                        l0Var.B = colorName;
                                                        l0Var.C = sizeName;
                                                        l0Var.D = pldName;
                                                        l0Var.E = colorCode;
                                                        l0Var.F = sizeCode;
                                                        l0Var.G = pldCode;
                                                        l0Var.X = skuFilters;
                                                        l0Var.Y = d5;
                                                        l0Var.Z = str4;
                                                        r0.b y03 = y0();
                                                        androidx.fragment.app.v f03 = f0();
                                                        String str11 = str2;
                                                        this.f37654n0 = (sm.d) a2.p.e(f03, str11, f03, y03, sm.d.class);
                                                        r0.b y04 = y0();
                                                        androidx.fragment.app.v f04 = f0();
                                                        this.f37655o0 = (wl.i1) a2.p.e(f04, str11, f04, y04, wl.i1.class);
                                                        r0.b y05 = y0();
                                                        androidx.fragment.app.v f05 = f0();
                                                        this.f37659s0 = (jl.h) a2.p.e(f05, str11, f05, y05, jl.h.class);
                                                        sm.d dVar = this.f37654n0;
                                                        if (dVar != null) {
                                                            String productId2 = w0();
                                                            Bundle bundle14 = this.f3302i;
                                                            if (bundle14 != null) {
                                                                str5 = "priceGroupSequence";
                                                                str6 = bundle14.getString(str5);
                                                            } else {
                                                                str5 = "priceGroupSequence";
                                                                str6 = null;
                                                            }
                                                            Intrinsics.checkNotNullParameter(productId2, "productId");
                                                            dVar.f31158p.l(productId2, str6);
                                                            h1.o<tm.b> oVar = dVar.C;
                                                            oVar.h(new sm.e(oVar, dVar));
                                                            wl.i1 i1Var = this.f37655o0;
                                                            if (i1Var != null) {
                                                                String w02 = w0();
                                                                boolean e10 = lj.o.e(this);
                                                                boolean d10 = lj.o.d(this);
                                                                Bundle bundle15 = this.f3302i;
                                                                if (bundle15 != null) {
                                                                    str7 = bundle15.getString("color_display_code");
                                                                } else {
                                                                    str7 = null;
                                                                }
                                                                String str12 = str7;
                                                                if (str12 != null) {
                                                                    Bundle bundle16 = this.f3302i;
                                                                    if (bundle16 != null) {
                                                                        str8 = bundle16.getString("size_display_code");
                                                                    } else {
                                                                        str8 = null;
                                                                    }
                                                                    String str13 = str8;
                                                                    if (str13 != null) {
                                                                        Bundle bundle17 = this.f3302i;
                                                                        if (bundle17 != null) {
                                                                            str9 = bundle17.getString("pld_display_code");
                                                                        } else {
                                                                            str9 = null;
                                                                        }
                                                                        String str14 = str9;
                                                                        if (str14 != null) {
                                                                            Bundle bundle18 = this.f3302i;
                                                                            if (bundle18 != null) {
                                                                                str10 = bundle18.getString(str5);
                                                                            } else {
                                                                                str10 = null;
                                                                            }
                                                                            i1Var.W1(w02, e10, d10, str12, str13, str14, null, str10, null, null, null, false);
                                                                            wl.i1 i1Var2 = this.f37655o0;
                                                                            if (i1Var2 != null) {
                                                                                i1Var2.Q1();
                                                                                wl.i1 i1Var3 = this.f37655o0;
                                                                                if (i1Var3 != null) {
                                                                                    i1Var3.N();
                                                                                    wl.i1 i1Var4 = this.f37655o0;
                                                                                    if (i1Var4 != null) {
                                                                                        a.C0237a.a(i1Var4.C, false, false, false, 7);
                                                                                        this.f37657q0 = (pm.b) new r0(this, y0()).a(pm.b.class);
                                                                                        this.f37658r0 = (wl.k) new r0(this, y0()).a(wl.k.class);
                                                                                        this.f37656p0 = (wl.s) new r0(this, y0()).a(wl.s.class);
                                                                                        return;
                                                                                    }
                                                                                    Intrinsics.k("productViewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("productViewModel");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("productViewModel");
                                                                            throw null;
                                                                        }
                                                                        throw new IllegalStateException(obj.toString());
                                                                    }
                                                                    throw new IllegalStateException(obj.toString());
                                                                }
                                                                throw new IllegalStateException(obj.toString());
                                                            }
                                                            Intrinsics.k("productViewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("storeListProductViewModel");
                                                        throw null;
                                                    }
                                                    throw new IllegalStateException(obj.toString());
                                                }
                                                throw new IllegalStateException(obj.toString());
                                            }
                                            throw new IllegalStateException(obj.toString());
                                        }
                                        throw new IllegalStateException(obj.toString());
                                    }
                                    throw new IllegalStateException("Required value was null.".toString());
                                }
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    throw new IllegalStateException("Required value was null.".toString());
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        Intrinsics.k("storeListViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = wo.L;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        wo woVar = (wo) h1.v.Y(inflater, R.layout.fragment_store_list, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(woVar, "inflate(...)");
        this.f37660t0.b(this, B0[0], woVar);
        wo t02 = t0();
        sm.d dVar = this.f37654n0;
        if (dVar != null) {
            t02.o0(dVar);
            wo t03 = t0();
            l0 l0Var = this.f37653m0;
            if (l0Var != null) {
                t03.p0(l0Var);
                wo t04 = t0();
                wl.i1 i1Var = this.f37655o0;
                if (i1Var != null) {
                    t04.q0(i1Var);
                    wo t05 = t0();
                    v.a aVar = w7.v.Companion;
                    wl.i1 i1Var2 = this.f37655o0;
                    if (i1Var2 != null) {
                        String f02 = i1Var2.f0();
                        aVar.getClass();
                        t05.n0(v.a.a(f02));
                        lj.o.f(this).setSupportActionBar(t0().H);
                        t0().H.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                        if (bundle == null) {
                            l0 l0Var2 = this.f37653m0;
                            if (l0Var2 != null) {
                                l0Var2.f27662n0.s(lj.o.e(this));
                            } else {
                                Intrinsics.k("storeListViewModel");
                                throw null;
                            }
                        }
                        this.f37664x0.f1812b.getValue();
                        return t0().f15082e;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            Intrinsics.k("storeListViewModel");
            throw null;
        }
        Intrinsics.k("storeListProductViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f37661u0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            lj.o.f(this).onBackPressed();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        RecyclerView.n layoutManager = t0().F.getLayoutManager();
        Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        this.f37665y0 = ((GridLayoutManager) layoutManager).W0();
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        l0 l0Var = this.f37653m0;
        if (l0Var != null) {
            l0Var.f27662n0.s(lj.o.e(this));
            l0 l0Var2 = this.f37653m0;
            if (l0Var2 != null) {
                l0Var2.f27664p.U2(l0Var2.f27662n0.f15069b);
                l0 l0Var3 = this.f37653m0;
                if (l0Var3 != null) {
                    l0Var3.f27664p.I0();
                    boolean d5 = lj.o.d(this);
                    l0 l0Var4 = this.f37653m0;
                    if (l0Var4 != null) {
                        l0Var4.f27665p0.s(d5);
                        wl.i1 i1Var = this.f37655o0;
                        if (i1Var != null) {
                            i1Var.S2.s(d5);
                            boolean e10 = lj.o.e(this);
                            wl.i1 i1Var2 = this.f37655o0;
                            if (i1Var2 != null) {
                                if (e10 != lj.g.b(i1Var2.R2)) {
                                    wl.i1 i1Var3 = this.f37655o0;
                                    if (i1Var3 != null) {
                                        i1Var3.R2.s(e10);
                                        l0 l0Var5 = this.f37653m0;
                                        if (l0Var5 != null) {
                                            l0Var5.f27662n0.s(e10);
                                            if (e10 && d5) {
                                                l0 l0Var6 = this.f37653m0;
                                                if (l0Var6 != null) {
                                                    l0Var6.y(x0());
                                                    wl.i1 i1Var4 = this.f37655o0;
                                                    if (i1Var4 != null) {
                                                        i1Var4.O();
                                                    } else {
                                                        Intrinsics.k("productViewModel");
                                                        throw null;
                                                    }
                                                } else {
                                                    Intrinsics.k("storeListViewModel");
                                                    throw null;
                                                }
                                            }
                                        } else {
                                            Intrinsics.k("storeListViewModel");
                                            throw null;
                                        }
                                    } else {
                                        Intrinsics.k("productViewModel");
                                        throw null;
                                    }
                                }
                                l0 l0Var7 = this.f37653m0;
                                if (l0Var7 != null) {
                                    if (!l0Var7.f27665p0.f15069b) {
                                        l0Var7.f27657i0.c(o1.f1589a);
                                        return;
                                    } else {
                                        if (!l0Var7.f27662n0.f15069b) {
                                            l0Var7.f27658j0.c(o1.f1589a);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                Intrinsics.k("storeListViewModel");
                                throw null;
                            }
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
                Intrinsics.k("storeListViewModel");
                throw null;
            }
            Intrinsics.k("storeListViewModel");
            throw null;
        }
        Intrinsics.k("storeListViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        hr.l a12;
        hr.l a13;
        hr.l a14;
        hr.l a15;
        hr.l a16;
        hr.l a17;
        hr.l a18;
        hr.l a19;
        hr.l a20;
        hr.l a21;
        Intrinsics.checkNotNullParameter(view, "view");
        l0 l0Var = this.f37653m0;
        if (l0Var != null) {
            Resources x10 = x();
            Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
            yo.o oVar = new yo.o(l0Var, x10);
            PagingAdapter pagingAdapter = new PagingAdapter(oVar, false, 20);
            RecyclerView recyclerView = t0().F;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
            pagingAdapter.P(recyclerView);
            pm.b bVar = this.f37657q0;
            if (bVar != null) {
                yo.d dVar = new yo.d(bVar);
                l0 l0Var2 = this.f37653m0;
                if (l0Var2 != null) {
                    yo.b bVar2 = new yo.b(l0Var2);
                    yo.c cVar = new yo.c(0);
                    gp.l lVar = new gp.l();
                    gp.l lVar2 = new gp.l();
                    gp.l lVar3 = new gp.l();
                    gp.l lVar4 = new gp.l();
                    pagingAdapter.C(0, lVar);
                    pagingAdapter.C(1, lVar4);
                    if (bundle != null) {
                        return;
                    }
                    pagingAdapter.N(new d9.m(), true);
                    cr.k a22 = u0().a();
                    xq.a aVar = this.f37661u0;
                    or.a.a(a22, aVar);
                    lVar.q(bVar2);
                    hr.h0 r10 = this.f37666z0.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                    or.a.a(or.c.h(r10, null, null, new p(), 3), aVar);
                    l0 l0Var3 = this.f37653m0;
                    if (l0Var3 != null) {
                        hr.o oVar2 = new hr.o(l0Var3.M.r(vq.b.a()));
                        x xVar = new x(pagingAdapter, lVar4, lVar2, lVar3, dVar, cVar);
                        a.m mVar = ar.a.f6230e;
                        a.h hVar = ar.a.f6228c;
                        xq.b d5 = oVar2.d(xVar, mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(d5, "subscribe(...)");
                        or.a.a(d5, aVar);
                        l0 l0Var4 = this.f37653m0;
                        if (l0Var4 != null) {
                            tr.a<List<qm.g>> source1 = l0Var4.M;
                            Intrinsics.checkNotNullParameter(source1, "source1");
                            tr.b<o1> source2 = l0Var4.D0;
                            Intrinsics.checkNotNullParameter(source2, "source2");
                            wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
                            Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
                            yq.j jVar = yo.m.f37718a;
                            f10.getClass();
                            hr.f0 f0Var = new hr.f0(f10, jVar);
                            Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
                            or.a.a(or.c.h(a0.a.h(f0Var, "observeOn(...)"), null, null, new b0(dVar), 3), aVar);
                            l0 l0Var5 = this.f37653m0;
                            if (l0Var5 != null) {
                                l0Var5.L.r(vq.b.a()).v(new c0(pagingAdapter), mVar, hVar);
                                l0 l0Var6 = this.f37653m0;
                                if (l0Var6 != null) {
                                    xq.b v4 = l0Var6.K.r(vq.b.a()).v(new d0(lVar4, oVar, this, pagingAdapter), mVar, hVar);
                                    Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                    or.a.a(v4, aVar);
                                    l0 l0Var7 = this.f37653m0;
                                    if (l0Var7 != null) {
                                        hr.h0 r11 = l0Var7.f27661m0.r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                        or.a.a(or.c.h(r11, null, null, new e0(pagingAdapter), 3), aVar);
                                        l0 l0Var8 = this.f37653m0;
                                        if (l0Var8 != null) {
                                            tr.b<Pair<Integer, qm.g>> bVar3 = l0Var8.R;
                                            a10 = an.p.a(androidx.activity.b.b(bVar3, bVar3, "hide(...)"), u0(), an.s.f1595a);
                                            or.a.a(or.c.h(ag.x.e(a10, "observeOn(...)"), null, null, new f0(), 3), aVar);
                                            l0 l0Var9 = this.f37653m0;
                                            if (l0Var9 != null) {
                                                hr.h0 r12 = l0Var9.f27657i0.r(vq.b.a());
                                                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                a11 = an.p.a(r12, u0(), an.s.f1595a);
                                                Resources x11 = x();
                                                Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                                                or.a.a(or.c.h(lj.k0.b(a11, x11), null, null, new g0(), 3), aVar);
                                                l0 l0Var10 = this.f37653m0;
                                                if (l0Var10 != null) {
                                                    a12 = an.p.a(l0Var10.f27658j0, u0(), an.s.f1595a);
                                                    TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                                                    kr.b bVar4 = sr.a.f31336b;
                                                    Objects.requireNonNull(timeUnit, "unit is null");
                                                    Objects.requireNonNull(bVar4, "scheduler is null");
                                                    hr.h0 r13 = new hr.x0(a12, timeUnit, bVar4).r(vq.b.a());
                                                    Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                    or.a.a(or.c.h(r13, null, null, new h0(), 3), aVar);
                                                    sm.d dVar2 = this.f37654n0;
                                                    if (dVar2 != null) {
                                                        a13 = an.p.a(dVar2.f31162t, u0(), an.s.f1595a);
                                                        or.a.a(or.c.h(ag.x.e(a13, "observeOn(...)"), null, null, new f(), 3), aVar);
                                                        l0 l0Var11 = this.f37653m0;
                                                        if (l0Var11 != null) {
                                                            xq.b v10 = l0Var11.f27659k0.r(vq.b.a()).v(new g(), mVar, hVar);
                                                            Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                                            or.a.a(v10, aVar);
                                                            l0 l0Var12 = this.f37653m0;
                                                            if (l0Var12 != null) {
                                                                a14 = an.p.a(l0Var12.f27669r0, u0(), an.s.f1595a);
                                                                or.a.a(or.c.h(ag.x.e(a14, "observeOn(...)"), null, null, new h(), 3), aVar);
                                                                l0 l0Var13 = this.f37653m0;
                                                                if (l0Var13 != null) {
                                                                    a15 = an.p.a(l0Var13.f27671s0, u0(), an.s.f1595a);
                                                                    or.a.a(or.c.h(ag.x.e(a15, "observeOn(...)"), null, null, new i(), 3), aVar);
                                                                    l0 l0Var14 = this.f37653m0;
                                                                    if (l0Var14 != null) {
                                                                        a16 = an.p.a(l0Var14.f27673t0, u0(), an.s.f1595a);
                                                                        Resources x12 = x();
                                                                        Intrinsics.checkNotNullExpressionValue(x12, "getResources(...)");
                                                                        or.a.a(or.c.h(lj.k0.b(a16, x12), null, null, new C0538j(), 3), aVar);
                                                                        l0 l0Var15 = this.f37653m0;
                                                                        if (l0Var15 != null) {
                                                                            hr.h0 r14 = l0Var15.f27674u0.r(vq.b.a());
                                                                            Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                                            or.a.a(or.c.h(r14, null, null, new k(), 3), aVar);
                                                                            l0 l0Var16 = this.f37653m0;
                                                                            if (l0Var16 != null) {
                                                                                hr.h0 r15 = l0Var16.f27676v0.r(vq.b.a());
                                                                                Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                                                or.a.a(or.c.h(r15, null, null, new l(), 3), aVar);
                                                                                l0 l0Var17 = this.f37653m0;
                                                                                if (l0Var17 != null) {
                                                                                    hr.h0 r16 = l0Var17.f27678w0.r(vq.b.a());
                                                                                    Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                                    or.a.a(or.c.h(r16, null, null, new m(), 3), aVar);
                                                                                    l0 l0Var18 = this.f37653m0;
                                                                                    if (l0Var18 != null) {
                                                                                        a17 = an.p.a(l0Var18.f27680x0, u0(), an.s.f1595a);
                                                                                        or.a.a(or.c.h(ag.x.e(a17, "observeOn(...)"), null, null, new n(), 3), aVar);
                                                                                        l0 l0Var19 = this.f37653m0;
                                                                                        if (l0Var19 != null) {
                                                                                            Resources x13 = x();
                                                                                            Intrinsics.checkNotNullExpressionValue(x13, "getResources(...)");
                                                                                            or.a.a(or.c.h(lj.k0.b(l0Var19.f27654d0, x13), null, null, new o(), 3), aVar);
                                                                                            l0 l0Var20 = this.f37653m0;
                                                                                            if (l0Var20 != null) {
                                                                                                hr.h0 r17 = l0Var20.I0.r(vq.b.a());
                                                                                                Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                                                                                or.a.a(or.c.h(r17, null, null, new q(pagingAdapter), 3), aVar);
                                                                                                l0 l0Var21 = this.f37653m0;
                                                                                                if (l0Var21 != null) {
                                                                                                    hr.h0 r18 = l0Var21.J0.r(vq.b.a());
                                                                                                    Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                                                                                    or.a.a(or.c.h(r18, null, null, new r(dVar), 3), aVar);
                                                                                                    wo t02 = t0();
                                                                                                    t02.G.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: yo.i
                                                                                                        @Override // android.view.View.OnScrollChangeListener
                                                                                                        public final void onScrollChange(View view2, int i10, int i11, int i12, int i13) {
                                                                                                            NestedScrollView nestedScrollView;
                                                                                                            j.a aVar2 = j.A0;
                                                                                                            j this$0 = j.this;
                                                                                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                                                                                            if (view2 instanceof NestedScrollView) {
                                                                                                                nestedScrollView = (NestedScrollView) view2;
                                                                                                            } else {
                                                                                                                nestedScrollView = null;
                                                                                                            }
                                                                                                            if (nestedScrollView != null) {
                                                                                                                NestedScrollView nestedScrollView2 = (NestedScrollView) view2;
                                                                                                                if (nestedScrollView2.getChildAt(nestedScrollView2.getChildCount() - 1) != null && i11 >= nestedScrollView2.getChildAt(nestedScrollView2.getChildCount() - 1).getMeasuredHeight() - nestedScrollView2.getMeasuredHeight() && i11 > i13) {
                                                                                                                    this$0.f37666z0.c(o1.f1589a);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    });
                                                                                                    l0 l0Var22 = this.f37653m0;
                                                                                                    if (l0Var22 != null) {
                                                                                                        xq.b v11 = l0Var22.s().r(vq.b.a()).v(new s(), mVar, hVar);
                                                                                                        Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                                                                                                        or.a.a(v11, aVar);
                                                                                                        sm.d dVar3 = this.f37654n0;
                                                                                                        if (dVar3 != null) {
                                                                                                            h1.o<String> oVar3 = dVar3.u;
                                                                                                            oVar3.h(new d(oVar3, this));
                                                                                                            sm.d dVar4 = this.f37654n0;
                                                                                                            if (dVar4 != null) {
                                                                                                                h1.o<tm.b> oVar4 = dVar4.C;
                                                                                                                oVar4.h(new e(oVar4, this));
                                                                                                                wl.k kVar = this.f37658r0;
                                                                                                                if (kVar != null) {
                                                                                                                    hr.h0 r19 = kVar.f34726w.r(vq.b.a());
                                                                                                                    Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
                                                                                                                    or.a.a(or.c.h(r19, null, null, new t(), 3), aVar);
                                                                                                                    l0 l0Var23 = this.f37653m0;
                                                                                                                    if (l0Var23 != null) {
                                                                                                                        a18 = an.p.a(l0Var23.C0, u0(), an.s.f1595a);
                                                                                                                        or.a.a(or.c.h(ag.x.e(a18, "observeOn(...)"), null, null, new u(dVar), 3), aVar);
                                                                                                                        wl.s sVar = this.f37656p0;
                                                                                                                        if (sVar != null) {
                                                                                                                            a19 = an.p.a(sVar.f34766e, u0(), an.s.f1595a);
                                                                                                                            or.a.a(or.c.h(a0.a.g(a19.i(100L, TimeUnit.MILLISECONDS), "observeOn(...)"), null, null, new v(), 3), aVar);
                                                                                                                            wl.i1 i1Var = this.f37655o0;
                                                                                                                            if (i1Var != null) {
                                                                                                                                a20 = an.p.a(i1Var.g0, u0(), an.s.f1595a);
                                                                                                                                or.a.a(or.c.h(ag.x.e(a20, "observeOn(...)"), null, null, new w(), 3), aVar);
                                                                                                                                l0 l0Var24 = this.f37653m0;
                                                                                                                                if (l0Var24 != null) {
                                                                                                                                    i0 i0Var = new i0(l0Var24.f27667q0.r(vq.b.a()));
                                                                                                                                    Intrinsics.checkNotNullExpressionValue(i0Var, "onErrorComplete(...)");
                                                                                                                                    or.a.a(or.c.h(i0Var, null, null, new y(), 3), aVar);
                                                                                                                                    l0 l0Var25 = this.f37653m0;
                                                                                                                                    if (l0Var25 != null) {
                                                                                                                                        hr.h0 r20 = l0Var25.E0.r(vq.b.a());
                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
                                                                                                                                        or.a.a(or.c.h(r20, null, null, new z(), 3), aVar);
                                                                                                                                        l0 l0Var26 = this.f37653m0;
                                                                                                                                        if (l0Var26 != null) {
                                                                                                                                            a21 = an.p.a(l0Var26.F0, u0(), an.s.f1595a);
                                                                                                                                            or.a.a(or.c.h(ag.x.e(a21, "observeOn(...)"), null, null, new a0(), 3), aVar);
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                        Intrinsics.k("storeListViewModel");
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    Intrinsics.k("storeListViewModel");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                Intrinsics.k("storeListViewModel");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            Intrinsics.k("productViewModel");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        Intrinsics.k("pickupStoreChangeBottomSheetDialogViewModel");
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    Intrinsics.k("storeListViewModel");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Intrinsics.k("cartAddedBottomSheetDialogViewModel");
                                                                                                                throw null;
                                                                                                            }
                                                                                                            Intrinsics.k("storeListProductViewModel");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        Intrinsics.k("storeListProductViewModel");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    Intrinsics.k("storeListViewModel");
                                                                                                    throw null;
                                                                                                }
                                                                                                Intrinsics.k("storeListViewModel");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("storeListViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("storeListViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("storeListViewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("storeListViewModel");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("storeListViewModel");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("storeListViewModel");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("storeListViewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("storeListViewModel");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("storeListViewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("storeListViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("storeListProductViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("storeListViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("storeListViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("storeListViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("storeListViewModel");
                                    throw null;
                                }
                                Intrinsics.k("storeListViewModel");
                                throw null;
                            }
                            Intrinsics.k("storeListViewModel");
                            throw null;
                        }
                        Intrinsics.k("storeListViewModel");
                        throw null;
                    }
                    Intrinsics.k("storeListViewModel");
                    throw null;
                }
                Intrinsics.k("storeListViewModel");
                throw null;
            }
            Intrinsics.k("recommendStoreListViewModel");
            throw null;
        }
        Intrinsics.k("storeListViewModel");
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

    @Override // tn.b
    public final void j(int i10) {
        v0().m(this, 2012);
    }

    @Override // jj.je0
    public final String m() {
        return w0();
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    @Override // tn.b
    public final void o(int i10) {
        v0().F(this, 2012);
    }

    public final wo t0() {
        return (wo) this.f37660t0.a(this, B0[0]);
    }

    @NotNull
    public final an.r u0() {
        an.r rVar = this.f37652l0;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.k("doubleClickPreventer");
        throw null;
    }

    @NotNull
    public final fn.a v0() {
        fn.a aVar = this.f37647f0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("navigator");
        throw null;
    }

    public final String w0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("product_id");
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final String x0() {
        String str;
        sm.d dVar = this.f37654n0;
        if (dVar != null) {
            tm.b bVar = dVar.C.f15070b;
            if (bVar == null || (str = bVar.f31782d) == null) {
                return (String) this.f37663w0.getValue();
            }
            return str;
        }
        Intrinsics.k("storeListProductViewModel");
        throw null;
    }

    @NotNull
    public final r0.b y0() {
        r0.b bVar = this.g0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }
}
