package dm;

import gk.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSearchUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class j<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f12051a;

    public j(h hVar) {
        this.f12051a = hVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        o.c cVar = o.c.RETRY;
        o.a aVar = o.a.OFFLINE;
        h hVar = this.f12051a;
        hVar.C5(new gk.o(it, null, aVar, new i(hVar), cVar, 2));
    }
}
