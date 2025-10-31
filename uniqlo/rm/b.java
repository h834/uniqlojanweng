package rm;

import am.f;
import an.i1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: StoreMapUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b extends gk.a implements a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final v8.a<f, jm.c, jm.b, qm.f> f30013g;

    @NotNull
    public final h8.a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull v8.a<f, jm.c, jm.b, qm.f> searchDataManager, @NotNull h8.a locationDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(searchDataManager, "searchDataManager");
        Intrinsics.checkNotNullParameter(locationDataManager, "locationDataManager");
        this.f30013g = searchDataManager;
        this.h = locationDataManager;
    }
}
