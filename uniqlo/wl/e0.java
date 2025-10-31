package wl;

import ar.a;
import com.fastretailing.data.collection.entity.BackInStock;
import com.fastretailing.data.review.entity.FeedbackType;
import gk.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import jj.jq;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.c1;
import r8.u2;
import wl.b0;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e0 extends gk.a implements b0 {

    @NotNull
    public final u2<xl.b1> A;

    @NotNull
    public final s7.a<sk.w, hl.h, bk.a, hl.a, hl.d> B;
    public String C;
    public String D;
    public String E;
    public List<String> F;
    public boolean G;

    @NotNull
    public final tr.a<xl.f0> H;

    @NotNull
    public final tr.a<Boolean> I;

    @NotNull
    public final tr.b<an.o1> J;

    @NotNull
    public final tr.b<an.o1> K;

    @NotNull
    public final tr.b<an.o1> L;

    @NotNull
    public final tr.b<an.o1> M;

    @NotNull
    public final tr.b<an.o1> N;
    public String O;

    @NotNull
    public final tr.b<o.a> P;

    @NotNull
    public final tr.a<Pair<List<xl.m1>, gk.l>> Q;

    @NotNull
    public final tr.a<Boolean> R;

    @NotNull
    public final tr.a<hm.e> S;

    @NotNull
    public final tr.a<Pair<String, Boolean>> T;

    @NotNull
    public final xq.a U;

    @NotNull
    public AtomicReference V;

    @NotNull
    public final tr.b<an.o1> W;

    @NotNull
    public final tr.b<an.o1> X;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> f34404g;

    @NotNull
    public final e8.a<uk.a, uk.d> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final p7.a<xl.b> f34405i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final z8.b<xl.b, mm.a, mm.e, mm.f> f34406j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final u8.a<hm.b, hm.c> f34407k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final q8.b f34408l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final c8.i<nk.e, nk.a> f34409m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final v8.a<am.f, jm.c, jm.b, qm.f> f34410n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final r8.c1<xl.z0, xl.a1, xl.o> f34411o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final a8.f f34412p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final h8.a f34413q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final hj.b f34414r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final k7.b f34415s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final q8.w f34416t;

    @NotNull
    public final s8.a<zm.a> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final an.a0 f34417v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final gk.t f34418w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final q8.a1 f34419x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final q8.a f34420y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final y7.a f34421z;

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34422a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f34423b;

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f34424c;

        static {
            int[] iArr = new int[gk.l.values().length];
            try {
                iArr[gk.l.RECOMMEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[gk.l.NEAREST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[gk.l.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34422a = iArr;
            int[] iArr2 = new int[gm.a.values().length];
            try {
                iArr2[gm.a.LIKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[gm.a.REPORT_ABUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f34423b = iArr2;
            int[] iArr3 = new int[fo.b2.values().length];
            try {
                iArr3[fo.b2.COLLECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[fo.b2.NEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f34424c = iArr3;
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T, R> implements yq.j {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f34426b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f34427c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f34428d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f34429e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f34430f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f34431i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f34432p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ String f34433q;

        /* renamed from: r, reason: collision with root package name */
        public final /* synthetic */ String f34434r;

        /* renamed from: s, reason: collision with root package name */
        public final /* synthetic */ String f34435s;

        /* renamed from: t, reason: collision with root package name */
        public final /* synthetic */ String f34436t;
        public final /* synthetic */ String u;

        public b(String str, String str2, String str3, int i10, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
            this.f34426b = str;
            this.f34427c = str2;
            this.f34428d = str3;
            this.f34429e = i10;
            this.f34430f = str4;
            this.f34431i = str5;
            this.f34432p = str6;
            this.f34433q = str7;
            this.f34434r = str8;
            this.f34435s = str9;
            this.f34436t = str10;
            this.u = str11;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            wq.b h02;
            String it = (String) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            if (kotlin.text.n.k(it)) {
                it = null;
            }
            h02 = e0.this.f34405i.h0(it, this.f34426b, this.f34427c, this.f34428d, this.f34429e, this.f34430f, this.f34431i, this.f34432p, this.f34433q, this.f34434r, this.f34435s, this.f34436t, this.u, true);
            return h02;
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            e0.this.D5();
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            o.a b9;
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            e0 e0Var = e0.this;
            e0Var.K.c(an.o1.f1589a);
            o.c cVar = o.c.UNDEFINED;
            b9 = gk.p.b(it, o.a.DEFAULT);
            if (b9 == o.a.ACCESS_RESTRICTION) {
                e0Var.C5(new gk.o(it, null, o.a.ACCESS_RESTRICTION_WITH_ADD_TO_BASKET, null, null, 26));
            } else {
                e0Var.C5(new gk.o(it, null, gk.p.b(it, o.a.BASKET), null, cVar, 10));
            }
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class e<T> implements yq.e {
        public e() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xl.b it = (xl.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            e0 e0Var = e0.this;
            xq.b m4 = e0Var.f34408l.g(it.f35806a).m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, e0Var.f14805f);
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.e {
        public f() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            e0.this.D5();
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class g<T> implements yq.e {
        public g() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            e0.this.E5();
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class h<T, R> implements yq.j {
        public h() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            zm.a it = (zm.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            e0 e0Var = e0.this;
            e0Var.H.c(new xl.f0(it.f39057i, it.f39059k, it.f39064p, it.f39071x, it.H, it.O, it.Q, it.U, it.f39058j));
            boolean z10 = it.I;
            tr.a<Boolean> aVar = e0Var.I;
            if (z10) {
                aVar.c(Boolean.TRUE);
            } else {
                aVar.c(Boolean.FALSE);
            }
            r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> aVar2 = e0Var.f34404g;
            boolean z11 = it.H;
            xq.a aVar3 = e0Var.f14805f;
            if (z11) {
                String str = e0Var.C;
                if (str != null) {
                    or.a.a(or.c.h(aVar2.o(str), null, null, new v0(e0Var), 3), aVar3);
                } else {
                    Intrinsics.k("productId");
                    throw null;
                }
            }
            String str2 = e0Var.C;
            if (str2 != null) {
                or.a.a(or.c.h(aVar2.h(str2), null, null, new u0(e0Var), 3), aVar3);
                String str3 = e0Var.C;
                if (str3 != null) {
                    return aVar2.F(str3, e0Var.D, e0Var.f34416t.e(), true);
                }
                Intrinsics.k("productId");
                throw null;
            }
            Intrinsics.k("productId");
            throw null;
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ wm.i f34444b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(wm.i iVar) {
            super(0);
            this.f34444b = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            e0.this.Y3(this.f34444b);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b0.a f34446b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(b0.a aVar) {
            super(0);
            this.f34446b = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            e0.this.G2(this.f34446b);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<jm.b, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f34448b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<String> f34449c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f34450d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, String str2, List list) {
            super(1);
            this.f34448b = str;
            this.f34449c = list;
            this.f34450d = str2;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [xq.b, java.util.concurrent.atomic.AtomicReference] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(jm.b bVar) {
            int i10;
            jm.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            boolean isEmpty = it.f20431b.isEmpty();
            String str = this.f34450d;
            e0 e0Var = e0.this;
            if (isEmpty) {
                e0Var.M.c(an.o1.f1589a);
                e0Var.O = null;
                e0Var.d4(this.f34448b, this.f34449c, str, gk.l.NEAREST);
            } else {
                e0Var.V.dispose();
                tr.a<Pair<List<xl.m1>, gk.l>> aVar = e0Var.Q;
                aVar.getClass();
                dr.s o10 = new fr.d(new hr.o(aVar), new q0(e0Var, str)).o(e0Var.f14800a);
                Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
                e0Var.V = (AtomicReference) e0Var.J5(o10);
                List<jm.a> list = it.f20431b;
                xl.f0 F = e0Var.H.F();
                if (F != null) {
                    i10 = F.f35868b;
                } else {
                    i10 = 0;
                }
                List<jm.a> I = zr.z.I(list, i10);
                ArrayList arrayList = new ArrayList(zr.q.i(I));
                for (jm.a aVar2 : I) {
                    arrayList.add(new xl.m1(aVar2.f20420a, aVar2.f20429k, null, null, aVar2.f20422c, gk.l.RECOMMEND, 112));
                }
                aVar.c(new Pair<>(arrayList, gk.l.RECOMMEND));
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<jm.c, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(jm.c cVar) {
            jm.c it = cVar;
            Intrinsics.checkNotNullParameter(it, "it");
            tr.a<Pair<List<xl.m1>, gk.l>> aVar = e0.this.Q;
            ArrayList arrayList = it.f20434c;
            ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                jm.d dVar = (jm.d) it2.next();
                arrayList2.add(new xl.m1(String.valueOf(dVar.f20435a), dVar.f20448o, null, null, dVar.h, dVar.f20444k, Boolean.valueOf(dVar.f20445l), dVar.f20438d, gk.l.NEAREST));
            }
            aVar.c(new Pair<>(arrayList2, gk.l.NEAREST));
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class m<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final m<T, R> f34452a = new m<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            uk.a it = (uk.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return new Pair(it, Boolean.TRUE);
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class n<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final n<T, R> f34453a = new n<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            nk.e it = (nk.e) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return it.a();
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class o<T1, T2, T3, T4, T5, R> implements yq.h {
        public o() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.h
        public final xl.y a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            o<T1, T2, T3, T4, T5, R> oVar;
            ArrayList arrayList;
            int i10;
            gk.r rVar;
            String str;
            boolean z10;
            xl.y product = (xl.y) obj;
            Pair inventoryPair = (Pair) obj2;
            hm.b review = (hm.b) obj3;
            List favorites = (List) obj4;
            nk.a favoriteL2Ids = (nk.a) obj5;
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(inventoryPair, "inventoryPair");
            Intrinsics.checkNotNullParameter(review, "review");
            Intrinsics.checkNotNullParameter(favorites, "favorites");
            Intrinsics.checkNotNullParameter(favoriteL2Ids, "favoriteL2Ids");
            uk.a aVar = (uk.a) inventoryPair.f21784a;
            boolean booleanValue = ((Boolean) inventoryPair.f21785b).booleanValue();
            List<xl.y0> list = product.f36184m;
            if (list != null) {
                arrayList = zr.z.O(list);
                oVar = this;
            } else {
                oVar = this;
                arrayList = null;
            }
            e0 e0Var = e0.this;
            if (arrayList != null) {
                int i11 = 0;
                for (Object obj6 : arrayList) {
                    int i12 = i11 + 1;
                    if (i11 >= 0) {
                        xl.y0 y0Var = (xl.y0) obj6;
                        boolean I5 = e0.I5(e0Var, favorites, favoriteL2Ids, y0Var.f36202c, y0Var.f36212n);
                        uk.b bVar = aVar.f32663a.get(y0Var.f36202c);
                        if (bVar != null) {
                            i10 = bVar.f32664a;
                        } else {
                            i10 = 0;
                        }
                        if (bVar == null || (rVar = bVar.f32665b) == null) {
                            rVar = gk.r.OUT_OF_STOCK;
                        }
                        gk.r rVar2 = rVar;
                        if (bVar != null) {
                            str = bVar.f32666c;
                        } else {
                            str = null;
                        }
                        if (bVar != null) {
                            z10 = bVar.f32667d;
                        } else {
                            z10 = false;
                        }
                        arrayList.set(i11, xl.y0.a(y0Var, i10, I5, z10, rVar2, str, 4037631));
                        i11 = i12;
                    } else {
                        zr.p.h();
                        throw null;
                    }
                }
            }
            xl.h1 h1Var = product.P;
            if (h1Var != null && favoriteL2Ids.f24460a != null) {
                xl.t1 t1Var = h1Var.f35907a;
                if (t1Var != null) {
                    t1Var.f36133n = e0.I5(e0Var, favorites, favoriteL2Ids, t1Var.f36122b, false);
                }
                List<xl.i1> list2 = h1Var.f35908b;
                if (list2 != null) {
                    for (xl.i1 i1Var : list2) {
                        i1Var.f35926p = e0.I5(e0Var, favorites, favoriteL2Ids, i1Var.f35915d, false);
                    }
                }
            }
            return xl.y.a(product, arrayList, review.f15992a, null, booleanValue, -134221825, 8127);
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class p<T> implements yq.e {
        public p() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            e0.this.D5();
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class q<T> implements yq.e {
        public q() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            o.a b9;
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b9 = gk.p.b(it, o.a.DEFAULT);
            e0.this.C5(new gk.o(it, null, b9, null, null, 26));
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class r extends ms.j implements Function1<Pair<? extends Pair<? extends List<? extends xl.m1>, ? extends gk.l>, ? extends Pair<? extends String, ? extends uk.d>>, Pair<? extends List<? extends xl.m1>, ? extends gk.l>> {

        /* renamed from: a, reason: collision with root package name */
        public static final r f34457a = new r();

        public r() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Pair<? extends List<? extends xl.m1>, ? extends gk.l> invoke(Pair<? extends Pair<? extends List<? extends xl.m1>, ? extends gk.l>, ? extends Pair<? extends String, ? extends uk.d>> pair) {
            xl.m1 m1Var;
            Pair<? extends Pair<? extends List<? extends xl.m1>, ? extends gk.l>, ? extends Pair<? extends String, ? extends uk.d>> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
            Pair pair3 = (Pair) pair2.f21784a;
            uk.d dVar = (uk.d) ((Pair) pair2.f21785b).f21785b;
            List<xl.m1> list = (List) pair3.f21784a;
            gk.l lVar = (gk.l) pair3.f21785b;
            ArrayList arrayList = new ArrayList();
            for (xl.m1 m1Var2 : list) {
                uk.c cVar = dVar.f32671a.get(m1Var2.f36002a);
                if (cVar != null) {
                    gk.x xVar = cVar.f32669b;
                    m1Var = xl.m1.a(m1Var2, null, xVar.getStockTextResId(), xVar.getStockImageResId(), cVar.f32669b, Boolean.valueOf(cVar.f32668a), 403);
                } else {
                    m1Var = null;
                }
                if (m1Var != null) {
                    arrayList.add(m1Var);
                }
            }
            return new Pair<>(arrayList, lVar);
        }
    }

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class s extends ms.j implements Function1<Pair<? extends List<? extends xl.m1>, ? extends gk.l>, Pair<? extends List<? extends xl.m1>, ? extends gk.l>> {

        /* renamed from: a, reason: collision with root package name */
        public static final s f34458a = new s();

        public s() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Pair<? extends List<? extends xl.m1>, ? extends gk.l> invoke(Pair<? extends List<? extends xl.m1>, ? extends gk.l> pair) {
            Pair<? extends List<? extends xl.m1>, ? extends gk.l> pair2 = pair;
            List list = (List) pair2.f21784a;
            gk.l lVar = (gk.l) pair2.f21785b;
            List<xl.m1> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            for (xl.m1 m1Var : list2) {
                gk.x xVar = m1Var.f36007f;
                if (xVar == null) {
                    if (lVar == gk.l.RECOMMEND) {
                        xVar = gk.x.TEMPORARY_DATA;
                    } else {
                        xVar = gk.x.NG_PRODUCT;
                    }
                }
                gk.x xVar2 = xVar;
                arrayList.add(xl.m1.a(m1Var, null, xVar2.getStockTextResId(), xVar2.getStockImageResId(), xVar2, null, 467));
            }
            return new Pair<>(arrayList, lVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull an.i1 networkStateObserver, @NotNull r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> productDataManager, @NotNull e8.a<uk.a, uk.d> inventoryDataManager, @NotNull p7.a<xl.b> basketDataManager, @NotNull z8.b<xl.b, mm.a, mm.e, mm.f> storeBasketDataManager, @NotNull u8.a<hm.b, hm.c> reviewDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull c8.i<nk.e, nk.a> favoritesDataManager, @NotNull v8.a<am.f, jm.c, jm.b, qm.f> searchDataManager, @NotNull r8.c1<xl.z0, xl.a1, xl.o> stylesDataManager, @NotNull a8.f devicesDataManager, @NotNull h8.a locationDataManager, @NotNull hj.b appsFlyerManager, @NotNull k7.b endpoint, @NotNull q8.w commonPreferencesDataManager, @NotNull s8.a<zm.a> remoteConfigDataManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull gk.t resourceProvider, @NotNull q8.a1 regionPreferences, @NotNull q8.a accountPreferences, @NotNull y7.a cookieDataManager, @NotNull u2<xl.b1> stylesDataManagers, @NotNull s7.a<sk.w, hl.h, bk.a, hl.a, hl.d> cmsDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(inventoryDataManager, "inventoryDataManager");
        Intrinsics.checkNotNullParameter(basketDataManager, "basketDataManager");
        Intrinsics.checkNotNullParameter(storeBasketDataManager, "storeBasketDataManager");
        Intrinsics.checkNotNullParameter(reviewDataManager, "reviewDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(favoritesDataManager, "favoritesDataManager");
        Intrinsics.checkNotNullParameter(searchDataManager, "searchDataManager");
        Intrinsics.checkNotNullParameter(stylesDataManager, "stylesDataManager");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(locationDataManager, "locationDataManager");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(regionPreferences, "regionPreferences");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
        Intrinsics.checkNotNullParameter(stylesDataManagers, "stylesDataManagers");
        Intrinsics.checkNotNullParameter(cmsDataManager, "cmsDataManager");
        this.f34404g = productDataManager;
        this.h = inventoryDataManager;
        this.f34405i = basketDataManager;
        this.f34406j = storeBasketDataManager;
        this.f34407k = reviewDataManager;
        this.f34408l = accountPreferencesDataManager;
        this.f34409m = favoritesDataManager;
        this.f34410n = searchDataManager;
        this.f34411o = stylesDataManager;
        this.f34412p = devicesDataManager;
        this.f34413q = locationDataManager;
        this.f34414r = appsFlyerManager;
        this.f34415s = endpoint;
        this.f34416t = commonPreferencesDataManager;
        this.u = remoteConfigDataManager;
        this.f34417v = featureFlagsConfiguration;
        this.f34418w = resourceProvider;
        this.f34419x = regionPreferences;
        this.f34420y = accountPreferences;
        this.f34421z = cookieDataManager;
        this.A = stylesDataManagers;
        this.B = cmsDataManager;
        tr.a<xl.f0> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.H = D;
        tr.a<Boolean> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.I = D2;
        this.J = androidx.activity.b.l("create(...)");
        this.K = androidx.activity.b.l("create(...)");
        this.L = androidx.activity.b.l("create(...)");
        this.M = androidx.activity.b.l("create(...)");
        this.N = androidx.activity.b.l("create(...)");
        this.P = androidx.activity.b.l("create(...)");
        tr.a<Pair<List<xl.m1>, gk.l>> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.Q = D3;
        tr.a<Boolean> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.R = D4;
        tr.a<hm.e> D5 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D5, "create(...)");
        this.S = D5;
        tr.a<Pair<String, Boolean>> D6 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D6, "create(...)");
        this.T = D6;
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        this.U = new xq.a();
        xq.d empty = xq.b.empty();
        Intrinsics.checkNotNullExpressionValue(empty, "empty(...)");
        this.V = empty;
        this.W = androidx.activity.b.l("create(...)");
        this.X = androidx.activity.b.l("create(...)");
    }

    public static final boolean I5(e0 e0Var, List list, nk.a aVar, String str, boolean z10) {
        Object obj;
        boolean z11;
        boolean z12;
        e0Var.getClass();
        if (aVar.f24460a != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    nk.c cVar = (nk.c) obj;
                    if (Intrinsics.a(str, cVar.f24489e) && !cVar.B) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            nk.c cVar2 = (nk.c) obj;
            if (cVar2 != null) {
                z11 = cVar2.f24508z;
            } else {
                z11 = false;
            }
            boolean p10 = zr.z.p(aVar.f24460a, str);
            if (z11 || p10) {
                return true;
            }
            return false;
        }
        return z10;
    }

    @Override // wl.b0
    @NotNull
    public final wq.j<xl.b> C() {
        hr.a0 g0 = this.f34405i.g0();
        e eVar = new e();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        g0.getClass();
        hr.l lVar = new hr.l(g0, eVar, iVar, hVar);
        Intrinsics.checkNotNullExpressionValue(lVar, "doOnNext(...)");
        return lVar;
    }

    @Override // wl.b0
    @NotNull
    public final hr.f0 D(String str) {
        tr.d source1 = this.f34404g.a(str);
        c8.i<nk.e, nk.a> iVar = this.f34409m;
        wq.j<nk.a> source2 = iVar.e0();
        hr.f0 source3 = new hr.f0(iVar.f0().t(new nk.e(0, 0, zr.b0.f39229a)).j(), b1.f34386a);
        Intrinsics.checkNotNullExpressionValue(source3, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        yq.j jVar = c1.f34391a;
        e10.getClass();
        hr.f0 f0Var = new hr.f0(e10, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // wl.b0
    public final void D0() {
        gk.a.G5(this, this.f34416t.D0(), null, 3);
    }

    @Override // wl.b0
    @NotNull
    public final hr.f0 D4() {
        hr.f0 f0Var = new hr.f0(this.f34410n.u0().x(this.f14800a).r(this.f14801b), e1.f34459a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // wl.b0
    @NotNull
    public final wq.b F(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, String str5, String str6, String str7) {
        a0.a.t(str, "productId", str2, "productName", str3, "l1id", str4, "colorCode");
        dr.p l10 = this.f34409m.c0(str3, str4, str5, str6, str7, Boolean.FALSE).f(new mk.d(this, str, str2, 2)).k(this.f14801b).o(this.f14800a).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        return l10;
    }

    @Override // wl.b0
    @NotNull
    public final wq.b G(@NotNull String l1id, @NotNull String colorCode, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(l1id, "l1id");
        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
        dr.p l10 = this.f34409m.g0(l1id, colorCode, str, str2, str3).k(this.f14801b).o(this.f14800a).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        return l10;
    }

    @Override // wl.b0
    public final void G2(@NotNull final b0.a recommendationRequest) {
        Intrinsics.checkNotNullParameter(recommendationRequest, "recommendationRequest");
        dr.c cVar = new dr.c(new yq.l() { // from class: wl.d0
            @Override // yq.l
            public final Object get() {
                e0 this$0 = e0.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                b0.a req = recommendationRequest;
                Intrinsics.checkNotNullParameter(req, "$req");
                ir.k s12 = this$0.f34412p.u();
                ir.k s22 = this$0.f34408l.e();
                Intrinsics.checkNotNullParameter(s12, "s1");
                Intrinsics.checkNotNullParameter(s22, "s2");
                wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
                Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
                return new ir.i(m4, new n0(this$0, req)).g(o0.f34754a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        F5(cVar, o.c.RETRY, new j(recommendationRequest));
    }

    @Override // wl.b0
    @NotNull
    public final hr.f0 H1() {
        wq.j<yr.l<String, FeedbackType, hm.c>> b9 = this.f34407k.b();
        yq.j jVar = f1.f34464a;
        b9.getClass();
        hr.f0 f0Var = new hr.f0(b9, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    public final xq.b J5(dr.s sVar) {
        w0 w0Var = new w0(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = sVar.h(w0Var, iVar, hVar, hVar).g(new x0(this)).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        return or.c.j(l10, null, new y0(this), 1);
    }

    @Override // wl.b0
    @NotNull
    public final hr.f0 K4() {
        hr.f0 f0Var = new hr.f0(this.f34410n.v0().x(this.f14800a).r(this.f14801b), g1.f34490a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    public final hr.f0 K5(fo.b2 b2Var) {
        String concat;
        int i10 = a.f34424c[b2Var.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                String str = this.C;
                if (str != null) {
                    concat = "key_next_model_product-".concat(str);
                } else {
                    Intrinsics.k("productId");
                    throw null;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            String str2 = this.C;
            if (str2 != null) {
                concat = "key_collection_model_product-".concat(str2);
            } else {
                Intrinsics.k("productId");
                throw null;
            }
        }
        hr.f0 source1 = this.f34410n.B0(concat);
        c8.i<nk.e, nk.a> iVar = this.f34409m;
        wq.j<nk.a> source2 = iVar.e0();
        hr.f0 source3 = new hr.f0(iVar.f0().t(new nk.e(0, 0, zr.b0.f39229a)).j(), z0.f34802a);
        Intrinsics.checkNotNullExpressionValue(source3, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j B = wq.j.B(source1, source2, source3, aj.t.f1126t);
        Intrinsics.checkNotNullExpressionValue(B, "Observable.zip(source1, … -> Triple(t1, t2, t3) })");
        yq.j jVar = a1.f34375a;
        B.getClass();
        hr.f0 f0Var = new hr.f0(B, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // wl.b0
    @NotNull
    public final hr.f0 L3() {
        String str = this.C;
        if (str != null) {
            hr.f0 b9 = this.A.b(str);
            d1 d1Var = new d1(this);
            b9.getClass();
            hr.f0 f0Var = new hr.f0(b9, d1Var);
            Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
            return f0Var;
        }
        Intrinsics.k("productId");
        throw null;
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 M1() {
        tr.b<an.o1> bVar = this.K;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // wl.b0
    public final void O() {
        gk.a.G5(this, this.f34416t.O(), null, 3);
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 P4() {
        tr.b<an.o1> bVar = this.M;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // wl.b0
    @NotNull
    public final wq.j<Boolean> Q() {
        return this.f34416t.Q();
    }

    @Override // wl.b0
    public final void T2(@NotNull String currency, @NotNull String productName, @NotNull String productId, float f10, @NotNull String l2Id, int i10, String str, String str2, String str3, String str4, @NotNull String communicationCode, String str5, String str6, String str7, @NotNull String itemName) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        ir.k f11 = this.f34408l.f();
        b bVar = new b(productId, l2Id, communicationCode, i10, str, str2, str3, str4, str5, str6, str7, itemName);
        f11.getClass();
        dr.s o10 = new ir.i(f11, bVar).f(new yj.d(this, currency, i10, productName, productId, f10, 1)).k(this.f14801b).o(this.f14800a);
        c cVar = new c();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = o10.h(cVar, iVar, hVar, hVar).g(new d()).l();
        cr.f fVar = new cr.f(new s7.c(this, 9));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 T3() {
        tr.a<hm.e> aVar = this.S;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 U() {
        tr.a<Pair<String, Boolean>> aVar = this.T;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // wl.b0
    public final void V1(String str, List<String> list) {
        boolean z10;
        String str2;
        wq.b d5;
        this.E = str;
        this.F = list;
        an.a0 a0Var = this.f34417v;
        if (a0Var.x() == an.l.V1 && a0Var.d0() && this.G) {
            String str3 = this.E;
            if (str3 != null && !kotlin.text.n.k(str3)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                this.G = false;
                String str4 = this.C;
                if (str4 != null) {
                    String str5 = this.E;
                    List<String> list2 = this.F;
                    if (list2 != null) {
                        str2 = zr.z.z(list2, ",", null, null, null, 62);
                    } else {
                        str2 = null;
                    }
                    d5 = this.A.d(str4, str5, 20, str2, true);
                    dr.p l10 = d5.l();
                    Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
                    gk.a.G5(this, l10, null, 3);
                    return;
                }
                Intrinsics.k("productId");
                throw null;
            }
        }
    }

    @Override // wl.b0
    @NotNull
    public final wq.j<xl.a1> V4() {
        String str = this.C;
        if (str != null) {
            return this.f34411o.e(str);
        }
        Intrinsics.k("productId");
        throw null;
    }

    @Override // wl.b0
    public final void X1(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.f34420y.L(productId);
    }

    @Override // wl.b0
    public final void Y0(y8.a aVar) {
        String str = this.D;
        if (str == null) {
            return;
        }
        String str2 = this.C;
        String str3 = null;
        if (str2 != null) {
            if (aVar != null) {
                str3 = aVar.f36720a;
            }
            dr.s o10 = this.h.d(str2, str, str3).o(this.f14800a);
            Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
            J5(o10);
            return;
        }
        Intrinsics.k("productId");
        throw null;
    }

    @Override // wl.b0
    public final void Y3(@NotNull wm.i styleHintFilter) {
        Intrinsics.checkNotNullParameter(styleHintFilter, "styleHintFilter");
        ir.n x10 = this.u.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        dr.q f10 = new ir.i(new ir.r(x10, null, aVar).g(this.f14800a), new h()).f(new o7.c(6, this, styleHintFilter));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        F5(f10, o.c.RETRY, new i(styleHintFilter));
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 Y4() {
        tr.b<o.a> bVar = this.P;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // wl.b0
    @NotNull
    public final wq.j<Boolean> Z0() {
        return this.f34416t.P();
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 a2() {
        tr.a<Boolean> aVar = this.R;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // wl.b0
    @NotNull
    public final wq.j<Pair<List<xl.m1>, gk.l>> b4() {
        hr.a0 source2 = this.h.a();
        tr.a<Pair<List<xl.m1>, gk.l>> source1 = this.Q;
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
        r mapper = r.f34457a;
        Intrinsics.checkNotNullParameter(f10, "<this>");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        wq.j m4 = f10.m(new lj.j0(mapper));
        Intrinsics.checkNotNullExpressionValue(m4, "flatMap(...)");
        s mapper2 = s.f34458a;
        Intrinsics.checkNotNullParameter(source1, "<this>");
        Intrinsics.checkNotNullParameter(mapper2, "mapper");
        wq.j<R> m7 = source1.m(new lj.j0(mapper2));
        Intrinsics.checkNotNullExpressionValue(m7, "flatMap(...)");
        wq.j<Pair<List<xl.m1>, gk.l>> q10 = wq.j.q(m4, m7);
        Intrinsics.checkNotNullExpressionValue(q10, "merge(...)");
        return q10;
    }

    @Override // wl.b0
    public final void c0() {
        dr.s o10 = this.B.c0().k(this.f14801b).o(this.f14800a);
        f fVar = new f();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = o10.h(fVar, iVar, hVar, hVar).g(new g()).l();
        cr.f fVar2 = new cr.f(new o7.b(this, 12));
        l10.b(fVar2);
        Intrinsics.checkNotNullExpressionValue(fVar2, "subscribe(...)");
        or.a.a(fVar2, this.f14805f);
    }

    @Override // wl.b0
    @NotNull
    public final String d() {
        String d5 = this.f34420y.d();
        if (d5 == null) {
            return "";
        }
        return d5;
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 d0() {
        tr.b<an.o1> bVar = this.L;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [xq.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // wl.b0
    public final void d4(String str, @NotNull List<String> skuFilters, String str2, @NotNull gk.l storeType) {
        Intrinsics.checkNotNullParameter(skuFilters, "skuFilters");
        Intrinsics.checkNotNullParameter(storeType, "storeType");
        if (str != null && Intrinsics.a(str, this.O)) {
            return;
        }
        this.O = str;
        tr.a<Pair<List<xl.m1>, gk.l>> aVar = this.Q;
        Pair<List<xl.m1>, gk.l> F = aVar.F();
        wq.o oVar = this.f14800a;
        if (F == null) {
            int i10 = a.f34422a[storeType.ordinal()];
            v8.a<am.f, jm.c, jm.b, qm.f> aVar2 = this.f34410n;
            xq.a aVar3 = this.f14805f;
            if (i10 != 1) {
                if (i10 == 2) {
                    or.a.a(or.c.h(aVar2.t0(str), null, null, new l(), 3), this.U);
                    wq.j<Pair<Double, Double>> a10 = this.f34413q.a();
                    hr.f0 f0Var = new hr.f0(wq.j.z(5L, TimeUnit.SECONDS), i0.f34521a);
                    a10.getClass();
                    dr.s o10 = new fr.d(new hr.o(new hr.j0(new hr.l(new hr.b(new wq.m[]{a10, f0Var}), ar.a.f6229d, new j0(this), ar.a.f6228c), k0.f34727a)), new l0(this, str, str2)).o(oVar);
                    Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
                    or.a.a(J5(o10), aVar3);
                    return;
                }
                return;
            }
            if (str == null) {
                return;
            }
            or.a.a(or.c.h(aVar2.H0(str), null, null, new k(str, str2, skuFilters), 3), aVar3);
            dr.s o11 = aVar2.I0(5, str, null, true).o(oVar);
            Intrinsics.checkNotNullExpressionValue(o11, "subscribeOn(...)");
            gk.a.G5(this, o11, null, 3);
            return;
        }
        if (str == null) {
            return;
        }
        this.V.dispose();
        dr.s o12 = new fr.d(new hr.o(aVar), new s0(this, str, str2, skuFilters)).o(oVar);
        Intrinsics.checkNotNullExpressionValue(o12, "subscribeOn(...)");
        this.V = (AtomicReference) J5(o12);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [xq.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // gk.a, gk.d0
    public final void dispose() {
        super.dispose();
        this.U.d();
        this.V.dispose();
    }

    @Override // wl.b0
    public final void e0(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        dr.q f10 = this.f34405i.e0(productId).f(new c8.q(this, 9));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        gk.a.G5(this, f10, null, 3);
    }

    @Override // wl.b0
    @NotNull
    public final wq.b f(@NotNull String url, @NotNull String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.f34421z.f(url, value);
    }

    @Override // wl.b0
    @NotNull
    public final wq.j<String> h() {
        return this.f34416t.h();
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 h1() {
        tr.b<an.o1> bVar = this.W;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 h2() {
        tr.a<xl.f0> aVar = this.H;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // wl.b0
    @NotNull
    public final wq.j<Boolean> i0() {
        return this.f34416t.i0();
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 i1() {
        tr.b<an.o1> bVar = this.X;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // wl.b0
    public final void k(boolean z10) {
        gk.a.G5(this, this.f34416t.k(z10), null, 3);
    }

    @Override // wl.b0
    public final void k5(@NotNull wm.i filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        r8.c1<xl.z0, xl.a1, xl.o> c1Var = this.f34411o;
        String str = this.C;
        if (str != null) {
            String a10 = vm.k.a(filter.f34821a);
            wm.h hVar = filter.f34822b;
            gk.a.G5(this, c1.a.a(c1Var, str, a10, hVar.f34815a, hVar.f34816b, vm.k.b(hVar.f34819e)), null, 3);
            return;
        }
        Intrinsics.k("productId");
        throw null;
    }

    @Override // wl.b0
    public final void l(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.C = productId;
        this.D = str;
    }

    @Override // wl.b0
    @NotNull
    public final hr.f0 n4() {
        return K5(fo.b2.NEXT);
    }

    @Override // wl.b0
    @NotNull
    public final hr.f0 o5() {
        return K5(fo.b2.COLLECTION);
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 p5() {
        tr.a<Boolean> aVar = this.I;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 q4() {
        tr.b<an.o1> bVar = this.N;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // wl.b0
    @NotNull
    public final wq.j<xl.z0> q5() {
        if (this.f34417v.H0()) {
            String str = this.C;
            if (str != null) {
                return this.f34411o.b(str);
            }
            Intrinsics.k("productId");
            throw null;
        }
        return wq.j.p(new xl.z0(zr.b0.f39229a));
    }

    @Override // wl.b0
    public final void s5(@NotNull BackInStock bis) {
        Intrinsics.checkNotNullParameter(bis, "bis");
        dr.r d02 = this.f34409m.d0(bis, true);
        p pVar = new p();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        xq.b m4 = d02.h(pVar, iVar, hVar, hVar).h(iVar, iVar, hVar, new l7.q(this, 10)).f(new l7.b(this, 15)).g(new q()).l().o(this.f14800a).k(this.f14801b).m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // wl.b0
    @NotNull
    public final hr.p u3() {
        String str = this.C;
        if (str != null) {
            hr.p l10 = this.f34404g.L(str).l();
            Intrinsics.checkNotNullExpressionValue(l10, "firstOrError(...)");
            return l10;
        }
        Intrinsics.k("productId");
        throw null;
    }

    @Override // wl.b0
    @NotNull
    public final hr.a0 v() {
        tr.b<an.o1> bVar = this.J;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // wl.b0
    @NotNull
    public final wq.j<xl.y> w3() {
        String str = this.C;
        if (str != null) {
            hr.f0 E = this.f34404g.E(str, this.D);
            f0 f0Var = new f0(this);
            E.getClass();
            hr.f0 f0Var2 = new hr.f0(E, f0Var);
            Intrinsics.checkNotNullExpressionValue(f0Var2, "map(...)");
            String str2 = this.C;
            if (str2 != null) {
                hr.a0 e10 = this.h.e(str2, this.D);
                yq.j jVar = m.f34452a;
                e10.getClass();
                hr.g t7 = new hr.f0(e10, jVar).t(new Pair(new uk.a(zr.l0.d()), Boolean.FALSE));
                String str3 = this.C;
                if (str3 != null) {
                    hr.a0 c10 = this.f34407k.c(str3);
                    zr.b0 b0Var = zr.b0.f39229a;
                    hr.k j10 = c10.t(new hm.b(b0Var, 0, null)).j();
                    c8.i<nk.e, nk.a> iVar = this.f34409m;
                    hr.f0 f0Var3 = new hr.f0(iVar.f0().t(new nk.e(0, 0, b0Var)).j(), n.f34453a);
                    wq.j<nk.a> e0 = iVar.e0();
                    o oVar = new o();
                    Objects.requireNonNull(e0, "source5 is null");
                    wq.j<xl.y> g4 = wq.j.g(new wq.m[]{f0Var2, t7, j10, f0Var3, e0}, new a.d(oVar), wq.e.f34873a);
                    Intrinsics.checkNotNullExpressionValue(g4, "combineLatest(...)");
                    return g4;
                }
                Intrinsics.k("productId");
                throw null;
            }
            Intrinsics.k("productId");
            throw null;
        }
        Intrinsics.k("productId");
        throw null;
    }

    @Override // wl.b0
    @NotNull
    public final dr.o w4(final int i10, int i11, @NotNull final gm.a feedbackType) {
        FeedbackType feedbackType2;
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        int i12 = a.f34423b[feedbackType.ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                feedbackType2 = FeedbackType.REPORT_ABUSE;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            feedbackType2 = FeedbackType.LIKE;
        }
        wq.b a10 = this.f34407k.a(String.valueOf(i10), i11, feedbackType2, true);
        g0 g0Var = new g0(this, i10, feedbackType);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.o k10 = a10.h(g0Var, iVar, hVar, hVar).f(new yq.a() { // from class: wl.c0
            @Override // yq.a
            public final void run() {
                e0 this$0 = e0.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                gm.a feedbackType3 = feedbackType;
                Intrinsics.checkNotNullParameter(feedbackType3, "$feedbackType");
                this$0.S.c(new hm.e(i10, feedbackType3, false));
            }
        }).g(new h0(this, i10, feedbackType)).l().o(this.f14800a).k(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
        return k10;
    }

    @Override // wl.b0
    @NotNull
    public final hr.i0 x0() {
        wq.j<hl.d> x02 = this.B.x0();
        x02.getClass();
        hr.i0 i0Var = new hr.i0(x02);
        Intrinsics.checkNotNullExpressionValue(i0Var, "onErrorComplete(...)");
        return i0Var;
    }
}
