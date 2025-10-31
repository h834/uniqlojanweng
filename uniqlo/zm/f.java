package zm;

import kotlin.jvm.internal.Intrinsics;
import zm.e;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39099a;

    public f(e eVar) {
        this.f39099a = eVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        a remoteConfig = (a) obj;
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        if (this.f39099a.f39075g < remoteConfig.f39050a) {
            return e.a.ForceUpdate;
        }
        return e.a.Green;
    }
}
