package nm;

import gk.o;
import gk.p;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreDetailUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f24519a;

    public d(c cVar) {
        this.f24519a = cVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        o.a b9;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        b9 = p.b(it, o.a.DEFAULT);
        this.f24519a.C5(new o(it, null, b9, null, null, 26));
    }
}
