package zm;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class t<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39115a;

    public t(e eVar) {
        this.f39115a = eVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Boolean bool = Boolean.TRUE;
        e eVar = this.f39115a;
        eVar.f39086s = bool;
        eVar.f39087t.c(Boolean.FALSE);
        eVar.C5(new gk.o(it, null, null, new s(eVar), null, 22));
    }
}
