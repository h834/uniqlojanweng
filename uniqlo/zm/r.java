package zm;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class r<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39113a;

    public r(e eVar) {
        this.f39113a = eVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f39113a.f39084q = false;
    }
}
