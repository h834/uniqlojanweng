package il;

import a8.z;
import an.a0;
import an.i1;
import an.i2;
import ar.a;
import c8.i;
import com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException;
import g9.h;
import gk.o;
import gk.p;
import h9.q;
import hr.f0;
import hr.x;
import ir.k;
import ir.n;
import ir.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import l7.a;
import n9.j;
import org.jetbrains.annotations.NotNull;
import q8.b;
import vt.a;
import yq.j;

/* compiled from: MembershipUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b extends gk.a implements il.a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final l7.a<hl.b, tj.a> f17049g;

    @NotNull
    public final q8.b h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final i<nk.e, nk.a> f17050i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final z f17051j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final n8.a<rl.i> f17052k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final i2 f17053l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final a0 f17054m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final h f17055n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f17056o;

    /* compiled from: MembershipUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17057a;

        static {
            int[] iArr = new int[sj.a.values().length];
            try {
                iArr[sj.a.ORDER_SETTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sj.a.EDIT_EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sj.a.CONFIRM_MYSIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[sj.a.GIFT_CARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[sj.a.SUBMITTED_REVIEW.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f17057a = iArr;
        }
    }

    /* compiled from: MembershipUseCaseImpl.kt */
    /* renamed from: il.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0238b<T> implements yq.e {
        public C0238b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b.this.D5();
        }
    }

    /* compiled from: MembershipUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f17060b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f17061c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f17062d;

        public c(boolean z10, boolean z11, boolean z12) {
            this.f17060b = z10;
            this.f17061c = z11;
            this.f17062d = z12;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            o.a aVar;
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof NetworkNotAvailableException) {
                aVar = o.a.OFFLINE;
            } else {
                aVar = o.a.LINKAGE;
            }
            o.c cVar = o.c.RETRY;
            boolean z10 = this.f17061c;
            boolean z11 = this.f17062d;
            b bVar = b.this;
            bVar.C5(new o(it, null, aVar, new il.c(bVar, this.f17060b, z10, z11), cVar, 2));
        }
    }

    /* compiled from: MembershipUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d<T, R> implements j {
        public d() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            tj.a account = (tj.a) obj;
            Intrinsics.checkNotNullParameter(account, "account");
            k j10 = b.this.h.j();
            il.d dVar = new il.d(account);
            j10.getClass();
            return new n(j10, dVar);
        }
    }

    /* compiled from: MembershipUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class e<T, R> implements j {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.j
        public final Object apply(Object obj) {
            boolean z10;
            n9.j jVar;
            wq.d y10;
            Pair pair = (Pair) obj;
            Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
            tj.a aVar = (tj.a) pair.f21784a;
            boolean booleanValue = ((Boolean) pair.f21785b).booleanValue();
            boolean a10 = Intrinsics.a(aVar.f31714f, n9.j.ENABLE.getText());
            b bVar = b.this;
            if (a10) {
                h hVar = bVar.f17055n;
                hVar.getClass();
                String deviceId = aVar.f31713e;
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
                hVar.f14693a.b(deviceId);
            } else {
                q qVar = bVar.f17055n.f14693a;
                if (qVar.f15694d) {
                    qVar.K.c(Boolean.FALSE);
                    qVar.f15694d = false;
                }
            }
            h hVar2 = bVar.f17055n;
            hVar2.getClass();
            String sub = aVar.f31712d;
            Intrinsics.checkNotNullParameter(sub, "sub");
            q qVar2 = hVar2.f14693a;
            qVar2.getClass();
            Intrinsics.checkNotNullParameter(sub, "sub");
            qVar2.f15697g = sub;
            h hVar3 = bVar.f17055n;
            hVar3.getClass();
            String ecMemberId = aVar.f31709a;
            Intrinsics.checkNotNullParameter(ecMemberId, "ecMemberId");
            hVar3.f14697e = ecMemberId;
            a.C0488a c0488a = vt.a.f33658a;
            StringBuilder sb2 = new StringBuilder("MembershipUseCaseImpl linkage hasLinkage = ");
            boolean z11 = aVar.f31711c;
            sb2.append(z11);
            sb2.append(", localLinkage = ");
            sb2.append(booleanValue);
            c0488a.a(sb2.toString(), new Object[0]);
            q qVar3 = hVar3.f14693a;
            q8.b bVar2 = bVar.h;
            String str = aVar.f31714f;
            if (z11) {
                dr.a c10 = bVar2.o(aVar.f31710b).c(bVar2.r(true)).c(bVar2.h(sub)).c(bVar2.q(str));
                if (str != null) {
                    n9.j.Companion.getClass();
                    jVar = j.a.a(str);
                } else {
                    jVar = null;
                }
                if (jVar == null) {
                    y10 = dr.f.f12276a;
                    Intrinsics.checkNotNullExpressionValue(y10, "complete(...)");
                } else {
                    n9.j q10 = qVar3.q();
                    n9.j moveNext = q10.moveNext(jVar);
                    c0488a.a("remote pay status : " + jVar + ", current " + q10 + ", new " + moveNext, new Object[0]);
                    y10 = qVar3.y(moveNext);
                }
                return new gr.a(c10.c(y10), wq.j.p(aVar));
            }
            if (booleanValue) {
                if (sub.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    dr.a c11 = a.C0288a.b(bVar.f17049g, bVar.f17054m.e1(), 1).o(bVar.f14800a).k(bVar.f14801b).l().f(new c8.q(bVar, 8)).c(b.a.a(bVar2, false, 3)).c(bVar.f17050i.b0());
                    i2 i2Var = bVar.f17053l;
                    i2Var.getClass();
                    dr.h hVar4 = new dr.h(new l7.q(i2Var, 13));
                    Intrinsics.checkNotNullExpressionValue(hVar4, "fromAction(...)");
                    return new gr.a(c11.c(hVar4).c(bVar2.b()).c(bVar2.r(false)).c(bVar2.a()).c(bVar2.q(str)).c(qVar3.H()), wq.j.p(aVar));
                }
            }
            return new gr.a(bVar2.b().c(bVar2.r(false)).c(bVar2.a()).c(bVar2.q(str)).c(qVar3.H()), wq.j.p(aVar));
        }
    }

    /* compiled from: MembershipUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.e {
        public f() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            o.a b9;
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b9 = p.b(it, o.a.DEFAULT);
            o.c cVar = o.c.UNDEFINED;
            b bVar = b.this;
            bVar.C5(new o(it, null, b9, new il.e(bVar), cVar, 2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull l7.a<hl.b, tj.a> accountDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull i<nk.e, nk.a> favoritesDataManager, @NotNull z localDataManager, @NotNull n8.a<rl.i> orderStatusDataManager, @NotNull i2 webViewCacheHelper, @NotNull a0 featureFlagsConfiguration, @NotNull h paymentHelper, @NotNull s8.a<zm.a> remoteConfigDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(favoritesDataManager, "favoritesDataManager");
        Intrinsics.checkNotNullParameter(localDataManager, "localDataManager");
        Intrinsics.checkNotNullParameter(orderStatusDataManager, "orderStatusDataManager");
        Intrinsics.checkNotNullParameter(webViewCacheHelper, "webViewCacheHelper");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        this.f17049g = accountDataManager;
        this.h = accountPreferencesDataManager;
        this.f17050i = favoritesDataManager;
        this.f17051j = localDataManager;
        this.f17052k = orderStatusDataManager;
        this.f17053l = webViewCacheHelper;
        this.f17054m = featureFlagsConfiguration;
        this.f17055n = paymentHelper;
        this.f17056o = remoteConfigDataManager;
    }

    @Override // il.a
    @NotNull
    public final sj.b G0() {
        List<sj.a> list;
        ArrayList arrayList = new ArrayList();
        sj.a.Companion.getClass();
        list = sj.a.setting;
        for (sj.a aVar : list) {
            int i10 = a.f17057a[aVar.ordinal()];
            a0 a0Var = this.f17054m;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                arrayList.add(aVar);
                            } else if (a0Var.J()) {
                                arrayList.add(aVar);
                            }
                        } else if (a0Var.L()) {
                            arrayList.add(aVar);
                        }
                    } else if (a0Var.J()) {
                        arrayList.add(aVar);
                    }
                } else if (a0Var.J()) {
                    arrayList.add(aVar);
                }
            } else if (a0Var.R()) {
                arrayList.add(aVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(sj.a.LOGOUT);
        arrayList2.add(sj.a.WITHDRAW);
        return new sj.b(arrayList, arrayList2);
    }

    @Override // il.a
    public final void H(boolean z10, boolean z11, boolean z12) {
        dr.o k10 = a.C0288a.a(this.f17049g, false, z10, z11, z12, 1).o(this.f14800a).k(this.f14801b);
        C0238b c0238b = new C0238b();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = k10.h(c0238b, iVar, hVar, hVar).g(new c(z10, z11, z12)).l();
        cr.f fVar = new cr.f(new l7.b(this, 13));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }

    @Override // il.a
    @NotNull
    public final r K() {
        n x10 = this.f17056o.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        r rVar = new r(x10, null, aVar);
        Intrinsics.checkNotNullExpressionValue(rVar, "onErrorReturnItem(...)");
        return rVar;
    }

    @Override // il.a
    public final void U0() {
        dr.a c10 = a.C0288a.b(this.f17049g, this.f17054m.e1(), 1).o(this.f14800a).k(this.f14801b).f(new s7.c(this, 8)).c(this.f17050i.b0());
        q8.b bVar = this.h;
        dr.a c11 = c10.c(b.a.a(bVar, false, 3));
        i2 i2Var = this.f17053l;
        i2Var.getClass();
        dr.h hVar = new dr.h(new l7.q(i2Var, 13));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        dr.p l10 = c11.c(hVar).c(this.f17052k.t0()).c(bVar.r(false)).g(new f()).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        gk.a.G5(this, l10, null, 3);
    }

    @Override // il.a
    @NotNull
    public final wq.j<Boolean> c() {
        return this.h.c();
    }

    @Override // il.a
    @NotNull
    public final wq.j<tj.a> j() {
        f0 j10 = this.f17049g.j();
        d dVar = new d();
        j10.getClass();
        wq.j m4 = new x(j10, dVar).m(new e());
        Intrinsics.checkNotNullExpressionValue(m4, "flatMap(...)");
        return m4;
    }

    @Override // il.a
    @NotNull
    public final wq.j<Boolean> m() {
        q8.b bVar = this.h;
        hr.z m4 = bVar.m();
        gk.a.G5(this, bVar.l(false), null, 3);
        return m4;
    }
}
