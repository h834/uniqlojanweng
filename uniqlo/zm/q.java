package zm;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class q<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39112a;

    public q(e eVar) {
        this.f39112a = eVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        a it = (a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        e eVar = this.f39112a;
        eVar.f39080m.p(it.N);
        eVar.f39083p = it;
        eVar.f39084q = false;
    }
}
