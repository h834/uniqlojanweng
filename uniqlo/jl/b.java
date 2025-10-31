package jl;

import an.i1;
import ar.a;
import hr.a0;
import i2.x;
import ir.k;
import ir.n;
import ir.q;
import ir.r;
import jj.jq;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;
import wq.p;
import yr.l;

/* compiled from: CartBadgeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b extends gk.a implements jl.a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f20399g;

    @NotNull
    public final q8.b h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final l7.a<hl.b, tj.a> f20400i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final z8.b<xl.b, mm.a, mm.e, mm.f> f20401j;

    /* compiled from: CartBadgeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f20403b;

        public a(boolean z10) {
            this.f20403b = z10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
        
            if (r0 != false) goto L16;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void accept(Object obj) {
            boolean z10;
            l lVar = (l) obj;
            Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
            Boolean bool = (Boolean) lVar.f37747a;
            Boolean bool2 = (Boolean) lVar.f37748b;
            String str = (String) lVar.f37749c;
            boolean booleanValue = bool.booleanValue();
            b bVar = b.this;
            if (booleanValue) {
                if (!bool2.booleanValue()) {
                    Intrinsics.c(str);
                    if (str.length() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (this.f20403b) {
                    Intrinsics.c(str);
                    xq.b d5 = new q(new ir.d(new ir.f(bVar.f20401j.a(str).g(bVar.f14801b).k(bVar.f14800a), new c(bVar)), new d(bVar))).d(ar.a.f6229d, ar.a.f6230e, ar.a.f6228c);
                    Intrinsics.checkNotNullExpressionValue(d5, "subscribe(...)");
                    or.a.a(d5, bVar.f14805f);
                    return;
                }
                gk.a.G5(bVar, bVar.h.s(), null, 3);
                return;
            }
            gk.a.G5(bVar, bVar.h.v(), null, 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull s8.a<zm.a> remoteConfigDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull l7.a<hl.b, tj.a> accountDataManager, @NotNull z8.b<xl.b, mm.a, mm.e, mm.f> storeBasketDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        Intrinsics.checkNotNullParameter(storeBasketDataManager, "storeBasketDataManager");
        this.f20399g = remoteConfigDataManager;
        this.h = accountPreferencesDataManager;
        this.f20400i = accountDataManager;
        this.f20401j = storeBasketDataManager;
    }

    @Override // jl.a
    public final void K0(boolean z10) {
        n x10 = this.f20399g.x();
        jq jqVar = jq.f18883a;
        x10.getClass();
        r s12 = new r(new ir.h(x10, jqVar), new x(2), null);
        Intrinsics.checkNotNullExpressionValue(s12, "onErrorReturn(...)");
        r s22 = new r(this.f20400i.j().m(e.f20406a).l(), new ag.l(1), null);
        Intrinsics.checkNotNullExpressionValue(s22, "onErrorReturn(...)");
        k f10 = this.h.f();
        fe.b bVar = fe.b.f13769c;
        f10.getClass();
        ir.h s32 = new ir.h(f10, bVar);
        Intrinsics.checkNotNullExpressionValue(s32, "flatMap(...)");
        Intrinsics.checkNotNullParameter(s12, "s1");
        Intrinsics.checkNotNullParameter(s22, "s2");
        Intrinsics.checkNotNullParameter(s32, "s3");
        p n10 = p.n(new a.b(a7.g.f359z), s12, s22, s32);
        Intrinsics.checkNotNullExpressionValue(n10, "Single.zip(s1, s2, s3, F… -> Triple(t1, t2, t3) })");
        cr.g h = n10.g(this.f14801b).k(this.f14800a).h(new a(z10), ar.a.f6230e);
        Intrinsics.checkNotNullExpressionValue(h, "subscribe(...)");
        or.a.a(h, this.f14805f);
    }

    @Override // jl.a
    @NotNull
    public final a0 Y1() {
        a0 u = this.h.u();
        u.getClass();
        a0 a0Var = new a0(u);
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }
}
