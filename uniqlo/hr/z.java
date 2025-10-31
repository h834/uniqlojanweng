package hr;

import java.util.concurrent.Callable;

/* compiled from: ObservableFromCallable.java */
/* loaded from: classes2.dex */
public final class z<T> extends wq.j<T> implements yq.l<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Callable<? extends T> f16577a;

    public z(Callable<? extends T> callable) {
        this.f16577a = callable;
    }

    @Override // yq.l
    public final T get() {
        T call = this.f16577a.call();
        nr.e.b(call, "The Callable returned a null value.");
        return call;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        cr.h hVar = new cr.h(nVar);
        nVar.b(hVar);
        if (hVar.e()) {
            return;
        }
        try {
            T call = this.f16577a.call();
            nr.e.b(call, "Callable returned a null value.");
            hVar.d(call);
        } catch (Throwable th2) {
            fe.b.o(th2);
            if (!hVar.e()) {
                nVar.onError(th2);
            } else {
                rr.a.a(th2);
            }
        }
    }
}
