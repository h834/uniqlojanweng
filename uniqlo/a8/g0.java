package a8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.a1;

/* compiled from: RegionDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class g0 implements f0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a1 f402a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final z f403b;

    public g0(@NotNull a1 regionPreferences, @NotNull z localDataManager) {
        Intrinsics.checkNotNullParameter(regionPreferences, "regionPreferences");
        Intrinsics.checkNotNullParameter(localDataManager, "localDataManager");
        this.f402a = regionPreferences;
        this.f403b = localDataManager;
    }

    @Override // a8.f0
    @NotNull
    public final String a(@NotNull String defaultRegion) {
        Intrinsics.checkNotNullParameter(defaultRegion, "defaultRegion");
        return this.f402a.b(defaultRegion);
    }

    @Override // a8.f0
    public final void b(@NotNull String region) {
        Intrinsics.checkNotNullParameter(region, "region");
        this.f402a.a(region);
        this.f403b.l0();
    }
}
