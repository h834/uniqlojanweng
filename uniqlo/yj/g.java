package yj;

import gk.o;
import gk.p;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CartUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f37575a;

    public g(h hVar) {
        this.f37575a = hVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f37575a.C5(new o(it, null, p.b(it, o.a.BASKET), null, o.c.UNDEFINED, 10));
    }
}
