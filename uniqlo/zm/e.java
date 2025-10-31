package zm;

import an.i1;
import android.app.Application;
import android.content.Intent;
import com.uniqlo.ja.catalogue.view.mobile.startupconsent.StartupConsentActivity;
import hr.a0;
import hr.f0;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import l7.a;
import org.jetbrains.annotations.NotNull;
import q8.w;
import q8.x0;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e extends gk.a implements zm.d {

    /* renamed from: g, reason: collision with root package name */
    public final int f39075g;

    @NotNull
    public final zm.c h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final a8.f f39076i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f39077j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final z7.a<kk.a, Integer, ik.a> f39078k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final l7.a<hl.b, tj.a> f39079l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final q8.b f39080m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final w f39081n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final g9.h f39082o;

    /* renamed from: p, reason: collision with root package name */
    public zm.a f39083p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f39084q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f39085r;

    /* renamed from: s, reason: collision with root package name */
    public Boolean f39086s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f39087t;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: StartupUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Withdrawn = new a("Withdrawn", 0);
        public static final a ForceUpdate = new a("ForceUpdate", 1);
        public static final a MaintenanceMode = new a("MaintenanceMode", 2);
        public static final a Green = new a("Green", 3);

        private static final /* synthetic */ a[] $values() {
            return new a[]{Withdrawn, ForceUpdate, MaintenanceMode, Green};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private a(String str, int i10) {
        }

        @NotNull
        public static fs.a<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: StartupUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f39089b;

        public b(boolean z10) {
            this.f39089b = z10;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            Boolean bool = Boolean.TRUE;
            e eVar = e.this;
            eVar.f39086s = bool;
            eVar.f39087t.c(Boolean.FALSE);
            eVar.C5(new gk.o(it, null, null, new k(eVar, this.f39089b), null, 22));
        }
    }

    /* compiled from: StartupUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f39090a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f39091b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ e f39092c;

        public c(e eVar, boolean z10, boolean z11) {
            this.f39090a = z10;
            this.f39091b = z11;
            this.f39092c = eVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            String str = (String) obj;
            e eVar = this.f39092c;
            boolean z10 = this.f39090a;
            if (z10) {
                Intrinsics.c(str);
                if (kotlin.text.n.p(str, "2") && !this.f39091b) {
                    vt.a.f33658a.a("--- old PLST member id: ".concat(str), new Object[0]);
                    eVar.f39081n.h0(str);
                    eVar.I5(z10, true);
                    return;
                }
            }
            Intrinsics.c(str);
            eVar.getClass();
            vt.a.f33658a.a("--- startAfterMemberIdRetrieved: ".concat(str), new Object[0]);
            dr.p l10 = eVar.f39078k.e(true).l();
            wq.o oVar = eVar.f14800a;
            dr.s o10 = l10.o(oVar);
            wq.o oVar2 = eVar.f14801b;
            xq.b m4 = o10.k(oVar2).m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            xq.a aVar = eVar.f14805f;
            or.a.a(m4, aVar);
            xq.b m7 = a.C0288a.a(eVar.f39079l, false, true, false, false, 13).o(oVar).k(oVar2).g(new t(eVar)).f(new l7.q(eVar, 12)).l().m();
            Intrinsics.checkNotNullExpressionValue(m7, "subscribe(...)");
            or.a.a(m7, aVar);
            w wVar = eVar.f39081n;
            ir.k zipWith = wVar.H0();
            ir.k other = wVar.U();
            Intrinsics.checkNotNullParameter(zipWith, "$this$zipWith");
            Intrinsics.checkNotNullParameter(other, "other");
            aj.t tVar = aj.t.u;
            zipWith.getClass();
            wq.p m10 = wq.p.m(zipWith, other, tVar);
            Intrinsics.checkNotNullExpressionValue(m10, "zipWith(other, BiFunction { t, u -> Pair(t, u) })");
            xq.b m11 = new ir.i(m10, new v(eVar, str)).l().o(oVar).k(oVar2).m();
            Intrinsics.checkNotNullExpressionValue(m11, "subscribe(...)");
            or.a.a(m11, aVar);
        }
    }

    /* compiled from: StartupUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d<T, R> implements yq.j {
        public d() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            zm.a it = (zm.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            e eVar = e.this;
            w wVar = eVar.f39081n;
            return wq.b.j(eVar.f39081n.D(it.S), wVar.X(it.R), wVar.f0(it.T)).l();
        }
    }

    /* compiled from: StartupUseCaseImpl.kt */
    /* renamed from: zm.e$e, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0551e<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public static final C0551e<T> f39094a = new C0551e<>();

        @Override // yq.k
        public final boolean test(Object obj) {
            return ((Boolean) obj).booleanValue();
        }
    }

    /* compiled from: StartupUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.e {
        public f() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ((Boolean) obj).booleanValue();
            e eVar = e.this;
            if (Intrinsics.a(eVar.f39086s, Boolean.TRUE)) {
                eVar.p1(false);
            }
        }
    }

    /* compiled from: StartupUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class g<T, R> implements yq.j {
        public g() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            tj.a account = (tj.a) obj;
            Intrinsics.checkNotNullParameter(account, "account");
            vt.a.f33658a.a(a0.a.k("StartupUseCaseImpl linkage payStatus = ", account.f31714f), new Object[0]);
            boolean z10 = account.f31711c;
            e eVar = e.this;
            if (z10) {
                dr.h o10 = eVar.f39080m.o(account.f31710b);
                q8.b bVar = eVar.f39080m;
                return o10.c(bVar.r(true)).c(bVar.h(account.f31712d));
            }
            return eVar.f39080m.b().c(eVar.f39080m.a());
        }
    }

    /* compiled from: StartupUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class h<T, R> implements yq.j {

        /* compiled from: StartupUseCaseImpl.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f39098a;

            static {
                int[] iArr = new int[x0.values().length];
                try {
                    iArr[x0.DEFAULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[x0.FIRST_TIME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f39098a = iArr;
            }
        }

        public h() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            x0 it = (x0) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            int i10 = a.f39098a[it.ordinal()];
            e eVar = e.this;
            if (i10 != 1) {
                if (i10 != 2) {
                    return dr.f.f12276a;
                }
                return eVar.f39081n.a0(x0.NORMAL);
            }
            return eVar.f39081n.a0(x0.FIRST_TIME);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, int i10, @NotNull zm.c startupHelper, @NotNull a8.f devicesDataManager, @NotNull s8.a<zm.a> remoteConfigDataManager, @NotNull z7.a<kk.a, Integer, ik.a> couponDataManager, @NotNull l7.a<hl.b, tj.a> accountDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull w commonPreferencesDataManager, @NotNull g9.h paymentHelper) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(startupHelper, "startupHelper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(couponDataManager, "couponDataManager");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        this.f39075g = i10;
        this.h = startupHelper;
        this.f39076i = devicesDataManager;
        this.f39077j = remoteConfigDataManager;
        this.f39078k = couponDataManager;
        this.f39079l = accountDataManager;
        this.f39080m = accountPreferencesDataManager;
        this.f39081n = commonPreferencesDataManager;
        this.f39082o = paymentHelper;
        this.f39085r = androidx.activity.b.l("create(...)");
        this.f39087t = androidx.activity.b.l("create(...)");
    }

    public final void I5(boolean z10, boolean z11) {
        wq.p<String> v4 = this.f39076i.v(z11);
        b bVar = new b(z10);
        v4.getClass();
        ir.q qVar = new ir.q(new ir.d(v4, bVar));
        wq.o oVar = this.f14800a;
        Objects.requireNonNull(oVar, "scheduler is null");
        xq.b d5 = new fr.g(new fr.h(qVar, oVar).c(this.f14801b), new c(this, z10, z11)).d(ar.a.f6229d, ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(d5, "subscribe(...)");
        or.a.a(d5, this.f14805f);
    }

    public final ir.h J5() {
        ir.k k10 = this.f39080m.k();
        yq.j jVar = j.f39104a;
        k10.getClass();
        ir.n nVar = new ir.n(k10, jVar);
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        ir.h hVar = new ir.h(new ir.h(nVar, new l(this)), new m(this));
        Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
        return hVar;
    }

    @Override // zm.d
    public final void K1() {
        zm.c cVar = this.h;
        cVar.getClass();
        Application application = cVar.f39074a;
        Intent intent = new Intent(application, (Class<?>) StartupConsentActivity.class);
        intent.setFlags(268468224);
        application.startActivity(intent);
    }

    public final ir.d K5() {
        s8.a<zm.a> aVar = this.f39077j;
        or.a.a(or.c.h(aVar.a(), null, null, new o(this), 3), this.f14805f);
        ir.n x10 = aVar.x();
        p pVar = new p(this);
        x10.getClass();
        ir.d dVar = new ir.d(new ir.f(new ir.e(x10, pVar), new q(this)), new r(this));
        Intrinsics.checkNotNullExpressionValue(dVar, "doOnError(...)");
        return dVar;
    }

    @Override // zm.d
    public final void X3() {
        xq.b m4 = new ir.i(new ir.r(K5(), null, new zm.a(null, null, null, null, 0, null, -1)), new d()).o(this.f14800a).k(this.f14801b).m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // zm.d
    @NotNull
    public final a0 n5() {
        tr.b<String> bVar = this.f39085r;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // zm.d
    public final void p1(boolean z10) {
        this.f39086s = Boolean.FALSE;
        xq.a aVar = this.f14805f;
        aVar.d();
        xq.b d5 = new hr.o(new hr.s(this.f14802c.f1515b.j(), C0551e.f39094a)).d(new f(), ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(d5, "subscribe(...)");
        or.a.a(d5, aVar);
        f0 j10 = this.f39079l.j();
        g gVar = new g();
        j10.getClass();
        xq.b m4 = new hr.v(j10, gVar).m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, aVar);
        ir.k l02 = this.f39081n.l0();
        h hVar = new h();
        l02.getClass();
        xq.b m7 = new ir.i(l02, hVar).o(this.f14800a).k(this.f14801b).m();
        Intrinsics.checkNotNullExpressionValue(m7, "subscribe(...)");
        or.a.a(m7, aVar);
        I5(z10, false);
        xq.b m10 = this.f39082o.f14693a.f().m();
        Intrinsics.checkNotNullExpressionValue(m10, "subscribe(...)");
        or.a.a(m10, aVar);
    }

    @Override // zm.d
    @NotNull
    public final ir.r t4() {
        ir.r rVar = new ir.r(new ir.n(J5(), n.f39109a), new a0.a(), null);
        Intrinsics.checkNotNullExpressionValue(rVar, "onErrorReturn(...)");
        return rVar;
    }

    @Override // zm.d
    public final void x() {
        if (!this.f39084q) {
            ir.p g4 = J5().k(this.f14800a).g(this.f14801b);
            Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
            or.a.a(or.c.d(g4, zm.g.f39100a, new zm.h(this)), this.f14805f);
        }
    }
}
