package dm;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSearchUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f12020a;

    public e(h hVar) {
        this.f12020a = hVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        h hVar = this.f12020a;
        hVar.C5(new gk.o(it, null, null, new d(hVar), null, 22));
    }
}
