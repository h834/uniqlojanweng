package xm;

import an.i1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;

/* compiled from: CameraConfirmationDialogUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements b {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w f36229g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull w commonPreferencesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f36229g = commonPreferencesDataManager;
    }

    @Override // xm.b
    @NotNull
    public final wq.p<Boolean> B4() {
        return this.f36229g.M();
    }

    @Override // xm.b
    public final void s(boolean z10) {
        gk.a.G5(this, this.f36229g.s(z10), null, 3);
    }
}
