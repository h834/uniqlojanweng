package sl;

import an.i1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: PermissionUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
    }
}
