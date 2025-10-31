package um;

import an.a0;
import an.i1;
import an.o1;
import ar.a;
import com.fastretailing.data.search.entity.BusinessStatus;
import gk.o;
import hr.f0;
import hr.h0;
import hr.l0;
import hr.m0;
import hr.s0;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v8.a;
import vt.a;
import yr.h;

/* compiled from: StoreSelectionUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b extends gk.a implements um.a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final v8.a<am.f, jm.c, jm.b, qm.f> f32695g;

    @NotNull
    public final x8.a<qm.d, om.b> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final a0 f32696i;

    /* renamed from: j, reason: collision with root package name */
    public qm.f f32697j;

    /* renamed from: k, reason: collision with root package name */
    public String f32698k;

    /* renamed from: l, reason: collision with root package name */
    public int f32699l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f32700m;

    /* compiled from: StoreSelectionUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32701a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f32702b;

        static {
            int[] iArr = new int[y8.d.values().length];
            try {
                iArr[y8.d.USER_SELECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y8.d.APP_RECOMMENDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f32701a = iArr;
            int[] iArr2 = new int[BusinessStatus.values().length];
            try {
                iArr2[BusinessStatus.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[BusinessStatus.SUSPENDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[BusinessStatus.COMING_SOON.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[BusinessStatus.DISCONTINUED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f32702b = iArr2;
        }
    }

    /* compiled from: StoreSelectionUseCaseImpl.kt */
    /* renamed from: um.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0459b extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f32704b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f32705c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f32706d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f32707e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f32708f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f32709i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f32710p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ String f32711q;

        /* renamed from: r, reason: collision with root package name */
        public final /* synthetic */ String f32712r;

        /* renamed from: s, reason: collision with root package name */
        public final /* synthetic */ Boolean f32713s;

        /* renamed from: t, reason: collision with root package name */
        public final /* synthetic */ Integer f32714t;
        public final /* synthetic */ boolean u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0459b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, Integer num, boolean z10) {
            super(0);
            this.f32704b = str;
            this.f32705c = str2;
            this.f32706d = str3;
            this.f32707e = str4;
            this.f32708f = str5;
            this.f32709i = str6;
            this.f32710p = str7;
            this.f32711q = str8;
            this.f32712r = str9;
            this.f32713s = bool;
            this.f32714t = num;
            this.u = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            b.this.f1(this.f32704b, this.f32705c, this.f32706d, this.f32707e, this.f32708f, this.f32709i, this.f32710p, this.f32711q, this.f32712r, this.f32713s, this.f32714t, this.u);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreSelectionUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Boolean f32716b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Boolean f32717c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f32718d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f32719e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f32720f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f32721i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ boolean f32722p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, boolean z10) {
            super(0);
            this.f32716b = bool;
            this.f32717c = bool2;
            this.f32718d = str;
            this.f32719e = str2;
            this.f32720f = str3;
            this.f32721i = str4;
            this.f32722p = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            b.this.R4(this.f32716b, this.f32717c, this.f32718d, this.f32719e, this.f32720f, this.f32721i, this.f32722p);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreSelectionUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<jm.b, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(jm.b bVar) {
            String str;
            BusinessStatus businessStatus;
            String str2;
            jm.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            jm.a aVar = (jm.a) zr.z.v(it.f20431b);
            a.C0488a c0488a = vt.a.f33658a;
            String str3 = null;
            if (aVar != null) {
                str = aVar.f20422c;
            } else {
                str = null;
            }
            c0488a.a(a0.a.k("populateWithRecommendedStore : firstRecommendedStore : ", str), new Object[0]);
            b bVar2 = b.this;
            try {
                h.a aVar2 = yr.h.f37737b;
                if (aVar != null) {
                    businessStatus = aVar.h;
                } else {
                    businessStatus = null;
                }
                if (aVar == null || (str2 = aVar.f20422c) == null) {
                    str2 = "";
                }
                if (aVar != null) {
                    str3 = aVar.f20429k;
                }
                bVar2.L5(businessStatus, new y8.a(str2, str3, y8.d.APP_RECOMMENDED, Long.valueOf(new Date().getTime())));
                bVar2.f32700m.c(o1.f1589a);
                Unit unit = Unit.f21786a;
            } catch (Throwable th2) {
                h.a aVar3 = yr.h.f37737b;
                yr.i.a(th2);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreSelectionUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class e<T> implements yq.e {
        public e() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            BusinessStatus businessStatus;
            String str;
            jm.b it = (jm.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            jm.a aVar = (jm.a) zr.z.v(it.f20431b);
            b bVar = b.this;
            try {
                h.a aVar2 = yr.h.f37737b;
                String str2 = null;
                if (aVar != null) {
                    businessStatus = aVar.h;
                } else {
                    businessStatus = null;
                }
                if (aVar == null || (str = aVar.f20422c) == null) {
                    str = "";
                }
                if (aVar != null) {
                    str2 = aVar.f20429k;
                }
                bVar.L5(businessStatus, new y8.a(str, str2, y8.d.USER_SELECTED, Long.valueOf(new Date().getTime())));
                Unit unit = Unit.f21786a;
            } catch (Throwable th2) {
                h.a aVar3 = yr.h.f37737b;
                yr.i.a(th2);
            }
        }
    }

    /* compiled from: StoreSelectionUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f32726b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f32726b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            v8.a<am.f, jm.c, jm.b, qm.f> aVar = b.this.f32695g;
            String str = this.f32726b;
            aVar.I0(5, str, str, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreSelectionUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<om.b, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ y8.d f32728b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(y8.d dVar) {
            super(1);
            this.f32728b = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(om.b bVar) {
            om.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.a(a0.a.k("updateStoreWithStoreApi : ", it.f26682b), new Object[0]);
            String str = it.f26682b;
            if (str == null) {
                str = "";
            }
            y8.a aVar = new y8.a(str, it.T, this.f32728b, Long.valueOf(new Date().getTime()));
            b bVar2 = b.this;
            bVar2.L5(it.P, aVar);
            bVar2.f32700m.c(o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull v8.a<am.f, jm.c, jm.b, qm.f> searchDataManager, @NotNull x8.a<qm.d, om.b> storeDataManager, @NotNull a0 featureFlagsConfiguration) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(searchDataManager, "searchDataManager");
        Intrinsics.checkNotNullParameter(storeDataManager, "storeDataManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f32695g = searchDataManager;
        this.h = storeDataManager;
        this.f32696i = featureFlagsConfiguration;
        this.f32700m = androidx.activity.b.l("create(...)");
    }

    @Override // um.a
    public final void A2(boolean z10) {
        boolean z11;
        int i10;
        long j10;
        y8.a P = this.f32695g.P();
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder o10 = a0.f.o("updateSelectedStore ", P.f36720a, " : ");
        y8.d dVar = P.f36722c;
        o10.append(dVar);
        boolean z12 = false;
        c0488a.a(o10.toString(), new Object[0]);
        String str = P.f36720a;
        if (str.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            K5("update_selected_store_empty", "");
            return;
        }
        if (dVar == null) {
            i10 = -1;
        } else {
            i10 = a.f32701a[dVar.ordinal()];
        }
        tr.b<o1> bVar = this.f32700m;
        if (i10 != 1) {
            if (i10 == 2) {
                if (z10) {
                    M5(str);
                    bVar.c(o1.f1589a);
                    return;
                }
                long time = new Date().getTime();
                Long l10 = P.f36723d;
                if (l10 != null) {
                    j10 = l10.longValue();
                } else {
                    j10 = 0;
                }
                if (((time - j10) / 3600000) % 24 >= 24) {
                    z12 = true;
                }
                if (z12) {
                    K5("update_selected_store", str);
                    return;
                } else {
                    N5(str, y8.d.APP_RECOMMENDED);
                    return;
                }
            }
            return;
        }
        if (z10) {
            M5(str);
        } else {
            N5(str, y8.d.USER_SELECTED);
        }
        bVar.c(o1.f1589a);
    }

    @Override // um.a
    @NotNull
    public final hr.a0 C2() {
        tr.b<o1> bVar = this.f32700m;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // um.a
    @NotNull
    public final wq.j G4(String str, @NotNull String key, String str2) {
        boolean z10;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            key = "update_selected_store_empty";
        }
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = this.f32695g;
        if (str2 == null) {
            return aVar.H0(key);
        }
        f0 H0 = aVar.H0(key);
        um.d dVar = new um.d(this, str);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        H0.getClass();
        m0 m0Var = new m0(new l0(new hr.l(H0, dVar, iVar, hVar)));
        Intrinsics.checkNotNullExpressionValue(m0Var, "share(...)");
        f0 f0Var = new f0(or.b.a(aVar.a(), m0Var), um.e.f32732a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        wq.j q10 = wq.j.q(new hr.s(m0Var, aj.t.f1128w), f0Var);
        Intrinsics.checkNotNullExpressionValue(q10, "merge(...)");
        return q10;
    }

    public final void I5(dr.s sVar) {
        dr.s o10 = sVar.k(this.f14801b).o(this.f14800a);
        j jVar = new j(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = o10.h(jVar, iVar, hVar, hVar).g(new k(this)).l();
        cr.f fVar = new cr.f(new l7.q(this, 11));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }

    public final int J5(boolean z10) {
        ArrayList a10;
        if (z10) {
            qm.f fVar = this.f32697j;
            if (fVar != null && (a10 = fVar.a()) != null) {
                return a10.size();
            }
            return this.f32699l * 20;
        }
        this.f32699l = 0;
        this.f32697j = null;
        return 0;
    }

    public final void K5(String str, String str2) {
        boolean z10;
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = this.f32695g;
        h0 r10 = aVar.H0(str).r(this.f14801b);
        wq.o oVar = this.f14800a;
        s0 x10 = r10.x(oVar);
        Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
        or.a.a(or.c.h(x10, null, null, new d(), 3), this.f14805f);
        if (str2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str2 = null;
        }
        dr.s o10 = aVar.I0(1, str, str2, true).o(oVar);
        Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
        I5(o10);
    }

    public final void L5(BusinessStatus businessStatus, @NotNull y8.a store) {
        int i10;
        Intrinsics.checkNotNullParameter(store, "store");
        if (businessStatus == null) {
            i10 = -1;
        } else {
            i10 = a.f32702b[businessStatus.ordinal()];
        }
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = this.f32695g;
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                aVar.x0();
                return;
            }
            return;
        }
        aVar.w0(store);
    }

    public final void M5(String str) {
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = this.f32695g;
        h0 r10 = aVar.H0(str).r(this.f14801b);
        wq.o oVar = this.f14800a;
        new hr.l(r10.x(oVar), new e(), ar.a.f6229d, ar.a.f6228c);
        dr.s o10 = aVar.I0(5, str, str, true).o(oVar);
        Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
        F5(o10, o.c.RETRY, new f(str));
    }

    public final void N5(String str, y8.d dVar) {
        x8.a<qm.d, om.b> aVar = this.h;
        h0 r10 = aVar.a(str).r(this.f14801b);
        wq.o oVar = this.f14800a;
        s0 x10 = r10.x(oVar);
        Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
        or.a.a(or.c.h(x10, null, null, new g(dVar), 3), this.f14805f);
        dr.s o10 = aVar.e(str, true, true).o(oVar);
        Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
        I5(o10);
    }

    @Override // um.a
    @NotNull
    public final y8.a P() {
        return this.f32695g.P();
    }

    @Override // um.a
    public final void R4(Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, boolean z10) {
        a.b bVar;
        ArrayList arrayList;
        if (!z10) {
            qm.f fVar = this.f32697j;
            if (fVar != null) {
                arrayList = fVar.a();
            } else {
                arrayList = null;
            }
            if (!lj.h.c(arrayList)) {
                this.f32697j = null;
            }
        }
        if (!Intrinsics.a(str3, this.f32698k)) {
            this.f32697j = null;
            this.f32698k = str3;
        }
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = this.f32695g;
        a.b.C0473a c0473a = a.b.Companion;
        boolean E = this.f32696i.E();
        c0473a.getClass();
        if (E) {
            bVar = a.b.KILOMETERS;
        } else {
            bVar = a.b.MILES;
        }
        F5(aVar.y0(bool, bool2, bVar, str, str2, str3, str4, J5(z10)), o.c.RETRY, new c(bool, bool2, str, str2, str3, str4, z10));
    }

    @Override // um.a
    @NotNull
    public final h0 V0() {
        wq.j<qm.f> C0 = this.f32695g.C0();
        um.f fVar = new um.f(this);
        C0.getClass();
        h0 r10 = new hr.l(new f0(C0, fVar), new um.g(this), ar.a.f6229d, ar.a.f6228c).x(this.f14800a).r(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        return r10;
    }

    @Override // um.a
    @NotNull
    public final wq.j<y8.a> X2() {
        return this.f32695g.E0();
    }

    @Override // um.a
    @NotNull
    public final h0 d1() {
        wq.j<qm.f> p02 = this.f32695g.p0();
        h hVar = new h(this);
        p02.getClass();
        h0 r10 = new hr.l(new f0(p02, hVar), new i(this), ar.a.f6229d, ar.a.f6228c).x(this.f14800a).r(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        return r10;
    }

    @Override // um.a
    public final void f1(@NotNull String l2Id, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, Integer num, boolean z10) {
        a.b bVar;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        if (!z10) {
            qm.f fVar = this.f32697j;
            if (fVar != null) {
                arrayList = fVar.a();
            } else {
                arrayList = null;
            }
            if (!lj.h.c(arrayList)) {
                this.f32697j = null;
            }
        }
        if (!Intrinsics.a(str2, this.f32698k)) {
            this.f32697j = null;
            this.f32698k = str2;
        }
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = this.f32695g;
        a.b.C0473a c0473a = a.b.Companion;
        boolean E = this.f32696i.E();
        c0473a.getClass();
        if (E) {
            bVar = a.b.KILOMETERS;
        } else {
            bVar = a.b.MILES;
        }
        F5(aVar.q0(l2Id, str, str2, bVar, str3, str4, str5, str6, str7, str8, bool, num, J5(z10)), o.c.RETRY, new C0459b(l2Id, str, str2, str3, str4, str5, str6, str7, str8, bool, num, z10));
    }

    @Override // um.a
    public final void s3(@NotNull qm.g storeListItem) {
        int i10;
        Intrinsics.checkNotNullParameter(storeListItem, "storeListItem");
        vt.a.f33658a.a("selectStore " + storeListItem + " , " + storeListItem.f28577l, new Object[0]);
        String str = storeListItem.f28576k;
        if (str == null) {
            return;
        }
        BusinessStatus businessStatus = storeListItem.f28577l;
        if (businessStatus == null) {
            i10 = -1;
        } else {
            i10 = a.f32702b[businessStatus.ordinal()];
        }
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = this.f32695g;
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                aVar.x0();
                return;
            }
            return;
        }
        aVar.w0(new y8.a(str, storeListItem.f28567a, y8.d.USER_SELECTED, Long.valueOf(new Date().getTime())));
    }
}
