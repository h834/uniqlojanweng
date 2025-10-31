package um;

import an.o1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreSelectionUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class k<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f32738a;

    public k(b bVar) {
        this.f32738a = bVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.i(it, "error on useCase level", new Object[0]);
        this.f32738a.f32700m.c(o1.f1589a);
    }
}
