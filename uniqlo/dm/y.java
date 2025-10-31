package dm;

import am.e;
import an.o1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;
import zl.c;
import zl.f3;
import zl.i0;
import zl.m1;
import zr.k0;

/* compiled from: SearchFilterViewModel.kt */
/* loaded from: classes2.dex */
public final class y extends rj.a {

    @NotNull
    public List<e.a> A;

    @NotNull
    public final tr.a<e.g> B;

    @NotNull
    public final tr.a<e.c> C;

    @NotNull
    public final tr.a<Map<e.a, h1.n>> D;

    @NotNull
    public final tr.a<Map<e.f, h1.n>> E;

    @NotNull
    public final tr.a<List<e.h>> F;

    @NotNull
    public final tr.a<List<e.h>> G;

    @NotNull
    public final tr.a<List<e.h>> H;

    @NotNull
    public final tr.a<Map<e.b, h1.n>> I;

    @NotNull
    public final tr.a<Map<e.d, h1.n>> J;

    @NotNull
    public final tr.b<o1> K;

    @NotNull
    public final tr.b<em.b> L;
    public em.b M;

    @NotNull
    public final WeakHashMap<em.c, w> N;
    public boolean O;
    public String P;
    public c.C0550c Q;
    public String R;
    public e.g S;
    public e.c T;

    @NotNull
    public final ArrayList U;

    @NotNull
    public final ArrayList V;

    @NotNull
    public final ArrayList W;

    @NotNull
    public final ArrayList X;

    @NotNull
    public final LinkedHashMap Y;

    @NotNull
    public final tr.b<Map<String, em.c>> Z;

    /* renamed from: a0, reason: collision with root package name */
    @NotNull
    public final h1.n f12107a0;

    /* renamed from: b0, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f12108b0;

    /* renamed from: c0, reason: collision with root package name */
    @NotNull
    public final h1.n f12109c0;

    /* renamed from: d0, reason: collision with root package name */
    @NotNull
    public final h1.q f12110d0;
    public m1 e0;

    /* renamed from: f0, reason: collision with root package name */
    public e.h f12111f0;
    public e.h g0;

    /* renamed from: h0, reason: collision with root package name */
    public e.h f12112h0;

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12113i0;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final i0 f12114p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final an.a0 f12115q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final f3 f12116r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<em.b> f12117s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12118t;

    @NotNull
    public final tr.b<em.b> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12119v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12120w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12121x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<em.b> f12122y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public List<e.a> f12123z;

    /* compiled from: SearchFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12124a;

        static {
            int[] iArr = new int[em.c.values().length];
            try {
                iArr[em.c.GENDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[em.c.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[em.c.SUBCATEGORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[em.c.SIZE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[em.c.COLOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[em.c.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[em.c.PRICE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f12124a = iArr;
            int[] iArr2 = new int[em.b.values().length];
            try {
                iArr2[em.b.SIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[em.b.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[em.b.PRICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[em.b.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* compiled from: SearchFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ em.b f12126b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(em.b bVar) {
            super(1);
            this.f12126b = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            y.this.L.c(this.f12126b);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ em.b f12128b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(em.b bVar) {
            super(1);
            this.f12128b = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            y yVar = y.this;
            em.b bVar = this.f12128b;
            yVar.M = bVar;
            yVar.f12117s.c(bVar);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            y.this.f12118t.c(o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<o1, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ em.b f12131b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(em.b bVar) {
            super(1);
            this.f12131b = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            y yVar = y.this;
            em.b bVar = yVar.M;
            em.b bVar2 = this.f12131b;
            if (bVar == bVar2) {
                yVar.M = null;
            }
            yVar.u.c(bVar2);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<o1, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            y.this.f12119v.c(o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(@NotNull i0 useCase, @NotNull an.a0 featureFlagsConfiguration, @NotNull f3 filterManager) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(filterManager, "filterManager");
        this.f12114p = useCase;
        this.f12115q = featureFlagsConfiguration;
        this.f12116r = filterManager;
        this.f12117s = androidx.activity.b.l("create(...)");
        this.f12118t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f12119v = androidx.activity.b.l("create(...)");
        this.f12120w = androidx.activity.b.l("create(...)");
        this.f12121x = androidx.activity.b.l("create(...)");
        this.f12122y = androidx.activity.b.l("create(...)");
        zr.b0 b0Var = zr.b0.f39229a;
        this.f12123z = b0Var;
        this.A = b0Var;
        tr.a<e.g> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.B = D;
        tr.a<e.c> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.C = D2;
        tr.a<Map<e.a, h1.n>> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.D = D3;
        tr.a<Map<e.f, h1.n>> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.E = D4;
        tr.a<List<e.h>> D5 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D5, "create(...)");
        this.F = D5;
        tr.a<List<e.h>> D6 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D6, "create(...)");
        this.G = D6;
        tr.a<List<e.h>> D7 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D7, "create(...)");
        this.H = D7;
        tr.a<Map<e.b, h1.n>> D8 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D8, "create(...)");
        this.I = D8;
        tr.a<Map<e.d, h1.n>> D9 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D9, "create(...)");
        this.J = D9;
        Intrinsics.checkNotNullExpressionValue(tr.a.D(), "create(...)");
        tr.b<o1> bVar = new tr.b<>();
        Intrinsics.checkNotNullExpressionValue(bVar, "create(...)");
        this.K = bVar;
        this.L = androidx.activity.b.l("create(...)");
        this.N = new WeakHashMap<>();
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new LinkedHashMap();
        this.Z = androidx.activity.b.l("create(...)");
        this.f12107a0 = new h1.n(false);
        this.f12108b0 = androidx.activity.b.l("create(...)");
        this.f12109c0 = new h1.n(false);
        this.f12110d0 = new h1.q(0);
        this.f12113i0 = androidx.activity.b.l("create(...)");
    }

    public static void C(y yVar, boolean z10, am.e eVar, Integer num, String str, c.C0550c c0550c, String str2, List list, m1 m1Var, Integer num2, int i10) {
        String str3;
        c.C0550c c0550c2;
        String str4;
        List list2;
        m1 m1Var2;
        Unit unit;
        int i11;
        Integer num3;
        Integer num4;
        Integer num5;
        if ((i10 & 8) != 0) {
            str3 = null;
        } else {
            str3 = str;
        }
        if ((i10 & 16) != 0) {
            c0550c2 = null;
        } else {
            c0550c2 = c0550c;
        }
        if ((i10 & 32) != 0) {
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i10 & 64) != 0) {
            list2 = null;
        } else {
            list2 = list;
        }
        if ((i10 & 128) != 0) {
            m1Var2 = null;
        } else {
            m1Var2 = m1Var;
        }
        yVar.P = str3;
        yVar.O = z10;
        yVar.Q = c0550c2;
        yVar.R = str4;
        yVar.e0 = m1Var2;
        if (eVar != null) {
            yVar.D(eVar, list2);
            unit = Unit.f21786a;
        } else {
            unit = null;
        }
        if (unit == null) {
            yVar.x();
        }
        if (num != null) {
            yVar.f12110d0.s(num.intValue());
        }
        if (z10) {
            e.h hVar = yVar.f12111f0;
            if (hVar != null) {
                i11 = hVar.f1256a;
                num3 = Integer.valueOf(i11);
            }
            num3 = null;
        } else {
            if (c0550c2 != null) {
                i11 = c0550c2.f38545a;
                num3 = Integer.valueOf(i11);
            }
            num3 = null;
        }
        if (z10) {
            e.h hVar2 = yVar.g0;
            if (hVar2 != null) {
                num4 = Integer.valueOf(hVar2.f1256a);
            }
            num4 = null;
        } else {
            if (c0550c2 != null) {
                num4 = c0550c2.f38546b;
            }
            num4 = null;
        }
        if (z10) {
            e.h hVar3 = yVar.f12112h0;
            if (hVar3 != null) {
                num5 = Integer.valueOf(hVar3.f1256a);
            }
            num5 = null;
        } else {
            if (c0550c2 != null) {
                num5 = c0550c2.f38547c;
            }
            num5 = null;
        }
        cr.k h = or.c.h(yVar.f12114p.O2(num3, num4, num5, num2, z10), null, null, new z(yVar, m1Var2, list2, eVar), 3);
        xq.a aVar = yVar.f29715i;
        or.a.a(h, aVar);
        or.a.a(or.c.h(a2.p.h(yVar.f12114p.j4(), "observeOn(...)"), null, null, new a0(yVar), 3), aVar);
        yVar.K();
    }

    public final void A(e.h hVar) {
        boolean z10;
        this.g0 = hVar;
        this.f12112h0 = null;
        WeakHashMap<em.c, w> weakHashMap = this.N;
        em.c cVar = em.c.SUBCATEGORY;
        w wVar = weakHashMap.get(cVar);
        if (wVar != null) {
            if (this.g0 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            wVar.t(cVar, z10);
        }
    }

    public final void B(e.h hVar) {
        boolean z10;
        this.f12111f0 = hVar;
        A(null);
        WeakHashMap<em.c, w> weakHashMap = this.N;
        em.c cVar = em.c.CATEGORY;
        w wVar = weakHashMap.get(cVar);
        if (wVar != null) {
            if (this.f12111f0 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            wVar.t(cVar, z10);
        }
    }

    public final void D(am.e eVar, List<e.a> list) {
        ArrayList arrayList;
        boolean z10;
        e.g gVar = eVar.f1233a;
        if (gVar == null) {
            gVar = new e.g.a();
        }
        this.B.c(gVar);
        e.c cVar = eVar.f1234b;
        if (cVar != null) {
            this.C.c(cVar);
        }
        List<e.a> list2 = eVar.f1236d;
        this.f12123z = list2;
        if (this.A.isEmpty() && list != null && (!list.isEmpty())) {
            this.A = list;
        } else if (this.f12123z.size() > this.A.size()) {
            this.A = this.f12123z;
        }
        List<e.a> list3 = list2;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list3) {
            if (hashSet.add(((e.a) obj).f1241a)) {
                arrayList2.add(obj);
            }
        }
        int a10 = k0.a(zr.q.i(arrayList2));
        int i10 = 16;
        if (a10 < 16) {
            a10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
        Iterator it = arrayList2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = this.V;
            boolean z11 = false;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            e.a aVar = (e.a) next;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (Intrinsics.a(((e.a) it2.next()).f1241a, aVar.f1241a)) {
                            z11 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            linkedHashMap.put(next, new h1.n(z11));
        }
        this.D.c(linkedHashMap);
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list3) {
            if (hashSet2.add(((e.a) obj2).f1241a)) {
                arrayList3.add(obj2);
            }
        }
        int a11 = k0.a(zr.q.i(arrayList3));
        if (a11 < 16) {
            a11 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(a11);
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            e.a aVar2 = (e.a) next2;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    if (Intrinsics.a(((e.a) it4.next()).f1241a, aVar2.f1241a)) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            linkedHashMap2.put(next2, new h1.n(z10));
        }
        List<e.f> list4 = eVar.f1235c;
        int a12 = k0.a(zr.q.i(list4));
        if (a12 < 16) {
            a12 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(a12);
        for (Object obj3 : list4) {
            linkedHashMap3.put(obj3, new h1.n(this.U.contains((e.f) obj3)));
        }
        this.E.c(linkedHashMap3);
        List<e.d> list5 = eVar.f1237e;
        int a13 = k0.a(zr.q.i(list5));
        if (a13 < 16) {
            a13 = 16;
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(a13);
        for (Object obj4 : list5) {
            linkedHashMap4.put(obj4, new h1.n(this.X.contains((e.d) obj4)));
        }
        this.J.c(linkedHashMap4);
        List<e.b> list6 = eVar.f1238f;
        int a14 = k0.a(zr.q.i(list6));
        if (a14 >= 16) {
            i10 = a14;
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(i10);
        for (Object obj5 : list6) {
            linkedHashMap5.put(obj5, new h1.n(this.W.contains((e.b) obj5)));
        }
        this.I.c(linkedHashMap5);
        this.F.c(eVar.f1239g);
        this.G.c(eVar.h);
        this.H.c(eVar.f1240i);
        this.K.c(o1.f1589a);
    }

    public final void E(@NotNull e.a element) {
        Object obj;
        Intrinsics.checkNotNullParameter(element, "color");
        ArrayList arrayList = this.V;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(element, "element");
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (Intrinsics.a(((e.a) obj).f1241a, element.f1241a)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        e.a aVar = (e.a) obj;
        if (aVar != null) {
            arrayList.remove(aVar);
        } else {
            arrayList.add(element);
        }
        this.f12122y.c(em.b.COLOR);
        K();
        x();
        this.f12120w.c(o1.f1589a);
    }

    public final void F(@NotNull e.b flag) {
        Intrinsics.checkNotNullParameter(flag, "flag");
        lj.i0.b(flag, this.W);
        this.f12122y.c(em.b.OTHER);
        K();
        x();
        this.f12120w.c(o1.f1589a);
    }

    public final void G(@NotNull e.c inventoryCondition) {
        Intrinsics.checkNotNullParameter(inventoryCondition, "inventoryCondition");
        this.T = inventoryCondition;
        this.f12122y.c(em.b.STORE);
        K();
        x();
        this.f12120w.c(o1.f1589a);
    }

    public final void H(@NotNull e.f size) {
        Intrinsics.checkNotNullParameter(size, "size");
        lj.i0.b(size, this.U);
        this.f12122y.c(em.b.SIZE);
        K();
        x();
        this.f12120w.c(o1.f1589a);
    }

    public final void I(Integer num, @NotNull List<e.a> allColors) {
        Integer num2;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        h1.o<Boolean> oVar;
        h1.o<Boolean> oVar2;
        h1.o<Boolean> oVar3;
        h1.o<Boolean> oVar4;
        Intrinsics.checkNotNullParameter(allColors, "allColors");
        f3 f3Var = this.f12116r;
        e.c cVar = this.T;
        am.e eVar = null;
        if (cVar != null) {
            num2 = Integer.valueOf(cVar.getCode());
        } else {
            num2 = null;
        }
        ArrayList arrayList = this.U;
        ArrayList arrayList2 = this.V;
        ArrayList arrayList3 = this.X;
        ArrayList arrayList4 = this.W;
        m1 m1Var = this.e0;
        if (m1Var != null) {
            eVar = m1Var.f38755d0;
        }
        am.e eVar2 = eVar;
        if (m1Var == null || (oVar4 = m1Var.P0) == null || (bool = oVar4.f15070b) == null) {
            bool = Boolean.FALSE;
        }
        boolean booleanValue = bool.booleanValue();
        m1 m1Var2 = this.e0;
        if (m1Var2 == null || (oVar3 = m1Var2.S0) == null || (bool2 = oVar3.f15070b) == null) {
            bool2 = Boolean.FALSE;
        }
        boolean booleanValue2 = bool2.booleanValue();
        m1 m1Var3 = this.e0;
        if (m1Var3 == null || (oVar2 = m1Var3.R0) == null || (bool3 = oVar2.f15070b) == null) {
            bool3 = Boolean.FALSE;
        }
        boolean booleanValue3 = bool3.booleanValue();
        m1 m1Var4 = this.e0;
        if (m1Var4 == null || (oVar = m1Var4.Q0) == null || (bool4 = oVar.f15070b) == null) {
            bool4 = Boolean.FALSE;
        }
        f3Var.a(num, num2, arrayList, arrayList2, arrayList3, arrayList4, allColors, eVar2, booleanValue, booleanValue2, booleanValue3, bool4.booleanValue());
    }

    public final void J() {
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i11;
        String str;
        int i12;
        String str2;
        int i13;
        String str3;
        int i14;
        tr.a<Map<e.f, h1.n>> aVar = this.E;
        Map<e.f, h1.n> F = aVar.F();
        int i15 = 0;
        if (F != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<e.f, h1.n> entry : F.entrySet()) {
                if (lj.g.b(entry.getValue())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            i10 = linkedHashMap.size() + 0;
        } else {
            i10 = 0;
        }
        tr.a<Map<e.a, h1.n>> aVar2 = this.D;
        Map<e.a, h1.n> F2 = aVar2.F();
        if (F2 != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<e.a, h1.n> entry2 : F2.entrySet()) {
                if (lj.g.b(entry2.getValue())) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            i10 += linkedHashMap2.size();
        }
        tr.a<Map<e.b, h1.n>> aVar3 = this.I;
        Map<e.b, h1.n> F3 = aVar3.F();
        if (F3 != null) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry<e.b, h1.n> entry3 : F3.entrySet()) {
                if (lj.g.b(entry3.getValue())) {
                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                }
            }
            i10 += linkedHashMap3.size();
        }
        Map<e.f, h1.n> F4 = aVar.F();
        if (F4 != null && F4.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 += this.U.size();
        }
        Map<e.a, h1.n> F5 = aVar2.F();
        if (F5 != null && F5.isEmpty()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            i10 += this.V.size();
        }
        Map<e.b, h1.n> F6 = aVar3.F();
        if (F6 != null && F6.isEmpty()) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            i10 += this.W.size();
        }
        ArrayList arrayList = this.X;
        if ((!arrayList.isEmpty()) && !s0.d(arrayList)) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        int i16 = i10 + i11;
        e.h hVar = this.f12111f0;
        String str4 = null;
        if (hVar != null) {
            str = hVar.f1257b;
        } else {
            str = null;
        }
        if (str != null) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        int i17 = i16 + i12;
        e.h hVar2 = this.g0;
        if (hVar2 != null) {
            str2 = hVar2.f1257b;
        } else {
            str2 = null;
        }
        if (str2 != null) {
            i13 = 1;
        } else {
            i13 = 0;
        }
        int i18 = i17 + i13;
        e.h hVar3 = this.f12112h0;
        if (hVar3 != null) {
            str3 = hVar3.f1257b;
        } else {
            str3 = null;
        }
        if (str3 != null) {
            i14 = 1;
        } else {
            i14 = 0;
        }
        int i19 = i18 + i14;
        e.g gVar = this.S;
        if (gVar != null) {
            str4 = gVar.f1255b;
        }
        if (str4 != null) {
            i15 = 1;
        }
        this.f12108b0.c(Integer.valueOf(i19 + i15));
    }

    public final void K() {
        h1.n nVar = this.f12107a0;
        boolean z10 = true;
        if (!(!this.U.isEmpty()) && !(!this.V.isEmpty()) && !(!this.W.isEmpty())) {
            ArrayList arrayList = this.X;
            if ((!(!arrayList.isEmpty()) || s0.d(arrayList)) && this.f12111f0 == null && this.g0 == null && this.f12112h0 == null) {
                z10 = false;
            }
        }
        nVar.s(z10);
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f29715i.d();
        super.r();
    }

    public final void x() {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i10;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        boolean z10;
        String str;
        String str2;
        Integer num6;
        boolean z11;
        boolean V = this.f12115q.V();
        ArrayList arrayList3 = this.V;
        boolean z12 = true;
        Integer num7 = null;
        if (V) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList3.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i12 = i11 + 1;
                if (i11 >= 0) {
                    e.a aVar = (e.a) next;
                    List<e.a> list = this.A;
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj : list) {
                        if (Intrinsics.a(((e.a) obj).f1241a, aVar.f1241a)) {
                            arrayList5.add(obj);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(zr.q.i(arrayList5));
                    Iterator it2 = arrayList5.iterator();
                    while (it2.hasNext()) {
                        e.a aVar2 = (e.a) it2.next();
                        if (aVar.f1244d.length() > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11 && !kotlin.text.r.q(aVar.f1244d, aVar.f1241a, false)) {
                            arrayList3.set(i11, aVar2);
                        }
                        arrayList6.add(aVar2.f1245e);
                    }
                    zr.u.l(arrayList6, arrayList4);
                    i11 = i12;
                } else {
                    zr.p.h();
                    throw null;
                }
            }
            ArrayList arrayList7 = new ArrayList(zr.q.i(arrayList3));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList7.add(((e.a) it3.next()).f1241a);
            }
            arrayList = arrayList4;
            arrayList2 = arrayList7;
        } else {
            ArrayList arrayList8 = new ArrayList(zr.q.i(arrayList3));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList8.add(((e.a) it4.next()).f1241a);
            }
            arrayList = arrayList8;
            arrayList2 = null;
        }
        ArrayList arrayList9 = this.U;
        ArrayList arrayList10 = new ArrayList();
        Iterator it5 = arrayList9.iterator();
        while (it5.hasNext()) {
            zr.u.l(((e.f) it5.next()).f1252a, arrayList10);
        }
        if (this.O) {
            e.h hVar = this.f12111f0;
            if (hVar != null) {
                i10 = hVar.f1256a;
                num = Integer.valueOf(i10);
            }
            num = null;
        } else {
            c.C0550c c0550c = this.Q;
            if (c0550c != null) {
                i10 = c0550c.f38545a;
                num = Integer.valueOf(i10);
            }
            num = null;
        }
        if (this.O) {
            e.h hVar2 = this.g0;
            if (hVar2 != null) {
                num2 = Integer.valueOf(hVar2.f1256a);
                num3 = num2;
            }
            num3 = null;
        } else {
            c.C0550c c0550c2 = this.Q;
            if (c0550c2 != null) {
                num2 = c0550c2.f38546b;
                num3 = num2;
            }
            num3 = null;
        }
        if (this.O) {
            e.h hVar3 = this.f12112h0;
            if (hVar3 != null) {
                num4 = Integer.valueOf(hVar3.f1256a);
                num5 = num4;
            }
            num5 = null;
        } else {
            c.C0550c c0550c3 = this.Q;
            if (c0550c3 != null) {
                num4 = c0550c3.f38547c;
                num5 = num4;
            }
            num5 = null;
        }
        ArrayList arrayList11 = this.W;
        ArrayList arrayList12 = new ArrayList(zr.q.i(arrayList11));
        Iterator it6 = arrayList11.iterator();
        while (it6.hasNext()) {
            arrayList12.add(((e.b) it6.next()).f1246a);
        }
        ArrayList arrayList13 = this.X;
        if (arrayList13.isEmpty()) {
            str2 = null;
        } else {
            if (((e.d) arrayList13.get(1)).f1249b == Float.MAX_VALUE) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (((e.d) arrayList13.get(0)).f1249b != 0.0f) {
                    z12 = false;
                }
                if (z12) {
                    str = null;
                } else {
                    str = ((e.d) arrayList13.get(0)).f1249b + "-";
                }
            } else {
                str = ((e.d) arrayList13.get(0)).f1249b + "-" + ((e.d) arrayList13.get(1)).f1249b;
            }
            str2 = str;
        }
        e.c cVar = this.T;
        if (cVar != null) {
            num6 = Integer.valueOf(cVar.getCode());
        } else {
            num6 = null;
        }
        i0 i0Var = this.f12114p;
        String str3 = this.R;
        String str4 = this.P;
        m1 m1Var = this.e0;
        if (m1Var != null) {
            num7 = m1Var.f38749a0;
        }
        i0Var.y4(str3, str4, arrayList, arrayList2, arrayList10, str2, arrayList12, num, num3, num5, num6, num7, this.O);
    }

    public final void y(@NotNull em.b sectionType, @NotNull w vm2) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        Intrinsics.checkNotNullParameter(vm2, "vm");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        List<em.c> filterTypes = sectionType.getFilterTypes();
        int a10 = k0.a(zr.q.i(filterTypes));
        if (a10 < 16) {
            a10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
        Iterator<T> it = filterTypes.iterator();
        while (true) {
            z10 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            linkedHashMap.put(next, new h1.n(true));
        }
        vm2.f12102r = linkedHashMap;
        if (sectionType == em.b.TAXONOMY) {
            em.c cVar = em.c.CATEGORY;
            if (this.f12111f0 != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            vm2.t(cVar, z11);
            em.c cVar2 = em.c.SUBCATEGORY;
            if (this.g0 == null) {
                z10 = false;
            }
            vm2.t(cVar2, z10);
        }
        Iterator<em.c> it2 = sectionType.getFilterTypes().iterator();
        while (it2.hasNext()) {
            this.N.put(it2.next(), vm2);
        }
        cr.k h = or.c.h(vm2.f12096d, null, null, new b(sectionType), 3);
        xq.a aVar = this.f29715i;
        or.a.a(h, aVar);
        or.a.a(or.c.h(vm2.f12097e, null, null, new c(sectionType), 3), aVar);
        or.a.a(or.c.h(vm2.f12098f, null, null, new d(), 3), aVar);
        or.a.a(or.c.h(vm2.f12099i, null, null, new e(sectionType), 3), aVar);
        or.a.a(or.c.h(vm2.f12100p, null, null, new f(), 3), aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(@NotNull em.c type, Integer num) {
        boolean z10;
        boolean z11;
        List<e.h> F;
        boolean z12;
        Intrinsics.checkNotNullParameter(type, "type");
        int i10 = a.f12124a[type.ordinal()];
        e.h hVar = null;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3 && (F = this.H.F()) != null) {
                    Iterator<T> it = F.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        int i11 = ((e.h) next).f1256a;
                        if (num != null && i11 == num.intValue()) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            hVar = next;
                            break;
                        }
                    }
                    hVar = hVar;
                }
            } else {
                List<e.h> F2 = this.G.F();
                if (F2 != null) {
                    Iterator<T> it2 = F2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        int i12 = ((e.h) next2).f1256a;
                        if (num != null && i12 == num.intValue()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            hVar = next2;
                            break;
                        }
                    }
                    hVar = hVar;
                }
            }
        } else {
            List<e.h> F3 = this.F.F();
            if (F3 != null) {
                Iterator<T> it3 = F3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next3 = it3.next();
                    int i13 = ((e.h) next3).f1256a;
                    if (num != null && i13 == num.intValue()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        hVar = next3;
                        break;
                    }
                }
                hVar = hVar;
            }
        }
        int i14 = a.f12124a[type.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                if (i14 == 3) {
                    this.f12112h0 = hVar;
                } else {
                    throw new RuntimeException();
                }
            } else {
                A(hVar);
            }
        } else {
            B(hVar);
        }
        this.f12122y.c(em.b.TAXONOMY);
        K();
        x();
        this.f12120w.c(o1.f1589a);
    }
}
