package ok;

import an.i1;
import hr.f0;
import hr.h0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: FavoriteActionMenuUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final c8.i<nk.e, nk.a> f25868g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull c8.i<nk.e, nk.a> favoritesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(favoritesDataManager, "favoritesDataManager");
        this.f25868g = favoritesDataManager;
    }

    @Override // ok.a
    @NotNull
    public final h0 T4(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        f0 f02 = this.f25868g.f0();
        b bVar = new b(productId);
        f02.getClass();
        h0 r10 = new f0(f02, bVar).x(this.f14800a).r(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        return r10;
    }
}
