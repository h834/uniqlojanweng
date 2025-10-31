package yj;

import an.i1;
import an.o1;
import ar.a;
import dr.p;
import dr.s;
import hr.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;
import wq.o;

/* compiled from: CartUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h extends gk.a implements c {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final p7.a<xl.b> f37576g;

    @NotNull
    public final q8.b h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final w f37577i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final hj.b f37578j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f37579k;

    /* compiled from: CartUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xl.b it = (xl.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            h hVar = h.this;
            xq.b m4 = hVar.h.g(it.f35806a).m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, hVar.f14805f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull p7.a<xl.b> basketDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull w commonPreferencesDataManager, @NotNull hj.b appsFlyerManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(basketDataManager, "basketDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        this.f37576g = basketDataManager;
        this.h = accountPreferencesDataManager;
        this.f37577i = commonPreferencesDataManager;
        this.f37578j = appsFlyerManager;
        this.f37579k = androidx.activity.b.l("create(...)");
    }

    @Override // yj.c
    @NotNull
    public final wq.j<xl.b> C() {
        a0 g0 = this.f37576g.g0();
        a aVar = new a();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        g0.getClass();
        hr.l lVar = new hr.l(g0, aVar, iVar, hVar);
        Intrinsics.checkNotNullExpressionValue(lVar, "doOnNext(...)");
        return lVar;
    }

    @Override // yj.c
    public final void M0(@NotNull String currency, @NotNull String productName, @NotNull String productId, float f10, @NotNull String l2Id, String str, String str2, String str3, String str4, @NotNull String communicationCode, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        ir.k f11 = this.h.f();
        e eVar = new e(this, productId, l2Id, communicationCode, str, str2, str3, str4, str5, str6, str7, productName);
        f11.getClass();
        s o10 = new ir.i(f11, eVar).f(new d(this, currency, 1, productName, productId, f10, 0)).k(this.f14801b).o(this.f14800a);
        f fVar = new f(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        p l10 = o10.h(fVar, iVar, hVar, hVar).g(new g(this)).l();
        cr.f fVar2 = new cr.f(new s7.c(this, 7));
        l10.b(fVar2);
        Intrinsics.checkNotNullExpressionValue(fVar2, "subscribe(...)");
        or.a.a(fVar2, this.f14805f);
    }

    @Override // yj.c
    public final void V() {
        gk.a.G5(this, this.f37577i.V(), null, 3);
    }

    @Override // yj.c
    @NotNull
    public final wq.j<Boolean> n() {
        return this.f37577i.n();
    }

    @Override // yj.c
    @NotNull
    public final a0 v() {
        tr.b<o1> bVar = this.f37579k;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }
}
