package sm;

import an.i1;
import em.f;
import em.j;
import gk.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;
import wq.o;
import xl.q0;
import xl.r;
import xl.t;
import xl.y;

/* compiled from: StoreListProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements b {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final r8.a<y, cm.a, tm.a, j, em.e, f, q0, am.f, xj.a, ul.b, t, r, xl.f> f31154g;

    @NotNull
    public final w h;

    /* renamed from: i, reason: collision with root package name */
    public String f31155i;

    /* renamed from: j, reason: collision with root package name */
    public String f31156j;

    /* compiled from: StoreListProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            c.this.H2();
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull r8.a<y, cm.a, tm.a, j, em.e, f, q0, am.f, xj.a, ul.b, t, r, xl.f> productDataManager, @NotNull w commonPreferencesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f31154g = productDataManager;
        this.h = commonPreferencesDataManager;
    }

    @Override // sm.b
    public final void H2() {
        String str = this.f31155i;
        if (str != null) {
            F5(this.f31154g.F(str, this.f31156j, this.h.e(), true), o.c.RETRY, new a());
            return;
        }
        Intrinsics.k("productId");
        throw null;
    }

    @Override // sm.b
    @NotNull
    public final wq.j<tm.a> Q0() {
        String str = this.f31155i;
        if (str != null) {
            return this.f31154g.t(str, this.f31156j);
        }
        Intrinsics.k("productId");
        throw null;
    }

    @Override // sm.b
    public final void l(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.f31155i = productId;
        this.f31156j = str;
    }
}
