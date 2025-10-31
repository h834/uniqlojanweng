package mq;

import java.util.concurrent.Callable;

/* compiled from: MaybeFromCallable.java */
/* loaded from: classes2.dex */
public final class i<T> extends bq.i<T> implements Callable<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Callable<? extends T> f23636a;

    public i(Callable<? extends T> callable) {
        this.f23636a = callable;
    }

    @Override // java.util.concurrent.Callable
    public final T call() {
        return this.f23636a.call();
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        dq.c cVar = new dq.c(hq.a.f16136b);
        kVar.b(cVar);
        if (!cVar.a()) {
            try {
                T call = this.f23636a.call();
                if (!cVar.a()) {
                    if (call == null) {
                        kVar.a();
                    } else {
                        kVar.onSuccess(call);
                    }
                }
            } catch (Throwable th2) {
                a7.g.P(th2);
                if (!cVar.a()) {
                    kVar.onError(th2);
                } else {
                    uq.a.b(th2);
                }
            }
        }
    }
}
