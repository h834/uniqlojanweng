package zl;

import android.content.Context;
import ar.a;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jj.jq;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.g3;

/* compiled from: ProductCatalogL3ListViewModel.kt */
/* loaded from: classes2.dex */
public final class y extends rj.a implements l3, w {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final i0 f39015p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final an.a0 f39016q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.a<g3> f39017r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f39018s;

    /* compiled from: ProductCatalogL3ListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements yq.j {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ x f39020b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f39021c;

        public a(x xVar, Context context) {
            this.f39020b = xVar;
            this.f39021c = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.j
        public final Object apply(Object obj) {
            x xVar;
            Object obj2;
            String str;
            String str2;
            Integer num;
            em.a y10;
            boolean z10;
            g3.a aVar;
            g3.a aVar2;
            boolean z11;
            Pair it = (Pair) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            A a10 = it.f21784a;
            Intrinsics.checkNotNullExpressionValue(a10, "<get-first>(...)");
            em.j jVar = (em.j) a10;
            y.this.getClass();
            ArrayList a11 = jVar.a(gk.c0.CATEGORY, null);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = a11.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                boolean z12 = true;
                xVar = this.f39020b;
                if (!hasNext) {
                    break;
                }
                Object next = it2.next();
                em.a aVar3 = (em.a) next;
                if (!aVar3.f13288e.contains(xVar.f38991a) || !aVar3.f13288e.contains(xVar.f38992b)) {
                    z12 = false;
                }
                if (z12) {
                    arrayList.add(next);
                }
            }
            em.a aVar4 = (em.a) zr.z.v(arrayList);
            if (aVar4 == null) {
                return new Pair(null, xVar.f38991a);
            }
            Pair x10 = y.x(jVar, aVar4);
            int intValue = ((Number) x10.f21784a).intValue();
            int intValue2 = ((Number) x10.f21785b).intValue();
            Iterator it3 = jVar.a(gk.c0.CLASS, Integer.valueOf(intValue)).iterator();
            while (true) {
                if (it3.hasNext()) {
                    obj2 = it3.next();
                    if (((em.a) obj2).f13284a == intValue2) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            em.a aVar5 = (em.a) obj2;
            if (aVar5 != null) {
                str = aVar5.f13285b;
            } else {
                str = null;
            }
            Context context = this.f39021c;
            if (context != null) {
                str2 = context.getString(R.string.text_app_search_tab_category_all, str);
            } else {
                str2 = null;
            }
            em.a aVar6 = new em.a(0, String.valueOf(str2), "", zr.b0.f39229a, aVar4.f13288e);
            ArrayList O = zr.z.O(arrayList);
            O.add(0, aVar6);
            List<em.a> M = zr.z.M(O);
            ArrayList arrayList2 = new ArrayList(zr.q.i(M));
            for (em.a aVar7 : M) {
                boolean a12 = Intrinsics.a(aVar7.f13286c, xVar.f38993c);
                List<String> list = aVar7.f13288e;
                if (a12) {
                    int i10 = aVar7.f13284a;
                    String str3 = aVar7.f13285b;
                    String str4 = xVar.f38997i;
                    String str5 = xVar.f38998p;
                    aVar2 = new g3.a(i10, str3, Integer.valueOf(intValue), Integer.valueOf(intValue2), Integer.valueOf(i10), null, null, list.get(0), list.get(1), aVar7.f13286c, xVar.f38994d, xVar.f38995e, xVar.f38996f, str4, str5, 96);
                } else {
                    List<String> list2 = list;
                    if (list2 != null && !list2.isEmpty()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    int i11 = aVar7.f13284a;
                    if (z10) {
                        aVar = new g3.a(i11, aVar7.f13285b, Integer.valueOf(intValue), Integer.valueOf(intValue2), Integer.valueOf(i11), null, null, "", "", aVar7.f13286c, null, null, null, null, null, 31840);
                    } else {
                        aVar = new g3.a(i11, aVar7.f13285b, Integer.valueOf(intValue), Integer.valueOf(intValue2), Integer.valueOf(i11), null, null, list.get(0), list.get(1), aVar7.f13286c, null, null, null, null, null, 31840);
                    }
                    aVar2 = aVar;
                }
                arrayList2.add(aVar2);
            }
            ArrayList a13 = jVar.a(gk.c0.CATEGORY, Integer.valueOf(intValue2));
            ArrayList arrayList3 = new ArrayList();
            for (T t7 : M) {
                if (Intrinsics.a(((em.a) t7).f13286c, xVar.f38993c)) {
                    arrayList3.add(t7);
                }
            }
            em.a aVar8 = (em.a) zr.z.v(arrayList3);
            if (aVar8 != null && (y10 = y.y(aVar8.f13285b, a13, false)) != null) {
                num = Integer.valueOf(y10.f13284a);
            } else {
                num = null;
            }
            return new Pair(new g3(str, arrayList2, num, 2), null);
        }
    }

    /* compiled from: ProductCatalogL3ListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f39022a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.c(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductCatalogL3ListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<Pair<? extends g3, ? extends String>, Unit> {
        public c() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends g3, ? extends String> pair) {
            Pair<? extends g3, ? extends String> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
            g3 g3Var = (g3) pair2.f21784a;
            String str = (String) pair2.f21785b;
            y yVar = y.this;
            if (g3Var != null) {
                yVar.f39017r.c(g3Var);
            } else if (str != null) {
                yVar.f39018s.c(str);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductCatalogL3ListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<Boolean, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ x f39025b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(x xVar) {
            super(1);
            this.f39025b = xVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            y yVar = y.this;
            hr.p s12 = yVar.f39015p.q1(true).l();
            Intrinsics.checkNotNullExpressionValue(s12, "firstOrError(...)");
            x xVar = this.f39025b;
            String str = xVar.f38991a;
            i0 i0Var = yVar.f39015p;
            hr.p s22 = i0Var.c2(str).l();
            Intrinsics.checkNotNullExpressionValue(s22, "firstOrError(...)");
            wq.p<List<fl.a>> s32 = i0Var.i3();
            Intrinsics.checkNotNullParameter(s12, "s1");
            Intrinsics.checkNotNullParameter(s22, "s2");
            Intrinsics.checkNotNullParameter(s32, "s3");
            a7.g gVar = a7.g.f359z;
            Objects.requireNonNull(s32, "source3 is null");
            wq.p n10 = wq.p.n(new a.b(gVar), s12, s22, s32);
            Intrinsics.checkNotNullExpressionValue(n10, "Single.zip(s1, s2, s3, F… -> Triple(t1, t2, t3) })");
            ir.n nVar = new ir.n(n10, new z(yVar, booleanValue, xVar));
            Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
            or.a.a(or.c.d(nVar, a0.f38522a, new b0(yVar)), yVar.f29715i);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(@NotNull i0 productListUseCase, @NotNull an.a0 featureFlagsConfiguration) {
        super(productListUseCase);
        Intrinsics.checkNotNullParameter(productListUseCase, "productListUseCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f39015p = productListUseCase;
        this.f39016q = featureFlagsConfiguration;
        tr.a<g3> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f39017r = D;
        this.f39018s = androidx.activity.b.l("create(...)");
    }

    public static Pair x(em.j jVar, em.a aVar) {
        ArrayList a10 = jVar.a(gk.c0.GENDER, null);
        ArrayList arrayList = new ArrayList(zr.q.i(a10));
        Iterator it = a10.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((em.a) it.next()).f13284a));
        }
        List<Integer> list = aVar.f13287d;
        if (arrayList.contains(list.get(0))) {
            return new Pair(list.get(0), list.get(1));
        }
        return new Pair(list.get(1), list.get(0));
    }

    public static em.a y(String str, ArrayList arrayList, boolean z10) {
        Object obj;
        boolean j10;
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                em.a aVar = (em.a) obj;
                if (z10) {
                    Intrinsics.d(aVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productsearch.businessmodel.GenderBusinessModel");
                    j10 = kotlin.text.n.j(((em.d) aVar).f13289f, str, true);
                } else {
                    j10 = kotlin.text.n.j(aVar.f13285b, str, true);
                }
                if (j10) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (em.a) obj;
    }

    @Override // zl.w
    @NotNull
    public final tr.b<String> a() {
        return this.f39018s;
    }

    @Override // zl.l3
    @NotNull
    public final tr.a<g3> i() {
        return this.f39017r;
    }

    @Override // zl.l3
    public final void j(g3 g3Var, z1 z1Var, x xVar, y8.c cVar, Context context) {
        cr.g d5;
        if (xVar != null) {
            boolean R0 = this.f39016q.R0();
            xq.a aVar = this.f29715i;
            i0 i0Var = this.f39015p;
            if (R0) {
                d5 = or.c.d(i0Var.q3(), or.c.f26909b, new d(xVar));
                or.a.a(d5, aVar);
                return;
            }
            hr.p s12 = i0Var.q1(true).l();
            Intrinsics.checkNotNullExpressionValue(s12, "firstOrError(...)");
            wq.p<List<fl.a>> s22 = i0Var.i3();
            Intrinsics.checkNotNullParameter(s12, "s1");
            Intrinsics.checkNotNullParameter(s22, "s2");
            wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
            Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
            ir.n nVar = new ir.n(m4, new a(xVar, context));
            Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
            or.a.a(or.c.d(nVar, b.f39022a, new c()), aVar);
            return;
        }
        throw new IllegalArgumentException("In ProductCatalogL3ListViewModel, catalogL3List must not be null");
    }
}
