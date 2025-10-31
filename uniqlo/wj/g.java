package wj;

import an.i1;
import an.o1;
import ar.a;
import gk.o;
import hr.a0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.a;
import xl.q0;

/* compiled from: BarcodeReaderUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g extends gk.a implements wj.f {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f34313g;

    @NotNull
    public final q8.w h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final q8.b f34314i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final p7.a<xl.b> f34315j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> f34316k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final tr.b<List<xj.a>> f34317l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f34318m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f34319n;

    /* compiled from: BarcodeReaderUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements yq.j {
        public a() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            xl.b it = (xl.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return g.this.f34314i.g(it.f35806a).d(wq.p.f(it));
        }
    }

    /* compiled from: BarcodeReaderUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            g.this.B3();
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T, R> implements yq.j {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f34323b;

        public c(String str) {
            this.f34323b = str;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            String it = (String) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            if (kotlin.text.n.k(it)) {
                it = null;
            }
            return g.this.f34315j.f0(it, this.f34323b, true);
        }
    }

    /* compiled from: BarcodeReaderUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            g.this.C5(new gk.o(it, gk.p.a(it), gk.p.b(it, o.a.BASKET), null, o.c.UNDEFINED, 8));
        }
    }

    /* compiled from: BarcodeReaderUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class e<T> implements yq.e {
        public e() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            g.this.D5();
        }
    }

    /* compiled from: BarcodeReaderUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f34327b;

        /* compiled from: BarcodeReaderUseCaseImpl.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f34328a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.SCAN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f34328a = iArr;
            }
        }

        public f(String str) {
            this.f34327b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            o.a b9;
            o.c cVar;
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b9 = gk.p.b(it, o.a.DEFAULT);
            if (a.f34328a[b9.ordinal()] == 1) {
                cVar = o.c.UNDEFINED;
            } else {
                cVar = o.c.RETRY;
            }
            String str = this.f34327b;
            g gVar = g.this;
            gVar.C5(new gk.o(it, null, b9, new i(gVar, str), cVar, 2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull String conciergeUrlPrefix, @NotNull q8.w commonPreferencesDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull p7.a<xl.b> basketDataManager, @NotNull r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> productDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(conciergeUrlPrefix, "conciergeUrlPrefix");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(basketDataManager, "basketDataManager");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        this.f34313g = conciergeUrlPrefix;
        this.h = commonPreferencesDataManager;
        this.f34314i = accountPreferencesDataManager;
        this.f34315j = basketDataManager;
        this.f34316k = productDataManager;
        this.f34317l = androidx.activity.b.l("create(...)");
        this.f34319n = androidx.activity.b.l("create(...)");
    }

    @Override // wj.f
    public final void B3() {
        F5(this.f34316k.f(), o.c.RETRY, new b());
    }

    @Override // wj.f
    @NotNull
    public final wq.j<xl.b> C() {
        a0 g0 = this.f34315j.g0();
        a aVar = new a();
        g0.getClass();
        hr.x xVar = new hr.x(g0, aVar);
        Intrinsics.checkNotNullExpressionValue(xVar, "flatMapSingle(...)");
        return xVar;
    }

    @Override // wj.f
    public final void M3(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!kotlin.text.n.p(url, this.f34313g)) {
            C5(new gk.o(new IllegalArgumentException("Not valid qr code from concierge app"), null, o.a.SCAN_QR, null, null, 26));
            return;
        }
        String n10 = kotlin.text.n.n(kotlin.text.r.O(url, "basket_id=", ""), "-", "");
        ir.k f10 = this.f34314i.f();
        c cVar = new c(n10);
        f10.getClass();
        xq.b m4 = new ir.i(f10, cVar).f(new s7.c(this, 6)).k(this.f14801b).o(this.f14800a).g(new d()).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // wj.f
    public final void Q1(@NotNull String barcode) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        dr.s o10 = a.C0406a.a(this.f34316k, barcode, this.h.e(), 2).k(this.f14801b).o(this.f14800a);
        e eVar = new e();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = o10.h(eVar, iVar, hVar, hVar).g(new f(barcode)).l();
        cr.f fVar = new cr.f(new l7.b(this, 10));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }

    @Override // wj.f
    @NotNull
    public final String a() {
        return this.h.a();
    }

    @Override // gk.a, gk.d0
    public final void dispose() {
        this.f34318m = false;
        super.dispose();
    }

    @Override // wj.f
    @NotNull
    public final wq.j<xj.a> m3() {
        return this.f34316k.s();
    }

    @Override // wj.f
    public final void s4() {
        gk.a.G5(this, this.f34316k.z(), null, 3);
    }

    @Override // wj.f
    @NotNull
    public final a0 v() {
        tr.b<o1> bVar = this.f34319n;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // wj.f
    @NotNull
    public final a0 v1() {
        if (!this.f34318m) {
            this.f34318m = true;
            xq.b v4 = this.f34316k.p().x(this.f14800a).r(this.f14801b).v(new h(this), ar.a.f6230e, ar.a.f6228c);
            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
            or.a.a(v4, this.f14805f);
        }
        tr.b<List<xj.a>> bVar = this.f34317l;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }
}
