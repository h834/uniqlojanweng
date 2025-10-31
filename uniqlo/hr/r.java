package hr;

import ar.a;

/* compiled from: ObservableError.java */
/* loaded from: classes2.dex */
public final class r<T> extends wq.j<T> {

    /* renamed from: a, reason: collision with root package name */
    public final yq.l<? extends Throwable> f16432a;

    public r(a.l lVar) {
        this.f16432a = lVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        try {
            Throwable th2 = this.f16432a.get();
            nr.e.b(th2, "Supplier returned a null Throwable.");
            th = th2;
        } catch (Throwable th3) {
            th = th3;
            fe.b.o(th);
        }
        zq.c.error(th, nVar);
    }
}
