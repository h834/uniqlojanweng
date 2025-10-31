package nq;

import ag.n0;
import bq.o;

/* compiled from: ObservableJust.java */
/* loaded from: classes2.dex */
public final class j<T> extends bq.m<T> implements iq.h<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f25497a;

    /* JADX WARN: Multi-variable type inference failed */
    public j(n0 n0Var) {
        this.f25497a = n0Var;
    }

    @Override // iq.h, java.util.concurrent.Callable
    public final T call() {
        return this.f25497a;
    }

    @Override // bq.m
    public final void e(o<? super T> oVar) {
        l lVar = new l(this.f25497a, oVar);
        oVar.b(lVar);
        lVar.run();
    }
}
