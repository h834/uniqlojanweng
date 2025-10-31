package rk;

import an.i1;
import ar.a;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlexibleUpdateUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g extends gk.a implements e {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f29759g;

    @NotNull
    public final q8.w h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull q8.w commonPreferencesDataManager, @NotNull s8.a remoteConfigDataManager, @NotNull i1 networkStateObserver, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f29759g = remoteConfigDataManager;
        this.h = commonPreferencesDataManager;
    }

    @Override // rk.e
    public final void c4() {
        gk.a.G5(this, this.h.N(System.currentTimeMillis()), null, 3);
    }

    @Override // rk.e
    @NotNull
    public final ir.r u4(int i10) {
        ir.n s12 = this.f29759g.x();
        q8.w wVar = this.h;
        ir.k s22 = wVar.e0();
        ir.k s32 = wVar.l0();
        Intrinsics.checkNotNullParameter(s12, "s1");
        Intrinsics.checkNotNullParameter(s22, "s2");
        Intrinsics.checkNotNullParameter(s32, "s3");
        a7.g gVar = a7.g.f359z;
        Objects.requireNonNull(s12, "source1 is null");
        Objects.requireNonNull(s22, "source2 is null");
        Objects.requireNonNull(s32, "source3 is null");
        wq.p n10 = wq.p.n(new a.b(gVar), s12, s22, s32);
        Intrinsics.checkNotNullExpressionValue(n10, "Single.zip(s1, s2, s3, F… -> Triple(t1, t2, t3) })");
        ir.r rVar = new ir.r(new ir.n(n10, new f(i10, this)), new ag.v(1), null);
        Intrinsics.checkNotNullExpressionValue(rVar, "onErrorReturn(...)");
        return rVar;
    }
}
