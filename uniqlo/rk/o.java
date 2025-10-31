package rk;

import an.i1;
import ar.a;
import com.fastretailing.data.cms.entity.CmsDataType;
import com.fastretailing.data.preferences.entity.VideoSetting;
import gk.o;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.a;
import r8.c1;
import sk.e1;
import v8.a;
import xl.a1;
import xl.z0;

/* compiled from: HomeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class o extends gk.a implements rk.l {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final v8.a<am.f, jm.c, jm.b, qm.f> f29784g;

    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final d8.a<em.h> f29785i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final s7.a<sk.w, hl.h, bk.a, hl.a, hl.d> f29786j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final c8.i<nk.e, nk.a> f29787k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final j8.b<fl.a> f29788l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final q8.w f29789m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final an.a0 f29790n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final q8.b f29791o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final a8.f f29792p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final c1<z0, a1, xl.o> f29793q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final q8.a f29794r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final y7.a f29795s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f29796t;

    @NotNull
    public final k8.a<ll.b> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final l8.a<ek.l> f29797v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.a<Integer> f29798w;

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements yq.j {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f29800b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f29801c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f29802d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Boolean f29803e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f29804f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Boolean f29805i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ Boolean f29806p;

        public a(String str, boolean z10, boolean z11, Boolean bool, String str2, Boolean bool2, Boolean bool3) {
            this.f29800b = str;
            this.f29801c = z10;
            this.f29802d = z11;
            this.f29803e = bool;
            this.f29804f = str2;
            this.f29805i = bool2;
            this.f29806p = bool3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.j
        public final Object apply(Object obj) {
            yr.l lVar = (yr.l) obj;
            Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
            String str = (String) lVar.f37747a;
            String str2 = (String) lVar.f37748b;
            String str3 = (String) lVar.f37749c;
            o oVar = o.this;
            r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> aVar = oVar.h;
            Intrinsics.c(str);
            Intrinsics.c(str2);
            return a.C0406a.b(aVar, "home", str, str2, "", this.f29800b, null, str3, null, 10, this.f29801c, this.f29802d, false, this.f29803e, this.f29804f, this.f29805i, oVar.f29789m.e(), this.f29806p, 2048);
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.this.D5();
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.i(it, a0.a.k("error: ", it.getMessage()), new Object[0]);
            o.this.E5();
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d<T1, T2, R> implements yq.b {

        /* renamed from: a, reason: collision with root package name */
        public static final d<T1, T2, R> f29809a = new d<>();

        @Override // yq.b
        public final Object apply(Object obj, Object obj2) {
            List genders = (List) obj;
            int intValue = ((Number) obj2).intValue();
            Intrinsics.checkNotNullParameter(genders, "genders");
            return (String) genders.get(intValue);
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function0<wq.b> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            o oVar = o.this;
            dr.s o10 = oVar.f29787k.Y().k(oVar.f14801b).o(oVar.f14800a);
            Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
            return o10;
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.e {
        public f() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.this.E5();
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function0<wq.b> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            o oVar = o.this;
            dr.s o10 = oVar.h.J(Boolean.TRUE, true).k(oVar.f14801b).o(oVar.f14800a);
            Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
            return o10;
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class h<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public static final h<T> f29813a = new h<>();

        @Override // yq.k
        public final boolean test(Object obj) {
            return !((Boolean) obj).booleanValue();
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class i<T, R> implements yq.j {
        public i() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            ((Boolean) obj).booleanValue();
            wq.j<T> l10 = o.this.h.D().l();
            s<T, R> sVar = s.f29826a;
            l10.getClass();
            return new hr.k0(l10, sVar);
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class j<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final j<T, R> f29815a = new j<>();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.j
        public final Object apply(Object obj) {
            Pair pair = (Pair) obj;
            Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
            int intValue = ((Number) pair.f21784a).intValue();
            int intValue2 = ((Number) pair.f21785b).intValue();
            if (intValue >= 0) {
                return wq.j.p(Integer.valueOf(intValue));
            }
            return wq.j.p(Integer.valueOf(intValue2));
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class k<T1, T2, R> implements yq.b {

        /* renamed from: a, reason: collision with root package name */
        public static final k<T1, T2, R> f29816a = new k<>();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [zr.b0] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
        @Override // yq.b
        public final Object apply(Object obj, Object obj2) {
            Collection collection;
            em.j taxonomyBusinessModel = (em.j) obj;
            int intValue = ((Number) obj2).intValue();
            Intrinsics.checkNotNullParameter(taxonomyBusinessModel, "taxonomyBusinessModel");
            List<em.a> list = taxonomyBusinessModel.f13337a.get(gk.c0.GENDER);
            if (list != null) {
                List<em.a> list2 = list;
                collection = new ArrayList(zr.q.i(list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    collection.add((em.a) it.next());
                }
            } else {
                collection = zr.b0.f39229a;
            }
            if (!collection.isEmpty()) {
                if (intValue < 0) {
                    return (em.a) collection.get(0);
                }
                return (em.a) collection.get(intValue);
            }
            zr.b0 b0Var = zr.b0.f39229a;
            return new em.a(0, "", "", b0Var, b0Var);
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class l<T1, T2, T3, R> implements yq.f {
        public l() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:19:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00a8  */
        /* JADX WARN: Type inference failed for: r1v1, types: [zr.b0] */
        /* JADX WARN: Type inference failed for: r1v11, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r2v14, types: [r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f>, r8.a] */
        @Override // yq.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object y(Object obj, Object obj2, Object obj3) {
            Collection collection;
            int i10;
            sk.w wVar;
            sk.v a10;
            ArrayList items;
            Iterator it;
            List<sk.a> list;
            Pair homeBusinessModelMap = (Pair) obj;
            int intValue = ((Number) obj2).intValue();
            em.j taxonomyBusinessModel = (em.j) obj3;
            Intrinsics.checkNotNullParameter(homeBusinessModelMap, "homeBusinessModelMap");
            Intrinsics.checkNotNullParameter(taxonomyBusinessModel, "taxonomyBusinessModel");
            List<em.a> list2 = taxonomyBusinessModel.f13337a.get(gk.c0.GENDER);
            if (list2 != null) {
                List<em.a> list3 = list2;
                collection = new ArrayList(zr.q.i(list3));
                for (em.a aVar : list3) {
                    collection.add(new Pair(Integer.valueOf(aVar.f13284a), aVar.f13285b));
                }
            } else {
                collection = zr.b0.f39229a;
            }
            List list4 = (List) homeBusinessModelMap.f21784a;
            boolean z10 = !collection.isEmpty();
            o oVar = o.this;
            if (z10 && collection.size() != list4.size() && !oVar.f29798w.G()) {
                Pair<Boolean, Integer> j10 = oVar.h.j(collection, list4);
                if (j10.f21784a.booleanValue()) {
                    i10 = j10.f21785b.intValue();
                    oVar.f29798w.c(Integer.valueOf(i10));
                    wVar = (sk.w) homeBusinessModelMap.f21785b;
                    if (!wVar.f31114a.isEmpty()) {
                        a10 = new sk.v(zr.b0.f39229a);
                    } else {
                        Map<Integer, sk.v> map = wVar.f31114a;
                        if (map.size() == 1 && map.containsKey(-1)) {
                            a10 = wVar.a(-1);
                        } else {
                            a10 = wVar.a(i10);
                        }
                    }
                    items = zr.z.O(a10.f31102a);
                    it = items.iterator();
                    int i11 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i12 = i11 + 1;
                        if (i11 >= 0) {
                            sk.x xVar = (sk.x) next;
                            androidx.datastore.preferences.protobuf.m mVar = xVar.f31125a;
                            boolean z11 = mVar instanceof sk.g;
                            int i13 = xVar.f31128d;
                            int i14 = xVar.f31127c;
                            if (z11) {
                                if (!taxonomyBusinessModel.f13337a.isEmpty()) {
                                    items.set(i11, new sk.x(new sk.g(taxonomyBusinessModel, (String) list4.get(intValue)), i14, i13));
                                }
                            } else if ((mVar instanceof e1) && (list = ((e1) mVar).f30906a) != null) {
                                items.set(i11, new sk.x(new e1(list), i14, i13));
                            }
                            i11 = i12;
                        } else {
                            zr.p.h();
                            throw null;
                        }
                    }
                    if (items.size() > 0) {
                        oVar.f29790n.I0();
                    }
                    Intrinsics.checkNotNullParameter(items, "items");
                    return new sk.v(items);
                }
            }
            i10 = intValue;
            wVar = (sk.w) homeBusinessModelMap.f21785b;
            if (!wVar.f31114a.isEmpty()) {
            }
            items = zr.z.O(a10.f31102a);
            it = items.iterator();
            int i112 = 0;
            while (it.hasNext()) {
            }
            if (items.size() > 0) {
            }
            Intrinsics.checkNotNullParameter(items, "items");
            return new sk.v(items);
        }
    }

    /* compiled from: HomeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function0<wq.b> {
        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            o oVar = o.this;
            dr.o k10 = oVar.f29788l.b(true).o(oVar.f14800a).k(oVar.f14801b);
            Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
            return k10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull v8.a<am.f, jm.c, jm.b, qm.f> searchDataManager, @NotNull r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> productDataManager, @NotNull d8.a<em.h> queryHistoryDataManager, @NotNull s7.a<sk.w, hl.h, bk.a, hl.a, hl.d> cmsDataManager, @NotNull c8.i<nk.e, nk.a> favoriteDataManager, @NotNull j8.b<fl.a> mappingDataManager, @NotNull q8.w commonPreferencesDataManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull q8.b accountPreferencesDataManager, @NotNull a8.f devicesDataManager, @NotNull c1<z0, a1, xl.o> productStylesDataManager, @NotNull q8.a accountPreferences, @NotNull y7.a cookieDataManager, @NotNull s8.a<zm.a> remoteConfigDataManager, @NotNull k8.a<ll.b> messageDataManager, @NotNull l8.a<ek.l> cmsERDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(searchDataManager, "searchDataManager");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(queryHistoryDataManager, "queryHistoryDataManager");
        Intrinsics.checkNotNullParameter(cmsDataManager, "cmsDataManager");
        Intrinsics.checkNotNullParameter(favoriteDataManager, "favoriteDataManager");
        Intrinsics.checkNotNullParameter(mappingDataManager, "mappingDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(productStylesDataManager, "productStylesDataManager");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(messageDataManager, "messageDataManager");
        Intrinsics.checkNotNullParameter(cmsERDataManager, "cmsERDataManager");
        this.f29784g = searchDataManager;
        this.h = productDataManager;
        this.f29785i = queryHistoryDataManager;
        this.f29786j = cmsDataManager;
        this.f29787k = favoriteDataManager;
        this.f29788l = mappingDataManager;
        this.f29789m = commonPreferencesDataManager;
        this.f29790n = featureFlagsConfiguration;
        this.f29791o = accountPreferencesDataManager;
        this.f29792p = devicesDataManager;
        this.f29793q = productStylesDataManager;
        this.f29794r = accountPreferences;
        this.f29795s = cookieDataManager;
        this.f29796t = remoteConfigDataManager;
        this.u = messageDataManager;
        this.f29797v = cmsERDataManager;
        tr.a<Integer> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f29798w = D;
    }

    @Override // rk.l
    @NotNull
    public final wq.p<Boolean> A() {
        return this.f29789m.A();
    }

    @Override // rk.l
    public final void B(int i10) {
        xq.b m4 = this.h.B(i10).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // rk.l
    public final void B2() {
        this.f29786j.y0(this.f29790n.e0());
    }

    @Override // rk.l
    public final void I(Integer num, @NotNull List productIds) {
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        if (((ArrayList) productIds).isEmpty()) {
            return;
        }
        xq.b m4 = a.C0472a.a(this.f29784g, "product_collection_key", null, num, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, zr.z.z(productIds, ",", null, null, q.f29822a, 30), zr.z.z(productIds, ",", null, null, r.f29824a, 30), this.f29789m.e(), 20971512).o(this.f14800a).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // rk.l
    @NotNull
    public final ir.r K() {
        ir.n x10 = this.f29796t.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        ir.r rVar = new ir.r(x10, null, aVar);
        Intrinsics.checkNotNullExpressionValue(rVar, "onErrorReturnItem(...)");
        return rVar;
    }

    @Override // rk.l
    @NotNull
    public final wq.j<List<String>> L() {
        return this.f29786j.L();
    }

    @Override // rk.l
    @NotNull
    public final hr.f0 S0() {
        q8.w wVar = this.f29789m;
        hr.a0 source1 = wVar.n0();
        hr.a0 source2 = wVar.J();
        hr.a0 source3 = this.u.D0();
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        t tVar = new t(this);
        e10.getClass();
        hr.f0 f0Var = new hr.f0(e10, tVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // rk.l
    @NotNull
    public final wq.j<sk.v> S4() {
        wq.j<sk.v> e10 = wq.j.e(this.f29786j.F0(), b(), b0(), new l());
        Intrinsics.checkNotNullExpressionValue(e10, "combineLatest(...)");
        return e10;
    }

    @Override // rk.l
    @NotNull
    public final wq.j<Pair<List<String>, Boolean>> W1() {
        return this.f29786j.G0();
    }

    @Override // rk.l
    public final void Y() {
        H5(new e(), false);
    }

    @Override // rk.l
    @NotNull
    public final wq.j<Integer> b() {
        hr.k source1 = this.f29789m.b();
        hr.k source2 = this.h.b();
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
        wq.j<Integer> m4 = f10.m(j.f29815a);
        Intrinsics.checkNotNullExpressionValue(m4, "flatMap(...)");
        return m4;
    }

    @Override // rk.l
    @NotNull
    public final wq.j<em.j> b0() {
        wq.j m4 = new hr.s(this.h.G().r(this.f14801b).x(this.f14800a), h.f29813a).m(new i());
        Intrinsics.checkNotNullExpressionValue(m4, "flatMap(...)");
        return m4;
    }

    @Override // rk.l
    public final void b5(String str, boolean z10, int i10, String str2, String str3, @NotNull String order, @NotNull CmsDataType dataType) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        dr.p l10 = this.f29793q.c(str, z10, i10, str2, str3, order, dataType).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        gk.a.G5(this, l10, null, 3);
    }

    @Override // rk.l
    @NotNull
    public final hr.a0 c1() {
        tr.a<Integer> aVar = this.f29798w;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // rk.l
    @NotNull
    public final wq.p<em.a> c3() {
        wq.p<em.a> m4 = wq.p.m(b0().l(), b().l(), k.f29816a);
        Intrinsics.checkNotNullExpressionValue(m4, "zip(...)");
        return m4;
    }

    @Override // rk.l
    public final void c5() {
        dr.p l10 = this.f29797v.v0().g(new f()).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        gk.a.G5(this, l10, null, 3);
    }

    @Override // rk.l
    @NotNull
    public final String d() {
        String d5 = this.f29794r.d();
        if (d5 == null) {
            return "";
        }
        return d5;
    }

    @Override // rk.l
    @NotNull
    public final wq.b f(@NotNull String url, @NotNull String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.f29795s.f(url, value);
    }

    @Override // rk.l
    @NotNull
    public final ir.n f4() {
        ir.k K = this.f29789m.K();
        yq.j jVar = u.f29830a;
        K.getClass();
        ir.n nVar = new ir.n(K, jVar);
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return nVar;
    }

    @Override // rk.l
    public final void g(int i10) {
        xq.b m4 = this.f29789m.F0(i10, false).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        xq.a aVar = this.f14805f;
        or.a.a(m4, aVar);
        xq.b m7 = this.h.g(i10).l().m();
        Intrinsics.checkNotNullExpressionValue(m7, "subscribe(...)");
        or.a.a(m7, aVar);
    }

    @Override // rk.l
    @NotNull
    public final hr.f0 g4() {
        hr.f0 source1 = this.f29784g.B0("product_collection_key");
        c8.i<nk.e, nk.a> iVar = this.f29787k;
        wq.j<nk.a> source2 = iVar.e0();
        hr.f0 source3 = new hr.f0(iVar.f0().t(new nk.e(0, 0, zr.b0.f39229a)).j(), rk.m.f29780a);
        Intrinsics.checkNotNullExpressionValue(source3, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        yq.j jVar = n.f29782a;
        e10.getClass();
        hr.f0 f0Var = new hr.f0(e10, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // rk.l
    @NotNull
    public final hr.a0 h4() {
        hr.a0 l10 = this.f29793q.l();
        l10.getClass();
        hr.a0 a0Var = new hr.a0(l10);
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }

    @Override // rk.l
    @NotNull
    public final wq.j<VideoSetting> i() {
        return this.f29789m.i();
    }

    @Override // rk.l
    public final void i4() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        calendar.set(11, 2);
        calendar.set(12, 0);
        calendar.set(13, 0);
        gk.a.G5(this, this.f29789m.Z(calendar.getTimeInMillis()), null, 3);
    }

    @Override // rk.l
    @NotNull
    public final wq.b j0() {
        return this.f29786j.j0();
    }

    @Override // rk.l
    @NotNull
    public final wq.j<Pair<List<String>, sk.w>> o4() {
        return this.f29786j.F0();
    }

    @Override // rk.l
    @NotNull
    public final dr.p t2() {
        dr.p l10 = this.u.G0(this.f29789m.e(), true).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        return l10;
    }

    @Override // rk.l
    @NotNull
    public final wq.p<Integer> u() {
        return this.h.u();
    }

    @Override // rk.l
    public final void w2(@NotNull String scheme, boolean z10, boolean z11, Boolean bool, @NotNull String screenType, Boolean bool2, Boolean bool3) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        wq.p s32 = wq.p.m(this.f29786j.L().l(), b().l(), d.f29809a);
        Intrinsics.checkNotNullExpressionValue(s32, "zip(...)");
        ir.k s12 = this.f29792p.u();
        ir.k s22 = this.f29791o.e();
        Intrinsics.checkNotNullParameter(s12, "s1");
        Intrinsics.checkNotNullParameter(s22, "s2");
        Intrinsics.checkNotNullParameter(s32, "s3");
        a7.g gVar = a7.g.f359z;
        Objects.requireNonNull(s12, "source1 is null");
        Objects.requireNonNull(s22, "source2 is null");
        wq.p n10 = wq.p.n(new a.b(gVar), s12, s22, s32);
        Intrinsics.checkNotNullExpressionValue(n10, "Single.zip(s1, s2, s3, F… -> Triple(t1, t2, t3) })");
        dr.s o10 = new ir.i(n10, new a(scheme, z10, z11, bool, screenType, bool2, bool3)).k(this.f14801b).o(this.f14800a);
        b bVar = new b();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        xq.b m4 = o10.h(bVar, iVar, hVar, hVar).g(new c()).f(new c8.q(this, 7)).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // rk.l
    public final void w5(w wVar) {
        F5(this.f29786j.B0(true), o.c.RETRY, new p(wVar));
    }

    @Override // rk.l
    public final void x2() {
        H5(new m(), true);
    }

    @Override // rk.l
    public final void z1() {
        H5(new g(), true);
    }
}
