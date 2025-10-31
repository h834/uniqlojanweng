package zm;

import kotlin.jvm.internal.Intrinsics;
import zm.e;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39103a;

    public i(e eVar) {
        this.f39103a = eVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        a it = (a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        e eVar = this.f39103a;
        eVar.getClass();
        if (it.f39055f && eVar.f39075g < it.f39056g) {
            return e.a.MaintenanceMode;
        }
        return e.a.Green;
    }
}
