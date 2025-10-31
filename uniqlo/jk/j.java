package jk;

import an.i1;
import ar.a;
import com.fastretailing.data.coupon.entity.CouponOrder;
import com.fastretailing.data.coupon.entity.CouponSortBy;
import gk.o;
import hr.f0;
import hr.h0;
import java.util.ArrayList;
import java.util.Objects;
import jj.n60;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import l7.a;
import org.jetbrains.annotations.NotNull;
import q8.i0;

/* compiled from: CouponListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class j extends gk.a implements jk.e {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final z7.a<kk.a, Integer, ik.a> f20348g;

    @NotNull
    public final a8.f h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final l7.a<hl.b, tj.a> f20349i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final q8.b f20350j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final q8.w f20351k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final hj.b f20352l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f20353m;

    /* compiled from: CouponListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public static final a<T> f20354a = new a<>();

        @Override // yq.k
        public final boolean test(Object obj) {
            tj.a it = (tj.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return it.f31711c;
        }
    }

    /* compiled from: CouponListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T, R> implements yq.j {
        public b() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            tj.a it = (tj.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return j.this.f20348g.f(null, CouponOrder.DESCENDING, CouponSortBy.PRIORITY, null, null, Boolean.TRUE, true);
        }
    }

    /* compiled from: CouponListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            j.this.y2();
            return Unit.f21786a;
        }
    }

    /* compiled from: CouponListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d<T, R> implements yq.j {
        public d() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            tj.a account = (tj.a) obj;
            Intrinsics.checkNotNullParameter(account, "account");
            boolean z10 = account.f31711c;
            j jVar = j.this;
            if (z10) {
                dr.h o10 = jVar.f20350j.o(account.f31710b);
                q8.b bVar = jVar.f20350j;
                return new gr.a(o10.c(bVar.r(true)).c(bVar.h(account.f31712d)), wq.j.p(Boolean.valueOf(z10)));
            }
            return new gr.a(jVar.f20350j.b().c(jVar.f20350j.a()), wq.j.p(Boolean.valueOf(z10)));
        }
    }

    /* compiled from: CouponListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class e<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final e<T, R> f20358a = new e<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            zm.a it = (zm.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(it.V);
        }
    }

    /* compiled from: CouponListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public static final f<T> f20359a = new f<>();

        @Override // yq.k
        public final boolean test(Object obj) {
            tj.a it = (tj.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return it.f31711c;
        }
    }

    /* compiled from: CouponListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class g<T> implements yq.e {
        public g() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            tj.a it = (tj.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            j jVar = j.this;
            h0 r10 = jVar.f20348g.a().x(jVar.f14800a).r(jVar.f14801b);
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.c.h(r10, null, null, new o(jVar), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull z7.a<kk.a, Integer, ik.a> couponDataManager, @NotNull a8.f devicesDataManager, @NotNull l7.a<hl.b, tj.a> accountDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull q8.w commonPreferencesDataManager, @NotNull hj.b appsFlyerManager, @NotNull s8.a<zm.a> remoteConfigDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(couponDataManager, "couponDataManager");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        this.f20348g = couponDataManager;
        this.h = devicesDataManager;
        this.f20349i = accountDataManager;
        this.f20350j = accountPreferencesDataManager;
        this.f20351k = commonPreferencesDataManager;
        this.f20352l = appsFlyerManager;
        this.f20353m = remoteConfigDataManager;
    }

    @Override // jk.e
    public final void M() {
        xq.b m4 = a.C0288a.a(this.f20349i, false, false, false, false, 14).o(this.f14800a).k(this.f14801b).g(new l(this)).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // jk.e
    public final void P0() {
        fr.e c10 = new fr.g(new fr.c(this.f20349i.j().l(), f.f20359a), new g()).c(this.f14801b);
        wq.o oVar = this.f14800a;
        Objects.requireNonNull(oVar, "scheduler is null");
        new fr.h(c10, oVar);
    }

    @Override // jk.e
    @NotNull
    public final wq.j<Boolean> R1() {
        ir.n x10 = this.f20353m.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        wq.j l10 = new ir.n(new ir.r(x10, null, aVar), e.f20358a).l();
        Intrinsics.checkNotNullExpressionValue(l10, "toObservable(...)");
        return l10;
    }

    @Override // jk.e
    @NotNull
    public final dr.o b3() {
        dr.o k10 = this.f20348g.e(true).l().o(this.f14800a).k(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
        return k10;
    }

    @Override // jk.e
    @NotNull
    public final wq.j<Boolean> j() {
        wq.j m4 = this.f20349i.j().j().m(new d());
        Intrinsics.checkNotNullExpressionValue(m4, "flatMap(...)");
        return m4;
    }

    @Override // jk.e
    @NotNull
    public final dr.o p0(@NotNull String memberCouponId) {
        Intrinsics.checkNotNullParameter(memberCouponId, "memberCouponId");
        dr.o k10 = this.f20348g.p0(memberCouponId).l().o(this.f14800a).k(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
        return k10;
    }

    @Override // jk.e
    @NotNull
    public final hr.x s2(boolean z10) {
        f0 source1 = this.f20348g.c();
        wq.j<T> source2 = new ir.s(new ir.d(this.h.v(false).k(this.f14800a).g(this.f14801b), new m(this)), n.f20364a).l();
        Intrinsics.checkNotNullExpressionValue(source2, "toObservable(...)");
        f0 source3 = this.f20349i.j();
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        gk.f fVar = gk.f.f14820b;
        e10.getClass();
        hr.x xVar = new hr.x(new hr.k(new f0(e10, fVar), n60.f19180a), new i(z10, this));
        Intrinsics.checkNotNullExpressionValue(xVar, "flatMapSingle(...)");
        return xVar;
    }

    @Override // jk.e
    public final void y2() {
        fr.d dVar = new fr.d(new fr.c(this.f20349i.j().l(), a.f20354a), new b());
        Intrinsics.checkNotNullExpressionValue(dVar, "flatMapCompletable(...)");
        F5(dVar, o.c.RETRY, new c());
    }

    @Override // jk.e
    @NotNull
    public final wq.p<Long> z() {
        return this.f20351k.z();
    }

    @Override // jk.e
    @NotNull
    public final dr.o z0(@NotNull ArrayList usedList) {
        Intrinsics.checkNotNullParameter(usedList, "usedList");
        dr.a z02 = this.f20348g.z0(usedList);
        jk.f fVar = new jk.f(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.o k10 = new dr.p(z02.h(fVar, iVar, hVar, hVar).f(new i0(3, this, usedList)), jk.g.f20342a).f(new o7.b(this, 8)).o(this.f14800a).k(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
        return k10;
    }
}
