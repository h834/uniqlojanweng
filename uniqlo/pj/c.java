package pj;

import an.i1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: WithdrawalUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final m8.a f27526g;

    @NotNull
    public final q8.b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull m8.a localizationDataManager, @NotNull q8.b accountDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(localizationDataManager, "localizationDataManager");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        this.f27526g = localizationDataManager;
        this.h = accountDataManager;
    }

    @Override // pj.a
    @NotNull
    public final dr.a M4() {
        dr.a c10 = this.f27526g.a(true).o(this.f14800a).k(this.f14801b).g(new b(this)).c(this.h.x());
        Intrinsics.checkNotNullExpressionValue(c10, "andThen(...)");
        return c10;
    }
}
