package tl;

import an.a0;
import an.o1;
import androidx.lifecycle.k;
import androidx.lifecycle.z;
import com.fastretailing.data.common.SpaException;
import com.fastretailing.uqpay.exceptions.NetworkNotAvailableException;
import gk.o;
import hr.s0;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: StoreModeViewModel.kt */
/* loaded from: classes2.dex */
public final class j extends rj.a implements androidx.lifecycle.q {

    @NotNull
    public final tr.b<tl.a> A;

    @NotNull
    public final tr.b<o1> B;

    @NotNull
    public final tr.b<o1> C;

    @NotNull
    public final tr.b<o1> D;

    @NotNull
    public final tr.b<o1> E;

    @NotNull
    public final tr.b<a> F;

    @NotNull
    public final tr.b<o1> G;

    @NotNull
    public final tr.b<ul.a> H;

    @NotNull
    public final tr.b<gk.n> I;

    @NotNull
    public final tr.b<o1> J;

    @NotNull
    public final tr.b<o1> K;

    @NotNull
    public final tr.b<o1> L;

    @NotNull
    public final tr.b<y9.g> M;

    @NotNull
    public final tr.b<y9.g> N;

    @NotNull
    public final h1.n O;

    @NotNull
    public final h1.n P;
    public boolean Q;
    public Long R;
    public String S;

    @NotNull
    public final xq.a T;
    public Runnable U;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final tl.c f31740p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final il.a f31741q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final hj.b f31742r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final a0 f31743s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final hj.j f31744t;

    @NotNull
    public final h9.q u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final wq.o f31745v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final wq.o f31746w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.a<List<tl.a>> f31747x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f31748y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<tl.a> f31749z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: StoreModeViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ONBOARDING = new a("ONBOARDING", 0);
        public static final a MEMBERSHIP = new a("MEMBERSHIP", 1);

        private static final /* synthetic */ a[] $values() {
            return new a[]{ONBOARDING, MEMBERSHIP};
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

    /* compiled from: StoreModeViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Long, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Long l10) {
            Long it = l10;
            Intrinsics.checkNotNullParameter(it, "it");
            j.this.E.c(o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<Throwable, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            o.a b9;
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof NetworkNotAvailableException) {
                com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException networkNotAvailableException = new com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException(null);
                o.b a10 = gk.p.a(networkNotAvailableException);
                b9 = gk.p.b(networkNotAvailableException, o.a.DEFAULT);
                j jVar = j.this;
                jVar.I.c(jVar.w(new gk.o(it, a10, b9, new k(jVar), o.c.RETRY)));
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            boolean z10;
            ul.a aVar;
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            boolean z11 = it instanceof SpaException;
            j jVar = j.this;
            if (z11) {
                Integer num = ((SpaException) it).f7983b;
                if (num != null && num.intValue() == 200) {
                    aVar = ul.a.REQUIRE_LOGIN;
                } else if (num != null && num.intValue() == 449) {
                    aVar = ul.a.PAYMENT_AMOUNT;
                } else {
                    if ((num != null && num.intValue() == 465) || (num != null && num.intValue() == 665)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        aVar = ul.a.PRODUCT_QUANTITY;
                    } else {
                        aVar = ul.a.DEFAULT;
                    }
                }
                jVar.H.c(aVar);
                return;
            }
            if (it instanceof com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException) {
                jVar.H.c(ul.a.DEFAULT);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull tl.c storeModeUseCase, @NotNull il.a membershipUseCase, @NotNull hj.b appsFlyerManager, @NotNull a0 featureFlagsConfiguration, @NotNull hj.j firebaseAnalyticsManager, @NotNull h9.q paymentDataManager, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        super(storeModeUseCase);
        Intrinsics.checkNotNullParameter(storeModeUseCase, "storeModeUseCase");
        Intrinsics.checkNotNullParameter(membershipUseCase, "membershipUseCase");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(paymentDataManager, "paymentDataManager");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f31740p = storeModeUseCase;
        this.f31741q = membershipUseCase;
        this.f31742r = appsFlyerManager;
        this.f31743s = featureFlagsConfiguration;
        this.f31744t = firebaseAnalyticsManager;
        this.u = paymentDataManager;
        this.f31745v = observeOnScheduler;
        this.f31746w = subscribeOnScheduler;
        tr.a<List<tl.a>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f31747x = D;
        this.f31748y = androidx.activity.b.l("create(...)");
        this.f31749z = androidx.activity.b.l("create(...)");
        this.A = androidx.activity.b.l("create(...)");
        this.B = androidx.activity.b.l("create(...)");
        this.C = androidx.activity.b.l("create(...)");
        this.D = androidx.activity.b.l("create(...)");
        this.E = androidx.activity.b.l("create(...)");
        this.F = androidx.activity.b.l("create(...)");
        this.G = androidx.activity.b.l("create(...)");
        this.H = androidx.activity.b.l("create(...)");
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        this.K = androidx.activity.b.l("create(...)");
        this.L = androidx.activity.b.l("create(...)");
        this.M = androidx.activity.b.l("create(...)");
        this.N = androidx.activity.b.l("create(...)");
        this.O = new h1.n(true);
        this.P = new h1.n(true);
        this.T = new xq.a();
    }

    public static final tl.a x(j jVar, ul.b bVar) {
        jVar.getClass();
        String str = bVar.f32672a;
        String str2 = bVar.f32674c;
        String str3 = bVar.h;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = bVar.f32679i;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = bVar.f32681k;
        if (str5 == null) {
            str5 = "";
        }
        List list = bVar.f32682l;
        if (list == null) {
            list = b0.f39229a;
        }
        List list2 = list;
        List list3 = bVar.f32683m;
        if (list3 == null) {
            list3 = b0.f39229a;
        }
        return new tl.a(str, str2, str3, str4, str5, list2, list3, bVar.f32686p, bVar.f32687q);
    }

    public final void A(boolean z10) {
        String str;
        long j10;
        this.R = null;
        tl.c cVar = this.f31740p;
        cVar.n3();
        List<tl.a> F = this.f31747x.F();
        if (F != null) {
            cVar.a1(F, false);
        }
        hj.j jVar = this.f31744t;
        if (z10) {
            str = "by_app";
        } else {
            str = "by_customer";
        }
        String str2 = str;
        String str3 = this.S;
        if (str3 != null) {
            Long g4 = kotlin.text.m.g(str3);
            if (g4 != null) {
                j10 = g4.longValue();
            } else {
                j10 = 0;
            }
            hj.j.t(jVar, "personal_check_out", "in-store_mode_terminated", str2, null, null, null, Long.valueOf(j10), null, null, null, null, null, null, null, null, null, null, null, null, 1048504);
            return;
        }
        Intrinsics.k("storeId");
        throw null;
    }

    public final void B() {
        boolean z10 = this.P.f15069b;
        tr.b<a> bVar = this.F;
        if (z10) {
            bVar.c(a.ONBOARDING);
            return;
        }
        if (!this.Q) {
            bVar.c(a.MEMBERSHIP);
        } else {
            if (!this.u.q().isEnabled()) {
                this.H.c(ul.a.UQ_PAY_STATUS);
                return;
            }
            xq.b m4 = this.f31740p.N1().k(this.f31745v).o(this.f31746w).f(new l7.b(this, 14)).g(new d()).l().m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, this.f29715i);
        }
    }

    @z(k.a.ON_PAUSE)
    public final void clearTimer() {
        this.T.d();
    }

    @z(k.a.ON_RESUME)
    public final void updateStatus() {
        this.P.s(this.u.q().isUnregistered());
        y();
        z();
    }

    public final void y() {
        long currentTimeMillis;
        long currentTimeMillis2 = System.currentTimeMillis();
        Long l10 = this.R;
        if (l10 != null) {
            currentTimeMillis = l10.longValue();
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        s0 x10 = wq.j.z(Math.max(10800000 - (currentTimeMillis2 - currentTimeMillis), 0L), TimeUnit.MILLISECONDS).r(this.f31745v).x(this.f31746w);
        Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
        or.a.a(or.c.h(x10, null, null, new b(), 3), this.T);
    }

    public final void z() {
        or.a.a(or.c.j(h9.q.g(this.u, true, 1), new c(), null, 2), this.f29715i);
    }
}
