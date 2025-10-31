package vm;

import an.a0;
import an.o1;
import fo.t0;
import gk.o;
import hr.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wm.c;
import xl.e0;
import xl.x0;
import zr.b0;
import zr.z;

/* compiled from: StyleHintFilterViewModel.kt */
/* loaded from: classes2.dex */
public final class f extends rj.a {

    @NotNull
    public final h1.n A;

    @NotNull
    public final h1.n B;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final l f33510p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final wq.o f33511q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final hj.j f33512r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final gk.m f33513s;

    /* renamed from: t, reason: collision with root package name */
    public String f33514t;
    public String u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.a<wm.e> f33515v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.a<wm.e> f33516w;

    /* renamed from: x, reason: collision with root package name */
    public wm.e f33517x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f33518y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final h1.q f33519z;

    /* compiled from: StyleHintFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<gk.n, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            f fVar;
            wm.e eVar;
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.h == o.a.OFFLINE && (eVar = (fVar = f.this).f33517x) != null) {
                fVar.f33516w.c(eVar);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleHintFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<wm.e, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(wm.e eVar) {
            boolean z10;
            boolean a10;
            f fVar = f.this;
            h1.n nVar = fVar.A;
            wm.e F = fVar.f33516w.F();
            boolean z11 = false;
            if (F != null) {
                wm.i iVar = F.f34814b;
                if (iVar.f34821a == wm.g.ALL && iVar.f34822b.f34820f) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                String str = fVar.u;
                if (str != null) {
                    if (Intrinsics.a(str, t0.class.getSimpleName())) {
                        z11 = z10;
                    } else {
                        if (Intrinsics.a(str, cp.a.class.getSimpleName())) {
                            a10 = true;
                        } else {
                            a10 = Intrinsics.a(str, bp.g.class.getSimpleName());
                        }
                        if (a10 && (z10 || (!iVar.f34823c.isEmpty()) || (!iVar.f34824d.isEmpty()))) {
                            z11 = true;
                        }
                    }
                } else {
                    Intrinsics.k("requestFrom");
                    throw null;
                }
            }
            nVar.s(z11);
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleHintFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<Integer, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            f.this.f33519z.s(num.intValue());
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleHintFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<Boolean, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean it = bool;
            Intrinsics.checkNotNullParameter(it, "it");
            f.this.B.s(it.booleanValue());
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleHintFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<List<? extends x0>, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends x0> list) {
            List<? extends x0> sizeChips = list;
            Intrinsics.c(sizeChips);
            Intrinsics.checkNotNullParameter(sizeChips, "sizeChips");
            List<? extends x0> list2 = sizeChips;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            for (x0 x0Var : list2) {
                String str = x0Var.f36167b;
                if (str == null) {
                    str = "";
                }
                arrayList.add(new wm.b(str, x0Var.f36168c));
            }
            f fVar = f.this;
            wm.e F = fVar.f33515v.F();
            if (F != null) {
                wm.a aVar = F.f34813a;
                if (!Intrinsics.a(aVar.f34807d, arrayList)) {
                    fVar.f33515v.c(wm.e.a(wm.a.a(aVar, null, null, arrayList, 7), wm.i.a(F.f34814b, null, null, null, b0.f39229a, 7)));
                    fVar.D();
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleHintFilterViewModel.kt */
    /* renamed from: vm.f$f, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0483f extends ms.j implements Function1<List<? extends e0>, Unit> {
        public C0483f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends e0> list) {
            boolean z10;
            List<? extends e0> colorChips = list;
            Intrinsics.c(colorChips);
            Intrinsics.checkNotNullParameter(colorChips, "colorChips");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = colorChips.iterator();
            while (true) {
                boolean z11 = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                c.a aVar = wm.c.Companion;
                String str = ((e0) next).f35860d;
                aVar.getClass();
                if (c.a.a(str) == null) {
                    z11 = false;
                }
                if (z11) {
                    arrayList.add(next);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                e0 e0Var = (e0) it2.next();
                boolean containsKey = linkedHashMap.containsKey(e0Var.f35860d);
                String str2 = e0Var.f35859c;
                String str3 = e0Var.f35860d;
                if (containsKey) {
                    List list2 = (List) linkedHashMap.get(str3);
                    if (list2 != null) {
                        list2.add(str2);
                    }
                } else {
                    linkedHashMap.put(str3, zr.p.f(str2));
                }
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str4 = (String) entry.getKey();
                Locale locale = Locale.ROOT;
                String lowerCase = str4.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    StringBuilder sb2 = new StringBuilder();
                    String valueOf = String.valueOf(lowerCase.charAt(0));
                    Intrinsics.d(valueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = valueOf.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    sb2.append((Object) upperCase);
                    String substring = lowerCase.substring(1);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    sb2.append(substring);
                    lowerCase = sb2.toString();
                }
                c.a aVar2 = wm.c.Companion;
                String str5 = (String) entry.getKey();
                aVar2.getClass();
                wm.c a10 = c.a.a(str5);
                Intrinsics.c(a10);
                arrayList2.add(new wm.d(lowerCase, a10, (List) entry.getValue()));
            }
            List q10 = z.q(arrayList2);
            f fVar = f.this;
            wm.e F = fVar.f33515v.F();
            if (F != null) {
                wm.a aVar3 = F.f34813a;
                if (!Intrinsics.a(aVar3.f34806c, q10)) {
                    fVar.f33515v.c(wm.e.a(wm.a.a(aVar3, null, q10, null, 11), wm.i.a(F.f34814b, null, null, b0.f39229a, null, 11)));
                    fVar.D();
                }
            }
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull l useCase, @NotNull a0 featureFlagsConfiguration, @NotNull wq.o observeOnScheduler, @NotNull hj.j firebaseAnalyticsManager) {
        super(useCase);
        gk.m mVar;
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        this.f33510p = useCase;
        this.f33511q = observeOnScheduler;
        this.f33512r = firebaseAnalyticsManager;
        if (featureFlagsConfiguration.E()) {
            mVar = gk.m.CM;
        } else {
            mVar = gk.m.INCH;
        }
        this.f33513s = mVar;
        tr.a<wm.e> E = tr.a.E(vm.a.a(mVar, null));
        Intrinsics.checkNotNullExpressionValue(E, "createDefault(...)");
        this.f33515v = E;
        tr.a<wm.e> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f33516w = D;
        this.f33518y = androidx.activity.b.l("create(...)");
        this.f33519z = new h1.q(0);
        this.A = new h1.n(false);
        this.B = new h1.n(false);
        h0 r10 = s().r(observeOnScheduler);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new a(), 3), this.f29715i);
        or.a.a(or.c.h(D, null, null, new b(), 3), this.f29715i);
    }

    public final void A(@NotNull tr.a<List<e0>> observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        h0 r10 = observable.r(this.f33511q);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new C0483f(), 3), this.f29715i);
    }

    public final void B(boolean z10) {
        boolean a10;
        Object filterType;
        int i10;
        Object filterType2;
        int i11;
        wm.e F = this.f33516w.F();
        if (F != null) {
            this.f33518y.c(o1.f1589a);
            this.f33515v.c(F);
            String str = this.u;
            if (str != null) {
                boolean a11 = Intrinsics.a(str, t0.class.getSimpleName());
                hj.j jVar = this.f33512r;
                wm.i iVar = F.f34814b;
                if (a11) {
                    if (z10) {
                        filterType2 = "all_filter_setting";
                    } else {
                        filterType2 = "each_filter_setting";
                    }
                    if (iVar.f34821a != wm.g.ALL) {
                        i11 = 1;
                    } else {
                        i11 = 0;
                    }
                    int i12 = !iVar.f34822b.f34820f ? 1 : 0;
                    jVar.getClass();
                    Intrinsics.checkNotNullParameter(filterType2, "filterType");
                    jVar.d(r0.d.a(new Pair("ua_event_category", "stylehint_filter_setting"), new Pair("ua_event_action", "set_filter"), new Pair("ua_event_label", Integer.valueOf(i11 | i12)), new Pair("filter_type", filterType2), new Pair("gender_filter", Integer.valueOf(i11)), new Pair("height_filter", Integer.valueOf(i12))), "ua_event");
                    return;
                }
                if (Intrinsics.a(str, cp.a.class.getSimpleName())) {
                    a10 = true;
                } else {
                    a10 = Intrinsics.a(str, bp.g.class.getSimpleName());
                }
                if (a10) {
                    if (z10) {
                        filterType = "all_filter_setting";
                    } else {
                        filterType = "each_filter_setting";
                    }
                    if (iVar.f34821a != wm.g.ALL) {
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    int i13 = !iVar.f34822b.f34820f ? 1 : 0;
                    int i14 = !iVar.f34824d.isEmpty() ? 1 : 0;
                    int i15 = !iVar.f34823c.isEmpty() ? 1 : 0;
                    jVar.getClass();
                    Intrinsics.checkNotNullParameter(filterType, "filterType");
                    jVar.d(r0.d.a(new Pair("ua_event_category", "stylehint_filter_setting"), new Pair("ua_event_action", "set_filter"), new Pair("ua_event_label", Integer.valueOf(i10 | i13 | i14 | i15)), new Pair("filter_type", filterType), new Pair("gender_filter", Integer.valueOf(i10)), new Pair("height_filter", Integer.valueOf(i13)), new Pair("size_filter", Integer.valueOf(i14)), new Pair("color_filter", Integer.valueOf(i15))), "ua_event");
                    return;
                }
                return;
            }
            Intrinsics.k("requestFrom");
            throw null;
        }
    }

    public final void C() {
        List list;
        List list2;
        wm.i iVar;
        wm.i iVar2;
        tr.a<wm.e> aVar = this.f33516w;
        wm.e F = aVar.F();
        wm.e a10 = vm.a.a(this.f33513s, F);
        String str = this.u;
        if (str != null) {
            if (Intrinsics.a(str, t0.class.getSimpleName())) {
                wm.i iVar3 = a10.f34814b;
                if (F == null || (iVar2 = F.f34814b) == null || (list = iVar2.f34823c) == null) {
                    list = b0.f39229a;
                }
                List list3 = list;
                if (F == null || (iVar = F.f34814b) == null || (list2 = iVar.f34824d) == null) {
                    list2 = b0.f39229a;
                }
                a10 = wm.e.b(a10, wm.i.a(iVar3, null, null, list3, list2, 3), 1);
            }
            aVar.c(a10);
            x();
            return;
        }
        Intrinsics.k("requestFrom");
        throw null;
    }

    public final void D() {
        wm.e F = this.f33515v.F();
        if (F != null) {
            this.f33516w.c(F);
            x();
        }
    }

    public final void x() {
        wm.i iVar;
        boolean a10;
        wm.e F = this.f33516w.F();
        if (F != null && (iVar = F.f34814b) != null) {
            String str = this.u;
            if (str != null) {
                boolean a11 = Intrinsics.a(str, t0.class.getSimpleName());
                l lVar = this.f33510p;
                if (a11) {
                    String str2 = this.f33514t;
                    if (str2 != null) {
                        lVar.o3(str2, iVar);
                        return;
                    } else {
                        Intrinsics.k("productId");
                        throw null;
                    }
                }
                if (Intrinsics.a(str, cp.a.class.getSimpleName())) {
                    a10 = true;
                } else {
                    a10 = Intrinsics.a(str, bp.g.class.getSimpleName());
                }
                if (a10) {
                    String str3 = this.f33514t;
                    if (str3 != null) {
                        lVar.H3(str3, iVar);
                        return;
                    } else {
                        Intrinsics.k("productId");
                        throw null;
                    }
                }
                return;
            }
            Intrinsics.k("requestFrom");
            throw null;
        }
    }

    public final void y(@NotNull String productId, @NotNull String requestFrom) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        this.f33514t = productId;
        this.u = requestFrom;
        l lVar = this.f33510p;
        cr.k h = or.c.h(lVar.o2(productId), null, null, new c(), 3);
        xq.a aVar = this.f29715i;
        or.a.a(h, aVar);
        or.a.a(or.c.h(a2.p.h(lVar.j4(), "observeOn(...)"), null, null, new d(), 3), aVar);
        D();
    }

    public final void z(@NotNull tr.a<List<x0>> observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        h0 r10 = observable.r(this.f33511q);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.c.h(r10, null, null, new e(), 3);
    }
}
