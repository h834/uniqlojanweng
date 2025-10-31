package zk;

import an.i1;
import gk.o;
import gk.p;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.j;

/* compiled from: LiveStationBannerUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements b {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final g8.a<al.b> f38509g;

    /* compiled from: LiveStationBannerUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            c.this.C5(new o(it, null, p.b(it, o.a.LIVE_STATION), null, o.c.UNDEFINED, 10));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull g8.a<al.b> liveStationDataManager, @NotNull i1 networkStateObserver) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(liveStationDataManager, "liveStationDataManager");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        this.f38509g = liveStationDataManager;
    }

    @Override // zk.b
    @NotNull
    public final j<al.b> E0() {
        return this.f38509g.E0();
    }

    @Override // zk.b
    public final void f0() {
        dr.p l10 = this.f38509g.f0().o(this.f14800a).k(this.f14801b).g(new a()).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        gk.a.G5(this, l10, null, 3);
    }
}
