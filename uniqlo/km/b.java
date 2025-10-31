package km;

import an.i1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: StartupConsentUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b extends gk.a implements a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final q8.b f21462g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull q8.b accountDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        this.f21462g = accountDataManager;
    }

    @Override // km.a
    @NotNull
    public final wq.b d2() {
        return this.f21462g.n();
    }
}
