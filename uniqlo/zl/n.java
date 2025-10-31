package zl;

import am.e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeywordProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class n extends m1 {
    public a A1;

    /* renamed from: m1, reason: collision with root package name */
    @NotNull
    public final i0 f38811m1;

    /* renamed from: n1, reason: collision with root package name */
    @NotNull
    public final um.a f38812n1;

    /* renamed from: o1, reason: collision with root package name */
    @NotNull
    public final hj.b f38813o1;

    /* renamed from: p1, reason: collision with root package name */
    @NotNull
    public final wq.o f38814p1;

    /* renamed from: q1, reason: collision with root package name */
    @NotNull
    public final wq.o f38815q1;

    @NotNull
    public List<String> r1;

    /* renamed from: s1, reason: collision with root package name */
    public boolean f38816s1;

    @NotNull
    public String t1;

    /* renamed from: u1, reason: collision with root package name */
    public im.e f38817u1;

    /* renamed from: v1, reason: collision with root package name */
    @NotNull
    public String f38818v1;

    /* renamed from: w1, reason: collision with root package name */
    @NotNull
    public final h1.n f38819w1;

    /* renamed from: x1, reason: collision with root package name */
    @NotNull
    public final h1.n f38820x1;

    /* renamed from: y1, reason: collision with root package name */
    @NotNull
    public final tr.a<String> f38821y1;

    /* renamed from: z1, reason: collision with root package name */
    public String f38822z1;

    /* compiled from: KeywordProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f38823a;

        /* renamed from: b, reason: collision with root package name */
        public final String f38824b;

        /* renamed from: c, reason: collision with root package name */
        public final String f38825c;

        /* renamed from: d, reason: collision with root package name */
        public final String f38826d;

        /* renamed from: e, reason: collision with root package name */
        public final String f38827e;

        /* renamed from: f, reason: collision with root package name */
        public final Integer f38828f;

        /* renamed from: i, reason: collision with root package name */
        public final Integer f38829i;

        /* renamed from: p, reason: collision with root package name */
        public final Integer f38830p;

        /* renamed from: q, reason: collision with root package name */
        public final Integer f38831q;

        /* renamed from: r, reason: collision with root package name */
        public final Integer f38832r;

        public a(String query, String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, Integer num4, int i10) {
            str = (i10 & 2) != 0 ? null : str;
            str2 = (i10 & 4) != 0 ? null : str2;
            str3 = (i10 & 8) != 0 ? null : str3;
            str4 = (i10 & 16) != 0 ? null : str4;
            num = (i10 & 32) != 0 ? null : num;
            num2 = (i10 & 64) != 0 ? null : num2;
            num3 = (i10 & 128) != 0 ? null : num3;
            num4 = (i10 & 256) != 0 ? null : num4;
            Intrinsics.checkNotNullParameter(query, "query");
            this.f38823a = query;
            this.f38824b = str;
            this.f38825c = str2;
            this.f38826d = str3;
            this.f38827e = str4;
            this.f38828f = num;
            this.f38829i = num2;
            this.f38830p = num3;
            this.f38831q = num4;
            this.f38832r = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f38823a, aVar.f38823a) && Intrinsics.a(this.f38824b, aVar.f38824b) && Intrinsics.a(this.f38825c, aVar.f38825c) && Intrinsics.a(this.f38826d, aVar.f38826d) && Intrinsics.a(this.f38827e, aVar.f38827e) && Intrinsics.a(this.f38828f, aVar.f38828f) && Intrinsics.a(this.f38829i, aVar.f38829i) && Intrinsics.a(this.f38830p, aVar.f38830p) && Intrinsics.a(this.f38831q, aVar.f38831q) && Intrinsics.a(this.f38832r, aVar.f38832r)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int hashCode5;
            int hashCode6;
            int hashCode7;
            int hashCode8;
            int hashCode9 = this.f38823a.hashCode() * 31;
            int i10 = 0;
            String str = this.f38824b;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = (hashCode9 + hashCode) * 31;
            String str2 = this.f38825c;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.f38826d;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str4 = this.f38827e;
            if (str4 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str4.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            Integer num = this.f38828f;
            if (num == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = num.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            Integer num2 = this.f38829i;
            if (num2 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = num2.hashCode();
            }
            int i16 = (i15 + hashCode6) * 31;
            Integer num3 = this.f38830p;
            if (num3 == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = num3.hashCode();
            }
            int i17 = (i16 + hashCode7) * 31;
            Integer num4 = this.f38831q;
            if (num4 == null) {
                hashCode8 = 0;
            } else {
                hashCode8 = num4.hashCode();
            }
            int i18 = (i17 + hashCode8) * 31;
            Integer num5 = this.f38832r;
            if (num5 != null) {
                i10 = num5.hashCode();
            }
            return i18 + i10;
        }

        @NotNull
        public final String toString() {
            return "PresetAggregations(query=" + this.f38823a + ", priceRanges=" + this.f38824b + ", sizeCodes=" + this.f38825c + ", colorCodes=" + this.f38826d + ", flagCodes=" + this.f38827e + ", sort=" + this.f38828f + ", genderId=" + this.f38829i + ", classId=" + this.f38830p + ", categoryId=" + this.f38831q + ", inventoryCondition=" + this.f38832r + ")";
        }
    }

    /* compiled from: KeywordProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<am.f, Unit> {
        public b() {
            super(1);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v4 kotlin.Pair, still in use, count: 2, list:
              (r3v4 kotlin.Pair) from 0x017d: MOVE (r38v0 kotlin.Pair) = (r3v4 kotlin.Pair) (LINE:382)
              (r3v4 kotlin.Pair) from 0x0041: PHI (r3v5 kotlin.Pair) = (r3v4 kotlin.Pair), (r3v6 kotlin.Pair) binds: [B:8:0x0032, B:54:0x014e] A[DONT_GENERATE, DONT_INLINE]
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
            	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:80)
            	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:56)
            	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r40v0, types: [java.util.ArrayList] */
        @Override // kotlin.jvm.functions.Function1
        public final kotlin.Unit invoke(am.f r43) {
            /*
                Method dump skipped, instructions count: 407
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: zl.n.b.invoke(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull i0 productListUseCase, @NotNull um.a storeSelectionUseCase, @NotNull mk.c favoriteListUseCase, @NotNull f3 filterManager, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull hj.b appsFlyerManager, @NotNull hj.d certonaDataCollectionManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o computationScheduler) {
        super(productListUseCase, storeSelectionUseCase, favoriteListUseCase, filterManager, analyticsManager, firebaseAnalyticsManager, certonaDataCollectionManager, featureFlagsConfiguration, observeOnScheduler, computationScheduler);
        Intrinsics.checkNotNullParameter(productListUseCase, "productListUseCase");
        Intrinsics.checkNotNullParameter(storeSelectionUseCase, "storeSelectionUseCase");
        Intrinsics.checkNotNullParameter(favoriteListUseCase, "favoriteListUseCase");
        Intrinsics.checkNotNullParameter(filterManager, "filterManager");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        Intrinsics.checkNotNullParameter(certonaDataCollectionManager, "certonaDataCollectionManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(computationScheduler, "computationScheduler");
        this.f38811m1 = productListUseCase;
        this.f38812n1 = storeSelectionUseCase;
        this.f38813o1 = appsFlyerManager;
        this.f38814p1 = observeOnScheduler;
        this.f38815q1 = subscribeOnScheduler;
        this.r1 = zr.b0.f39229a;
        this.t1 = "";
        this.f38818v1 = "";
        this.f38819w1 = new h1.n(false);
        this.f38820x1 = new h1.n(false);
        tr.a<String> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f38821y1 = D;
    }

    @Override // zl.m1
    public final void P() {
        super.P();
        this.f38763i0 = null;
        this.f38761h0 = null;
        m1.x(this, true, false, null, null, false, 60);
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

    public final void Z(@NotNull im.e kind, @NotNull String query, boolean z10) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(query, "query");
        this.f38816s1 = z10;
        String obj = query.toString();
        this.t1 = obj;
        this.f38817u1 = kind;
        this.f38821y1.c(obj);
        if (!Intrinsics.a(this.t1, this.f38818v1)) {
            this.V.c(zr.b0.f39229a);
            this.f38763i0 = null;
            this.f38761h0 = null;
            this.f38818v1 = this.t1;
        }
    }

    public final void a0() {
        String str = this.f38822z1;
        if (str != null) {
            hr.k j10 = this.f38811m1.t3(str).r(this.f38814p1).x(this.f38815q1).j();
            Intrinsics.checkNotNullExpressionValue(j10, "distinctUntilChanged(...)");
            or.a.a(or.c.h(j10, null, null, new b(), 3), this.f29715i);
            return;
        }
        Intrinsics.k("key");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01de  */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // zl.m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(boolean z10, boolean z11, boolean z12, Integer num) {
        List<String> D;
        List list;
        boolean z13;
        ?? arrayList;
        List<String> list2;
        List<String> G;
        String F;
        a aVar;
        gk.w wVar;
        Integer num2;
        a aVar2;
        e.h hVar;
        Integer num3;
        Integer valueOf;
        a aVar3;
        e.h hVar2;
        Integer num4;
        Integer valueOf2;
        a aVar4;
        e.h hVar3;
        Integer num5;
        Integer valueOf3;
        a aVar5;
        Integer num6;
        Integer num7;
        Integer valueOf4;
        Integer num8;
        String str;
        String str2;
        String str3;
        String str4;
        List b9;
        String str5;
        a aVar6 = this.A1;
        if (aVar6 == null || (str5 = aVar6.f38827e) == null || (D = zr.o.b(str5)) == null) {
            D = D();
        }
        List<String> list3 = D;
        a aVar7 = this.A1;
        boolean z14 = false;
        if (aVar7 != null && (str4 = aVar7.f38826d) != null && (b9 = zr.o.b(str4)) != null) {
            list = b9;
        } else {
            List<String> A = A();
            if (A != null) {
                ArrayList arrayList2 = new ArrayList();
                for (String str6 : A) {
                    if (this.M != null && (!r7.isEmpty())) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        List<e.a> list4 = this.M;
                        if (list4 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : list4) {
                                if (Intrinsics.a(((e.a) obj).f1245e, str6)) {
                                    arrayList3.add(obj);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                e.a aVar8 = (e.a) it.next();
                                Iterable iterable = this.M;
                                if (iterable == null) {
                                    iterable = zr.b0.f39229a;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj2 : iterable) {
                                    if (Intrinsics.a(((e.a) obj2).f1241a, aVar8.f1241a)) {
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
                        List<e.a> list5 = this.L;
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj3 : list5) {
                            if (Intrinsics.a(((e.a) obj3).f1245e, str6)) {
                                arrayList6.add(obj3);
                            }
                        }
                        ArrayList arrayList7 = new ArrayList();
                        Iterator it3 = arrayList6.iterator();
                        while (it3.hasNext()) {
                            e.a aVar9 = (e.a) it3.next();
                            List<e.a> list6 = this.L;
                            ArrayList arrayList8 = new ArrayList();
                            for (Object obj4 : list6) {
                                if (Intrinsics.a(((e.a) obj4).f1241a, aVar9.f1241a)) {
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
        if (this.f38787w.V()) {
            list2 = B();
        } else {
            list2 = null;
        }
        a aVar10 = this.A1;
        if (aVar10 == null || (str3 = aVar10.f38825c) == null || (G = zr.o.b(str3)) == null) {
            G = G();
        }
        List<String> list7 = G;
        Regex regex = new Regex("\\d+-0");
        a aVar11 = this.A1;
        if (aVar11 != null && (str2 = aVar11.f38824b) != null) {
            if (regex.c(str2)) {
                str2 = kotlin.text.r.R(str2, "0");
            }
            if (str2 != null) {
                F = str2;
                aVar = this.A1;
                if (aVar != null || (num2 = aVar.f38828f) == null) {
                    wVar = (gk.w) lj.g.a(this.G0);
                    if (wVar == null) {
                        num2 = Integer.valueOf(wVar.getValue());
                    } else {
                        num2 = null;
                    }
                }
                aVar2 = this.A1;
                if (aVar2 != null || (valueOf = aVar2.f38829i) == null) {
                    hVar = this.E.f15070b;
                    if (hVar == null) {
                        valueOf = Integer.valueOf(hVar.f1256a);
                    } else {
                        num3 = null;
                        aVar3 = this.A1;
                        if (aVar3 != null || (valueOf2 = aVar3.f38830p) == null) {
                            hVar2 = this.F.f15070b;
                            if (hVar2 == null) {
                                valueOf2 = Integer.valueOf(hVar2.f1256a);
                            } else {
                                num4 = null;
                                aVar4 = this.A1;
                                if (aVar4 != null || (valueOf3 = aVar4.f38831q) == null) {
                                    hVar3 = this.G.f15070b;
                                    if (hVar3 == null) {
                                        valueOf3 = Integer.valueOf(hVar3.f1256a);
                                    } else {
                                        num5 = null;
                                        aVar5 = this.A1;
                                        if (aVar5 == null) {
                                            num6 = aVar5.f38832r;
                                        } else {
                                            num6 = null;
                                        }
                                        if (num6 == null) {
                                            if (aVar5 != null) {
                                                valueOf4 = aVar5.f38832r;
                                                num8 = valueOf4;
                                            }
                                            num8 = null;
                                        } else {
                                            h1.o<e.c> oVar = this.A;
                                            e.c cVar = oVar.f15070b;
                                            if (cVar != null) {
                                                num7 = Integer.valueOf(cVar.getCode());
                                            } else {
                                                num7 = null;
                                            }
                                            if (num7 != null) {
                                                e.c cVar2 = oVar.f15070b;
                                                if (cVar2 != null) {
                                                    valueOf4 = Integer.valueOf(cVar2.getCode());
                                                    num8 = valueOf4;
                                                }
                                                num8 = null;
                                            } else {
                                                if (this.f38812n1.P().f36720a.length() == 0) {
                                                    z14 = true;
                                                }
                                                if (!z14) {
                                                    valueOf4 = Integer.valueOf(e.c.STORE_AND_ONLINE.getCode());
                                                    num8 = valueOf4;
                                                }
                                                num8 = null;
                                            }
                                        }
                                        i0 i0Var = this.f38811m1;
                                        str = this.f38822z1;
                                        if (str == null) {
                                            i0Var.i2(str, num2, this.t1, null, Boolean.TRUE, list3, list, list2, list7, F, num3, num4, num5, num8, z10, z11, this.f38816s1);
                                            return;
                                        } else {
                                            Intrinsics.k("key");
                                            throw null;
                                        }
                                    }
                                }
                                num5 = valueOf3;
                                aVar5 = this.A1;
                                if (aVar5 == null) {
                                }
                                if (num6 == null) {
                                }
                                i0 i0Var2 = this.f38811m1;
                                str = this.f38822z1;
                                if (str == null) {
                                }
                            }
                        }
                        num4 = valueOf2;
                        aVar4 = this.A1;
                        if (aVar4 != null) {
                        }
                        hVar3 = this.G.f15070b;
                        if (hVar3 == null) {
                        }
                    }
                }
                num3 = valueOf;
                aVar3 = this.A1;
                if (aVar3 != null) {
                }
                hVar2 = this.F.f15070b;
                if (hVar2 == null) {
                }
            }
        }
        F = F();
        aVar = this.A1;
        if (aVar != null) {
        }
        wVar = (gk.w) lj.g.a(this.G0);
        if (wVar == null) {
        }
        aVar2 = this.A1;
        if (aVar2 != null) {
        }
        hVar = this.E.f15070b;
        if (hVar == null) {
        }
    }
}
