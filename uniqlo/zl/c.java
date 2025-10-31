package zl;

import am.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CategoryProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class c extends m1 {
    public String A1;
    public String B1;
    public String C1;
    public C0550c D1;

    @NotNull
    public final h1.o<Integer> E1;

    @NotNull
    public final h1.o<Integer> F1;

    @NotNull
    public final tr.b<y9.g> G1;

    @NotNull
    public final ArrayList H1;

    @NotNull
    public final xq.a I1;

    /* renamed from: m1, reason: collision with root package name */
    @NotNull
    public final i0 f38531m1;

    /* renamed from: n1, reason: collision with root package name */
    @NotNull
    public final um.a f38532n1;

    /* renamed from: o1, reason: collision with root package name */
    @NotNull
    public final wq.o f38533o1;

    /* renamed from: p1, reason: collision with root package name */
    @NotNull
    public final wq.o f38534p1;

    /* renamed from: q1, reason: collision with root package name */
    @NotNull
    public final tr.a<ek.q> f38535q1;

    @NotNull
    public final tr.a<Pair<List<ek.n>, Boolean>> r1;

    /* renamed from: s1, reason: collision with root package name */
    @NotNull
    public xq.a f38536s1;

    @NotNull
    public final ArrayList t1;

    /* renamed from: u1, reason: collision with root package name */
    public long f38537u1;

    /* renamed from: v1, reason: collision with root package name */
    public final long f38538v1;

    /* renamed from: w1, reason: collision with root package name */
    public boolean f38539w1;

    /* renamed from: x1, reason: collision with root package name */
    public boolean f38540x1;

    /* renamed from: y1, reason: collision with root package name */
    public ek.l f38541y1;

    /* renamed from: z1, reason: collision with root package name */
    @NotNull
    public b f38542z1;

    /* compiled from: CategoryProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final ek.n f38543a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f38544b;

        public a(ek.n item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.f38543a = item;
            this.f38544b = false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f38543a, aVar.f38543a) && this.f38544b == aVar.f38544b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f38544b) + (this.f38543a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "ContentArea(item=" + this.f38543a + ", isShown=" + this.f38544b + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CategoryProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b LIST_FOR_CATEGORY = new b("LIST_FOR_CATEGORY", 0);
        public static final b LIST_FOR_TARGETKEY = new b("LIST_FOR_TARGETKEY", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{LIST_FOR_CATEGORY, LIST_FOR_TARGETKEY};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private b(String str, int i10) {
        }

        @NotNull
        public static fs.a<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* compiled from: CategoryProductListViewModel.kt */
    /* renamed from: zl.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0550c {

        /* renamed from: a, reason: collision with root package name */
        public final int f38545a;

        /* renamed from: b, reason: collision with root package name */
        public final Integer f38546b;

        /* renamed from: c, reason: collision with root package name */
        public final Integer f38547c;

        public C0550c(int i10, Integer num, Integer num2) {
            this.f38545a = i10;
            this.f38546b = num;
            this.f38547c = num2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0550c)) {
                return false;
            }
            C0550c c0550c = (C0550c) obj;
            if (this.f38545a == c0550c.f38545a && Intrinsics.a(this.f38546b, c0550c.f38546b) && Intrinsics.a(this.f38547c, c0550c.f38547c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2 = Integer.hashCode(this.f38545a) * 31;
            int i10 = 0;
            Integer num = this.f38546b;
            if (num == null) {
                hashCode = 0;
            } else {
                hashCode = num.hashCode();
            }
            int i11 = (hashCode2 + hashCode) * 31;
            Integer num2 = this.f38547c;
            if (num2 != null) {
                i10 = num2.hashCode();
            }
            return i11 + i10;
        }

        @NotNull
        public final String toString() {
            return "TaxonomyPath(genderId=" + this.f38545a + ", classId=" + this.f38546b + ", categoryId=" + this.f38547c + ")";
        }
    }

    /* compiled from: CategoryProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38548a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.LIST_FOR_TARGETKEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.LIST_FOR_CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f38548a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull i0 productListUseCase, @NotNull um.a storeSelectionUseCase, @NotNull mk.c favoriteListUseCase, @NotNull f3 filterManager, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull hj.d certonaDataCollectionManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o computationScheduler) {
        super(productListUseCase, storeSelectionUseCase, favoriteListUseCase, filterManager, analyticsManager, firebaseAnalyticsManager, certonaDataCollectionManager, featureFlagsConfiguration, observeOnScheduler, computationScheduler);
        Intrinsics.checkNotNullParameter(productListUseCase, "productListUseCase");
        Intrinsics.checkNotNullParameter(storeSelectionUseCase, "storeSelectionUseCase");
        Intrinsics.checkNotNullParameter(favoriteListUseCase, "favoriteListUseCase");
        Intrinsics.checkNotNullParameter(filterManager, "filterManager");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(certonaDataCollectionManager, "certonaDataCollectionManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(computationScheduler, "computationScheduler");
        this.f38531m1 = productListUseCase;
        this.f38532n1 = storeSelectionUseCase;
        this.f38533o1 = observeOnScheduler;
        this.f38534p1 = subscribeOnScheduler;
        tr.a<ek.q> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f38535q1 = D;
        tr.a<Pair<List<ek.n>, Boolean>> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.r1 = D2;
        this.f38536s1 = new xq.a();
        this.t1 = new ArrayList();
        this.f38538v1 = 500L;
        this.f38542z1 = b.LIST_FOR_CATEGORY;
        this.E1 = new h1.o<>(0);
        this.F1 = new h1.o<>(0);
        this.G1 = androidx.activity.b.l("create(...)");
        this.H1 = new ArrayList();
        this.I1 = new xq.a();
    }

    @Override // zl.m1
    public final void P() {
        super.P();
        a0(false);
    }

    @Override // zl.m1
    public final void T(@NotNull g0 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        hj.j.t(this.u, "search_result", "click_product", item.f38617i, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    @Override // zl.m1
    public final void V(@NotNull gk.w sort) {
        int i10;
        Intrinsics.checkNotNullParameter(sort, "sort");
        hj.j jVar = this.u;
        String name = sort.name();
        e.c cVar = this.A.f15070b;
        if (cVar != null) {
            i10 = cVar.getCode();
        } else {
            i10 = 0;
        }
        hj.j.t(jVar, "search_result", "click_sort_order", name, Integer.valueOf(i10), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048560);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r1 == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z() {
        boolean z10;
        String str;
        boolean z11;
        h1.o<List<e.d>> oVar = this.D;
        List<e.d> list = oVar.f15070b;
        if (list != null && lj.s0.d(list)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            oVar.s(zr.b0.f39229a);
        }
        if (this.f38541y1 instanceof ek.q) {
            if (this.G0.f15070b != gk.w.RECOMMENDED) {
                ek.n0 n0Var = (ek.n0) lj.g.a(this.f38766j1);
                if (n0Var != null) {
                    str = n0Var.f13140f;
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            }
            if (lj.h.c(this.B.f15070b) && lj.h.c(this.C.f15070b) && lj.h.c(oVar.f15070b) && lj.h.c(this.H.f15070b)) {
                this.f38539w1 = true;
                ek.l lVar = this.f38541y1;
                Intrinsics.d(lVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.CmsERPlpBusinessModel");
                this.f38535q1.c((ek.q) lVar);
                return;
            }
        }
        this.f38539w1 = false;
        m1.x(this, true, false, null, this.f38770l1, false, 44);
    }

    public final void a0(boolean z10) {
        Unit unit;
        if (this.f38541y1 == null) {
            String str = this.C1;
            if (str != null) {
                this.f38539w1 = true;
                this.f38531m1.D2(str);
                if (z10) {
                    m1.x(this, true, false, null, this.f38770l1, true, 12);
                }
                unit = Unit.f21786a;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.f38539w1 = false;
                m1.x(this, true, false, null, this.f38770l1, false, 44);
                return;
            }
            return;
        }
        Z();
    }

    @NotNull
    public final C0550c b0() {
        C0550c c0550c = this.D1;
        if (c0550c != null) {
            return c0550c;
        }
        Intrinsics.k("taxonomyPath");
        throw null;
    }

    public final void c0(boolean z10) {
        Integer num;
        Integer num2;
        Integer num3;
        String str;
        Integer f10;
        if (this.f38539w1) {
            h1.n nVar = this.K0;
            if (!nVar.f15069b) {
                ArrayList arrayList = this.H1;
                boolean z11 = !arrayList.isEmpty();
                tr.a<Pair<List<ek.n>, Boolean>> aVar = this.r1;
                if (z11) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new ek.n(new ek.k1(ek.l1.SPACING_02), zr.b0.f39229a));
                    Iterator it = arrayList.iterator();
                    int i10 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i11 = i10 + 1;
                        if (i10 >= 0) {
                            ek.l1 l1Var = ek.l1.SPACING_02;
                            ek.k1 k1Var = new ek.k1(l1Var);
                            zr.b0 b0Var = zr.b0.f39229a;
                            arrayList2.add(new ek.n(k1Var, b0Var));
                            arrayList2.add((ek.n) next);
                            if (arrayList.size() - 1 != i10) {
                                arrayList2.add(new ek.n(new ek.k1(l1Var), b0Var));
                            }
                            i10 = i11;
                        } else {
                            zr.p.h();
                            throw null;
                        }
                    }
                    aVar.c(new Pair<>(arrayList2, Boolean.TRUE));
                    arrayList.clear();
                    return;
                }
                Iterator it2 = this.t1.iterator();
                while (it2.hasNext()) {
                    a aVar2 = (a) it2.next();
                    if (!aVar2.f38544b) {
                        ek.n nVar2 = aVar2.f38543a;
                        ek.o oVar = nVar2.f13133a;
                        if (oVar instanceof ek.b1) {
                            ek.b1 b1Var = (ek.b1) oVar;
                            if (!b1Var.f13021t && !nVar.f15069b) {
                                String str2 = b1Var.f13018q;
                                if (str2 != null) {
                                    num = kotlin.text.m.f(str2);
                                } else {
                                    num = null;
                                }
                                ek.b1 b1Var2 = (ek.b1) nVar2.f13133a;
                                if (!b1Var2.f13023w) {
                                    b1Var2.f13023w = true;
                                    ArrayList arrayList3 = new ArrayList();
                                    arrayList3.add(nVar2);
                                    List<ek.o> list = b1Var2.f13015f;
                                    if (list != null) {
                                        Iterator<T> it3 = list.iterator();
                                        while (it3.hasNext()) {
                                            arrayList3.add(new ek.n((ek.o) it3.next()));
                                        }
                                    }
                                    if (!arrayList3.isEmpty()) {
                                        aVar.c(new Pair<>(arrayList3, Boolean.TRUE));
                                    }
                                }
                                if (num != null) {
                                    if (!z10) {
                                        nVar.s(true);
                                        if (!b1Var2.u) {
                                            b1Var2.u = true;
                                            m1.x(this, true, false, num, this.f38770l1, false, 36);
                                            i0 i0Var = this.f38531m1;
                                            int i12 = b0().f38545a;
                                            Integer num4 = b0().f38546b;
                                            if (num4 != null) {
                                                int intValue = num4.intValue();
                                                if (this.f38539w1 && this.f38540x1) {
                                                    String str3 = b1Var2.f13018q;
                                                    if (str3 != null) {
                                                        num2 = kotlin.text.m.f(str3);
                                                    } else {
                                                        num3 = null;
                                                        if ((this.f38539w1 || !this.f38540x1) && (str = b1Var2.f13018q) != null) {
                                                            f10 = kotlin.text.m.f(str);
                                                        } else {
                                                            f10 = null;
                                                        }
                                                        hr.s0 x10 = i0Var.D1(i12, intValue, num3, f10, this.f38770l1).r(this.f38533o1).x(this.f38534p1);
                                                        Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
                                                        or.a.a(or.c.h(x10, null, null, new f(b1Var2, this, aVar2), 3), this.f38536s1);
                                                        return;
                                                    }
                                                } else {
                                                    num2 = b0().f38547c;
                                                }
                                                num3 = num2;
                                                if (this.f38539w1) {
                                                }
                                                f10 = kotlin.text.m.f(str);
                                                hr.s0 x102 = i0Var.D1(i12, intValue, num3, f10, this.f38770l1).r(this.f38533o1).x(this.f38534p1);
                                                Intrinsics.checkNotNullExpressionValue(x102, "subscribeOn(...)");
                                                or.a.a(or.c.h(x102, null, null, new f(b1Var2, this, aVar2), 3), this.f38536s1);
                                                return;
                                            }
                                            throw new IllegalStateException("Required value was null.".toString());
                                        }
                                        m1.x(this, false, true, num, this.f38770l1, false, 36);
                                        return;
                                    }
                                    return;
                                }
                                if (!b1Var2.u) {
                                    b1Var2.f13021t = true;
                                    b1Var2.u = true;
                                }
                            }
                        } else {
                            aVar.c(new Pair<>(zr.o.b(nVar2), Boolean.TRUE));
                            aVar2.f38544b = true;
                        }
                    }
                }
            }
        }
    }

    public final void d0(String str) {
        List<ek.n> list;
        boolean z10;
        this.H1.clear();
        ArrayList arrayList = this.t1;
        arrayList.clear();
        this.f38536s1.d();
        this.f38536s1 = new xq.a();
        this.J0.s(0);
        ArrayList arrayList2 = new ArrayList();
        ek.q F = this.f38535q1.F();
        if (F != null && (list = F.f13186e) != null) {
            for (ek.n nVar : list) {
                if (str != null && str.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    ek.o oVar = nVar.f13133a;
                    if (oVar instanceof ek.b1) {
                        ek.b1 b1Var = (ek.b1) oVar;
                        b1Var.f13021t = false;
                        b1Var.u = false;
                        b1Var.f13023w = false;
                        b1Var.f13024x = false;
                        b1Var.f13022v = false;
                    }
                    arrayList.add(new a(nVar));
                } else {
                    ek.o oVar2 = nVar.f13133a;
                    if (oVar2 instanceof ek.b1) {
                        if (Intrinsics.a(str, ((ek.b1) oVar2).f13018q)) {
                            ek.b1 b1Var2 = (ek.b1) nVar.f13133a;
                            b1Var2.f13021t = false;
                            b1Var2.u = false;
                            b1Var2.f13023w = false;
                            b1Var2.f13024x = false;
                            b1Var2.f13022v = false;
                            arrayList.add(new a(nVar));
                        }
                    } else {
                        arrayList2.add(new a(nVar));
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
    }

    public final void e0(@NotNull y8.c storeSelectionScenario) {
        Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
        Intrinsics.checkNotNullParameter(storeSelectionScenario, "<set-?>");
        this.f38758f0 = storeSelectionScenario;
        if (K()) {
            this.A.s(e.c.STORE_ONLY);
        }
        um.a aVar = this.f38532n1;
        String str = aVar.P().f36720a;
        String str2 = aVar.P().f36721b;
        if (str2 == null) {
            str2 = "";
        }
        this.Q.s(new e.g(str, str2));
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f38536s1.d();
        super.r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // zl.m1
    public final void y(boolean z10, boolean z11, boolean z12, Integer num) {
        List<String> list;
        boolean z13;
        ?? arrayList;
        Integer num2;
        Integer num3;
        int i10;
        Integer num4;
        Integer num5;
        Integer num6;
        boolean z14 = false;
        Integer num7 = null;
        if (lj.h.c(this.M) && lj.h.c(this.L)) {
            list = A();
        } else {
            List<String> A = A();
            if (A != null) {
                ArrayList arrayList2 = new ArrayList();
                for (String str : A) {
                    if (this.M != null && (!r7.isEmpty())) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        List<e.a> list2 = this.M;
                        if (list2 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : list2) {
                                if (Intrinsics.a(((e.a) obj).f1245e, str)) {
                                    arrayList3.add(obj);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                e.a aVar = (e.a) it.next();
                                Iterable iterable = this.M;
                                if (iterable == null) {
                                    iterable = zr.b0.f39229a;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj2 : iterable) {
                                    if (Intrinsics.a(((e.a) obj2).f1241a, aVar.f1241a)) {
                                        arrayList5.add(obj2);
                                    }
                                }
                                zr.u.l(arrayList5, arrayList4);
                            }
                            arrayList = new ArrayList(zr.q.i(arrayList4));
                            Iterator it2 = arrayList4.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((e.a) it2.next()).f1245e);
                            }
                        } else {
                            arrayList = 0;
                        }
                        if (arrayList == 0) {
                            arrayList = zr.b0.f39229a;
                        }
                    } else {
                        List<e.a> list3 = this.L;
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj3 : list3) {
                            if (Intrinsics.a(((e.a) obj3).f1245e, str)) {
                                arrayList6.add(obj3);
                            }
                        }
                        ArrayList arrayList7 = new ArrayList();
                        Iterator it3 = arrayList6.iterator();
                        while (it3.hasNext()) {
                            e.a aVar2 = (e.a) it3.next();
                            List<e.a> list4 = this.L;
                            ArrayList arrayList8 = new ArrayList();
                            for (Object obj4 : list4) {
                                if (Intrinsics.a(((e.a) obj4).f1241a, aVar2.f1241a)) {
                                    arrayList8.add(obj4);
                                }
                            }
                            zr.u.l(arrayList8, arrayList7);
                        }
                        arrayList = new ArrayList(zr.q.i(arrayList7));
                        Iterator it4 = arrayList7.iterator();
                        while (it4.hasNext()) {
                            arrayList.add(((e.a) it4.next()).f1245e);
                        }
                    }
                    zr.u.l((Iterable) arrayList, arrayList2);
                }
                list = arrayList2;
            } else {
                list = null;
            }
        }
        int i11 = d.f38548a[this.f38542z1.ordinal()];
        h1.o<gk.w> oVar = this.G0;
        if (i11 != 1) {
            if (i11 == 2) {
                i0 i0Var = this.f38531m1;
                gk.w wVar = (gk.w) lj.g.a(oVar);
                if (wVar != null) {
                    num3 = Integer.valueOf(wVar.getValue());
                } else {
                    num3 = null;
                }
                List<String> B = B();
                List<String> G = G();
                String F = F();
                int i12 = b0().f38545a;
                Integer num8 = b0().f38546b;
                if (num8 != null) {
                    int intValue = num8.intValue();
                    boolean z15 = this.f38539w1;
                    if (z15 && this.f38540x1 && num != null) {
                        num4 = num;
                    } else {
                        if (z15 && this.f38540x1 && num == null) {
                            i10 = 0;
                        } else {
                            i10 = b0().f38547c;
                        }
                        num4 = i10;
                    }
                    if (this.f38539w1 && this.f38540x1) {
                        num5 = null;
                    } else {
                        num5 = num;
                    }
                    List<String> D = D();
                    h1.o<e.c> oVar2 = this.A;
                    e.c cVar = oVar2.f15070b;
                    if (cVar != null) {
                        num6 = Integer.valueOf(cVar.getCode());
                    } else {
                        num6 = null;
                    }
                    if (num6 != null) {
                        e.c cVar2 = oVar2.f15070b;
                        if (cVar2 != null) {
                            num7 = Integer.valueOf(cVar2.getCode());
                        }
                    } else {
                        if (this.f38532n1.P().f36720a.length() == 0) {
                            z14 = true;
                        }
                        if (!z14) {
                            num7 = K() ? Integer.valueOf(e.c.STORE_ONLY.getCode()) : Integer.valueOf(e.c.STORE_AND_ONLINE.getCode());
                        }
                    }
                    i0Var.e2(num3, i12, intValue, num4, num5, D, list, B, G, F, num7, z10, z11, this.H0, this.f38770l1, z12);
                    return;
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            return;
        }
        i0 i0Var2 = this.f38531m1;
        gk.w wVar2 = (gk.w) lj.g.a(oVar);
        if (wVar2 != null) {
            num2 = Integer.valueOf(wVar2.getValue());
        } else {
            num2 = null;
        }
        String str2 = this.A1;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        List<String> D2 = D();
        List<String> B2 = B();
        List<String> G2 = G();
        String F2 = F();
        Integer valueOf = Integer.valueOf(b0().f38545a);
        if (K()) {
            num7 = Integer.valueOf(e.c.STORE_ONLY.getCode());
        }
        i0Var2.C3(num2, str3, D2, list, B2, G2, F2, valueOf, null, null, num7, z10, z11);
    }
}
