package fm;

import a8.f0;
import an.i1;
import an.s1;
import dr.h;
import ir.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.i0;
import wq.o;
import wq.p;

/* compiled from: RegionSettingUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b extends gk.a implements a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final f0 f14011g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull f0 regionDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(regionDataManager, "regionDataManager");
        this.f14011g = regionDataManager;
    }

    @Override // fm.a
    @NotNull
    public final m B0() {
        m f10 = p.f(s1.JP);
        Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
        return f10;
    }

    @Override // fm.a
    @NotNull
    public final h l1(@NotNull s1 region) {
        Intrinsics.checkNotNullParameter(region, "region");
        h hVar = new h(new i0(5, this, region));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }
}
